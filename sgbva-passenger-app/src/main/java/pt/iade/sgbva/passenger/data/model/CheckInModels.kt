package pt.iade.sgbva.passenger.data.model

data class IniciarCheckInRequest(
    val numReserva: String,
    val identificacao: String
)

data class IniciarCheckInResponse(
    val numeroBilhete: String,
    val idVoo: String,
    val origem: String,
    val destino: String,
    val partidaUTC: String,
    val lugaresDisponiveis: List<String>
)

data class ConfirmarLugarRequest(
    val numReserva: String,
    val identificacao: String,
    val idLugar: String
)

data class CartaoEmbarque(
    val idCartao: String,
    val qrCode: String,
    val idVoo: String,
    val origem: String,
    val destino: String,
    val partidaUTC: String,
    val lugar: String,
    val grupoEmbarque: String,
    val horaFechoGate: String
)

data class ErrorResponse(
    val erro: String
)
