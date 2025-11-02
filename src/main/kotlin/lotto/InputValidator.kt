package lotto

object InputValidator {
    fun purchaseMoneyInput(input: String): Int {
        val money = input.toIntOrNull() ?: throw IllegalArgumentException(ExceptionMessage.NOT_POSITIVE_NUMBER)

        require(money > 0 && money % Lotto.PRICE == 0) {
            ExceptionMessage.NOT_UNIT_NUMBER
        }

        return money
    }

    fun winNumbersInput(input: String): List<Int> {
        val winNumbers = input.split(",")
            .map { it.trim() }
            .mapNotNull { it.toIntOrNull() }

        require(winNumbers.size == Lotto.NUMBER_COUNT) {
            ExceptionMessage.NOT_VALID_WIN_NUMBER
        }
        require(winNumbers.distinct().size == Lotto.NUMBER_COUNT) { ExceptionMessage.DUPLICATE_WIN_NUMBER }
        require(winNumbers.all { it in Lotto.MIN_NUMBER..Lotto.MAX_NUMBER }) {
            ExceptionMessage.NOT_IN_RANGE
        }

        return winNumbers
    }
}