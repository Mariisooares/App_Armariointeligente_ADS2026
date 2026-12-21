package br.com.oquevestirhoje.app.dados

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import br.com.oquevestirhoje.app.modelo.Peca

@Database(entities = [Peca::class], version = 3, exportSchema = false)
@TypeConverters(Converters::class)
abstract class ArmarioDatabase : RoomDatabase() {
    abstract fun pecaDao(): PecaDao

    companion object {
        @Volatile
        private var instancia: ArmarioDatabase? = null

        fun obter(contexto: Context): ArmarioDatabase =
            instancia ?: synchronized(this) {
                instancia ?: Room.databaseBuilder(
                    contexto.applicationContext,
                    ArmarioDatabase::class.java,
                    "armario.db"
                ).fallbackToDestructiveMigration(dropAllTables = true)
                    .build().also { instancia = it }
            }
    }
}
