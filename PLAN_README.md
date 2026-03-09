# School Canteen Application

## Project Overview
An Android application developed for a school's canteen that allows students to order food, reserve meals, and leave feedback. The app supports menu management, order tracking, inventory updates, reservation handling, and student feedback.

## User Roles
The system must support three user roles:
1. **Admin (Canteen Manager)** - Manages food inventory, views sales reports, and moderates comments.
2. **Canteen Staff** - Processes student orders and reservations.
3. **Student** - Orders food, reserves meals, and leaves feedback.

---

## System Requirements

### 1. User Authentication & Role-Based Access
- **Admin Account**: 
  - Uses the default account (`Username: admin`, `Password: admin123`).
  - Admin can change their password.
  - Admin must register canteen staff accounts.
- **Student Account**: 
  - Students register their accounts in the system.
  - Newly registered students automatically earn 500.00 credited to their e-wallet.
- **Database**: The system will use an SQLite database.

### 2. Menu & Food Inventory Management (Admin Account)
- Admin can add, edit, or remove food items specifying:
  - Food Name, Description, Price, Availability, and Image.
- **Stock tracking**: Item stocks are automatically deducted when students place orders.
- Admin can view daily sales reports and placed orders.

### 3. Food Ordering System (Student Account)
- Students can browse the menu, select items, and place an order.
- Students can view the total cost before checkout.
- Provide order confirmation and estimated wait time.
- Payment options include cash-on-pickup or e-wallet.

### 4. Meal Reservation System (Student Account)
- Students can reserve meals for specific time slots.
- Reserved meals are held for a set time (30 minutes) before being released.
- Canteen Staff can approve or decline reservations.

### 5. Order Processing (Canteen Staff Account)
- Staff can view incoming orders and update their status:
  - `Processing`, `Ready for Pickup`, `Completed`.
- System will notify students when their order is marked "Ready for Pickup".

### 6. Feedback & Rating System (Student Account)
- Students can rate and leave comments on food items.
- Admin can moderate comments (approve, delete, or flag inappropriate reviews).

### 7. Search & Filtering
- Students can search for food by name, category, or price range.
- Students can filter to show only available or out-of-stock items.
- Admin can filter orders by date, food item, or student name.
