package com.example.androidshakeexample

import android.os.Bundle
import com.google.android.material.snackbar.Snackbar
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import android.view.Menu
import android.view.MenuItem
import com.example.androidshakeexample.databinding.ActivityMainBinding
import io.sentry.Sentry
import io.sentry.UserFeedback
import android.app.AlertDialog
import android.widget.EditText
import android.widget.LinearLayout

class MainActivity : AppCompatActivity() {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityMainBinding
    private lateinit var shakeDetector: ShakeDetector
    private var feedbackDialog: AlertDialog? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        val navController = findNavController(R.id.nav_host_fragment_content_main)
        appBarConfiguration = AppBarConfiguration(navController.graph)
        setupActionBarWithNavController(navController, appBarConfiguration)

        binding.fab.setOnClickListener { view ->
            Snackbar.make(view, "Replace with your own action", Snackbar.LENGTH_LONG)
                .setAction("Action", null)
                .setAnchorView(R.id.fab).show()
        }

        // Initialize shake detector
        shakeDetector = ShakeDetector(this) {
            showSentryUserFeedback()
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        // Inflate the menu; this adds items to the action bar if it is present.
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        return when (item.itemId) {
            R.id.action_settings -> true
            else -> super.onOptionsItemSelected(item)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        val navController = findNavController(R.id.nav_host_fragment_content_main)
        return navController.navigateUp(appBarConfiguration)
                || super.onSupportNavigateUp()
    }

    override fun onResume() {
        super.onResume()
        shakeDetector.start()
    }

    override fun onPause() {
        super.onPause()
        shakeDetector.stop()
    }

    private fun showSentryUserFeedback() {
        // Prevent multiple dialogs from opening
        if (feedbackDialog?.isShowing == true) {
            return
        }

        // Capture an event to associate with the feedback
        val eventId = Sentry.captureMessage("User triggered feedback via shake")

        // Create a dialog to collect user feedback
        val dialogView = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(50, 40, 50, 10)
        }

        val nameInput = EditText(this).apply {
            hint = "Your name (optional)"
        }

        val emailInput = EditText(this).apply {
            hint = "Your email (optional)"
            inputType = android.text.InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS
        }

        val commentsInput = EditText(this).apply {
            hint = "What happened?"
            minLines = 3
            maxLines = 5
        }

        dialogView.addView(nameInput)
        dialogView.addView(emailInput)
        dialogView.addView(commentsInput)

        feedbackDialog = AlertDialog.Builder(this)
            .setTitle("Send Feedback")
            .setMessage("Help us improve by sharing what happened")
            .setView(dialogView)
            .setPositiveButton("Send") { dialog, _ ->
                val userFeedback = UserFeedback(eventId).apply {
                    name = nameInput.text.toString().ifBlank { "Anonymous" }
                    email = emailInput.text.toString().ifBlank { "unknown@example.com" }
                    comments = commentsInput.text.toString()
                }

                Sentry.captureUserFeedback(userFeedback)

                Snackbar.make(
                    binding.root,
                    "Thank you for your feedback!",
                    Snackbar.LENGTH_LONG
                ).show()

                dialog.dismiss()
            }
            .setNegativeButton("Cancel") { dialog, _ ->
                dialog.dismiss()
            }
            .setOnDismissListener {
                feedbackDialog = null
            }
            .show()
    }
}