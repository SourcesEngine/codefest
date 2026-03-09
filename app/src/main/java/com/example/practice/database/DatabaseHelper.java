package com.example.practice.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "CanteenApp.db";
    private static final int DATABASE_VERSION = 1;

    // Table Names
    public static final String TABLE_USERS = "users";
    public static final String TABLE_FOODS = "foods";
    public static final String TABLE_ORDERS = "orders";
    public static final String TABLE_ORDER_ITEMS = "order_items";
    public static final String TABLE_RESERVATIONS = "reservations";
    public static final String TABLE_FEEDBACKS = "feedbacks";

    // Common column names
    public static final String KEY_ID = "id";

    // USERS Table - column names
    public static final String KEY_USERNAME = "username";
    public static final String KEY_PASSWORD = "password";
    public static final String KEY_ROLE = "role"; // Admin, Staff, Student
    public static final String KEY_WALLET_BALANCE = "wallet_balance";

    // FOODS Table - column names
    public static final String KEY_FOOD_NAME = "name";
    public static final String KEY_FOOD_DESC = "description";
    public static final String KEY_FOOD_PRICE = "price";
    public static final String KEY_FOOD_AVAILABILITY = "availability"; // 1 for true, 0 for false
    public static final String KEY_FOOD_IMAGE_URI = "image_uri";

    // ORDERS Table - column names
    public static final String KEY_ORDER_STUDENT_ID = "student_id";
    public static final String KEY_ORDER_TOTAL_COST = "total_cost";
    public static final String KEY_ORDER_PAYMENT_METHOD = "payment_method"; // Cash, E-wallet
    public static final String KEY_ORDER_STATUS = "status"; // Processing, Ready for Pickup, Completed
    public static final String KEY_ORDER_TIMESTAMP = "timestamp";

    // ORDER_ITEMS Table - column names
    public static final String KEY_ITEM_ORDER_ID = "order_id";
    public static final String KEY_ITEM_FOOD_ID = "food_id";
    public static final String KEY_ITEM_QUANTITY = "quantity";
    public static final String KEY_ITEM_SUBTOTAL = "subtotal";

    // RESERVATIONS Table - column names
    public static final String KEY_RES_STUDENT_ID = "student_id";
    public static final String KEY_RES_TIME_SLOT = "time_slot";
    public static final String KEY_RES_STATUS = "status"; // Pending, Approved, Declined
    public static final String KEY_RES_EXPIRY = "expiry_time";

    // FEEDBACKS Table - column names
    public static final String KEY_FB_STUDENT_ID = "student_id";
    public static final String KEY_FB_FOOD_ID = "food_id";
    public static final String KEY_FB_RATING = "rating";
    public static final String KEY_FB_COMMENT = "comment";
    public static final String KEY_FB_STATUS = "moderation_status"; // Approved, Flagged, Deleted

    // Table Create Statements
    // Users table create statement
    private static final String CREATE_TABLE_USERS = "CREATE TABLE " + TABLE_USERS + "("
            + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + KEY_USERNAME + " TEXT UNIQUE,"
            + KEY_PASSWORD + " TEXT,"
            + KEY_ROLE + " TEXT,"
            + KEY_WALLET_BALANCE + " REAL" + ")";

    // Foods table create statement
    private static final String CREATE_TABLE_FOODS = "CREATE TABLE " + TABLE_FOODS + "("
            + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + KEY_FOOD_NAME + " TEXT,"
            + KEY_FOOD_DESC + " TEXT,"
            + KEY_FOOD_PRICE + " REAL,"
            + KEY_FOOD_AVAILABILITY + " INTEGER,"
            + KEY_FOOD_IMAGE_URI + " TEXT" + ")";

    // Orders table create statement
    private static final String CREATE_TABLE_ORDERS = "CREATE TABLE " + TABLE_ORDERS + "("
            + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + KEY_ORDER_STUDENT_ID + " INTEGER,"
            + KEY_ORDER_TOTAL_COST + " REAL,"
            + KEY_ORDER_PAYMENT_METHOD + " TEXT,"
            + KEY_ORDER_STATUS + " TEXT,"
            + KEY_ORDER_TIMESTAMP + " DATETIME DEFAULT CURRENT_TIMESTAMP" + ")";

    // Order Items table create statement
    private static final String CREATE_TABLE_ORDER_ITEMS = "CREATE TABLE " + TABLE_ORDER_ITEMS + "("
            + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + KEY_ITEM_ORDER_ID + " INTEGER,"
            + KEY_ITEM_FOOD_ID + " INTEGER,"
            + KEY_ITEM_QUANTITY + " INTEGER,"
            + KEY_ITEM_SUBTOTAL + " REAL" + ")";

    // Reservations table create statement
    private static final String CREATE_TABLE_RESERVATIONS = "CREATE TABLE " + TABLE_RESERVATIONS + "("
            + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + KEY_RES_STUDENT_ID + " INTEGER,"
            + KEY_RES_TIME_SLOT + " TEXT,"
            + KEY_RES_STATUS + " TEXT,"
            + KEY_RES_EXPIRY + " DATETIME" + ")";

    // Feedbacks table create statement
    private static final String CREATE_TABLE_FEEDBACKS = "CREATE TABLE " + TABLE_FEEDBACKS + "("
            + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + KEY_FB_STUDENT_ID + " INTEGER,"
            + KEY_FB_FOOD_ID + " INTEGER,"
            + KEY_FB_RATING + " REAL,"
            + KEY_FB_COMMENT + " TEXT,"
            + KEY_FB_STATUS + " TEXT" + ")";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // creating required tables
        db.execSQL(CREATE_TABLE_USERS);
        db.execSQL(CREATE_TABLE_FOODS);
        db.execSQL(CREATE_TABLE_ORDERS);
        db.execSQL(CREATE_TABLE_ORDER_ITEMS);
        db.execSQL(CREATE_TABLE_RESERVATIONS);
        db.execSQL(CREATE_TABLE_FEEDBACKS);

        // Insert Default Admin
        insertDefaultAdmin(db);
    }

    private void insertDefaultAdmin(SQLiteDatabase db) {
        ContentValues values = new ContentValues();
        values.put(KEY_USERNAME, "admin");
        values.put(KEY_PASSWORD, "admin123");
        values.put(KEY_ROLE, "Admin");
        values.put(KEY_WALLET_BALANCE, 0.0);
        db.insert(TABLE_USERS, null, values);
    }

    // --- FOOD CRUD OPERATIONS ---

    public long addFood(com.example.practice.models.Food food) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_FOOD_NAME, food.getName());
        values.put(KEY_FOOD_DESC, food.getDescription());
        values.put(KEY_FOOD_PRICE, food.getPrice());
        values.put(KEY_FOOD_AVAILABILITY, food.isAvailable() ? 1 : 0);
        values.put(KEY_FOOD_IMAGE_URI, food.getImageUri());

        long id = db.insert(TABLE_FOODS, null, values);
        db.close();
        return id;
    }

    public com.example.practice.models.Food getFood(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_FOODS,
                new String[]{KEY_ID, KEY_FOOD_NAME, KEY_FOOD_DESC, KEY_FOOD_PRICE, KEY_FOOD_AVAILABILITY, KEY_FOOD_IMAGE_URI},
                KEY_ID + "=?", new String[]{String.valueOf(id)}, null, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            com.example.practice.models.Food food = new com.example.practice.models.Food(
                    cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ID)),
                    cursor.getString(cursor.getColumnIndexOrThrow(KEY_FOOD_NAME)),
                    cursor.getString(cursor.getColumnIndexOrThrow(KEY_FOOD_DESC)),
                    cursor.getDouble(cursor.getColumnIndexOrThrow(KEY_FOOD_PRICE)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(KEY_FOOD_AVAILABILITY)) == 1,
                    cursor.getString(cursor.getColumnIndexOrThrow(KEY_FOOD_IMAGE_URI))
            );
            cursor.close();
            return food;
        }
        if (cursor != null) cursor.close();
        return null;
    }

    public java.util.List<com.example.practice.models.Food> getAllFoods() {
        java.util.List<com.example.practice.models.Food> foodList = new java.util.ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_FOODS;
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                com.example.practice.models.Food food = new com.example.practice.models.Food(
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_FOOD_NAME)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_FOOD_DESC)),
                        cursor.getDouble(cursor.getColumnIndexOrThrow(KEY_FOOD_PRICE)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_FOOD_AVAILABILITY)) == 1,
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_FOOD_IMAGE_URI))
                );
                foodList.add(food);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return foodList;
    }

    public int updateFood(com.example.practice.models.Food food) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_FOOD_NAME, food.getName());
        values.put(KEY_FOOD_DESC, food.getDescription());
        values.put(KEY_FOOD_PRICE, food.getPrice());
        values.put(KEY_FOOD_AVAILABILITY, food.isAvailable() ? 1 : 0);
        values.put(KEY_FOOD_IMAGE_URI, food.getImageUri());

        return db.update(TABLE_FOODS, values, KEY_ID + " = ?", new String[]{String.valueOf(food.getId())});
    }

    public void deleteFood(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_FOODS, KEY_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
    }

    public java.util.List<com.example.practice.models.Food> getAvailableFoods() {
        java.util.List<com.example.practice.models.Food> foodList = new java.util.ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_FOODS + " WHERE " + KEY_FOOD_AVAILABILITY + " = 1";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                com.example.practice.models.Food food = new com.example.practice.models.Food(
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_FOOD_NAME)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_FOOD_DESC)),
                        cursor.getDouble(cursor.getColumnIndexOrThrow(KEY_FOOD_PRICE)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_FOOD_AVAILABILITY)) == 1,
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_FOOD_IMAGE_URI))
                );
                foodList.add(food);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return foodList;
    }

    // --- ORDER CRUD OPERATIONS ---

    public long placeOrder(com.example.practice.models.Order order, java.util.List<com.example.practice.models.OrderItem> items) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.beginTransaction();
        long orderId = -1;
        try {
            // Include user check to deduct wallet balance securely.
            if ("E-wallet".equals(order.getPaymentMethod())) {
                com.example.practice.models.User user = getUser(order.getStudentId());
                if (user != null && user.getWalletBalance() >= order.getTotalCost()) {
                    updateWalletBalance(user.getId(), user.getWalletBalance() - order.getTotalCost());
                } else {
                    return -1; // Insufficient funds
                }
            }

            ContentValues values = new ContentValues();
            values.put(KEY_ORDER_STUDENT_ID, order.getStudentId());
            values.put(KEY_ORDER_TOTAL_COST, order.getTotalCost());
            values.put(KEY_ORDER_PAYMENT_METHOD, order.getPaymentMethod());
            values.put(KEY_ORDER_STATUS, order.getStatus());

            orderId = db.insert(TABLE_ORDERS, null, values);

            if (orderId != -1) {
                for (com.example.practice.models.OrderItem item : items) {
                    ContentValues itemValues = new ContentValues();
                    itemValues.put(KEY_ITEM_ORDER_ID, orderId);
                    itemValues.put(KEY_ITEM_FOOD_ID, item.getFoodId());
                    itemValues.put(KEY_ITEM_QUANTITY, item.getQuantity());
                    itemValues.put(KEY_ITEM_SUBTOTAL, item.getSubtotal());
                    db.insert(TABLE_ORDER_ITEMS, null, itemValues);
                }
                db.setTransactionSuccessful();
            }
        } finally {
            db.endTransaction();
            db.close();
        }
        return orderId;
    }

    public java.util.List<com.example.practice.models.Order> getAllOrders() {
        java.util.List<com.example.practice.models.Order> orderList = new java.util.ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        
        // Join with users table to get the student's name
        String query = "SELECT o.*, u." + KEY_USERNAME + " AS student_name " +
                       "FROM " + TABLE_ORDERS + " o " +
                       "LEFT JOIN " + TABLE_USERS + " u ON o." + KEY_ORDER_STUDENT_ID + " = u." + KEY_ID + " " +
                       "ORDER BY o." + KEY_ORDER_TIMESTAMP + " DESC";
                       
        Cursor cursor = db.rawQuery(query, null);

        if (cursor.moveToFirst()) {
            do {
                com.example.practice.models.Order order = new com.example.practice.models.Order(
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ID)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ORDER_STUDENT_ID)),
                        cursor.getDouble(cursor.getColumnIndexOrThrow(KEY_ORDER_TOTAL_COST)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_ORDER_PAYMENT_METHOD)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_ORDER_STATUS)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_ORDER_TIMESTAMP))
                );
                
                // Set the student name if retrieved
                int nameIndex = cursor.getColumnIndex("student_name");
                if (nameIndex != -1) {
                    order.setStudentName(cursor.getString(nameIndex));
                }
                
                orderList.add(order);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return orderList;
    }

    public void updateOrderStatus(int orderId, String newStatus) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_ORDER_STATUS, newStatus);
        db.update(TABLE_ORDERS, values, KEY_ID + " = ?", new String[]{String.valueOf(orderId)});
        db.close();
    }

    public java.util.List<com.example.practice.models.OrderItem> getOrderItems(int orderId) {
        java.util.List<com.example.practice.models.OrderItem> itemList = new java.util.ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        
        Cursor cursor = db.query(TABLE_ORDER_ITEMS,
                null,
                KEY_ITEM_ORDER_ID + "=?",
                new String[]{String.valueOf(orderId)},
                null, null, null);

        if (cursor.moveToFirst()) {
            do {
                com.example.practice.models.OrderItem item = new com.example.practice.models.OrderItem(
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ID)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ITEM_ORDER_ID)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ITEM_FOOD_ID)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ITEM_QUANTITY)),
                        cursor.getDouble(cursor.getColumnIndexOrThrow(KEY_ITEM_SUBTOTAL))
                );
                // Can join to foods table to get food name, but for now just basic items
                itemList.add(item);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return itemList;
    }

    // --- RESERVATION CRUD OPERATIONS ---

    public long addReservation(com.example.practice.models.Reservation reservation) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_RES_STUDENT_ID, reservation.getStudentId());
        values.put(KEY_RES_TIME_SLOT, reservation.getTimeSlot());
        values.put(KEY_RES_STATUS, reservation.getStatus());
        values.put(KEY_RES_EXPIRY, reservation.getExpiryTime());

        long id = db.insert(TABLE_RESERVATIONS, null, values);
        db.close();
        return id;
    }

    public java.util.List<com.example.practice.models.Reservation> getAllReservations() {
        java.util.List<com.example.practice.models.Reservation> resList = new java.util.ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        // Join with users table to get the student's name
        String query = "SELECT r.*, u." + KEY_USERNAME + " AS student_name " +
                       "FROM " + TABLE_RESERVATIONS + " r " +
                       "LEFT JOIN " + TABLE_USERS + " u ON r." + KEY_RES_STUDENT_ID + " = u." + KEY_ID + " " +
                       "ORDER BY r." + KEY_ID + " DESC";

        Cursor cursor = db.rawQuery(query, null);

        if (cursor.moveToFirst()) {
            do {
                com.example.practice.models.Reservation res = new com.example.practice.models.Reservation(
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ID)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_RES_STUDENT_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_RES_TIME_SLOT)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_RES_STATUS)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_RES_EXPIRY))
                );

                int nameIndex = cursor.getColumnIndex("student_name");
                if (nameIndex != -1) {
                    res.setStudentName(cursor.getString(nameIndex));
                }

                resList.add(res);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return resList;
    }

    public java.util.List<com.example.practice.models.Reservation> getReservationsByStudent(int studentId) {
        java.util.List<com.example.practice.models.Reservation> resList = new java.util.ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(TABLE_RESERVATIONS,
                null,
                KEY_RES_STUDENT_ID + "=?",
                new String[]{String.valueOf(studentId)},
                null, null, KEY_ID + " DESC");

        if (cursor.moveToFirst()) {
            do {
                com.example.practice.models.Reservation res = new com.example.practice.models.Reservation(
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ID)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_RES_STUDENT_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_RES_TIME_SLOT)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_RES_STATUS)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_RES_EXPIRY))
                );

                resList.add(res);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return resList;
    }

    public void updateReservationStatus(int resId, String newStatus) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_RES_STATUS, newStatus);
        db.update(TABLE_RESERVATIONS, values, KEY_ID + " = ?", new String[]{String.valueOf(resId)});
        db.close();
    }

    // --- FEEDBACK CRUD OPERATIONS ---

    public long addFeedback(com.example.practice.models.Feedback feedback) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_FB_STUDENT_ID, feedback.getStudentId());
        values.put(KEY_FB_FOOD_ID, feedback.getFoodId());
        values.put(KEY_FB_RATING, feedback.getRating());
        values.put(KEY_FB_COMMENT, feedback.getComment());
        values.put(KEY_FB_STATUS, feedback.getModerationStatus());

        long id = db.insert(TABLE_FEEDBACKS, null, values);
        db.close();
        return id;
    }

    public java.util.List<com.example.practice.models.Feedback> getAllFeedbacks() {
        java.util.List<com.example.practice.models.Feedback> feedbackList = new java.util.ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT fb.*, u." + KEY_USERNAME + " AS student_name, f." + KEY_FOOD_NAME + " AS food_name " +
                       "FROM " + TABLE_FEEDBACKS + " fb " +
                       "LEFT JOIN " + TABLE_USERS + " u ON fb." + KEY_FB_STUDENT_ID + " = u." + KEY_ID + " " +
                       "LEFT JOIN " + TABLE_FOODS + " f ON fb." + KEY_FB_FOOD_ID + " = f." + KEY_ID + " " +
                       "ORDER BY fb." + KEY_ID + " DESC";

        Cursor cursor = db.rawQuery(query, null);

        if (cursor.moveToFirst()) {
            do {
                com.example.practice.models.Feedback fb = new com.example.practice.models.Feedback(
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ID)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_FB_STUDENT_ID)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_FB_FOOD_ID)),
                        cursor.getFloat(cursor.getColumnIndexOrThrow(KEY_FB_RATING)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_FB_COMMENT)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_FB_STATUS))
                );

                int studentNameIndex = cursor.getColumnIndex("student_name");
                if (studentNameIndex != -1) {
                    fb.setStudentName(cursor.getString(studentNameIndex));
                }

                int foodNameIndex = cursor.getColumnIndex("food_name");
                if (foodNameIndex != -1) {
                    fb.setFoodName(cursor.getString(foodNameIndex));
                }

                feedbackList.add(fb);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return feedbackList;
    }

    public java.util.List<com.example.practice.models.Feedback> getApprovedFeedbacksForFood(int foodId) {
        java.util.List<com.example.practice.models.Feedback> feedbackList = new java.util.ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT fb.*, u." + KEY_USERNAME + " AS student_name " +
                       "FROM " + TABLE_FEEDBACKS + " fb " +
                       "LEFT JOIN " + TABLE_USERS + " u ON fb." + KEY_FB_STUDENT_ID + " = u." + KEY_ID + " " +
                       "WHERE fb." + KEY_FB_FOOD_ID + " = ? AND fb." + KEY_FB_STATUS + " = 'Approved' " +
                       "ORDER BY fb." + KEY_ID + " DESC";

        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(foodId)});

        if (cursor.moveToFirst()) {
            do {
                com.example.practice.models.Feedback fb = new com.example.practice.models.Feedback(
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ID)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_FB_STUDENT_ID)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(KEY_FB_FOOD_ID)),
                        cursor.getFloat(cursor.getColumnIndexOrThrow(KEY_FB_RATING)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_FB_COMMENT)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_FB_STATUS))
                );

                int nameIndex = cursor.getColumnIndex("student_name");
                if (nameIndex != -1) {
                    fb.setStudentName(cursor.getString(nameIndex));
                }

                feedbackList.add(fb);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return feedbackList;
    }

    public void updateFeedbackStatus(int feedbackId, String newStatus) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_FB_STATUS, newStatus);
        db.update(TABLE_FEEDBACKS, values, KEY_ID + " = ?", new String[]{String.valueOf(feedbackId)});
        db.close();
    }

    public com.example.practice.models.User getUser(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS,
                new String[]{KEY_ID, KEY_USERNAME, KEY_PASSWORD, KEY_ROLE, KEY_WALLET_BALANCE},
                KEY_ID + "=?", new String[]{String.valueOf(id)}, null, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            com.example.practice.models.User user = new com.example.practice.models.User(
                    cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ID)),
                    cursor.getString(cursor.getColumnIndexOrThrow(KEY_USERNAME)),
                    cursor.getString(cursor.getColumnIndexOrThrow(KEY_PASSWORD)),
                    cursor.getString(cursor.getColumnIndexOrThrow(KEY_ROLE)),
                    cursor.getDouble(cursor.getColumnIndexOrThrow(KEY_WALLET_BALANCE))
            );
            cursor.close();
            return user;
        }
        if (cursor != null) cursor.close();
        return null;
    }

    public void updateWalletBalance(int userId, double newBalance) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_WALLET_BALANCE, newBalance);
        db.update(TABLE_USERS, values, KEY_ID + " = ?", new String[]{String.valueOf(userId)});
        db.close();
    }

    public com.example.practice.models.User authenticateUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS,
                new String[]{KEY_ID, KEY_USERNAME, KEY_PASSWORD, KEY_ROLE, KEY_WALLET_BALANCE},
                KEY_USERNAME + "=? AND " + KEY_PASSWORD + "=?",
                new String[]{username, password}, null, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            com.example.practice.models.User user = new com.example.practice.models.User(
                    cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ID)),
                    cursor.getString(cursor.getColumnIndexOrThrow(KEY_USERNAME)),
                    cursor.getString(cursor.getColumnIndexOrThrow(KEY_PASSWORD)),
                    cursor.getString(cursor.getColumnIndexOrThrow(KEY_ROLE)),
                    cursor.getDouble(cursor.getColumnIndexOrThrow(KEY_WALLET_BALANCE))
            );
            cursor.close();
            return user;
        }
        if (cursor != null) {
            cursor.close();
        }
        return null;
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // on upgrade drop older tables
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FOODS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ORDERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ORDER_ITEMS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RESERVATIONS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FEEDBACKS);

        // create new tables
        onCreate(db);
    }
}
