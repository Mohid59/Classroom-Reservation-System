-- ============================================================
-- Classroom Reservation System - Database Setup
-- Run this whole file once in MySQL (Workbench or command line).
-- ============================================================

-- Create the database only if it does not already exist.
CREATE DATABASE IF NOT EXISTS classroom_db;

-- Use the database for all the statements below.
USE classroom_db;

-- ------------------------------------------------------------
-- Table 1: users (login accounts)
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL,       -- plain text for simplicity (a real app would hash it)
    role VARCHAR(10) NOT NULL             -- 'ADMIN' or 'USER'
);

-- ------------------------------------------------------------
-- Table 2: classrooms
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS classrooms (
    id INT PRIMARY KEY AUTO_INCREMENT,
    room_name VARCHAR(50) NOT NULL,
    building VARCHAR(50) NOT NULL,
    capacity INT NOT NULL,
    has_projector BOOLEAN NOT NULL
);

-- ------------------------------------------------------------
-- Table 3: reservations
-- A reservation belongs to one classroom. If a classroom is
-- deleted, its reservations are removed too (ON DELETE CASCADE).
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS reservations (
    id INT PRIMARY KEY AUTO_INCREMENT,
    classroom_id INT NOT NULL,
    reserved_by VARCHAR(50) NOT NULL,
    reservation_date DATE NOT NULL,
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,
    purpose VARCHAR(150),
    FOREIGN KEY (classroom_id) REFERENCES classrooms(id) ON DELETE CASCADE
);

-- ------------------------------------------------------------
-- Sample data
-- ------------------------------------------------------------
INSERT INTO users (username, password, role) VALUES
    ('admin', 'admin123', 'ADMIN'),
    ('mohid', 'user123', 'USER');

INSERT INTO classrooms (room_name, building, capacity, has_projector) VALUES
    ('Room 101', 'Block A', 40, TRUE),
    ('Room 102', 'Block A', 30, FALSE),
    ('Lab 1', 'Block B', 25, TRUE);
