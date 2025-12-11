package pt.iade.sgbva.passenger.data.repository

import pt.iade.sgbva.passenger.data.api.RetrofitClient
import pt.iade.sgbva.passenger.data.model.VooDto

class VooRepository {

    private val apiService = RetrofitClient.apiService

    suspend fun pesquisarVoos(
        origem: String,
        destino: String,
        dataIda: String,
        numPassageiros: Int
    ): Result<List<VooDto>> {
        return try {
            val response = apiService.pesquisarVoos(origem, destino, dataIda, numPassageiros)
            if (response.isSuccessful) {
                Result.success(response.body() ?: emptyList())
            } else {
                Result.failure(Exception("Erro ao pesquisar voos: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
