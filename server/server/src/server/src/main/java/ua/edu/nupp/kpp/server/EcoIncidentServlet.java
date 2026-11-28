package ua.edu.nupp.kpp.server;

import com.fasterxml.jackson.databind.ObjectMapper;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

public class EcoIncidentServlet extends HttpServlet {
    private final EcoIncidentDAO dao = new EcoIncidentDAO();
    private final IncidentWorkflowService workflowService = new IncidentWorkflowService();
    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json; charset=UTF-8");
        try {
            String idParam = req.getParameter("id");
            if (idParam != null && !idParam.isBlank()) {
                EcoIncident inc = dao.getById(Long.parseLong(idParam));
                if (inc == null) {
                    resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                    resp.getWriter().write("{\"error\":\"Інцидент не знайдено\"}");
                    return;
                }
                mapper.writeValue(resp.getWriter(), inc);
            } else {
                mapper.writeValue(resp.getWriter(), dao.getAll());
            }
        } catch (NumberFormatException e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("{\"error\":\"Некоректний id\"}");
        } catch (SQLException e) {
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            resp.getWriter().write("{\"error\":\"Помилка бази даних\"}");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json; charset=UTF-8");
        try {
            EcoIncident inc = mapper.readValue(req.getInputStream(), EcoIncident.class);
            double f1 = RiskCalculator.factor1(inc.getPollutionLevel(), inc.getLimitValue());
            double risk = RiskCalculator.calculate(f1, inc.getF2(), inc.getF3());
            inc.setF1(f1);
            inc.setRiskIndex(risk);
            if (inc.getState() == null) {
                inc.setState(IncidentState.REGISTERED);
            }
            dao.add(inc);
            resp.setStatus(HttpServletResponse.SC_CREATED);
            resp.getWriter().write("{\"status\":\"created\",\"riskIndex\":" + risk + "}");
        } catch (IllegalArgumentException e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("{\"error\":\"" + e.getMessage().replace("\"", "'") + "\"}");
        } catch (SQLException e) {
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            resp.getWriter().write("{\"error\":\"Помилка створення інциденту\"}");
        }
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json; charset=UTF-8");
        try {
            String action = req.getParameter("action");
            if ("transition".equalsIgnoreCase(action)) {
                long id = Long.parseLong(req.getParameter("id"));
                IncidentState target = IncidentState.valueOf(req.getParameter("state"));
                EcoIncident updated = workflowService.transition(id, target);
                mapper.writeValue(resp.getWriter(), updated);
                return;
            }
            EcoIncident inc = mapper.readValue(req.getInputStream(), EcoIncident.class);
            if (inc.getId() == null) {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                resp.getWriter().write("{\"error\":\"Не вказано id інциденту\"}");
                return;
            }
            double f1 = RiskCalculator.factor1(inc.getPollutionLevel(), inc.getLimitValue());
            double risk = RiskCalculator.calculate(f1, inc.getF2(), inc.getF3());
            inc.setF1(f1);
            inc.setRiskIndex(risk);
            dao.update(inc);
            resp.getWriter().write("{\"status\":\"updated\",\"riskIndex\":" + risk + "}");
        } catch (IllegalArgumentException | IllegalStateException e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("{\"error\":\"" + e.getMessage().replace("\"", "'") + "\"}");
        } catch (SQLException e) {
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            resp.getWriter().write("{\"error\":\"Помилка оновлення інциденту\"}");
        }
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json; charset=UTF-8");
        try {
            String idParam = req.getParameter("id");
            if (idParam == null || idParam.isBlank()) {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                resp.getWriter().write("{\"error\":\"Не вказано id\"}");
                return;
            }
            dao.delete(Long.parseLong(idParam));
            resp.getWriter().write("{\"status\":\"deleted\"}");
        } catch (SQLException e) {
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            resp.getWriter().write("{\"error\":\"Помилка видалення інциденту\"}");
        }
    }
}
