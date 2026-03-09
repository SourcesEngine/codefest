# School Canteen Application — Documentation

> **Project:** School Canteen Android App  
> **Platform:** Android (Java)  
> **Database:** SQLite (via `DatabaseHelper.java`)  
> **Package:** `com.example.practice`  
> **Last Updated:** March 2026

---

## Table of Contents

1. [Project Overview](#1-project-overview)
2. [System Architecture](#2-system-architecture)
3. [User Roles](#3-user-roles)
4. [Getting Started / Setup](#4-getting-started--setup)
5. [Project Structure](#5-project-structure)
6. [Database Design](#6-database-design)
7. [Data Models](#7-data-models)
8. [Activity & Screen Guide](#8-activity--screen-guide)
9. [Features](#9-features)
10. [Implementation Steps](#10-implementation-steps)
11. [Known Limitations](#11-known-limitations)

---

## 1. Project Overview

The **School Canteen Application** is an Android mobile application designed for managing a school's canteen. It allows students to order food, reserve meal time slots, and leave feedback. Canteen staff can process orders and reservations, and the admin (canteen manager) manages the menu, registers staff accounts, and moderates student feedback.

**Core Technologies:**
| Technology | Usage |
|---|---|
| Java | Primary programming language |
| Android SDK | Mobile app framework |
| SQLite | Local persistent database |
| RecyclerView | Dynamic list display for orders, reservations, feedbacks |
| SharedPreferences | Session management (user login state) |
| Material Design | UI components (FloatingActionButton, etc.) |

---

## 2. System Architecture

The application follows a simple **Activity-based MVC architecture**:

```
┌───────────────────────────────────────────────┐
│                   View Layer                  │
│  (XML Layouts: activity_*.xml, item_*.xml)    │
└─────────────────────┬─────────────────────────┘
                      │
┌─────────────────────▼─────────────────────────┐
│               Controller Layer                │
│  (Activities: MainActivity, StudentMenu, etc) │
│  (Adapters: StudentFoodAdapter, etc.)         │
└─────────────────────┬─────────────────────────┘
                      │
┌─────────────────────▼─────────────────────────┐
│                 Data Layer                    │
│  Models: User, Food, Order, OrderItem,        │
│          Reservation, Feedback                │
│  DatabaseHelper (SQLite CRUD Operations)      │
└───────────────────────────────────────────────┘
```

**Session Management:**  
After a successful login, user data (`USER_ID`, `USERNAME`, `ROLE`) is stored in `SharedPreferences` under the key `"CanteenAppPrefs"`. This persists across activity transitions and is cleared on logout.

---

## 3. User Roles

The application supports three distinct user roles:

| Role | How Account is Created | Default Credentials | Starting Wallet | Privileges |
|---|---|---|---|---|
| **Admin** | Pre-seeded at database creation | `admin` / `admin123` | ₱0.00 | Full access: menu management, staff registration, feedback moderation |
| **Staff** | Registered by Admin | Set by Admin | ₱0.00 | View/update orders and reservations |
| **Student** | Self-registration via app | Set by user | ₱500.00 | Browse menu, order, reserve, leave feedback |

After login, users are automatically redirected to their respective dashboards based on their role.

---

## 4. Getting Started / Setup

### Prerequisites
- Android Studio (latest stable version)
- Android SDK (API Level 24+)
- An Android device or emulator

### Running the Application
1. **Clone/Open** the project in Android Studio: `c:\Users\Jerry Cajote\AndroidStudioProjects\Practice`
2. **Sync Gradle**: Allow Android Studio to download all dependencies.
3. **Run** the app on an emulator or connected Android device.
4. **First Launch**: The database is automatically created, and the default `admin` account is seeded.

### Default Admin Login
```
Username: admin
Password: admin123
```

---

## 5. Project Structure

```
com.example.practice/
│
├── MainActivity.java                 # Login screen & role-based routing
├── RegisterActivity.java             # Student self-registration
│
├── AdminDashboardActivity.java       # Admin dashboard (staff registration, nav)
├── ManageMenuActivity.java           # Manage food menu list
├── AddEditFoodActivity.java          # Add or edit a food item
├── AdminFeedbackActivity.java        # Moderate student feedbacks
├── AdminFeedbackAdapter.java         # RecyclerView adapter for admin feedback
│
├── StaffDashboardActivity.java       # View/manage orders & reservations
├── StaffOrderAdapter.java            # RecyclerView adapter for staff orders
├── StaffReservationAdapter.java      # RecyclerView adapter for staff reservations
│
├── StudentDashboardActivity.java     # Student home with wallet & navigation
├── StudentMenuActivity.java          # Browse & search the food menu
├── StudentFoodAdapter.java           # ListView adapter for student menu
├── CheckoutActivity.java             # Checkout & payment selection
├── StudentReservationActivity.java   # View & create meal reservations
├── StudentReservationAdapter.java    # RecyclerView adapter for student reservations
├── LeaveFeedbackActivity.java        # Submit a rating & comment for a food item
│
├── FoodAdapter.java                  # Adapter for admin manage menu list
│
├── database/
│   └── DatabaseHelper.java           # SQLite database — all CRUD operations
│
└── models/
    ├── User.java                     # User data model
    ├── Food.java                     # Food item data model
    ├── Order.java                    # Order data model
    ├── OrderItem.java                # Individual line item in an order
    ├── Reservation.java              # Meal reservation data model
    └── Feedback.java                 # Student feedback/rating data model
```

---

## 6. Database Design

**Database Name:** `CanteenApp.db`  
**Database Version:** `1`  
**Class:** `DatabaseHelper` extends `SQLiteOpenHelper`

### Tables

#### `users`
| Column | Type | Description |
|---|---|---|
| `id` | INTEGER PK | Auto-increment unique ID |
| `username` | TEXT UNIQUE | Login username |
| `password` | TEXT | Plain-text password |
| `role` | TEXT | `Admin`, `Staff`, or `Student` |
| `wallet_balance` | REAL | E-wallet balance (Students: 500.00 initial) |

#### `foods`
| Column | Type | Description |
|---|---|---|
| `id` | INTEGER PK | Auto-increment unique ID |
| `name` | TEXT | Name of the food item |
| `description` | TEXT | Short description |
| `price` | REAL | Price in currency |
| `availability` | INTEGER | `1` = Available, `0` = Unavailable |
| `image_uri` | TEXT | URI path to associated image |

#### `orders`
| Column | Type | Description |
|---|---|---|
| `id` | INTEGER PK | Auto-increment unique ID |
| `student_id` | INTEGER | Foreign key → `users.id` |
| `total_cost` | REAL | Total price of all items |
| `payment_method` | TEXT | `Cash` or `E-wallet` |
| `status` | TEXT | `Processing`, `Ready for Pickup`, `Completed` |
| `timestamp` | DATETIME | Auto-set on insert |

#### `order_items`
| Column | Type | Description |
|---|---|---|
| `id` | INTEGER PK | Auto-increment unique ID |
| `order_id` | INTEGER | Foreign key → `orders.id` |
| `food_id` | INTEGER | Foreign key → `foods.id` |
| `quantity` | INTEGER | Number of that item ordered |
| `subtotal` | REAL | `price × quantity` |

#### `reservations`
| Column | Type | Description |
|---|---|---|
| `id` | INTEGER PK | Auto-increment unique ID |
| `student_id` | INTEGER | Foreign key → `users.id` |
| `time_slot` | TEXT | Time slot string (e.g., `"12:00 PM - 12:30 PM"`) |
| `status` | TEXT | `Pending`, `Approved`, `Declined` |
| `expiry_time` | DATETIME | Estimated expiry (30-min hold) |

#### `feedbacks`
| Column | Type | Description |
|---|---|---|
| `id` | INTEGER PK | Auto-increment unique ID |
| `student_id` | INTEGER | Foreign key → `users.id` |
| `food_id` | INTEGER | Foreign key → `foods.id` |
| `rating` | REAL | Star rating (e.g., 1.0 – 5.0) |
| `comment` | TEXT | Written review |
| `moderation_status` | TEXT | `Pending`, `Approved`, `Flagged`, `Deleted` |

### Key Database Methods

| Method | Description |
|---|---|
| `authenticateUser(username, password)` | Validates login credentials; returns `User` or `null` |
| `addFood(food)` | Inserts a new food item |
| `getAllFoods()` | Returns all food items |
| `getAvailableFoods()` | Returns only available food items |
| `updateFood(food)` | Updates an existing food item |
| `deleteFood(id)` | Deletes a food item by ID |
| `placeOrder(order, items)` | Executes order + deducts e-wallet (in a transaction) |
| `getAllOrders()` | Returns all orders joined with student username |
| `updateOrderStatus(orderId, status)` | Updates an order status |
| `addReservation(reservation)` | Creates a new meal reservation |
| `getAllReservations()` | Returns all reservations joined with student username |
| `getReservationsByStudent(studentId)` | Returns a student's own reservations |
| `updateReservationStatus(resId, status)` | Approves or declines a reservation |
| `addFeedback(feedback)` | Submits a feedback entry (default: `Pending`) |
| `getAllFeedbacks()` | Returns all feedbacks joined with food and user names |
| `getApprovedFeedbacksForFood(foodId)` | Returns only approved reviews for a specific food |
| `updateFeedbackStatus(id, status)` | Moderates a feedback entry |
| `getUser(id)` | Fetches a single user by ID |
| `updateWalletBalance(userId, newBalance)` | Updates a student's e-wallet balance |

---

## 7. Data Models

### `User.java`
```java
int id
String username
String password
String role           // "Admin", "Staff", "Student"
double walletBalance
```

### `Food.java`
```java
int id
String name
String description
double price
boolean availability
String imageUri
```

### `Order.java`
```java
int id
int studentId
double totalCost
String paymentMethod  // "Cash" or "E-wallet"
String status         // "Processing", "Ready for Pickup", "Completed"
String timestamp
String studentName    // Populated via JOIN for display
```

### `OrderItem.java`
```java
int id
int orderId
int foodId
int quantity
double subtotal
```

### `Reservation.java`
```java
int id
int studentId
String timeSlot
String status         // "Pending", "Approved", "Declined"
String expiryTime
String studentName    // Populated via JOIN for display
```

### `Feedback.java`
```java
int id
int studentId
int foodId
float rating
String comment
String moderationStatus  // "Pending", "Approved", "Flagged", "Deleted"
String studentName       // Populated via JOIN for display
String foodName          // Populated via JOIN for display
```

---

## 8. Activity & Screen Guide

### Login Screen — `MainActivity`
- **Purpose:** Entry point of the application. Handles user authentication.
- **Key Logic:**
  - Calls `dbHelper.authenticateUser(username, password)`
  - On success, saves `USER_ID`, `USERNAME`, `ROLE` to `SharedPreferences`
  - Redirects to `AdminDashboardActivity`, `StaffDashboardActivity`, or `StudentDashboardActivity` based on role
- **Links to:** `RegisterActivity`

---

### Registration Screen — `RegisterActivity`
- **Purpose:** Allows new students to self-register.
- **Key Logic:**
  - Inserts a new user with role `"Student"` and `wallet_balance = 500.00`
  - Returns to the login screen on success

---

### Admin Dashboard — `AdminDashboardActivity`
- **Purpose:** Admin control panel.
- **Key Features:**
  - Register new Staff accounts (username + password input)
  - Navigate to **Manage Menu** (`ManageMenuActivity`)
  - Navigate to **Moderate Feedback** (`AdminFeedbackActivity`)
  - Logout

---

### Manage Menu — `ManageMenuActivity` + `AddEditFoodActivity`
- **Purpose:** Admin can manage the food catalog.
- **Key Features:**
  - List all foods using `FoodAdapter`
  - Add a new food item (Food Name, Description, Price, Availability, Image URI)
  - Edit or delete an existing food item

---

### Admin Feedback Moderation — `AdminFeedbackActivity`
- **Purpose:** Admin reviews all submitted student feedbacks.
- **Key Features:**
  - List all feedbacks (joined with student name and food name)
  - Tap a feedback to moderate: **Approved**, **Flagged**, or **Deleted**

---

### Staff Dashboard — `StaffDashboardActivity`
- **Purpose:** Canteen staff sees and manages incoming orders and reservations.
- **Key Features:**
  - **Orders tab:** View all orders, filter by status (`Processing`, `Ready for Pickup`, `Completed`)
  - **Reservations tab:** View all reservations, filter by status (`Pending`, `Approved`, `Declined`)
  - Tap an order → dialog to update order status
  - Tap a reservation → dialog to **Approve** or **Decline**

---

### Student Dashboard — `StudentDashboardActivity`
- **Purpose:** Student home screen.
- **Key Features:**
  - Displays welcome message and current **E-Wallet balance**
  - Navigate to **Order Food** (`StudentMenuActivity`)
  - Navigate to **Reservations** (`StudentReservationActivity`)
  - Logout (clears SharedPreferences)

---

### Student Menu — `StudentMenuActivity`
- **Purpose:** Students browse and add food items to their cart.
- **Key Features:**
  - Lists only **available** food items
  - **Search** by food name (real-time filtering via `TextWatcher`)
  - **Price filter** via Spinner: All, Under $5, Under $10, Under $20
  - Quantity picker per item via `StudentFoodAdapter`
  - Running **total cost** display
  - **Checkout** button (disabled if cart is empty)
- **Links to:** `CheckoutActivity`

---

### Checkout — `CheckoutActivity`
- **Purpose:** Student confirms their order and selects a payment method.
- **Key Features:**
  - Displays total order cost
  - Payment method selection: **Cash on Pickup** or **E-Wallet**
  - On **E-Wallet** payment: checks sufficient balance; deducts atomically
  - Calls `dbHelper.placeOrder()` (wrapped in a database transaction)
  - On success: returns to `StudentDashboardActivity` with stack cleared
- **Receives via Intent:** `TOTAL_COST` (double), `CART_ITEMS` (Serializable list)

---

### Student Reservation — `StudentReservationActivity`
- **Purpose:** Students view their reservations and create new ones.
- **Key Features:**
  - Lists the student's own reservations with status indicators
  - FloatingActionButton (FAB) to add a new reservation
  - Displays a dialog with pre-defined time slots:
    - 09:00 AM, 10:00 AM, 11:00 AM, 12:00 PM, 01:00 PM, 02:00 PM
  - New reservations are created with status `"Pending"` awaiting staff approval

---

### Leave Feedback — `LeaveFeedbackActivity`
- **Purpose:** Students submit a rating and written comment for a food item.
- **Key Features:**
  - `RatingBar` widget for star rating (1–5)
  - Text field for written comment
  - Feedback is saved with status `"Pending"` (subject to admin moderation)
- **Receives via Intent:** `FOOD_ID` (int), `FOOD_NAME` (String)

---

## 9. Features

### ✅ Implemented Features

| Feature | Screen(s) | Status |
|---|---|---|
| User Authentication (3 roles) | `MainActivity` | ✅ Complete |
| Student Self-Registration (+₱500 wallet) | `RegisterActivity` | ✅ Complete |
| Admin registers Staff accounts | `AdminDashboardActivity` | ✅ Complete |
| Add / Edit / Delete food items | `ManageMenuActivity`, `AddEditFoodActivity` | ✅ Complete |
| Browse & search menu (name + price filter) | `StudentMenuActivity` | ✅ Complete |
| Add to cart with quantity control | `StudentMenuActivity` | ✅ Complete |
| Checkout with Cash or E-wallet payment | `CheckoutActivity` | ✅ Complete |
| E-Wallet deduction during checkout | `DatabaseHelper.placeOrder()` | ✅ Complete |
| Order placed with status `Processing` | `CheckoutActivity` | ✅ Complete |
| Staff: view & update order status | `StaffDashboardActivity` | ✅ Complete |
| Staff: view & filter reservations | `StaffDashboardActivity` | ✅ Complete |
| Staff: approve/decline reservations | `StaffDashboardActivity` | ✅ Complete |
| Student: create meal reservations | `StudentReservationActivity` | ✅ Complete |
| Student: view own reservations | `StudentReservationActivity` | ✅ Complete |
| Student: submit feedback with rating | `LeaveFeedbackActivity` | ✅ Complete |
| Admin: view all & moderate feedbacks | `AdminFeedbackActivity` | ✅ Complete |
| Session persistence via SharedPreferences | All activities | ✅ Complete |

### ⬜ Not Yet Implemented / Partially Implemented

| Feature | Notes |
|---|---|
| Admin password change | Specified in requirements, not yet built |
| Push notifications for order ready | Spec: notify student when order is "Ready for Pickup" |
| Stock tracking (auto-deduct on order) | Spec mentions stock tracking, not yet implemented |
| Daily sales reports | Spec: Admin views daily sales, not yet implemented |
| Search by category | Spec mentions category filtering, not yet added |
| Image picker for food items | Currently uses URI string input, not a gallery picker |
| Real-time reservation expiry (30 min) | Currently placeholder text, no auto-release logic |

---

## 10. Implementation Steps

This section describes how the application was built in phases.

### Phase 1 — Project Setup & Database Foundation
1. Created Android project with package `com.example.practice`
2. Added dependencies: `androidx.appcompat`, `material`, `recyclerview`
3. Created `DatabaseHelper.java` with 6 tables: `users`, `foods`, `orders`, `order_items`, `reservations`, `feedbacks`
4. Implemented default admin seeding in `onCreate()`
5. Created all six model classes in `models/` package

### Phase 2 — Authentication System
1. Designed `activity_main.xml` (login form with username, password, and register link)
2. Implemented `MainActivity.java`:
   - Calls `authenticateUser()` from `DatabaseHelper`
   - Stores session in `SharedPreferences` (`CanteenAppPrefs`)
   - Routes to role-specific dashboard
3. Designed `activity_register.xml`
4. Implemented `RegisterActivity.java`:
   - Inserts new user with role `Student` and ₱500 initial wallet balance

### Phase 3 — Admin Dashboard & Menu Management
1. Designed `activity_admin_dashboard.xml`
2. Implemented `AdminDashboardActivity.java`:
   - Staff registration form
   - Navigation to `ManageMenuActivity` and `AdminFeedbackActivity`
3. Implemented `ManageMenuActivity.java` and `AddEditFoodActivity.java`
4. Implemented `FoodAdapter.java` for the admin food list

### Phase 4 — Student Ordering System
1. Designed `activity_student_dashboard.xml`:
   - Welcome text, wallet balance, Order Food button, Reservations button, Logout
2. Implemented `StudentDashboardActivity.java` with `onResume()` wallet refresh
3. Designed `activity_student_menu.xml`:
   - Search bar, price filter Spinner, ListView, total cost, checkout button
4. Implemented `StudentMenuActivity.java`:
   - Loads available foods from `getAvailableFoods()`
   - Real-time search and price filter via `filterMenu()`
   - Cart management via `onCartUpdated()` (implements `CartUpdateListener`)
5. Implemented `StudentFoodAdapter.java`:
   - Quantity controls (+/-) per food item
   - Notifies Activity via `CartUpdateListener` interface
6. Designed `activity_checkout.xml`
7. Implemented `CheckoutActivity.java`:
   - Receives cart data via Intent
   - Atomically places order + deducts e-wallet via `DatabaseHelper.placeOrder()`

### Phase 5 — Meal Reservation System
1. Designed `activity_student_reservation.xml` (RecyclerView + FAB)
2. Implemented `StudentReservationActivity.java`:
   - FAB triggers time slot selection dialog
   - Creates reservations with status `Pending`
3. Implemented `StudentReservationAdapter.java`
4. Implemented Staff reservation view in `StaffDashboardActivity.java`:
   - RecyclerView with status filter Spinner
   - Dialog to approve or decline each reservation

### Phase 6 — Order Processing (Staff)
1. Extended `StaffDashboardActivity.java` with dual-panel views (Orders + Reservations)
2. Implemented `StaffOrderAdapter.java`:
   - Displays Order ID, student name, total, status
   - Tap to open status update dialog
3. Implemented order status filter Spinner (`All`, `Processing`, `Ready for Pickup`, `Completed`)
4. Implemented `updateOrderStatus()` in `DatabaseHelper`

### Phase 7 — Feedback & Rating System
1. Designed `activity_leave_feedback.xml` (food name, RatingBar, comment EditText)
2. Implemented `LeaveFeedbackActivity.java`:
   - Receives `FOOD_ID` and `FOOD_NAME` via Intent
   - Saves feedback with status `Pending`
3. Designed `activity_admin_feedback.xml`
4. Implemented `AdminFeedbackActivity.java`:
   - Lists all feedbacks (student + food detail via JOIN)
   - Moderation dialog: Approve, Flag, or Delete
5. Implemented `AdminFeedbackAdapter.java`

---

## 11. Known Limitations

1. **Passwords are stored in plain text.** For a production system, passwords should be hashed (e.g., using BCrypt or SHA-256).
2. **No push notifications.** The spec requires notifying students when orders are ready, but this is not yet implemented.
3. **Stock tracking is absent.** Food availability is manually set; there is no automatic deduction when an order is placed.
4. **Reservation expiry is a placeholder.** The 30-minute auto-release requirement is not yet enforced programmatically.
5. **Single device only.** SQLite is local; there is no backend or cloud sync.
6. **No admin sales report.** The daily sales report screen has not been implemented.
