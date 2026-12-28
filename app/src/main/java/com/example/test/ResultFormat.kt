package com.example.test

import java.math.RoundingMode

//Cuts the result to 4 decimal places and removes unnecessary zeros
//Plain notation is used, because the exponent in "1.0E-5" would be read as an operator
fun deleteZerosAndTrim(s: String): String {
    //Infinity and NaN are not numbers that can be trimmed
    val number = s.toBigDecimalOrNull() ?: return s
    val trimmed = number.setScale(4, RoundingMode.DOWN)

    return if (trimmed.signum() == 0) "0" else trimmed.stripTrailingZeros().toPlainString()
}
