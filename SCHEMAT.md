# Schemat bazy danych

Plik generują reguły projektu (panel Maven → Lifecycle → verify). Nie edytujcie go ręcznie.

Tabele: 7 · kolumny: 48 · relacje: 7 × @ManyToOne, 1 × @OneToMany, 1 × @OneToOne, 0 × @ManyToMany

| Tabela | Encja | Kolumny | Klucze obce |
|---|---|---|---|
| contractors | Contractor | 10 | user_account_id |
| document_definitions | DocumentDefinition | 7 | — |
| document_lines | DocumentLine | 5 | document_id, product_id |
| documents | Document | 9 | contractor_id, document_definition_id, source_location_id, target_location_id, user_account_id |
| products | Product | 6 | — |
| storage_locations | StorageLocation | 6 | — |
| user_account | UserAccount | 5 | — |

```mermaid
erDiagram
    contractors {
        Long id PK
        String city
        String code
        ContractorType contractor_type
        String country
        String name
        String postal_code
        String street
        String tax_id
        Long user_account_id FK
    }
    document_definitions {
        Long id PK
        Boolean active
        String code
        MovementType movement_type
        String name
        String number_prefix
        Boolean requires_contractor
    }
    document_lines {
        Long id PK
        Long document_id FK
        Integer line_no
        Long product_id FK
        Long quantity
    }
    documents {
        Long id PK
        Long contractor_id FK
        Long document_definition_id FK
        String document_number
        LocalDate issue_date
        Long source_location_id FK
        DocumentStatus status
        Long target_location_id FK
        Long user_account_id FK
    }
    products {
        Long id PK
        String ean
        Long min_stock_level
        String name
        String sku
        Unit unit
    }
    storage_locations {
        Long id PK
        Boolean active
        String code
        LocationType location_type
        BigDecimal max_weight_kg
        String zone
    }
    user_account {
        Long id PK
        LocalDateTime created_at
        String display_name
        String email
        AccountRole role
    }
    contractors |o--o{ documents : "contractor_id"
    document_definitions ||--o{ documents : "document_definition_id"
    documents ||--o{ document_lines : "document_id"
    products ||--o{ document_lines : "product_id"
    storage_locations |o--o{ documents : "source_location_id"
    storage_locations |o--o{ documents : "target_location_id"
    user_account |o--o| contractors : "user_account_id"
    user_account ||--o{ documents : "user_account_id"
```
