// AlpacaParty.kt

import kotlinx.serialization.Serializable

@Serializable
data class AlpacaParty(
    val id: String,
    val name: String,
    val leader: String,
    val img: String,
    val color: String
)
