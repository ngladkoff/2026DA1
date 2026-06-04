package ar.edu.uade.c012026.animeapp

import ar.edu.uade.c012026.animeapp.components.animelist.AnimeListScreenViewModel
import ar.edu.uade.c012026.animeapp.data.Anime
import com.google.firebase.auth.FirebaseAuth
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlinx.coroutines.test.advanceUntilIdle


import org.junit.After
import org.junit.Before
import org.junit.Test


@OptIn(ExperimentalCoroutinesApi::class)
class AnimeListScreenViewModelTest {

    private val dispatcher = StandardTestDispatcher()
    private val auth  = mockk<FirebaseAuth>(relaxed = true)

    @Before
    fun setUp(){
        Dispatchers.setMain(dispatcher)
    }


    @After
    fun tearDown(){
        Dispatchers.resetMain()
    }


    @Test
    fun `al iniciar cargar la lista del reposiorio`() = runTest {

        val fakeData = listOf(
            Anime(id = 1, title = "Demon Slayer"),
            Anime(id = 2, title = "Naruto")
        )
        val repo = FakeAnimeRepository(fakeData)

        val vm = AnimeListScreenViewModel(repo, auth)

        advanceUntilIdle()

        assertEquals(2,vm.uiState.animeList.size)
        assertEquals("Demon Slayer", vm.uiState.animeList[0].title)
        assertEquals("Naruto", vm.uiState.animeList[1].title)
    }


    @Test
    fun `al iniciar cargar la lista del reposiorio pero con error`() = runTest {

        val fakeData = listOf(
            Anime(id = 1, title = "Demon Slayer"),
            Anime(id = 2, title = "Naruto")
        )
        val repo = FakeAnimeRepository(fakeData)

        val vm = AnimeListScreenViewModel(repo, auth)

        advanceUntilIdle()
        vm.searChange("Demon")
        vm.fetchAnimes()
        advanceUntilIdle()

        assertEquals(1,vm.uiState.animeList.size)
        assertEquals("Demon Slayer", vm.uiState.animeList[0].title)
    }



}