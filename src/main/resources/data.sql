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
insert into contractors (code, name, tax_id, contractor_type, street, city, postal_code, country) values
    ('HUR', 'Hurtownia Sp. z o.o.', '4117720568', 'SUPPLIER', 'ul. Hurtowniana 7', 'Warszawa', '02-000', 'Polska'),
    ('BUD', 'Budowniczy Sp. z o.o.', '5139360534', 'CUSTOMER', 'ul. Budowlana 5', 'Poznań', '60-000', 'Polska'),
    ('KON', 'Kontrahent S.A.', '6612266689', 'BOTH', 'ul. Kontrahentowa 40', 'Wrocław', '50-000', 'Polska');

-- ===== LAB 02 · document_definitions =====
insert into document_definitions (code, name, movement_type, number_prefix, requires_contractor, active) values
    ('PZ', 'Przyjęcie zewnętrzne', 'RECEIPT', 'PZ', true, true),
    ('PW', 'Przyjęcie wewnętrzne', 'RECEIPT', 'PW', false, true),
    ('PZR', 'Przyjęcie zwrotu od klienta', 'RECEIPT', 'PZR', true, true),
    ('WZ', 'Wydanie zewnętrzne', 'ISSUE', 'WZ', true, true),
    ('MM', 'Przesunięcie', 'TRANSFER', 'MM', false, true),
    ('INW', 'Korekta inwentaryzacyjna', 'ADJUSTMENT', 'INW', false, true);

-- ===== LAB 02 · documents =====
insert into documents (document_number, definition_code, status, issue_date, product_sku, quantity, source_location_code, target_location_code, contractor_code) values
    ('PZ/2026/001', 'PZ', 'APPROVED', '2026-10-01', '00001', 40, null, 'PRZYJECIA', 'HUR'),
    ('PZ/2026/002', 'PZ', 'APPROVED', '2026-10-01', '00003', 960000, null, 'P-01-01', 'HUR'),
    ('PZ/2026/003', 'PZ', 'DRAFT', '2026-10-02', '00002', 2000, null, 'A-01-02', 'KON'),
    ('MM/2026/001', 'MM', 'APPROVED', '2026-10-02', '00001', 30, 'PRZYJECIA', 'A-01-01', null),
    ('WZ/2026/001', 'WZ', 'APPROVED', '2026-10-05', '00001', 5, 'A-01-01', null, 'BUD'),
    ('PZR/2026/001', 'PZR', 'APPROVED', '2026-10-08', '00001', 1, null, 'A-01-01', 'BUD'),
    ('INW/2026/001', 'INW', 'APPROVED', '2026-10-15', '00002', 12, 'A-01-02', null, null),
    ('WZ/2026/002', 'WZ', 'DRAFT', '2026-10-20', '00003', 250000, 'P-01-01', null, 'KON'),
    ('WZ/2026/003', 'WZ', 'CANCELLED', '2026-10-21', '00002', 100, 'A-01-02', null, 'BUD');