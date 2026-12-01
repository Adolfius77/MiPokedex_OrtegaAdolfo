package ortega.adolfo.mipokedex_ortegaadolfo.model.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SpriteDTO(
    @SerialName("front_defualt") val front : String,
    @SerialName("back_default") val back: String?
)
