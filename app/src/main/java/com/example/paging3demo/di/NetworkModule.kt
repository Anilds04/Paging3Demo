package com.example.paging3demo.di

import com.example.paging3demo.data.remote.UnsplashApi
import com.example.paging3demo.utils.Constants
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.json.Json
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton


@OptIn(ExperimentalSerializationApi::class)
@Module
@InstallIn(SingletonComponent::class)
class NetworkModule {

    @Provides
    @Singleton
    fun provideHttpClient() : OkHttpClient{
        return OkHttpClient.Builder()
            .readTimeout(15, TimeUnit.SECONDS)
            .connectTimeout(15, TimeUnit.SECONDS)
            .build()
    }


    @Provides
    @Singleton
    fun providesRetrofit(okHttpClient: OkHttpClient): Retrofit {
        val contentType = "application/json".toMediaType()
        val json = Json{
            ignoreUnknownKeys = true
        }

        return Retrofit.Builder()
            .baseUrl(Constants.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(json.asConverterFactory(contentType))
            .build()
    }

    @Provides
    @Singleton
    fun providesUnsplashApi(providesRetrofit: Retrofit) : UnsplashApi{
        return providesRetrofit.create(UnsplashApi::class.java)
    }

/*
    Here we can use Gson Convert factory also but kotlinx in fast
    see more difference in chatgpt
    | Feature             | Gson                                                       | Kotlinx Serialization                                          |
    | ------------------- | ---------------------------------------------------------- | -------------------------------------------------------------- |
    | **Reflection?**     | Yes (runtime)                                              | No (compile-time generated)                                    |
    | **Performance**     | Slower                                                     | Faster                                                         |
    | **Setup**           | Just works (no annotations unless using @SerializedName | Needs @Serializable on each data class                       |
    | **Error handling**  | Can fail if fields mismatch                                | Options like `ignoreUnknownKeys` prevent crashes               |
    | **Kotlin features** | Limited (default params may not work well)                 | Full support for default params, sealed classes, value classes |
    | **File size**       | Larger dependency (Gson lib)                               | Smaller (part of Kotlin ecosystem)                             |
    | **Community**       | Older, very popular, many tutorials                        | Newer, but official Kotlin solution                            |
*/

}