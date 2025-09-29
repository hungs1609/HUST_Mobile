fun main() {
    println("--- Bắt đầu Phần 3: Điều kiện và Rẽ nhánh ---")
    val numberOfFish = 50
    val numberOfPlants = 23
    if (numberOfFish > numberOfPlants) {
        println("Good ratio!")
    } else {
        println("Unhealthy ratio")
    }
    println("----------------------------------")
    val fish = 50
    if (fish in 1..100) {
        println("Giá trị của fish ($fish) nằm trong khoảng 1-100.")
    }
    println("----------------------------------")
    if (numberOfFish == 0) {
        println("Empty tank")
    } else if (numberOfFish < 40) {
        println("Got fish!")
    } else {
        println("That's a lot of fish!")
    }
    println("----------------------------------")
    when (numberOfFish) {
        0 -> println("Empty tank")
        in 1..39 -> println("Got fish!")
        else -> println("That's a lot of fish!")
    }
    println("--- Kết thúc Phần 3 ---")
}