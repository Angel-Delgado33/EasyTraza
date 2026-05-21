package cat.copernic.easytrazaandroid2.app.settings.data
class SetIpUseCase(private val repo: IpPreferences) {
    suspend operator fun invoke(ip: String) = repo.saveIp(ip)
}