package sg.edu.nus.iss.androidwalkthrough20261204

import android.os.Bundle
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import sg.edu.nus.iss.androidwalkthrough20261204.databinding.ActivitySimpleFormBinding

class SimpleFormActivity : AppCompatActivity() {
    // step 1: binding
    private lateinit var binding: ActivitySimpleFormBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // step 2 - inflator
        binding = ActivitySimpleFormBinding.inflate(layoutInflater)

        // step 3
        setContentView(binding.root)

        // step 4 - button event handler
        binding.btnSubmit.setOnClickListener {
            val greeting = binding.editName.text

            binding.txtNameLabel.text = greeting
        }

//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }
    }
}