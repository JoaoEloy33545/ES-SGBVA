package pt.iade.sgbva.passenger.data.api

import pt.iade.sgbva.passenger.data.model.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    @GET("api/voos")
    suspend fun pesquisarVoos(
        @Query("origem") origem: String,
        @Query("destino") destino: String,
        @Query("dataIda") dataIda: String,
        @Query("numPassageiros") numPassageiros: Int
    ): Response<List<VooDto>>

    @POST("api/checkin/iniciar")
    suspend fun iniciarCheckIn(
        @Body request: IniciarCheckInRequest
    ): Response<IniciarCheckInResponse>

    @POST("api/checkin/confirmar-lugar")
    suspend fun confirmarLugar(
        @Body request: ConfirmarLugarRequest
    ): Response<CartaoEmbarque>
}
