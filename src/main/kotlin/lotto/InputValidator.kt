package lotto

object InputValidator {
    fun purchaseMoneyInput(input: String): Int {
        val money = input.toIntOrNull() ?: throw IllegalArgumentException(ExceptionMessage.NOT_POSITIVE_NUMBER)

        require(money > 0 && money % Lotto.PRICE == 0) {
            ExceptionMessage.NOT_UNIT_NUMBER
        }

        return money
    }
}