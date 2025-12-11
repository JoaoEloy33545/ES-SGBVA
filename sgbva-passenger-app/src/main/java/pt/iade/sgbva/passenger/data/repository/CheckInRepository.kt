package pt.iade.sgbva.passenger.data.repository

import com.google.gson.Gson
import pt.iade.sgbva.passenger.data.api.RetrofitClient
import pt.iade.sgbva.passenger.data.model.*

class CheckInRepository {

    private val apiService = RetrofitClient.apiService
    private val gson = Gson()

    suspend fun iniciarCheckIn(
        numReserva: String,
        identificacao: String
    ): Result<IniciarCheckInResponse> {
        return try {
            val request = IniciarCheckInRequest(numReserva, identificacao)
            val response = apiService.iniciarCheckIn(request)
            if (response.isSuccessful) {
                Result.success(response.body()!!)
            } else {
                val errorBody = response.errorBody()?.string()
                val errorMsg = try {
                    val errorResponse = gson.fromJson(errorBody, ErrorResponse::class.java)
                    errorResponse.erro
                } catch (e: Exception) {
                    "Erro ao iniciar check-in"
                }
                Result.failure(Exception(errorMsg))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun confirmarLugar(
        numReserva: String,
        identificacao: String,
        idLugar: String
    ): Result<CartaoEmbarque> {
        return try {
            val request = ConfirmarLugarRequest(numReserva, identificacao, idLugar)
            val response = apiService.confirmarLugar(request)
            if (response.isSuccessful) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Erro ao confirmar lugar"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
