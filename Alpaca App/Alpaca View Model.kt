// AlpacaViewModel.kt
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asStateFlow
import kotlinx.coroutines.flow.MutableStateFlow

class AlpacaViewModel : ViewModel() {

    private val alpacaUiStateFlow = MutableStateFlow<AlpacaUiState>(AlpacaUiState.Loading)

    val alpacaUiState = alpacaUiStateFlow.asStateFlow()

    fun getAlpacas() {
        val alpacas = DataSource.getAlpacaList()
        alpacaUiStateFlow.value = AlpacaUiState.Success(alpacas)
    }
}
class AlpacaViewModel : ViewModel() {
    private val _alpacaLotList = MutableLiveData<List<AlpacaLot>>()
    val alpacaLotList: LiveData<List<AlpacaLot>>
        get() = _alpacaLotList

    private val _districtSelected = MutableLiveData<Int>()
    val districtSelected: LiveData<Int>
        get() = _districtSelected

    fun fetchData(districtSelected: Int) {
        _districtSelected.value = districtSelected
        when (districtSelected) {
            1 -> fetchDataFromDistrict1()
            2 -> fetchDataFromDistrict2()
            3 -> fetchDataFromDistrict3()
        }
    }

    private fun fetchDataFromDistrict1() {
        val url = "https://in2000-proxy.ifi.uio.no/alpacaapi/district1"
        val request = Request.Builder()
            .url(url)
            .build()

        val client = OkHttpClient()
        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                Log.e("AlpacaViewModel", "An error occurred while fetching the data")
            }

            override fun onResponse(call: Call, response: Response) {
                val body = response.body?.string()
                val json = JSONArray(body)
                val list = mutableListOf<AlpacaLot>()
                for (i in 0 until json.length()) {
                    val id = json.getJSONObject(i).getInt("id")
                    val name = json.getJSONObject(i).getString("name")
                    val votes = json.getJSONObject(i).getInt("votes")
                    list.add(AlpacaLot(id, name, votes))
                }
                _alpacaLotList.postValue(list)
            }
        })
    }

    private fun fetchDataFromDistrict2() {
        val url = "https://in2000-proxy.ifi.uio.no/alpacaapi/district2"
        val request = Request.Builder()
            .url(url)
            .build()

        val client = OkHttpClient()
        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                Log.e("AlpacaViewModel", "An error occurred while fetching the data")
            }

            override fun onResponse(call: Call, response: Response) {
                val body = response.body?.string()
                val json = JSONArray(body)
                val list = mutableListOf<AlpacaLot>()
                for (i in 0 until json.length()) {
                    val id = json.getJSONObject(i).getInt("id")
                    val name = json.getJSONObject(i).getString("name")
                    val votes = json.getJSONObject(i).getInt("votes")
                    list.add(AlpacaLot(id, name, votes))
                }
                _alpacaLotList.postValue(list)
            }
        })
    }

    private fun fetchDataFromDistrict3() {
        val url = "https://in2000-proxy.ifi.uio.no/alpacaapi/district3"
        val request = Request.Builder()
            .url(url)
            .build()

        val client = OkHttpClient()
        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                Log.e("AlpacaViewModel", "An error occurred while fetching the data")
            }

            override fun onResponse(call: Call, response: Response) {
                val body = response.body?.string()
                val xml = Xml.parse(body)
                val rootElement = xml.getRootElement()
                val list = mutableListOf<AlpacaLot>()
                for (i in 0 until rootElement.children.size) {
                    val partyElement = rootElement.children[i]
                    val id = partyElement.getAttributeValue("id").toInt()
                    val name = partyElement.getAttributeValue("name")
                    val votes = partyElement.getAttributeValue("votes").toInt()
                    list.add(AlpacaLot(id, name, votes))
                }
                _alpacaLotList.postValue(list)
            }
        })
    }
}

