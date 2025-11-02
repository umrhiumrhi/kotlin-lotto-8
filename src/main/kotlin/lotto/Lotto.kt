package lotto

class Lotto(private val numbers: List<Int>) {
    companion object {
        const val PRICE = 1000
        const val MIN_NUMBER = 1
        const val MAX_NUMBER = 45
        const val NUMBER_COUNT = 6
    }

    init {
        checkCount()
    }

    override fun toString(): String = numbers.sorted().toString()

    fun getNumbers(): List<Int> = numbers

    private fun checkCount() {
        require(numbers.size == NUMBER_COUNT) { ExceptionMessage.NOT_VALID_LOTTO_NUMBERS }
    }
}
