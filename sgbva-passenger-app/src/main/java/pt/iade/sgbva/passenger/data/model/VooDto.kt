package pt.iade.sgbva.passenger.data.model

data class VooDto(
    val idVoo: String,
    val origem: String,
    val destino: String,
    val partidaUTC: String,
    val chegadaUTC: String,
    val precoTotal: Double
)
