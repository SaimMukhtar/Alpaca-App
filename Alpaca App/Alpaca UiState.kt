
// AlpacaUiState.kt
sealed class AlpacaUiState {
    object Loading : AlpacaUiState()
    data class Success(val alpacas: List<Alpaca>) : AlpacaUiState()
    data class Error(val errorMessage: String) : AlpacaUiState()
}
class AlpacaUiState(
    val alpacaLotList: MutableList<AlpacaLot>,
    var districtSelected: Int
)
