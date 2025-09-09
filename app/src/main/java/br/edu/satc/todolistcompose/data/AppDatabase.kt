package br.edu.satc.todolistcompose.data

import android.content.Context
import androidx.room.ColumnInfo
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.Update

@Dao
interface TarefasDAO{
    @Insert
    fun insertAll(vararg tarefas: TaskData)

    @Query("SELECT * FROM tarefas")
    fun getAll(): List<TaskData>

    @Update
    fun updateTask(vararg tarefas: TaskData)
}

@Database(entities = [TaskData::class], version = 1, exportSchema = false)
abstract class TarefasDatabase : RoomDatabase() {
    abstract fun tarefasDao(): TarefasDAO
    companion object {
        @Volatile
        private var Instance: TarefasDatabase? = null

        fun getDatabase(context: Context): TarefasDatabase {
            // cria uma nova instancia do DB ou retorna se já tiver sido criada.
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(context, TarefasDatabase::class.java, "tarefas_database").build().also { Instance = it }
            }
        }
    }
}