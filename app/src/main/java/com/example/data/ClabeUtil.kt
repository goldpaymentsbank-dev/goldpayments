package com.example.data

object ClabeUtil {
    private val bankCodes = mapOf(
        "002" to "BANAMEX",
        "012" to "BBVA",
        "014" to "SANTANDER",
        "021" to "HSBC",
        "030" to "BAJÍO",
        "036" to "INBURSA",
        "044" to "SCOTIABANK",
        "072" to "BANORTE",
        "127" to "BANCO AZTECA",
        "137" to "BANCOPPEL",
        "646" to "STP (Sistema de Transferencias y Pagos)",
        "901" to "GOLDPAYMENTS BANK"
    )

    fun getBankName(clabe: String): String {
        if (clabe.length < 3) return "Desconocido"
        val prefix = clabe.substring(0, 3)
        return bankCodes[prefix] ?: "Banco Registrado"
    }

    fun validateClabe(clabe: String): Boolean {
        if (clabe.length != 18 || !clabe.all { it.isDigit() }) return false
        val first17 = clabe.substring(0, 17)
        val checkDigit = clabe.last().digitToInt()
        val weights = intArrayOf(3, 7, 1)
        var sum = 0
        for (i in 0 until 17) {
            val digit = first17[i].digitToInt()
            val weight = weights[i % 3]
            sum += (digit * weight) % 10
        }
        val calculatedCheckDigit = (10 - (sum % 10)) % 10
        return calculatedCheckDigit == checkDigit
    }
}
