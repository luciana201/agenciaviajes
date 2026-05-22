SET FOREIGN_KEY_CHECKS=0;
DELETE FROM excursion;
DELETE FROM destino;
SET FOREIGN_KEY_CHECKS=1;
INSERT INTO destino (pais, ciudad, continente, idioma) VALUES ('España', 'Madrid', 'Europa', 'Español'),('Francia', 'París', 'Europa', 'Francés'),('Japón', 'Tokio', 'Asia', 'Japonés'),('México', 'Ciudad de México', 'América', 'Español'),('Australia', 'Sídney', 'Oceanía', 'Inglés');
INSERT INTO excursion (nombre, duracion_dias, precio_euros, fecha_salida, plazas, destino_id) VALUES ('Tour por el Prado', 1, 45.00, '2025-06-15', 20, 1),('Excursión a Toledo', 2, 89.50, '2025-06-20', 15, 1),('Visita al Louvre', 1, 55.00, '2025-07-01', 25, 2),('Tour por Versalles', 1, 70.00, '2025-07-05', 18, 2),('Ruta por Tokio', 3, 120.00, '2025-08-10', 12, 3),('Monte Fuji', 2, 95.00, '2025-08-15', 10, 3),('Tour Azteca', 2, 60.00, '2025-09-01', 20, 4),('Playa Cancún', 5, 350.00, '2025-09-10', 30, 4),('Opera House', 1, 80.00, '2025-10-01', 22, 5),('Great Barrier Reef', 3, 200.00, '2025-10-05', 8, 5);
