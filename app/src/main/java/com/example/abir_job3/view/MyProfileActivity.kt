package com.example.abir_job3.view

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.abir_job3.R
import com.example.abir_job3.databinding.ActivityMyProfileBinding
import com.example.abir_job3.viewmodel.ProfileViewModel
import com.google.firebase.auth.FirebaseAuth

class MyProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMyProfileBinding
    private val viewModel: ProfileViewModel by viewModels()
    private val uid by lazy { FirebaseAuth.getInstance().currentUser?.uid ?: "" }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMyProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel.userLiveData.observe(this) { user ->
            binding.tvEmail.text = "Email: ${user?.userEmail}"
            binding.etDisplayName.setText(user?.displayName ?: "")
        }

        viewModel.updateResult.observe(this) { (success, msg) ->
            if (success) Toast.makeText(this, "Name updated", Toast.LENGTH_SHORT).show()
            else Toast.makeText(this, msg ?: "Error", Toast.LENGTH_SHORT).show()
        }

        viewModel.loadUser(uid)

        binding.btnUpdate.setOnClickListener {
            val newName = binding.etDisplayName.text.toString().trim()
            if (newName.isNotEmpty()) viewModel.updateName(uid, newName)
        }
    }
}