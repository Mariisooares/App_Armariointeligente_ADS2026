package br.com.oquevestirhoje.app.modelo

val pecasDeExemplo = listOf(
    Peca(id = 1, nome = "Camiseta branca", tipo = TipoPeca.BLUSA, cor = "Branca", climaIdeal = Clima.QUENTE),
    Peca(id = 2, nome = "Calça jeans", tipo = TipoPeca.CALCA, cor = "Azul"),
    Peca(id = 3, nome = "Moletom cinza", tipo = TipoPeca.CASACO, cor = "Cinza", climaIdeal = Clima.FRIO, limpa = false),
    Peca(id = 4, nome = "Tênis branco", tipo = TipoPeca.CALCADO, cor = "Branco"),
    Peca(id = 5, nome = "Jaqueta corta-vento", tipo = TipoPeca.CASACO, cor = "Preta", climaIdeal = Clima.AMENO, podeChuva = true),
    Peca(id = 6, nome = "Boné", tipo = TipoPeca.ACESSORIO, cor = "Preto", climaIdeal = Clima.QUENTE)
)