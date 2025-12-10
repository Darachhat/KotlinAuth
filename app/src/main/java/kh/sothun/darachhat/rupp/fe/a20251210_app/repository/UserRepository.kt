package kh.sothun.darachhat.rupp.fe.a20251210_app.repository

import kh.sothun.darachhat.rupp.fe.a20251210_app.model.User

object UserRepository {
    private val users = mutableListOf<User>()

    fun addUser(user: User) {
        synchronized(users) {
            users.add(user)
        }
    }

    fun findByEmail(email: String): User? {
        return synchronized(users) { users.find { it.email.equals(email, ignoreCase = true) } }
    }

    fun validateLogin(email: String, password: String): Boolean {
        val u = findByEmail(email)
        return u?.password == password
    }

    fun clearAll() {
        synchronized(users) { users.clear() }
    }

    fun allUsers(): List<User> = synchronized(users) { users.toList() }
}
