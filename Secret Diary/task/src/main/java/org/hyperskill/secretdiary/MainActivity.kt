package org.hyperskill.secretdiary

import android.os.Bundle
import android.widget.Toast
import android.widget.Toast.LENGTH_SHORT
import androidx.appcompat.app.AppCompatActivity
import kotlinx.datetime.Clock
import org.hyperskill.secretdiary.databinding.ActivityMainBinding
import java.text.SimpleDateFormat
import java.util.Locale
import android.app.AlertDialog

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setListeners()
        /*
            Tests for android can not guarantee the correctness of solutions that make use of
            mutation on "static" variables to keep state. You should avoid using those.
            Consider "static" as being anything on kotlin that is transpiled to java
            into a static variable. That includes global variables and variables inside
            singletons declared with keyword object, including companion object.
            This limitation is related to the use of JUnit on tests. JUnit re-instantiate all
            instance variable for each test method, but it does not re-instantiate static variables.
            The use of static variable to hold state can lead to state from one test to spill over
            to another test and cause unexpected results.
            Using mutation on static variables to keep state
            is considered a bad practice anyway and no measure
            attempting to give support to that pattern will be made.
         */
    }

    private fun setListeners() {
        val notes = mutableListOf<String>()
        binding.btnUndo.setOnClickListener { undoSavedNote(notes) }
        binding.btnSave.setOnClickListener { saveNotes(notes) }
    }

    private fun saveNotes(notes: MutableList<String>) {
        val currentDate = getCurrentDate()
        val inputText = binding.etNewWriting.text

        if (inputText.isEmpty() || inputText.isBlank()) {
            Toast.makeText(this, "Empty or blank input cannot be saved", LENGTH_SHORT).show()
        } else {
            notes.add("$currentDate\n$inputText")
            binding.tvDiary.text = notes.reversed().joinToString(separator = "\n\n")
        }
        inputText.clear()
    }

    private fun undoSavedNote(notes: MutableList<String>) {
        val undoDialog = AlertDialog.Builder(this)
            .setTitle("Remove last note")
            .setMessage("Do you really want to remove the last writing? This operation cannot be undone!")
            .setPositiveButton("Yes") { _, _ ->
                if (notes.isNotEmpty()) {
                    notes.removeAt(notes.size - 1)
                    binding.tvDiary.text = notes.reversed().joinToString(separator = "\n\n")
                }
            }
            .setNegativeButton("No") { _, _ -> }

        undoDialog.show()
    }

    private fun getCurrentDate(): String {
        val now = Clock.System.now()
        val simpleDateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
        return simpleDateFormat.format(now.toEpochMilliseconds())
    }
}