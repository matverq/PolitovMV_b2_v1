package com.bignerdranch.android.politovmv_02_01

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment

class FierstFragment : Fragment(R.layout.fragment_fierst) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etLogin = view.findViewById<EditText>(R.id.etLogin)
        val etPassword = view.findViewById<EditText>(R.id.etPassword)
        val btn = view.findViewById<Button>(R.id.btnSign)

        btn.setOnClickListener {
            val login = etLogin.text.toString()
            val password = etPassword.text.toString()

            if (login == "" || password == "") {
                Toast.makeText(requireContext(), "Введите логин и пароль", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            (activity as? MainActivity)?.showFragment(SecondFragment())
        }
    }
}