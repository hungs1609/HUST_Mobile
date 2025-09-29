fun main() {
    println("1 + 1 = ${1 + 1}")
    println("53 - 3 = ${53 - 3}")
    println("50 / 10 = ${50 / 10}")
    println("1.0 / 2.0 = ${1.0 / 2.0}")
    println("2.0 * 3.5 = ${2.0 * 3.5}")
    println("----------------------------------")
    println("6 * 50 = ${6 * 50}")
    println("6.0 * 50.0 = ${6.0 * 50.0}")
    println("6 * 50.0 = ${6 * 50.0}")
    println("----------------------------------")
    println("2.times(3) = ${2.times(3)}")
    println("3.5.plus(4) = ${3.5.plus(4)}")
    println("2.4.div(2) = ${2.4.div(2)}")
    println("----------------------------------")
    val i: Int = 6
    val b1 = i.toFloat()
    println("i = $i")
    println("b1 = $b1")
    println("----------------------------------")
    val b2: Byte = 1
    //  val i1: Int = b2 // Gây lỗi: Cần ép kiểu tường minh
    val i4: Int = b2.toInt()
    val i5: String = b2.toString()
    val i6: Double = b2.toDouble()
    println("b2 = $b2")
    println("i4 = $i4")
    println("i5 = $i5")
    println("i6 = $i6")
    println("----------------------------------")
    val oneMillion = 1_000_000
    val socialSecurityNumber = 999_99_9999L
    val hexBytes = 0xFF_EC_DE_5E
    val bytes = 0b11010010_01101001_10010100_10010010
    println("oneMillion = $oneMillion")
    println("socialSecurityNumber = $socialSecurityNumber")
    println("hexBytes = $hexBytes")
    println("bytes = $bytes")
    println("----------------------------------")
    var fish = 1
    fish = 2
    val aquarium = 1
    //  aquarium = 2 // Gây lỗi: val không thể gán lại
    println("fish = $fish")
    println("aquarium = $aquarium")
    println("----------------------------------")
    val numberOfFish = 5
    val numberOfPlants = 12
    println("I have $numberOfFish fish" + " and $numberOfPlants plants")
    println("I have ${numberOfFish + numberOfPlants} fish and plants")
    println("--- Kết thúc Phần 2 ---")
}