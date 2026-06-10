package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [TransactionEntity::class], version = 1, exportSchema = false)
abstract class GoldDatabase : RoomDatabase() {
    abstract fun transactionDao(): TransactionDao

    companion object {
        @Volatile
        private var INSTANCE: GoldDatabase? = null

        fun getDatabase(context: Context, scope: CoroutineScope): GoldDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    GoldDatabase::class.java,
                    "gold_payments_secure_ledger.db"
                )
                .addCallback(GoldDatabaseCallback({ INSTANCE!! }, scope))
                .build()
                INSTANCE = instance
                instance
            }
        }
    }

    private class GoldDatabaseCallback(
        private val databaseProvider: () -> GoldDatabase,
        private val scope: CoroutineScope
    ) : RoomDatabase.Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            scope.launch(Dispatchers.IO) {
                try {
                    val database = databaseProvider()
                    database.runInTransaction {
                        val dao = database.transactionDao()
                        // Bulk pre-population of 150 records in a single transactional unit
                        for (i in 1..150) {
                            dao.insertSync(
                                TransactionEntity(
                                    id = "STP-TX-${100000 + i}",
                                    clabeOrigen = "012180001234567895",
                                    clabeDestino = "646180123456789012",
                                    monto = ((500..50000).random()).toDouble(),
                                    concepto = "Conciliación Histórica STP Lote $i",
                                    fecha = "2026-06-10T02:${String.format("%02d", i % 60)}:00Z",
                                    status = "COMPLETED"
                                )
                            )
                        }
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }
    }
}
