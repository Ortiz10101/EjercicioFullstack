INSERT INTO usuarios (username, password, role)
VALUES (
    'admin',
    '$2a$10$G5of3EQqY5m.VNIkE79GheEjG2bEaAY1tceUGP/Bfm/LK5uUXBA/u',
    'ADMIN'
)
ON CONFLICT (username) DO NOTHING;
