package com.example.asynctaskdemo

import android.os.AsyncTask
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var editText: EditText
    private lateinit var button: Button
    private lateinit var progressBar: ProgressBar
    private lateinit var textView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editText = findViewById(R.id.editText_url)
        button = findViewById(R.id.button_download)
        progressBar = findViewById(R.id.progressBar)
        textView = findViewById(R.id.textView_result)

        button.setOnClickListener {
            val url = editText.text.toString()
            DownloadTask().execute(url)
        }
    }

    inner class DownloadTask : AsyncTask<String, Void, String>() {

        override fun onPreExecute() {
            progressBar.visibility = View.VISIBLE
            textView.text = "Downloading..."
        }

        override fun doInBackground(vararg urls: String): String {
            try {
                Thread.sleep(3000)
            } catch (e: InterruptedException) {
                e.printStackTrace()
            }
            return "Downloaded content from: ${urls[0]}"
        }

        override fun onPostExecute(result: String) {
            progressBar.visibility = View.INVISIBLE
            textView.text = result
        }
    }
}