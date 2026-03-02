INSERT INTO show_tbl(show_id, city, movie_name, start_time, base_price) VALUES
('sh1', 'Bangalore', 'Interstellar', TIMESTAMP '2026-03-05 15:00:00', 250),
('sh2', 'Bangalore', '3 Idiots',     TIMESTAMP '2026-03-06 12:00:00', 200);

INSERT INTO seat_inventory(show_id, seat_number, status) VALUES
('sh1','A1','AVAILABLE'),('sh1','A2','AVAILABLE'),('sh1','A3','AVAILABLE'),('sh1','A4','AVAILABLE'),('sh1','A5','AVAILABLE'),
('sh2','A1','AVAILABLE'),('sh2','A2','AVAILABLE'),('sh2','A3','AVAILABLE'),('sh2','A4','AVAILABLE'),('sh2','A5','AVAILABLE');
