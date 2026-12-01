package ortega.adolfo.mipokedex_ortegaadolfo.model.dto

import androidx.activity.result.contract.ActivityResultContracts.PickVisualMedia.DefaultTab.AlbumsTab.value
import androidx.activity.result.contract.ActivityResultContracts.PickVisualMedia.DefaultTab.PhotosTab.value
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import ortega.adolfo.mipokedex_ortegaadolfo.utilities.TipoPokemon

@Serializable
data class PokemonDTO (

    @SerialName(  value = "id") val number: Int,
    val nombre: String,
    val Altura: Double,
    val Habilidad: String,
    val Peso: Int,
    val descripcion: Array<HabilityDTO>,
    val type: Array<TypeDTO>,
    @SerialName("sprites") val image: SpriteDTO


    )

