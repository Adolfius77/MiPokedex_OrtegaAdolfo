package ortega.adolfo.mipokedex_ortegaadolfo.model.dto

import kotlinx.serialization.Serializable


@Serializable
data class ListElement(
    val name: String,
    val url: String
)
