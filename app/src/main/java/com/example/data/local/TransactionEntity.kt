package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey val id: String,
    val clabeOrigen: String,
    val clabeDestino: String,
    val monto: Double,
    val concepto: String,
    val fecha: String,
    val status: String
)
