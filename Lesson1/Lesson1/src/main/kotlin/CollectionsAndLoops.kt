fun main() {
    println("--- Bắt đầu Phần 5: Danh sách, Mảng và Vòng lặp ---")
    val school = listOf("mackerel", "trout", "halibut")
    println("school (list) = $school")
    println("----------------------------------")
    val myList: MutableList<String> = mutableListOf("tuna", "salmon", "shark")
    println("myList ban đầu = $myList")
    myList.remove("shark")
    println("myList sau khi xóa 'shark' = $myList")
    myList[1] = "dolphin"
    println("myList sau khi thay đổi phần tử = $myList")
    println("----------------------------------")
    val school2 = arrayOf("shark", "salmon", "minnow")
    println("school2 (array) = ${java.util.Arrays.toString(school2)}")
    println("----------------------------------")
    val mix = arrayOf("fish", 2)
    println("mix ban đầu = ${java.util.Arrays.toString(mix)}")
    mix[1] = 3 // Có thể gán lại phần tử
    println("mix sau khi gán lại = ${java.util.Arrays.toString(mix)}")
    println("----------------------------------")
    val numbers = intArrayOf(1,2,3)
    val numbers3 = intArrayOf(4,5,6)
    val foo2 = numbers3 + numbers
    println("Nối 2 mảng numbers3 và numbers = ${java.util.Arrays.toString(foo2)}")
    println("Phần tử thứ 6 của mảng nối = ${foo2[5]}")
    println("----------------------------------")
    val oceans = listOf("Atlantic", "Pacific")
    val oddList = listOf(java.util.Arrays.toString(numbers), oceans, "salmon")
    println("oddList (nested) = $oddList")
    println("----------------------------------")
    val array = Array (5) { it * 2 }
    println("Mảng được tạo bằng lambda = ${java.util.Arrays.toString(array)}")
    println("----------------------------------")
    val school3 = arrayOf("shark", "salmon", "minnow")
    for (element in school3) {
        print(element + " ")
    }
    print("\n")
    for ((index, element) in school3.withIndex()) {
        println("Item at $index is $element")
    }
    println("----------------------------------")
    for (i in 1..5) print(i)
    print("\n")
    for (i in 5 downTo 1) print(i)
    print("\n")
    for (i in 3..6 step 2) print(i)
    print("\n")
    for (i in 'd'..'g') print (i)
    print("\n")
    println("----------------------------------")
    var bubbles = 0
    while (bubbles < 50) {
        bubbles++
    }
    println("$bubbles bubbles in the water (while loop)")

    do {
        bubbles--
    } while (bubbles > 50)
    println("$bubbles bubbles in the water (do-while loop)")

    repeat(2) {
        println("A fish is swimming")
    }
    println("--- Kết thúc Phần 5 ---")
}