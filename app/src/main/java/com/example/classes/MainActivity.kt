package com.example.classes

import android.os.Bundle
import android.provider.ContactsContract
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {


    //declaring
    private lateinit var tvResults: TextView
    private lateinit var edtName: EditText
    private lateinit var edtPhone: EditText
    private lateinit var edtEmail: EditText
    private lateinit var btnClearInput: Button
    private lateinit var btnSaveContact: Button


    //List
    //This list will store multiple contact objects (not just one)
    private val contactlist = mutableListOf<Contact>()




    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        //Typecasting
        tvResults = findViewById(R.id.tvResults)
        edtName = findViewById(R.id.edtName)
        edtPhone = findViewById(R.id.edtPhone)
        edtEmail = findViewById(R.id.edtEmail)
        btnClearInput = findViewById(R.id.btnClearInput)
        btnSaveContact = findViewById(R.id.btnSave)


        //button to save the contact
        btnSaveContact.setOnClickListener {

            //get the user input and convert it to string
            val name = edtName.text.toString()
            val phone = edtPhone.text.toString()
            val email = edtEmail.text.toString()

            //validation
            //check if any field is empty
            if (name.isEmpty() || phone.isEmpty() || email.isEmpty()){
                tvResults.text = "Please fill in all the fields"
                return@setOnClickListener //stop execution if validation fails
            }


            //Create an object
            //create a contact object using the data class
            val contact = Contact(name, phone, email)

            //add object to the list
            //store the contact in the list
            contactlist.add(contact)


            //display all the contacts
            //create a function to display all the contacts
            displayContacts()
        }


        btnClearInput.setOnClickListener {
            clearInputs()
        }



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }



    private fun displayContacts(){

        var output = "" //string to build the display text

        //loop through all contacts in the list
        for (contact in contactlist){


            //add each contacts details to the output string
            output += "Name: ${contact.name}\n"
            output += "Phone: ${contact.phoneNumber}\n"
            output += "Email: ${contact.email}\n"
        }

        tvResults.text = output

    }

    private fun clearInputs(){

        //clear all edit text fields
        edtName.text.clear()
        edtEmail.text.clear()
        edtPhone.text.clear()


    }

}