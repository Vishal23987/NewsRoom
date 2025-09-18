package com.example.newsroom.Database

//import android.content.Context
//import androidx.room.Database
//import androidx.room.Room
//import androidx.room.RoomDatabase
//import kotlin.concurrent.Volatile

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

//val migration1To2 = object : Migration(1, 2) {
//    override fun migrate(database: SupportSQLiteDatabase) {
//        // SQL statement to update schema
//        database.execSQL("ALTER TABLE posts ADD COLUMN author TEXT NOT NULL DEFAULT ''")
//    }
//}
@Database(entities = [postEntity::class], version = 2, exportSchema = false)


abstract class PostDataBase : RoomDatabase(){
    abstract fun postdao(): PostDao

    companion object {
        @Volatile
        private var INSTANCE : PostDataBase? = null

        fun getDataBase(context: Context) : PostDataBase{
            return INSTANCE ?:synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                PostDataBase::class.java,
                        "post_database",
                ).fallbackToDestructiveMigration()
                    .build()

                INSTANCE = instance
                instance

            }
        }
    }
}
//
//@Database(entities = [postEntity::class], version = 1, exportSchema = false)
//abstract class PostaDataBase : RoomDatabase(){
//    abstract fun postdao(): PostDao
//
//    companion object{
//        @Volatile
//        private var INSTANCE : PostaDataBase? = null
//        fun getdatabase(context: Context): RoomDatabase{
//            return INSTANCE ?:synchronized(this)
//            {
//                val instance = Room.databaseBuilder(
//                    context.applicationContext,
//                    PostaDataBase::class.java,
//                    "post database"
//                ).build()
//                    INSTANCE = instance
//                instance
//
//            }
//        }
//    }
//}