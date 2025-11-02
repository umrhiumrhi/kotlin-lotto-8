package lotto

object ExceptionMessage {
    const val NOT_POSITIVE_NUMBER = "[ERROR] 숫자를 입력해 주세요."
    const val NOT_UNIT_NUMBER = "[ERROR] ${Lotto.PRICE}원 단위의 양수를 입력해 주세요."
    const val NOT_VALID_LOTTO_NUMBERS = "[ERROR] 로또 번호는 ${vv.Lotto.NUMBER_COUNT}개여야 합니다."
}