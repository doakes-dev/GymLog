package com.example.gymlog.database;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.gymlog.database.entities.GymLog;

import java.util.List;

@Dao
public interface GymLogDAO {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(GymLog gymLog);

    @Query("Select * from " + GymLogDatabase.GYM_LOG_TABLE + " order by date DESC")
    List<GymLog> getAllRecords();

    @Query("Select * from " + GymLogDatabase.GYM_LOG_TABLE + " WHERE userId = :loggedInUserId order by date DESC")
    List<GymLog> getRecordsByUserId(int loggedInUserId);
}
