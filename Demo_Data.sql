-- ==================================================
-- OFFICES
-- ==================================================

INSERT INTO office
(
 office_code,
 office_name,
 address,
 city,
 state
)
VALUES
('BLR01','Bangalore Office',
 'Electronic City',
 'Bangalore',
 'Karnataka');

INSERT INTO office
(
 office_code,
 office_name,
 address,
 city,
 state
)
VALUES
('HYD01','Hyderabad Office',
 'Hitech City',
 'Hyderabad',
 'Telangana');

INSERT INTO office
(
 office_code,
 office_name,
 address,
 city,
 state
)
VALUES
('DEL01','Delhi Office',
 'Nehru Place',
 'Delhi',
 'Delhi');

-- ==================================================
-- ROOMS
-- ==================================================

INSERT INTO meeting_room
(
 office_id,
 room_code,
 room_name,
 capacity,
 floor_number
)
VALUES
(1,'BLR-A1','Orion',8,'1');

INSERT INTO meeting_room
(
 office_id,
 room_code,
 room_name,
 capacity,
 floor_number
)
VALUES
(1,'BLR-A2','Phoenix',12,'1');

INSERT INTO meeting_room
(
 office_id,
 room_code,
 room_name,
 capacity,
 floor_number
)
VALUES
(2,'HYD-A1','Galaxy',10,'3');

INSERT INTO meeting_room
(
 office_id,
 room_code,
 room_name,
 capacity,
 floor_number
)
VALUES
(3,'DEL-A1','Conference Hall',20,'5');

-- ==================================================
-- ADMINS
-- ==================================================

INSERT INTO user_role
(
 ldap_user_id,
 role_name
)
VALUES
('admin1','ADMIN');

INSERT INTO user_role
(
 ldap_user_id,
 role_name
)
VALUES
('admin2','ADMIN');

-- ==================================================
-- BOOKINGS
-- ==================================================

INSERT INTO booking
(
 room_id,
 booking_date,
 start_time,
 end_time,
 title,
 description,
 organizer_name,
 organizer_email,
 ldap_user_id
)
VALUES
(
 1,
 CURDATE(),
 '10:00:00',
 '11:00:00',
 'Sprint Planning',
 'Weekly Sprint Planning',
 'John Doe',
 'john@company.com',
 'john.doe'
);

INSERT INTO booking
(
 room_id,
 booking_date,
 start_time,
 end_time,
 title,
 description,
 organizer_name,
 organizer_email,
 ldap_user_id
)
VALUES
(
 2,
 CURDATE(),
 '14:00:00',
 '15:00:00',
 'Architecture Review',
 'Review Session',
 'Jane Smith',
 'jane@company.com',
 'jane.smith'
);

-- ==================================================
-- BLOCKED ROOM
-- ==================================================

INSERT INTO room_block
(
 room_id,
 block_date,
 start_time,
 end_time,
 reason,
 created_by
)
VALUES
(
 1,
 CURDATE(),
 '16:00:00',
 '18:00:00',
 'Projector Maintenance',
 'admin1'
);