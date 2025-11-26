package com.example.activityexamples

import android.app.Activity
import android.app.SearchManager
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.ContextMenu
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.PopupMenu
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViewById<Button>(R.id.button_open).setOnClickListener {
            val intent = Intent(this, SecondActivity::class.java)
            intent.putExtra("param1", 123)
            intent.putExtra("param2", 3.14)
            intent.putExtra("param3", "value3")
            startActivity(intent)
        }

        val textView = findViewById<TextView>(R.id.text_view)
        registerForContextMenu(textView)

        val laucher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
            if (it.resultCode == Activity.RESULT_OK) {
                textView.text = "Result: ${it.data?.getIntExtra("result", 0)}"
            } else {
                textView.text = "Result: Cancelled"
            }
        }

        findViewById<Button>(R.id.button_calc).setOnClickListener {
            val value1 = findViewById<EditText>(R.id.edit1).text.toString()
            val value2 = findViewById<EditText>(R.id.edit2).text.toString()

            val intent = Intent(this, CalcActivity::class.java)
            intent.putExtra("param1", value1)
            intent.putExtra("param2", value2)
            laucher.launch(intent)
        }

        findViewById<Button>(R.id.button_implicit_intent).setOnClickListener {
//            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://hust.edu.vn"))
//            startActivity(intent)

//            val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:0987654321"))
//            intent.putExtra("sms_body", "Hello")
//            startActivity(intent)

//            val intent = Intent(Intent.ACTION_WEB_SEARCH)
//            intent.putExtra(SearchManager.QUERY, "Bach khoa")
//            startActivity(intent)

//            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:0937808435"))
//            startActivity(intent)

//            val intent = Intent(Intent.ACTION_CALL, Uri.parse("tel:0937808435"))
//            startActivity(intent)

//            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=Bach+Khoa"))
//            startActivity(intent)

            val intent = Intent(Intent.ACTION_SEND)
            intent.type = "text/plain"
            intent.putExtra(Intent.EXTRA_EMAIL, arrayOf("s1@hust.edu.vn"))
            intent.putExtra(Intent.EXTRA_SUBJECT, "Tieu de")
            intent.putExtra(Intent.EXTRA_TEXT, "Noi dung")
            startActivity(intent)
        }

        supportActionBar?.title = "Hello"
        supportActionBar?.setIcon(R.drawable.ic_android_black_24dp)
        supportActionBar?.setDisplayUseLogoEnabled(true)

        findViewById<Button>(R.id.button_popup).setOnClickListener {
            val popupMenu = PopupMenu(this, it)
            popupMenu.inflate(R.menu.main_menu)
            popupMenu.setOnMenuItemClickListener(object: PopupMenu.OnMenuItemClickListener {
                override fun onMenuItemClick(item: MenuItem?): Boolean {
                    when (item?.itemId) {
                        R.id.action_1 -> { Log.v("TEST", "Action 1") }
                        R.id.action_2 -> { Log.v("TEST", "Action 2") }
                        R.id.action_3 -> { Log.v("TEST", "Action 3") }
                        R.id.action_4 -> { Log.v("TEST", "Action 4") }
                    }
                    return true
                }
            })
            popupMenu.show()
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.action_1 -> { Log.v("TEST", "Action 1") }
            R.id.action_2 -> { Log.v("TEST", "Action 2") }
            R.id.action_3 -> { Log.v("TEST", "Action 3") }
            R.id.action_4 -> { Log.v("TEST", "Action 4") }
        }
        return super.onOptionsItemSelected(item)
    }

    override fun onCreateContextMenu(menu: ContextMenu?, v: View?, menuInfo: ContextMenu.ContextMenuInfo?) {
        menuInflater.inflate(R.menu.main_menu, menu)
        super.onCreateContextMenu(menu, v, menuInfo)
    }

    override fun onContextItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.action_1 -> { Log.v("TEST", "Action 1") }
            R.id.action_2 -> { Log.v("TEST", "Action 2") }
            R.id.action_3 -> { Log.v("TEST", "Action 3") }
            R.id.action_4 -> { Log.v("TEST", "Action 4") }
        }
        return super.onContextItemSelected(item)
    }
}