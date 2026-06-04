package ar.edu.uade.c012026.animeapp

import ar.edu.uade.c012026.animeapp.data.Anime
import ar.edu.uade.c012026.animeapp.data.emptyAnime
import ar.edu.uade.c012026.animeapp.domain.IAnimeRepository

class FakeAnimeRepository(
    private val animeList: List<Anime> = emptyList(),
    private val throwError: Boolean = false
): IAnimeRepository {



    override suspend fun fetchAnimeResults(title: String): List<Anime> {
        if(throwError) throw  okio.IOException("Error Simulado")
        return if(title.isEmpty()) animeList else
            animeList.filter { it.title.contains(title) }
    }

    override suspend fun fetchAnimeById(id: Int): Anime {
        if(throwError) throw  okio.IOException("Error Simulado")
        return animeList.find { it.id == id } ?: emptyAnime()
    }


}