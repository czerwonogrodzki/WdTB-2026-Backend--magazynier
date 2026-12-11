-- Dane startowe aplikacji. Tabele tworzy Hibernate z encji, a ten plik Spring Boot uruchamia zaraz potem.
-- LAB 01: dopiszcie tu konta wszystkich osób z zespołu (reguła R1.03).
-- LAB 02: dopiszcie dane do swoich tabel (kolejność: najpierw tabele, na które wskazują klucze obce).
insert into user_account (email, display_name, role, created_at) values
    ('ola@student.merito.pl',   'Ola',   'USER',    current_timestamp),
    ('kuba@student.merito.pl',  'Kuba',  'USER',    current_timestamp),
    ('firma@example.com',       'Firma', 'PARTNER', current_timestamp),
    ('admin@example.com',       'Admin', 'ADMIN',   current_timestamp),

-- LAB 01: Wasze konta (zmieńcie na swoje dane, rola USER)
-- insert into user_account (email, display_name, role, created_at) values
--     ('imie.nazwisko@student.merito.pl', 'Imię', 'USER', current_timestamp);
    ('patryk.czerwonogrodzki@student.merito.pl',       'Patryk', 'USER',   current_timestamp),
    ('student1@student.merito.pl',       'Student1', 'USER',   current_timestamp),
    ('student2@student.merito.pl',       'Studetn2', 'USER',   current_timestamp);

-- ===== LAB 02 · products =====
insert into products (sku, name, unit, min_stock_level, ean) values
    ('00001', 'Produkt 1', 'PCS', 10, null),
    ('00002', 'Produkt 2', 'PCS', 500, null),
    ('00003', 'Produkt 3', 'G', 10000, null);

-- ===== LAB 02 · storage_locations =====
insert into storage_locations (code, zone, location_type, max_weight_kg, active) values
    ('PRZYJECIA', 'Przyjęcia', 'FLOOR', null, true),
    ('A-01-01', 'Regał A', 'SHELF', 150.00, true),
    ('A-01-02', 'Regał B', 'SHELF', 150.00, true),
    ('P-01-01', 'Regał paletowy P', 'PALLET_RACK', 1000.00, true),
    ('A-02-01', 'Regał C', 'SHELF', 150.00, false);

-- ===== LAB 02 · contractors =====
-- ===== LAB 03: user_account_id = konto partnera =====
insert into contractors (code, name, tax_id, contractor_type, street, city, postal_code, country, user_account_id) values
    ('HUR', 'Hurtownia Sp. z o.o.', '4117720568', 'SUPPLIER', 'ul. Hurtowniana 7', 'Warszawa', '02-000', 'Polska', null),
    ('BUD', 'Budowniczy Sp. z o.o.', '5139360534', 'CUSTOMER', 'ul. Budowlana 5', 'Poznań', '60-000', 'Polska', null),
    ('KON', 'Kontrahent S.A.', '6612266689', 'BOTH', 'ul. Kontrahentowa 40', 'Wrocław', '50-000', 'Polska', 3);

-- ===== LAB 02 · document_definitions =====
insert into document_definitions (code, name, movement_type, number_prefix, requires_contractor, active) values
    ('PZ', 'Przyjęcie zewnętrzne', 'RECEIPT', 'PZ', true, true),
    ('PW', 'Przyjęcie wewnętrzne', 'RECEIPT', 'PW', false, true),
    ('PZR', 'Przyjęcie zwrotu od klienta', 'RECEIPT', 'PZR', true, true),
    ('WZ', 'Wydanie zewnętrzne', 'ISSUE', 'WZ', true, true),
    ('MM', 'Przesunięcie', 'TRANSFER', 'MM', false, true),
    ('INW', 'Korekta inwentaryzacyjna', 'ADJUSTMENT', 'INW', false, true);

-- ===== LAB 02 · documents =====
-- ===== LAB 03: klucze obce zamiast kodów =====
insert into documents (document_number, document_definition_id, status, issue_date, source_location_id, target_location_id, contractor_id, user_account_id) values
    ('PZ/2026/001',  1, 'APPROVED',  '2026-10-01', null, 1,    1,    5),
    ('PZ/2026/002',  1, 'APPROVED',  '2026-10-01', null, 4,    1,    5),
    ('PZ/2026/003',  1, 'DRAFT',     '2026-10-02', null, 3,    3,    6),
    ('MM/2026/001',  5, 'APPROVED',  '2026-10-02', 1,    2,    null, 5),
    ('WZ/2026/001',  4, 'APPROVED',  '2026-10-05', 2,    null, 2,    6),
    ('PZR/2026/001', 3, 'APPROVED',  '2026-10-08', null, 2,    2,    7),
    ('INW/2026/001', 6, 'APPROVED',  '2026-10-15', 3,    null, null, 5),
    ('WZ/2026/002',  4, 'DRAFT',     '2026-10-20', 4,    null, 3,    6),
    ('WZ/2026/003',  4, 'CANCELLED', '2026-10-21', 3,    null, 2,    7);

-- ===== LAB 03 · document_lines =====
insert into document_lines (document_id, line_no, product_id, quantity) values
    (1, 1, 1, 27),
    (1, 2, 2, 745),
    (2, 1, 3, 87647),
    (3, 1, 2, 1634),
    (4, 1, 1, 42),
    (5, 1, 1, 7),
    (6, 1, 1, 2),
    (7, 1, 2, 45),
    (8, 1, 3, 257356),
    (9, 1, 2, 108);
