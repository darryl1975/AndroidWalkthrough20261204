package sg.edu.nus.iss.androidwalkthrough20261204

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import sg.edu.nus.iss.androidwalkthrough20261204.databinding.ActivitySimpleFileSaveRetrieveBinding
import java.io.File
import java.io.IOException

class SimpleFileSaveRetrieveActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySimpleFileSaveRetrieveBinding
    private lateinit var file: File

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySimpleFileSaveRetrieveBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initComponents()
    }

    fun initComponents() {
        binding.apply {
            btnSaveData.setOnClickListener { saveFile() }
            btnLoad.setOnClickListener { readFile() }
            btnClear.setOnClickListener {
                editTextData.text.clear()
                textViewStatus.text = ""
            }
        }
    }

    fun saveFile() {
        binding.apply {
            val writtenText = editTextData.text.toString()

            if (writtenText.isBlank()) {
                textViewStatus.setText("Text cannot be blank")
                return
            }

            try {
                file = File(filesDir, "testing.txt")
                file.writeText(writtenText)
                textViewStatus.setText("File saved successfully")
            } catch (e: IOException) {
                textViewStatus.setText("${e.toString()}")
            }
        }
    }

    fun readFile() {
        file = File(filesDir, "testing.txt")

        try {
            if (file.exists()) {
                binding.editTextData.setText(file.readText())
                binding.textViewStatus.setText("File loaded successfully")
            }
        } catch (e: IOException) {
            binding.textViewStatus.setText("${e.toString()}")
        }
    }

}