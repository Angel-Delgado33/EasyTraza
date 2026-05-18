package cat.copernic.easytrazaandroid2.app.login.domain.usecase

import cat.copernic.easytrazaandroid2.app.login.domain.repository.AuthRepository

class LoginUseCase(private val repo: AuthRepository) {
    suspend operator fun invoke(email: String) = repo.login(email)
}