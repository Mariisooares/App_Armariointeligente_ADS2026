package br.com.oquevestirhoje.app

import android.app.Application
import br.com.oquevestirhoje.app.dados.ArmarioDatabase
import br.com.oquevestirhoje.app.dados.PecaRepository

class ArmarioApp : Application() {
    val database by lazy { ArmarioDatabase.obter(this) }
    val repository by lazy { PecaRepository(database.pecaDao()) }
}
