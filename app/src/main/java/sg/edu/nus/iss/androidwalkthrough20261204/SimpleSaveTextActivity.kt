package sg.edu.nus.iss.androidwalkthrough20261204

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import java.time.LocalDateTime

import sg.edu.nus.iss.androidwalkthrough20261204.databinding.ActivitySimpleSaveTextBinding
import java.time.format.DateTimeFormatter
import java.io.File
import java.io.IOException

class SimpleSaveTextActivity : AppCompatActivity() {

    private lateinit var binding : ActivitySimpleSaveTextBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivitySimpleSaveTextBinding.inflate(layoutInflater)

        setContentView(binding.root)

        binding.button.setOnClickListener { saveTextFile() }

//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }
    }

    private fun saveTextFile() {
        binding.apply {
            val text = editTextText.text.toString()
            if (text.trim().isBlank()) {
                textViewStatus.setText("Text cannot be blank")
                return
            }

            val dateFormat : DateTimeFormatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")
            val fileName = LocalDateTime.now().format(dateFormat) + ".txt"
            val file = File(filesDir, fileName)

            try {
                if (file.createNewFile()) {
                    file.writeText(text)
                }
            } catch (e: IOException) {

            }

        }
    }
}