package ua.edu.nupp.kpp.client;

import com.fasterxml.jackson.databind.JsonNode;

import java.util.Scanner;

public class Main {
    private static final String DEFAULT_BASE_URL = "http://localhost:8080/server/api";

    public static void main(String[] args) {
        String baseUrl = args.length > 0 ? args[0] : DEFAULT_BASE_URL;
        EcoApiClient client = new EcoApiClient(baseUrl);
        Scanner scanner = new Scanner(System.in, "UTF-8");

        System.out.println("=== Система реєстрації екологічних інцидентів (Клієнт) ===");
        System.out.println("Базова адреса API: " + baseUrl);

        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> {
                        JsonNode locations = client.getLocations();
                        System.out.println("Локації моніторингу:\n" + locations.toPrettyString());
                    }
                    case "2" -> {
                        JsonNode incidents = client.getIncidents();
                        System.out.println("Зареєстровані інциденти:\n" + incidents.toPrettyString());
                    }
                    case "3" -> {
                        System.out.print("ID локації: ");
                        long locationId = Long.parseLong(scanner.nextLine().trim());
                        System.out.print("Назва інциденту: ");
                        String title = scanner.nextLine().trim();
                        System.out.print("Рівень забруднення: ");
                        double pollution = Double.parseDouble(scanner.nextLine().trim());
                        System.out.print("Гранично допустима норма (ГДК): ");
                        double limit = Double.parseDouble(scanner.nextLine().trim());
                        System.out.print("Фактор F2 (0..100): ");
                        double f2 = Double.parseDouble(scanner.nextLine().trim());
                        System.out.print("Фактор F3 (0..100): ");
                        double f3 = Double.parseDouble(scanner.nextLine().trim());

                        String payload = String.format(
                                java.util.Locale.US,
                                "{\"locationId\":%d,\"title\":\"%s\",\"pollutionLevel\":%.2f,\"limitValue\":%.2f,\"f2\":%.2f,\"f3\":%.2f}",
                                locationId, escapeJson(title), pollution, limit, f2, f3
                        );
                        JsonNode created = client.createIncident(payload);
                        System.out.println("Результат створення:\n" + created.toPrettyString());
                    }
                    case "4" -> {
                        System.out.print("ID інциденту: ");
                        long id = Long.parseLong(scanner.nextLine().trim());
                        System.out.print("Новий стан (VERIFIED / MITIGATION / RESOLVED): ");
                        String state = scanner.nextLine().trim().toUpperCase();
                        JsonNode updated = client.transitionIncident(id, state);
                        System.out.println("Оновлений інцидент:\n" + updated.toPrettyString());
                    }
                    case "0" -> {
                        System.out.println("Роботу клієнта завершено.");
                        return;
                    }
                    default -> System.out.println("Невідомий пункт меню. Спробуйте ще раз.");
                }
            } catch (Exception e) {
                System.out.println("Помилка виконання операції: " + e.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("\nМеню:");
        System.out.println("1 - Переглянути локації моніторингу");
        System.out.println("2 - Переглянути список інцидентів");
        System.out.println("3 - Зареєструвати новий інцидент");
        System.out.println("4 - Змінити стан інциденту");
        System.out.println("0 - Вихід");
        System.out.print("Оберіть дію: ");
    }

    private static String escapeJson(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
