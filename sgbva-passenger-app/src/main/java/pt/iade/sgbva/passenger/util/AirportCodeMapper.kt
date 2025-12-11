package pt.iade.sgbva.passenger.util

/**
 * Utility object to map city names to IATA airport codes
 */
object AirportCodeMapper {

    private val cityToCodeMap = mapOf(
        // Portugal
        "lisboa" to "LIS",
        "lisbon" to "LIS",
        "porto" to "OPO",
        "oporto" to "OPO",
        "faro" to "FAO",
        "funchal" to "FNC",
        "ponta delgada" to "PDL",

        // Spain
        "madrid" to "MAD",
        "barcelona" to "BCN",

        // France
        "paris" to "PAR",
        "marselha" to "MRS",
        "marseille" to "MRS",

        // UK
        "londres" to "LON",
        "london" to "LON",

        // Germany
        "berlim" to "BER",
        "berlin" to "BER",
        "munique" to "MUC",
        "munich" to "MUC"
    )

    /**
     * Converts a city name or airport code to IATA airport code.
     * If the input is already a 3-letter code, returns it uppercase.
     * Otherwise, tries to map the city name to its airport code.
     *
     * @param cityOrCode City name (Portuguese or English) or IATA code
     * @return IATA airport code in uppercase, or the original input if no mapping found
     */
    fun toAirportCode(cityOrCode: String): String {
        val normalized = cityOrCode.trim().lowercase()

        // If it's already a 3-letter code, return it uppercase
        if (normalized.length == 3 && normalized.all { it.isLetter() }) {
            return normalized.uppercase()
        }

        // Try to find a mapping
        return cityToCodeMap[normalized]?.uppercase() ?: cityOrCode.trim().uppercase()
    }
}
