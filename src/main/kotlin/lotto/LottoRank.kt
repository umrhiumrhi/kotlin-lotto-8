package lotto

enum class LottoRank(
    val count: Int,
    val money: Long,
    val desc: String,
    val bonus: Boolean = false
) {
    FIRST(6, 2000000000, "6개 일치 (2,000,000,000원)"),
    SECOND(5, 30000000, "5개 일치, 보너스 볼 일치 (30,000,000원)", false),
    THIRD(5, 1500000, "5개 일치 (1,500,000원)"),
    FORTH(4, 50000, "4개 일치 (50,000원)"),
    FIFTH(3, 5000, "3개 일치 (5,000원)"),
    NOTHING(0, 0, "낙첨");
}