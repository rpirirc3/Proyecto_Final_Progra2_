USE atletasdb;

INSERT INTO athlete (nombre, edad, disciplina, departamento, nacionalidad, fecha_ingreso)
VALUES
('Carlos López', 25, 'Natación', 'Guatemala', 'Guatemalteco', '2025-01-01'),
('María Pérez', 19, 'Atletismo', 'Sacatepéquez', 'Guatemalteca', '2025-01-05');

INSERT INTO training (fecha, tipo, valor, ubicacion, pais, athlete_id)
VALUES 
('2025-11-01', 'resistencia', 9.5, 'nacional', 'GTM', 1),
('2025-11-03', 'velocidad', 8.8, 'internacional', 'MEX', 1),
('2025-11-02', 'fuerza', 7.2, 'nacional', 'GTM', 2);
