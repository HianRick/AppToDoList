package br.edu.satc.todolistcompose.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tarefas")
data class TaskData (
    @PrimaryKey(autoGenerate = true) val id: Int,
    @ColumnInfo(name = "titulo") val title: String,
    @ColumnInfo(name = "descrição") val description: String,
    @ColumnInfo(name = "completo") val complete: Boolean
)