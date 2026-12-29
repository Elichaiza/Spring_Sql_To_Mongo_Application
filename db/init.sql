-- Runs once, when the MySQL container is created. All the people are invented.
CREATE TABLE IF NOT EXISTS person (
    id INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(50),
    last_name VARCHAR(50),
    id_number VARCHAR(20)
);

INSERT INTO person (first_name, last_name, id_number)
VALUES
    ('Dana', 'Example', 'demo-001'),
    ('David', 'Sample', 'demo-002');
