package ortega.adolfo.mipokedex_ortegaadolfo.Api

import okhttp3.Response
import ortega.adolfo.mipokedex_ortegaadolfo.model.dto.ListElement
import ortega.adolfo.mipokedex_ortegaadolfo.model.dto.PokemonDTO
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService{
    @GET("pokemonn/{id}")
    suspend fun getPokemom(@Path("id") pokemonNumber: Int): Response<PokemonDTO>

    @GET("pokemon")
    suspend fun getPokemons(): Response<Array<ListElement>>
}
