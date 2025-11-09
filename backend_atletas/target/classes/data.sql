INSERT INTO app_user (id, username, password, role) VALUES (1, 'admin', '{noop}admin', 'ADMIN');

INSERT INTO athlete (id, nombre, edad, disciplina, departamento, nacionalidad, fecha_ingreso)
VALUES (1,'Ana Gomez',22,'Atletismo','Guatemala','Guatemala','2023-01-10'),
       (2,'Luis Martinez',25,'Natacion','Sacatepequez','Guatemala','2022-07-05'),
       (3,'Mariana Silva',21,'Pesas','Quetzaltenango','Guatemala','2024-03-15');

INSERT INTO training (id, fecha, tipo, valor, ubicacion, pais, athlete_id)
VALUES (1,'2024-08-01','resistencia',12.5,'nacional',NULL,1),
       (2,'2024-08-15','fuerza',180.0,'nacional',NULL,3),
       (3,'2024-09-03','tecnica',9.7,'internacional','Mexico',2),
       (4,'2024-10-11','resistencia',11.8,'internacional','USA',1),
       (5,'2024-11-01','fuerza',185.0,'nacional',NULL,3),
       (6,'2024-11-02','tecnica',9.5,'nacional',NULL,2);