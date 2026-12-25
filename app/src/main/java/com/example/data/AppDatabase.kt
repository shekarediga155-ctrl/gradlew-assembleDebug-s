package com.example.data

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "chat_messages")
data class ChatMessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val sectionKey: String,
    val isFromUser: Boolean,
    val text: String,
    val isAiGenerated: Boolean = !isFromUser,
    val attachedImageUri: String? = null,
    val timestampMs: Long = System.currentTimeMillis()
)

@Entity(tableName = "saved_media")
data class SavedMediaEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val uriString: String,
    val displayName: String,
    val isVideo: Boolean,
    val timestampMs: Long = System.currentTimeMillis()
)

@Entity(tableName = "saved_documents")
data class SavedDocumentEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val uriString: String,
    val displayName: String,
    val mimeType: String,
    val sizeBytes: Long,
    val timestampMs: Long = System.currentTimeMillis()
)

@Dao
interface ChatDao {
    @Query("SELECT * FROM chat_messages WHERE sectionKey = :sectionKey ORDER BY timestampMs ASC, id ASC")
    fun observeMessagesForSection(sectionKey: String): Flow<List<ChatMessageEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMessage(message: ChatMessageEntity): Long

    @Query("DELETE FROM chat_messages WHERE sectionKey = :sectionKey")
    suspend fun clearSection(sectionKey: String)

    @Query("DELETE FROM chat_messages")
    suspend fun clearAll()
}

@Dao
interface MediaDao {
    @Query("SELECT * FROM saved_media ORDER BY timestampMs DESC")
    fun observeAll(): Flow<List<SavedMediaEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: SavedMediaEntity): Long

    @Query("DELETE FROM saved_media WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("DELETE FROM saved_media")
    suspend fun clearAll()
}

@Dao
interface DocumentDao {
    @Query("SELECT * FROM saved_documents ORDER BY timestampMs DESC")
    fun observeAll(): Flow<List<SavedDocumentEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: SavedDocumentEntity): Long

    @Query("DELETE FROM saved_documents WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("DELETE FROM saved_documents")
    suspend fun clearAll()
}

@Database(
    entities = [ChatMessageEntity::class, SavedMediaEntity::class, SavedDocumentEntity::class],
    version = 1,
    exportSchema = false
)
abstract class ShekharDatabase : RoomDatabase() {
    abstract fun chatDao(): ChatDao
    abstract fun mediaDao(): MediaDao
    abstract fun documentDao(): DocumentDao

    companion object {
        @Volatile
        private var INSTANCE: ShekharDatabase? = null

        fun getInstance(context: Context): ShekharDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    ShekharDatabase::class.java,
                    "shekhar_boy_private.db"
                ).build().also { INSTANCE = it }
            }
    }
}
