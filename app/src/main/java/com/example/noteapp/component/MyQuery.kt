package com.example.noteapp.component

object MyQuery {
    const val QUERY_LOGIN_ACCOUNT = """
        Select * from users where email = :email and password = :password
    """

    const val QUERY_EXISTS_EMAIL = """
        Select exists (Select 1 from users Where email = :email)
    """

    const val QUERY_EXISTS_PHONE = """
        Select exists (Select 1 from users Where phone = :phone)
    """

    const val QUERY_UPDATE_PASSWORD = """
        Update users set password = :password Where email = :email
    """

}