## 3. Fee Structure Service
## Overview
The **Fee Structure Service** provides the catalog of all fee items for the school. It supports CRUD operations for fee items.

Includes **DataInitializer** to populate dummy fee items on application startup.

---
**Purpose:** Maintains the catalog of fee items (tuition, transport, activities, etc.).

**Responsibilities:** CRUD operations for fee items.
Provides fee details to Fee Collection Service for computation.

**Benefit:** Ensures that fee catalog management is independent of the collection workflow, improving maintainability.

**File:** `README_FeeStructureService.md`

---
## API Endpoints

- `GET /api/fee-items` : Get all fee items
- `POST /api/fee-items` : Add a new fee item

---
## POSTMAN 
End-Points are added in single project that is in Fee-Collection Service.
---

## Author
Mohit Gupta
```
