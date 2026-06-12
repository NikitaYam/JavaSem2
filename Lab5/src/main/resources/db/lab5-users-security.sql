-- Доработка таблицы users после Lab 4: поля для Spring Security.
-- Строки без пароля получают временный пароль (plain text): password — смените в продакшене.

ALTER TABLE users ADD COLUMN IF NOT EXISTS password VARCHAR(255);
ALTER TABLE users ADD COLUMN IF NOT EXISTS role VARCHAR(255);

UPDATE users
SET password = '$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG'
WHERE password IS NULL;

UPDATE users SET role = 'ROLE_USER' WHERE role IS NULL;

ALTER TABLE users ALTER COLUMN password SET NOT NULL;
ALTER TABLE users ALTER COLUMN role SET NOT NULL;

-- В Lab 4 у phone было NOT NULL; при /auth/register телефона нет — делаем колонку необязательной.
ALTER TABLE users ALTER COLUMN phone DROP NOT NULL;
