package cat.copernic.easytrazaandroid2.app.settings.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
/**
 * Extensión de Context que proporciona acceso a DataStore para configuración de la app.
 */
val Context.dataStore by preferencesDataStore(name = "settings")
/**
 * Clase encargada de gestionar la persistencia de la configuración de IP del servidor.
 *
 * Utiliza DataStore para almacenar y recuperar la IP de forma persistente y reactiva,
 * permitiendo que la aplicación se adapte dinámicamente a cambios en la configuración
 * de red sin necesidad de reinicio.
 */
class IpPreferences(
    private val dataStore: DataStore<Preferences>
) {

    companion object {
        private val SERVER_IP = stringPreferencesKey("server_ip")
    }
    /**
     * Guarda la IP del servidor en almacenamiento local.
     *
     * @param ip Dirección IP del servidor a almacenar.
     */
    suspend fun saveIp(ip: String) {
        dataStore.edit { prefs ->
            prefs[SERVER_IP] = ip
        }
    }
    /**
     * Flujo reactivo que emite la IP actual del servidor.
     *
     * Si no existe una IP guardada, devuelve un valor por defecto.
     *
     * @return [Flow] con la IP configurada.
     */
    val ipFlow: Flow<String> = dataStore.data
        .map { prefs ->
            prefs[SERVER_IP] ?: "192.168.1.1"
        }
}