# School Canteen App — Development Roadmap

> This roadmap tracks the planned development phases for the School Canteen Android Application.  
> Status indicators: ✅ **Done** | 🔄 **In Progress** | ⬜ **Planned** | 🔮 **Future / Stretch Goal**

---

## Phase 1 — Foundation & Authentication ✅ Done

| Task | Status |
|---|---|
| Project setup and Gradle configuration | ✅ |
| SQLite database design (6 tables) | ✅ |
| `DatabaseHelper.java` with full CRUD | ✅ |
| Default Admin account seeding | ✅ |
| All 6 data models (`User`, `Food`, `Order`, `OrderItem`, `Reservation`, `Feedback`) | ✅ |
| Login screen with role-based routing | ✅ |
| Student self-registration with ₱500 e-wallet credit | ✅ |
| Session management via SharedPreferences | ✅ |

---

## Phase 2 — Admin Dashboard & Menu Management ✅ Done

| Task | Status |
|---|---|
| Admin dashboard screen | ✅ |
| Register Canteen Staff accounts | ✅ |
| Food menu management (Add, Edit, Delete) | ✅ |
| `FoodAdapter` for admin menu list | ✅ |
| Food detail form (name, description, price, availability, image URI) | ✅ |

---

## Phase 3 — Student Ordering System ✅ Done

| Task | Status |
|---|---|
| Student dashboard with e-wallet balance | ✅ |
| Browse available menu items | ✅ |
| Search food by name (real-time) | ✅ |
| Filter food by price range | ✅ |
| Quantity control per food item | ✅ |
| Cart total calculation | ✅ |
| Checkout screen with payment method selection | ✅ |
| Cash on Pickup payment flow | ✅ |
| E-Wallet payment with balance check & deduction | ✅ |
| Order placed with initial status `Processing` | ✅ |

---

## Phase 4 — Meal Reservation System ✅ Done

| Task | Status |
|---|---|
| Student reservation list screen | ✅ |
| Create reservation with time slot selection | ✅ |
| Reservation saved with `Pending` status | ✅ |
| Staff view of all reservations | ✅ |
| Staff filter reservations by status | ✅ |
| Staff approve or decline reservations | ✅ |

---

## Phase 5 — Order Processing (Staff) ✅ Done

| Task | Status |
|---|---|
| Staff dashboard with Orders tab | ✅ |
| Filter orders by status | ✅ |
| Update order status (`Processing` → `Ready for Pickup` → `Completed`) | ✅ |
| StaffOrderAdapter with tappable rows | ✅ |

---

## Phase 6 — Feedback & Rating System ✅ Done

| Task | Status |
|---|---|
| Student: leave rating (1–5 stars) and comment on a food | ✅ |
| Feedback saved with `Pending` moderation status | ✅ |
| Admin: view all feedbacks (joined with student & food info) | ✅ |
| Admin: moderate feedback (Approve / Flag / Delete) | ✅ |
| Only `Approved` feedbacks visible publicly | ✅ |

---

## Phase 7 — Bug Fixes & Refinements 🔄 In Progress

| Task | Status | Priority |
|---|---|---|
| Fix reservation expiry logic (30-minute auto-release) | 🔄 | High |
| Add stock quantity field to food items | 🔄 | High |
| Auto-deduct stock when order is placed | 🔄 | High |
| Admin: change own password feature | ⬜ | Medium |
| Validate that username is unique during registration | ⬜ | Medium |
| Image picker (gallery) for food items instead of URI field | ⬜ | Low |

---

## Phase 8 — Missing Core Features ⬜ Planned

| Task | Status | Priority |
|---|---|---|
| **Admin: Daily Sales Report screen** | ⬜ | High |
| &nbsp;&nbsp;- Total revenue per day | ⬜ | |
| &nbsp;&nbsp;- Most ordered food items | ⬜ | |
| &nbsp;&nbsp;- Orders breakdown by payment method | ⬜ | |
| **In-App Notifications (order ready alert)** | ⬜ | High |
| &nbsp;&nbsp;- Notify student when order moves to `Ready for Pickup` | ⬜ | |
| &nbsp;&nbsp;- Use Android notification channel | ⬜ | |
| **Search by food category** | ⬜ | Medium |
| &nbsp;&nbsp;- Add `category` column to `foods` table | ⬜ | |
| &nbsp;&nbsp;- Category filter in Student Menu screen | ⬜ | |
| **Admin filter orders** | ⬜ | Medium |
| &nbsp;&nbsp;- Filter by date, food item, or student name | ⬜ | |
| **Student view order history** | ⬜ | Medium |
| &nbsp;&nbsp;- Screen to view past orders and their statuses | ⬜ | |

---

## Phase 9 — Security & Quality ⬜ Planned

| Task | Status | Priority |
|---|---|---|
| Hash passwords before storing (e.g. SHA-256 or BCrypt) | ⬜ | High |
| Input validation on all forms (length, special characters) | ⬜ | Medium |
| Handle database upgrade path (`onUpgrade`) without wiping data | ⬜ | Medium |
| Add loading indicators during DB operations | ⬜ | Low |
| Add empty state messages when lists are empty | ⬜ | Low |

---

## Phase 10 — UI/UX Polish ⬜ Planned

| Task | Status | Priority |
|---|---|---|
| Material Design 3 theming (colors, typography) | ⬜ | Medium |
| Consistent app-wide toolbar / top app bar | ⬜ | Medium |
| Food item image thumbnails in student menu | ⬜ | Medium |
| Animate list items (RecyclerView item animations) | ⬜ | Low |
| Dark mode support | ⬜ | Low |
| Multilingual / localization support | ⬜ | Low |

---

## Phase 11 — Stretch Goals 🔮 Future

| Task | Notes |
|---|---|
| **Cloud Backend (Firebase / REST API)** | Sync data across multiple devices |
| **Real-time order updates (Firebase Realtime)** | Staff updates instantly reflect on student screen |
| **QR Code for order pickup** | Staff scans QR to confirm pickup |
| **Admin analytics dashboard** | Charts for revenue, top items, peak hours |
| **Student e-wallet top-up** | In-app payment or admin top-up feature |
| **Multiple canteen support** | Scale for schools with more than one canteen station |

---

## Milestone Summary

| Milestone | Target | Status |
|---|---|---|
| M1: Authentication + DB | Phase 1 | ✅ Complete |
| M2: Admin + Menu | Phase 2 | ✅ Complete |
| M3: Student Ordering | Phase 3 | ✅ Complete |
| M4: Reservations | Phase 4 | ✅ Complete |
| M5: Staff Order Processing | Phase 5 | ✅ Complete |
| M6: Feedback System | Phase 6 | ✅ Complete |
| M7: Bug Fixes & Refinements | Phase 7 | 🔄 In Progress |
| M8: Missing Core Features | Phase 8 | ⬜ Planned |
| M9: Security & Quality | Phase 9 | ⬜ Planned |
| M10: UI/UX Polish | Phase 10 | ⬜ Planned |
| M11: Stretch Goals | Phase 11 | 🔮 Future |
