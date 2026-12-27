package com.example.macrocount.utils

import java.util.Locale

/** 20.0 -> "20"   |   20.5 -> "20,5" (según el idioma del teléfono). */
fun Double.formato(): String =
    if (this % 1.0 == 0.0) toLong().toString()
    else String.format(Locale.getDefault(), "%.1f", this)
