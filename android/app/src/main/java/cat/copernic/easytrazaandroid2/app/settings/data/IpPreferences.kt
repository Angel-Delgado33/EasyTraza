package cat.copernic.easytrazaandroid2.app.settings.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore by preferencesDataStore(name = "settings")

class IpPreferences(
    private val dataStore: DataStore<Preferences>
) {

    companion object {
        private val SERVER_IP = stringPreferencesKey("server_ip")
    }

    suspend fun saveIp(ip: String) {
        dataStore.edit { prefs ->
            prefs[SERVER_IP] = ip
        }
    }

    val ipFlow: Flow<String> = dataStore.data
        .map { prefs ->
            prefs[SERVER_IP] ?: "192.168.1.1"
        }
}