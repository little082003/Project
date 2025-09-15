package com.example.project.database;



import android.content.Context;
import android.util.Log;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

import com.example.project.Class.UserEntity;


import com.example.project.Class.UserDao;

@Database(entities = {UserEntity.class}, version = 1, exportSchema = false)

public abstract class AppDatabase extends RoomDatabase {

    public abstract UserDao userDao();   // ✅ เพิ่ม UserDao

    private static volatile AppDatabase INSTANCE;
    public static final String FORCE_COMPILE = "trigger Room compiler";

    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            Log.i("AppDatabase","Init Database");
            INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "note_database"
                    )
                    .allowMainThreadQueries() // ⚠ แนะนำใช้ Async/Coroutine แต่ใส่ไว้เพื่อทดสอบ
                    .build();
        }
        return INSTANCE;
    }
}

