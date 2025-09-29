fun main() {
    println("--- Bắt đầu Phần 4: Xử lý Null ---")
    // var rocks: Int = null // Gây lỗi: Biến non-null không thể gán null
    var rocks: Int? = null
    println("rocks = $rocks")
    println("----------------------------------")
    var fishFoodTreats: Int? = 6
    if (fishFoodTreats != null) {
        fishFoodTreats = fishFoodTreats.dec()
        println("fishFoodTreats sau khi giảm = $fishFoodTreats")
    }

    // Gán lại rocks để kiểm tra toán tử Elvis
    rocks = null
    val rockAmount = rocks?.dec() ?: 0
    println("Số lượng rocks (dùng Elvis operator) = $rockAmount")
    println("----------------------------------")

    var s: String? = "Hello world"
    // var s: String? = null // Thử dòng này để thấy NullPointerException
    try {
        val len = s!!.length
        println("Độ dài chuỗi s (dùng !!) = $len")
    } catch (e: NullPointerException) {
        println("Lỗi: Đã cố gắng dùng toán tử !! trên một biến null.")
    }
    println("--- Kết thúc Phần 4 ---")
}