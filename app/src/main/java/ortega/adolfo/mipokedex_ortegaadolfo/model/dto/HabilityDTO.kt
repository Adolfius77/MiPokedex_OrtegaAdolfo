package ortega.adolfo.mipokedex_ortegaadolfo.model.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class HabilityDTO(
    @SerialName("isHidden") val isHidden: Boolean,
    val slot: Int,
    val ability: ListElement
)
