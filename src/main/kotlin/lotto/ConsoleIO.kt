package lotto

import camp.nextstep.edu.missionutils.Console

object ConsoleIO {
    fun readPurchaseMoney(): Int =
        read("구입금액을 입력해 주세요.") { InputValidator.purchaseMoneyInput(it) }

    private fun <T> read(prompt: String, validator: (String) -> T): T {
        while (true) {
            println(prompt)
            val input = Console.readLine().trim()
            val result = runCatching { validator(input) }

            if (result.isSuccess) return result.getOrThrow()
            println(result.exceptionOrNull()?.message + "\n")
        }
    }
}