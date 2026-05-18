package cat.copernic.easytrazaandroid2.app.login.domain.usecase

import cat.copernic.easytrazaandroid2.app.login.domain.repository.AuthRepository

class GetUsersUseCase(private val repo: AuthRepository) {
    suspend operator fun invoke() = repo.getUsers()
}