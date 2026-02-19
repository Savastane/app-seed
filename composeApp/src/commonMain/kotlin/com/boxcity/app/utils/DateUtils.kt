package com.boxcity.app.utils

fun formatDateToYMD(year: Int, month: Int, day: Int): String {
    return "%04d-%02d-%02d".format(year, month, day)
}

fun formatTime(hours: Int, minutes: Int): String {
    return "%02d:%02d".format(hours, minutes)
}

fun formatDateBR(date: String): String {
    if (date.length < 10) return date
    val parts = date.substring(0, 10).split("-")
    if (parts.size != 3) return date
    return "${parts[2]}/${parts[1]}/${parts[0]}"
}

fun formatCurrency(value: Double): String {
    return "R$ ${"%.2f".format(value).replace(".", ",")}"
}

fun formatCpf(cpf: String): String {
    val digits = cpf.filter { it.isDigit() }
    if (digits.length != 11) return cpf
    return "${digits.substring(0, 3)}.${digits.substring(3, 6)}.${digits.substring(6, 9)}-${digits.substring(9, 11)}"
}

fun formatCnpj(cnpj: String): String {
    val digits = cnpj.filter { it.isDigit() }
    if (digits.length != 14) return cnpj
    return "${digits.substring(0, 2)}.${digits.substring(2, 5)}.${digits.substring(5, 8)}/${digits.substring(8, 12)}-${digits.substring(12, 14)}"
}

fun formatPhone(phone: String): String {
    val digits = phone.filter { it.isDigit() }
    return when (digits.length) {
        11 -> "(${digits.substring(0, 2)}) ${digits.substring(2, 7)}-${digits.substring(7, 11)}"
        10 -> "(${digits.substring(0, 2)}) ${digits.substring(2, 6)}-${digits.substring(6, 10)}"
        else -> phone
    }
}
