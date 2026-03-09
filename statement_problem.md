Develop an Android application for a school's canteen that allows student to order food, 

reserve meals, and leave feedbacks. The system must support three user roles:

1\. Admin (Canteen Manager) - Manages food inventory, views sales reports, and 

moderates comments.

2\. Canteen Staff - Process student orders and reservations. 

3\. Student - Orders food, reserves meals, and leaves feedback.

The app should allow menu management, order tracking, inventory updates, 

reservation handling, and student feedback.

System Requirements:

1\. User Authentication \& Role-Based Access

• Admin use the default account

o Username: admin

o Password: admin123

• Admin can change password.

• Admin must register canteen staff account.

• Student registers their account in the system in the system and automatically 

earn 500.00 credited to its e-wallet.

• Use SQLite database.

2\. Menu \& Food Inventory Management (Admin Account)

• Admin can add, edit, or remove food items with:

o Food Name, Description, Price, Availability, Image.

\- Stock tracking: Items are automatically deducted when students place orders.

\- View daily sales reports and orders.

3\. Food Ordering System (Student Account)

• Student can browse the menu, select items, and place an order.

• View total cost before checkout.

• Get order confirmation and estimated wait time.

• Payment can be cash-on-pickup or thru e-wallet.

4\. Meal Reservation System (Student Account)

\- Students can reserve meals for specific time slots.

\- Reserved meals are help for a set time (30 minutes) before being released. 

\- Canteen Staff can approve or decline reservations.

5\. Order Processing (Canteen Staff Account)

• Staff can view incoming orders and mark them as:

o Processing, Ready for Pickup, Completed.

• Notify students when their order is ready

6\. Feedback \& Rating System (Student Account)

\- Students can rate and leave comments on food items.

\- Admin can moderate comments (approve, delete, or flag inappropiate reviews).

7\. Search \& Filtering

• Students can search for food by name, category, or price range.

• Filter available or out-of-stock items.

• Admin can filter orders by date, food item, or student name.

