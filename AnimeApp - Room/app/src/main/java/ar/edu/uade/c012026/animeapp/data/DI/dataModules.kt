package ar.edu.uade.c012026.animeapp.data.DI

import android.content.Context
import ar.edu.uade.c012026.animeapp.data.AnimeApiDataSource
import ar.edu.uade.c012026.animeapp.data.AnimeRepository
import ar.edu.uade.c012026.animeapp.data.IAnimeAPI
import ar.edu.uade.c012026.animeapp.data.IAnimeDataSource
import ar.edu.uade.c012026.animeapp.data.local.AnimeDatabase
import ar.edu.uade.c012026.animeapp.data.local.IAnimeDao
import ar.edu.uade.c012026.animeapp.domain.IAnimeRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object  NetworkAndDatabaseModule {

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit = Retrofit.Builder()
        .baseUrl( "https://api.jikan.moe/v4/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    @Provides
    @Singleton
    fun provideAnimeAPI(retrofit: Retrofit): IAnimeAPI = retrofit.create(IAnimeAPI::class.java)

    @Provides
    @Singleton
    fun provideAnimeDatabase(@ApplicationContext context: Context): AnimeDatabase = AnimeDatabase.getInstance(context)

    @Provides
    fun provideAnimeDao(animeDatabase: AnimeDatabase): IAnimeDao = animeDatabase.animeDao()

    @Provides
    @Singleton
    fun provideFirebaseFirestore(): FirebaseFirestore = FirebaseFirestore.getInstance()

    @Provides
    @Singleton
    fun provideFirbaseAuth(): FirebaseAuth = FirebaseAuth.getInstance()
}


@Module
@InstallIn(SingletonComponent::class)
abstract  class RepositoryModule{

    @Binds
    abstract fun bindAnimeRepository(animeRepository: AnimeRepository): IAnimeRepository

    @Binds
    abstract fun bindAnimeDataSource(animeApiDataSource: AnimeApiDataSource): IAnimeDataSource
}
