DROP TABLE IF EXISTS booking_audit;
DROP TABLE IF EXISTS room_block;
DROP TABLE IF EXISTS booking;
DROP TABLE IF EXISTS user_role;
DROP TABLE IF EXISTS meeting_room;
DROP TABLE IF EXISTS office;

-- ==================================================
-- OFFICE
-- ==================================================

CREATE TABLE office (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    office_code VARCHAR(20) NOT NULL UNIQUE,

    office_name VARCHAR(100) NOT NULL,

    address VARCHAR(500),

    city VARCHAR(100),

    state VARCHAR(100),

    active BOOLEAN DEFAULT TRUE,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP
);

-- ==================================================
-- MEETING ROOM
-- ==================================================

CREATE TABLE meeting_room (

    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    office_id BIGINT NOT NULL,

    room_code VARCHAR(20) NOT NULL,

    room_name VARCHAR(100) NOT NULL,

    capacity INT NOT NULL,

    floor_number VARCHAR(20),

    active BOOLEAN DEFAULT TRUE,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_room_office
        FOREIGN KEY (office_id)
        REFERENCES office(id),

    CONSTRAINT uk_room_code
        UNIQUE(room_code)
);

-- ==================================================
-- USER ROLE
-- LDAP users only
-- ==================================================

CREATE TABLE user_role (

    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    ldap_user_id VARCHAR(100) NOT NULL,

    role_name VARCHAR(50) NOT NULL,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT uk_user_role
        UNIQUE(ldap_user_id, role_name)
);

-- ==================================================
-- BOOKING
-- ==================================================

CREATE TABLE booking (

    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    room_id BIGINT NOT NULL,

    booking_date DATE NOT NULL,

    start_time TIME NOT NULL,

    end_time TIME NOT NULL,

    title VARCHAR(200) NOT NULL,

    description VARCHAR(1000),

    organizer_name VARCHAR(100),

    organizer_email VARCHAR(200),

    ldap_user_id VARCHAR(100),

    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_booking_room
        FOREIGN KEY (room_id)
        REFERENCES meeting_room(id),

    CONSTRAINT chk_booking_status
        CHECK (
            status IN
            ('ACTIVE','CANCELLED','OVERRIDDEN')
        )
);

-- ==================================================
-- ROOM BLOCK
-- Admin can block a room
-- ==================================================

CREATE TABLE room_block (

    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    room_id BIGINT NOT NULL,

    block_date DATE NOT NULL,

    start_time TIME NOT NULL,

    end_time TIME NOT NULL,

    reason VARCHAR(500),

    created_by VARCHAR(100),

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_block_room
        FOREIGN KEY (room_id)
        REFERENCES meeting_room(id)
);

-- ==================================================
-- BOOKING AUDIT
-- Track overrides and cancellations
-- ==================================================

CREATE TABLE booking_audit (

    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    booking_id BIGINT NOT NULL,

    action_type VARCHAR(50) NOT NULL,

    action_by VARCHAR(100) NOT NULL,

    remarks VARCHAR(1000),

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_booking_audit
        FOREIGN KEY (booking_id)
        REFERENCES booking(id)
);

-- ==================================================
-- INDEXES
-- ==================================================

CREATE INDEX idx_booking_date
ON booking(booking_date);

CREATE INDEX idx_booking_room
ON booking(room_id);

CREATE INDEX idx_room_block_date
ON room_block(block_date);

CREATE INDEX idx_booking_room_date
ON booking(room_id, booking_date);