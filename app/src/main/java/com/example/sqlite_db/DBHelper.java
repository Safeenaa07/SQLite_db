package com.example.sqlite_db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    public DBHelper(Context context) {
        super(context, "StudentDB", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL("CREATE TABLE students(id INTEGER PRIMARY KEY, name TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db,
                          int oldVersion,
                          int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS students");
        onCreate(db);
    }

    // CREATE / INSERT
    public boolean insertData(int id, String name) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();

        cv.put("id", id);
        cv.put("name", name);

        long result = db.insert("students", null, cv);

        return result != -1;
    }

    // READ / VIEW
    public Cursor getData() {

        SQLiteDatabase db = this.getReadableDatabase();

        return db.rawQuery("SELECT * FROM students", null);
    }

    // UPDATE
    public boolean updateData(int id, String name) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();

        cv.put("name", name);

        int result = db.update(
                "students",
                cv,
                "id=?",
                new String[]{String.valueOf(id)});

        return result > 0;
    }

    // DELETE
    public boolean deleteData(int id) {

        SQLiteDatabase db = this.getWritableDatabase();

        int result = db.delete(
                "students",
                "id=?",
                new String[]{String.valueOf(id)});

        return result > 0;
    }
}