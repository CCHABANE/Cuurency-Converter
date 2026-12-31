//    package com.example.myapplication
//    import android.os.Bundle
//    import android.util.Log
//    import android.widget.ArrayAdapter
//    import android.widget.AutoCompleteTextView
//    import android.widget.Button
//    import android.widget.Toast
//    import androidx.activity.enableEdgeToEdge
//    import androidx.appcompat.app.AppCompatActivity
//    import androidx.core.view.ViewCompat
//    import androidx.core.view.WindowInsetsCompat
//    import com.google.android.material.textfield.TextInputEditText
//
//    class MainActivity : AppCompatActivity() {
//
//        private val USA = "American Dollar"
//        private val EGY = "Egyptian Pound"
//        private val AED = "AED"
//        private val GBP = "GBP"
//        override fun onCreate(savedInstanceState: Bundle?) {
//            super.onCreate(savedInstanceState)
//            setContentView(R.layout.activity_main)
//            val x : Button = findViewById(R.id.button)
//            val y : TextInputEditText = findViewById(R.id.amountt)
//            val z : TextInputEditText = findViewById(R.id.Resultt)
//    val countriesList = listOf(USA,EGY,AED,GBP)
//            val adapter = ArrayAdapter(this,R.layout.dropdownlist,countriesList)
//                    val toDropDownMenu : AutoCompleteTextView = findViewById(R.id.toField)
//            toDropDownMenu.setAdapter(adapter)
//            findViewById<AutoCompleteTextView>(R.id.FromField).setAdapter(adapter)
//
//            x.setOnClickListener{
//                val amount = y.text.toString().toDouble()
//                val selectedCurrency = toDropDownMenu.text.toString()
//                var result = when(selectedCurrency){
//                    EGY -> amount * 15.73
//                    AED -> amount * 3.67
//                    GBP -> amount * 0.74
//                    else -> amount
//                }
//
//                z.setText(result.toString())
//            }
//        }
//    }