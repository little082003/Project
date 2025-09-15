package com.example.project.Class;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface UserDao {
    @Insert
    void insert(UserEntity user);

    @Query("SELECT * FROM users WHERE email = :email AND password = :password LIMIT 1")
    UserEntity login(String email, String password);

    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    UserEntity findByEmail(String email);

    // ✅ ดึง users ทั้งหมด
    @Query("SELECT * FROM users")
    List<UserEntity> getAllUsers();

    // ✅ ลบ user ตาม email
    @Query("DELETE FROM users WHERE email = :email")
    void deleteByEmail(String email);
}



