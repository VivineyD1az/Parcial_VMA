package com.example.unitconverter

enum class ConverterType {
    LENGTH, MASS, WEIGHT
}

data class UnitItem(
    val name: String,
    val symbol: String,
    val toBaseMultiplier: Double  // multiplier to convert TO base unit
)

object ConversionData {

    // ─── LENGTH ─── (base: meter)
    val lengthUnits = listOf(
        UnitItem("Milímetro",    "mm",  0.001),
        UnitItem("Centímetro",   "cm",  0.01),
        UnitItem("Metro",        "m",   1.0),
        UnitItem("Kilómetro",    "km",  1000.0),
        UnitItem("Pulgada",      "in",  0.0254),
        UnitItem("Pie",          "ft",  0.3048),
        UnitItem("Yarda",        "yd",  0.9144),
        UnitItem("Milla",        "mi",  1609.344),
        UnitItem("Milla náutica","nmi", 1852.0)
    )

    val lengthQuickRef = """
• 1 m = 100 cm = 1000 mm
• 1 km = 1000 m ≈ 0.621 mi
• 1 in (pulgada) = 2.54 cm
• 1 ft (pie) = 30.48 cm
• 1 mi (milla) ≈ 1.609 km
• 1 yd (yarda) = 3 ft = 91.44 cm
    """.trimIndent()

    // ─── MASS ─── (base: kilogram)
    val massUnits = listOf(
        UnitItem("Miligramo",   "mg",  0.000001),
        UnitItem("Gramo",       "g",   0.001),
        UnitItem("Kilogramo",   "kg",  1.0),
        UnitItem("Tonelada",    "t",   1000.0),
        UnitItem("Onza",        "oz",  0.0283495),
        UnitItem("Libra",       "lb",  0.453592),
        UnitItem("Stone",       "st",  6.35029),
        UnitItem("Tonelada corta", "ton", 907.185)
    )

    val massQuickRef = """
• 1 kg = 1000 g = 1,000,000 mg
• 1 t (tonelada) = 1000 kg
• 1 lb (libra) ≈ 453.59 g
• 1 oz (onza) ≈ 28.35 g
• 1 st (stone) = 14 lb ≈ 6.35 kg
• 1 kg ≈ 2.205 lb
    """.trimIndent()

    // ─── WEIGHT / FORCE ─── (base: Newton)
    // Weight is a force: W = m × g  (g = 9.80665 m/s²)
    val weightUnits = listOf(
        UnitItem("Newton",          "N",    1.0),
        UnitItem("Kilonewton",      "kN",   1000.0),
        UnitItem("Dina",            "dyn",  0.00001),
        UnitItem("Kilopondio (kgf)","kgf",  9.80665),
        UnitItem("Libra-fuerza",    "lbf",  4.44822),
        UnitItem("Onza-fuerza",     "ozf",  0.278014),
        UnitItem("Tonelada-fuerza", "tf",   9806.65),
        UnitItem("Kilopond",        "kp",   9.80665)
    )

    val weightQuickRef = """
• Peso = Masa × Gravedad (g = 9.8 m/s²)
• 1 kgf ≈ 9.807 N
• 1 lbf ≈ 4.448 N
• 1 kN = 1000 N
• 1 tf (ton-fuerza) = 9806.65 N
• 1 kgf ≈ 2.205 lbf
    """.trimIndent()

    fun convert(value: Double, from: UnitItem, to: UnitItem): Double {
        // Convert to base unit first, then to target unit
        val baseValue = value * from.toBaseMultiplier
        return baseValue / to.toBaseMultiplier
    }

    fun formatResult(value: Double): String {
        return if (value == 0.0) "0" else {
            if (kotlin.math.abs(value) >= 0.001 && kotlin.math.abs(value) < 1_000_000) {
                // Format with up to 6 significant decimal places, remove trailing zeros
                val formatted = "%.6f".format(value)
                formatted.trimEnd('0').trimEnd('.')
            } else {
                // Scientific notation for very small or very large numbers
                "%.4e".format(value)
            }
        }
    }
}
