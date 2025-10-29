-- יצירת טבלה
CREATE TABLE IF NOT EXISTS person (
    id INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(50),
    last_name VARCHAR(50),
    id_number VARCHAR(20)
    );

-- הכנסת נתונים לדוגמה
INSERT INTO person (first_name, last_name, id_number)
VALUES
    ('Elihai', 'Zargarian', '123456789'),
    ('David', 'Cohen', '987654321');
