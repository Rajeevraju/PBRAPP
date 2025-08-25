package com.sara.pbrngo.Dbhelper;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.ContentValues;
import android.database.Cursor;

public class Mydbhelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "pbrngo.db";
    private static final int DATABASE_VERSION = 1;

    // Registration Table
    public static final String CREATE_TABLE_REGISTRATION =
            "CREATE TABLE registration (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "name TEXT NOT NULL, " +
                    "mobile_number TEXT NOT NULL UNIQUE, " +
                    "email TEXT, " +
                    "gender TEXT, " +
                    "dob TEXT, " +
                    "address TEXT, " +
                    "panchayat TEXT, " +
                    "block TEXT, " +
                    "district TEXT, " +
                    "photo_path TEXT, " +
                    "password TEXT NOT NULL, " +
                    "created_at DATETIME DEFAULT CURRENT_TIMESTAMP" +
                    ");";

    // Biodiversity Table
    public static final String CREATE_TABLE_BIODIVERSITY =
            "CREATE TABLE biodiversity_entries (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "species_common TEXT NOT NULL, " +
                    "species_scientific TEXT, " +
                    "category TEXT NOT NULL, " +
                    "subcategory TEXT, " +
                    "latitude REAL, " +
                    "longitude REAL, " +
                    "panchayat TEXT, " +
                    "photo_path TEXT, " +
                    "notes TEXT, " +
                    "created_at DATETIME DEFAULT CURRENT_TIMESTAMP" +
                    ");";

    // Constructor
    public Mydbhelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_REGISTRATION);
        db.execSQL(CREATE_TABLE_BIODIVERSITY);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS registration");
        db.execSQL("DROP TABLE IF EXISTS biodiversity_entries");
        onCreate(db);
    }

    // Insert Biodiversity
    public long insertBiodiversityEntry(String common, String scientific, String category,
                                        String subCategory, double lat, double lon,
                                        String panchayat, String photoPath, String notes) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put("species_common", common);
        values.put("species_scientific", scientific);
        values.put("category", category);
        values.put("subcategory", subCategory);
        values.put("latitude", lat);
        values.put("longitude", lon);
        values.put("panchayat", panchayat);
        values.put("photo_path", photoPath);
        values.put("notes", notes);

        return db.insert("biodiversity_entries", null, values);
    }

    // Insert Registration
    public long insertRegistration(String name, String mobile, String email,
                                   String gender, String dob, String address,
                                   String panchayat, String block, String district,
                                   String photoPath, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put("name", name);
        values.put("mobile_number", mobile);
        values.put("email", email);
        values.put("gender", gender);
        values.put("dob", dob);
        values.put("address", address);
        values.put("panchayat", panchayat);
        values.put("block", block);
        values.put("district", district);
        values.put("photo_path", photoPath);
        values.put("password", password);

        return db.insert("registration", null, values);
    }

    // Login validation
    public boolean loginUser(String mobile, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT * FROM registration WHERE mobile_number = ? AND password = ?",
                new String[]{mobile, password});

        boolean isLoggedIn = cursor.getCount() > 0;
        cursor.close();
        return isLoggedIn;
    }


    public Cursor getUserByMobile(String mobile) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM registration WHERE mobile_number = ?", new String[]{mobile});
    }


    // Get user by email + password


    public Cursor getUserByEmailOrMobileAndPassword(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT * FROM registration WHERE email=? AND password=?",
                new String[]{email, password}
        );
    }

}
