package ar.edu.uade.c012026.animeapp

import app.cash.turbine.test
import ar.edu.uade.c012026.animeapp.components.login.LoginScreenViewModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import io.mockk.every
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import okhttp3.Dispatcher
import org.junit.After
import org.junit.Before
import org.junit.Test


@OptIn(ExperimentalCoroutinesApi::class)
class LoginScreenViewModelTest {

    val dispacher = StandardTestDispatcher()

    @Before
    fun setUp(){
        Dispatchers.setMain(dispacher)
    }


    @After
    fun tearDown(){
        Dispatchers.resetMain()
    }

    @Test
    fun `si hay un usuario logueado emite loginOK`() = runTest{
        val auth = mockk<FirebaseAuth>()
        every { auth.currentUser } returns mockk<FirebaseUser>()

        val vm = LoginScreenViewModel(auth)

        vm.uiEvent.test{
            assertEquals("loginOK", awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `si no hay un usuario logueado no emite nada`() = runTest{
        val auth = mockk<FirebaseAuth>()
        every { auth.currentUser } returns null

        val vm = LoginScreenViewModel(auth)

        vm.uiEvent.test{
            expectNoEvents()
        }
    }


}