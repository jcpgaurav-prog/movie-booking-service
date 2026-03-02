CREATE TABLE show_tbl (
  show_id VARCHAR(50) PRIMARY KEY,
  city VARCHAR(100) NOT NULL,
  movie_name VARCHAR(255) NOT NULL,
  start_time TIMESTAMP NOT NULL,
  base_price INT NOT NULL
);

CREATE TABLE seat_inventory (
  show_id VARCHAR(50) NOT NULL,
  seat_number VARCHAR(10) NOT NULL,
  status VARCHAR(20) NOT NULL,
  PRIMARY KEY (show_id, seat_number),
  CONSTRAINT fk_seat_show FOREIGN KEY (show_id) REFERENCES show_tbl(show_id)
);

CREATE TABLE booking (
  booking_id VARCHAR(50) PRIMARY KEY,
  user_id VARCHAR(50) NOT NULL,
  show_id VARCHAR(50) NOT NULL,
  status VARCHAR(30) NOT NULL,
  amount INT NOT NULL,
  created_at TIMESTAMP NOT NULL,
  CONSTRAINT fk_booking_show FOREIGN KEY (show_id) REFERENCES show_tbl(show_id)
);
