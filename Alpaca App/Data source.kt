// DataSource.kt


import android.util.Log
import kotlinx.coroutines.*
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient
import okhttp3.Request


class DataSource {
    
    val client = OkHttpClient()
    
    suspend fun getAlpacaParties(): List<AlpacaParty>{
        val request = Request.Builder().url("https://in2000-proxy.ifi.uio.no/alpacaapi/alpacaparties").build()
        val response = client.newCall(request).execute()
        val jsonString = response.body?.string()
        Log.d("DataSource", jsonString)
        return Json.parse(AlpacaParty.serializer().list, jsonString!!)
    }

}
