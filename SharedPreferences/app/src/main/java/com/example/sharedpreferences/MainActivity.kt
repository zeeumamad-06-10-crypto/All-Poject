package com.example.sharedpreferences

import android.content.SharedPreferences
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var nameEditText: EditText
    private lateinit var ageEditText: EditText
    private lateinit var sharedPref: SharedPreferences
    private lateinit var clearButton: Button  // CHANGED: variable name

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize EditText and Button
        nameEditText = findViewById(R.id.edit1)
        ageEditText = findViewById(R.id.edit2)
        clearButton = findViewById(R.id.clearBtn)

        // Initialize SharedPreferences
        sharedPref = getSharedPreferences("MyBMIData", MODE_PRIVATE)

        // Load saved data when app opens
        loadSavedData()

        // Auto-save whenever user types name
        nameEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                saveData(nameEditText.text.toString(), ageEditText.text.toString().toIntOrNull() ?: 0)
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        // Auto-save whenever user types age
        ageEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                saveData(nameEditText.text.toString(), s.toString().toIntOrNull() ?: 0)
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        // Clear saved data when button clicked
        clearButton.setOnClickListener {
            clearSavedData()
        }
    }

    // Load saved data from SharedPreferences
    private fun loadSavedData() {
        val savedName = sharedPref.getString("Name", "") ?: ""
        val savedAge = sharedPref.getInt("Age", 0)

        nameEditText.setText(savedName)
        ageEditText.setText(savedAge.toString())
    }

    // Save data to SharedPreferences
    private fun saveData(name: String, age: Int) {
        val editor = sharedPref.edit()
        editor.putString("Name", name)
        editor.putInt("Age", age)
        editor.apply()
    }

    // Clear saved data and reset EditTexts
    private fun clearSavedData() {
        sharedPref.edit().clear().apply()
        nameEditText.setText("")
        ageEditText.setText("")
    }
}
