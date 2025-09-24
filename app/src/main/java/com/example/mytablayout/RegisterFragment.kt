package com.example.mytablayout

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment
import android.content.Intent


class RegisterFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        val v = inflater.inflate(R.layout.fragment_register, container, false)

        val etUsername = v.findViewById<EditText>(R.id.et_username)
        val etEmail = v.findViewById<EditText>(R.id.et_email)
        val etPhone = v.findViewById<EditText>(R.id.et_phone)
        val etPassword = v.findViewById<EditText>(R.id.et_password)
        val cbAgree = v.findViewById<CheckBox>(R.id.cb_agree)
        val btnRegister = v.findViewById<Button>(R.id.btn_register)
        val tvLoginLink = v.findViewById<TextView>(R.id.tv_login_link)

        val prefs = requireActivity().getSharedPreferences("my_app_prefs", Context.MODE_PRIVATE)

        btnRegister.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val phone = etPhone.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (username.isEmpty() || email.isEmpty() || phone.isEmpty() || password.isEmpty()) {
                Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!cbAgree.isChecked) {
                Toast.makeText(requireContext(), "You must agree to terms", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            prefs.edit()
                .putString("username", username)
                .putString("password", password)
                .putString("email", email)
                .putString("phone", phone)
                .apply()

            Toast.makeText(requireContext(), "Registration successful!", Toast.LENGTH_SHORT).show()

            val intent = Intent(requireContext(), WelcomeActivity::class.java)
            startActivity(intent)
            requireActivity().finish()
        }

        tvLoginLink.setOnClickListener {
            (activity as? MainActivity)?.let { act ->
                val vp = act.findViewById<androidx.viewpager2.widget.ViewPager2>(R.id.view_pager)
                vp.currentItem = 1
            }
        }

        return v
    }
}

