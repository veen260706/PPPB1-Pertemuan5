package com.example.mytablayout

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment
import android.content.Intent


class LoginFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        val v = inflater.inflate(R.layout.fragment_login, container, false)

        val etLoginUsername = v.findViewById<EditText>(R.id.et_login_username)
        val etLoginPassword = v.findViewById<EditText>(R.id.et_login_password)
        val cbRemember = v.findViewById<CheckBox>(R.id.cb_remember)
        val btnLogin = v.findViewById<Button>(R.id.btn_login)
        val tvRegisterLink = v.findViewById<TextView>(R.id.tv_register_link)
        val tvForget = v.findViewById<TextView>(R.id.tv_forget)

        val prefs = requireActivity().getSharedPreferences("my_app_prefs", Context.MODE_PRIVATE)

        val savedUsername = prefs.getString("remember_username", null)
        val savedPassword = prefs.getString("remember_password", null)
        if (savedUsername != null && savedPassword != null) {
            etLoginUsername.setText(savedUsername)
            etLoginPassword.setText(savedPassword)
            cbRemember.isChecked = true
        }

        btnLogin.setOnClickListener {
            val username = etLoginUsername.text.toString().trim()
            val password = etLoginPassword.text.toString().trim()

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val regUsername = prefs.getString("username", "")
            val regPassword = prefs.getString("password", "")

            if (username == regUsername && password == regPassword) {
                Toast.makeText(requireContext(), "Login Successful!", Toast.LENGTH_SHORT).show()

                if (cbRemember.isChecked) {
                    prefs.edit()
                        .putString("remember_username", username)
                        .putString("remember_password", password)
                        .apply()
                } else {
                    prefs.edit()
                        .remove("remember_username")
                        .remove("remember_password")
                        .apply()
                }

                prefs.edit()
                    .putString("username", username)
                    .apply()

                val intent = Intent(requireContext(), WelcomeActivity::class.java)
                startActivity(intent)
                requireActivity().finish()

            } else {
                Toast.makeText(requireContext(), "Invalid Username or Password", Toast.LENGTH_SHORT).show()
            }
        }

        tvRegisterLink.setOnClickListener {
            (activity as? MainActivity)?.let { act ->
                val vp = act.findViewById<androidx.viewpager2.widget.ViewPager2>(R.id.view_pager)
                vp.currentItem = 0
            }
        }

        tvForget.setOnClickListener {
            Toast.makeText(requireContext(), "Forgot Password clicked", Toast.LENGTH_SHORT).show()
        }

        return v
    }
}
