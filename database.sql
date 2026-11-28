DROP DATABASE IF EXISTS eco_incidents;
CREATE DATABASE eco_incidents
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;
USE eco_incidents;

CREATE TABLE monitoring_location (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    code VARCHAR(40) NOT NULL,
    name VARCHAR(160) NOT NULL,
    region VARCHAR(120) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE eco_incident (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    location_id BIGINT NOT NULL,
    title VARCHAR(200) NOT NULL,
    state VARCHAR(30) NOT NULL,
    pollution_level DOUBLE NOT NULL,
    limit_value DOUBLE NOT NULL,
    area_score DOUBLE NOT NULL,
    population_score DOUBLE NOT NULL,
    f1 DOUBLE NOT NULL,
    f2 DOUBLE NOT NULL,
    f3 DOUBLE NOT NULL,
    risk_index DOUBLE NOT NULL,
    FOREIGN KEY (location_id) REFERENCES monitoring_location(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE observation (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    incident_id BIGINT NOT NULL,
    parameter_name VARCHAR(100) NOT NULL,
    measured_value DOUBLE NOT NULL,
    unit VARCHAR(40) NOT NULL,
    FOREIGN KEY (incident_id) REFERENCES eco_incident(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE response_action (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    incident_id BIGINT NOT NULL,
    description VARCHAR(500) NOT NULL,
    planned_date VARCHAR(10) NOT NULL,
    FOREIGN KEY (incident_id) REFERENCES eco_incident(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO monitoring_location (code, name, region) VALUES
('ECO-PLT-01', 'Пост контролю р. Ворскла', 'Полтавська область'),
('ECO-PLT-02', 'Промзона Південна', 'Полтавська область');

INSERT INTO eco_incident (location_id, title, state, pollution_level, limit_value, area_score, population_score, f1, f2, f3, risk_index) VALUES
(1, 'Перевищення вмісту нафтопродуктів у воді', 'REGISTERED', 38.0, 25.0, 60.0, 70.0, 52.0, 60.0, 70.0, 59.30),
(2, 'Викид твердих частинок пилу', 'VERIFIED', 55.0, 50.0, 30.0, 40.0, 10.0, 30.0, 40.0, 24.50);

INSERT INTO observation (incident_id, parameter_name, measured_value, unit) VALUES
(1, 'Нафтопродукти', 38.0, 'мг/л'),
(2, 'Пил недиференційований', 55.0, 'мг/м3');

INSERT INTO response_action (incident_id, description, planned_date) VALUES
(1, 'Встановлення сорбційних бонових загороджень', '2026-11-25'),
(2, 'Позапланова перевірка фільтрувального обладнання', '2026-11-26');
