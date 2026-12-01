package ortega.adolfo.mipokedex_ortegaadolfo.model.dto

import kotlinx.serialization.Serializable

@Serializable
data class  PokemonListElement(
    val name : String,
    val url : String

)
