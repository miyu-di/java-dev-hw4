INSERT INTO client (name) VALUES
                              ('Elon Musk'), ('Jeff Bezos'), ('Neil Armstrong'), ('Buzz Aldrin'), ('Yuri Gagarin'),
                              ('John Glenn'), ('Valentina Tereshkova'), ('Sally Ride'), ('Chris Hadfield'), ('Peggy Whitson');

INSERT INTO planet (id, name) VALUES
                                  ('MARS', 'Mars'),
                                  ('VEN', 'Venus'),
                                  ('EARTH', 'Earth'),
                                  ('JUP', 'Jupiter'),
                                  ('SAT', 'Saturn');

INSERT INTO ticket (client_id, from_planet_id, to_planet_id) VALUES
                                                                 (1, 'EARTH', 'MARS'),
                                                                 (2, 'EARTH', 'VEN'),
                                                                 (3, 'MARS', 'JUP'),
                                                                 (4, 'VEN', 'SAT'),
                                                                 (5, 'JUP', 'EARTH'),
                                                                 (6, 'SAT', 'MARS'),
                                                                 (7, 'EARTH', 'JUP'),
                                                                 (8, 'MARS', 'VEN'),
                                                                 (9, 'VEN', 'EARTH'),
                                                                 (10, 'SAT', 'EARTH');