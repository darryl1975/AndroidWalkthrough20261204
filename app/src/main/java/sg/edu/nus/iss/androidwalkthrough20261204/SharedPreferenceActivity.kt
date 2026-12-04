package sg.edu.nus.iss.androidwalkthrough20261204

import android.content.SharedPreferences
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import sg.edu.nus.iss.androidwalkthrough20261204.databinding.ActivitySharedPreferenceBinding

class SharedPreferenceActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySharedPreferenceBinding

    private lateinit var preferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivitySharedPreferenceBinding.inflate(layoutInflater)
        setContentView(binding.root)

        preferences = getSharedPreferences("user_info", MODE_PRIVATE)
    }

    fun initComponment() {
        binding.apply {
            btnClear.setOnClickListener { clearData() }
            btnSave.setOnClickListener { saveData() }
            btnLoad.setOnClickListener { loadData() }
        }
    }

    fun clearData() {
        binding.apply {
            editTextName.text.clear()
            editTextPhone.text.clear()
        }
    }

    fun saveData() {
        binding.apply {
            val username = editTextName.text.toString()
            val phone = editTextPhone.text.toString()

            preferences.edit {
                putString("user", username)
                putString("phone", phone)
                apply()
            }
        }
    }

    fun loadData() {
        binding.apply {
            val username = preferences.getString("user", null)
            val phone = preferences.getString("phone", null)

            editTextName.setText(username)
            editTextPhone.setText(phone)
        }
    }

}