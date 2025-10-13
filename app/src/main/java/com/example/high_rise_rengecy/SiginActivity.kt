package com.example.high_rise_rengecy

import android.os.Bundle
import android.content.Intent
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.credentials.GetCredentialResponse
import androidx.credentials.exceptions.GetCredentialException
import androidx.lifecycle.lifecycleScope
import com.example.high_rise_rengecy.databinding.ActivitySiginBinding
import com.example.high_rise_rengecy.model.UserModel
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.auth
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.database
import kotlinx.coroutines.launch

class SiginActivity : AppCompatActivity() {

    private lateinit var email: String
    private lateinit var password: String
    private lateinit var username: String
    private lateinit var auth: FirebaseAuth
    private lateinit var database: DatabaseReference
    private lateinit var credentialManager: CredentialManager

    private val binding: ActivitySiginBinding by lazy {
        ActivitySiginBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        auth = Firebase.auth
        database = Firebase.database.reference
        credentialManager = CredentialManager.create(this)

        binding.createAccountBtn.setOnClickListener {
            username = binding.editName.text.toString()
            email = binding.editEmailAddress.text.toString().trim()
            password = binding.editPassword.text.toString().trim()

            if (email.isEmpty() || password.isBlank() || username.isBlank()) {
                Toast.makeText(this, "Please fill the details", Toast.LENGTH_SHORT).show()
            } else {
                createAccount(email, password)
            }
        }

        binding.logbutton.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }

        binding.googleBtn.setOnClickListener {
            signInWithGoogle()
        }
    }

    private fun signInWithGoogle() {
        val googleIdOption = GetGoogleIdOption.Builder()
            .setFilterByAuthorizedAccounts(false)
            .setServerClientId(getString(R.string.default_web_client_id))
            .build()

        val request = GetCredentialRequest.Builder()
            .addCredentialOption(googleIdOption)
            .build()

        lifecycleScope.launch {
            try {
                val result = credentialManager.getCredential(
                    request = request,
                    context = this@SiginActivity,
                )
                handleSignIn(result)
            } catch (e: GetCredentialException) {
                Log.e("GoogleSignIn", "Error getting credential", e)
                Toast.makeText(
                    this@SiginActivity,
                    "Google Sign-In failed: ${e.message}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun handleSignIn(result: GetCredentialResponse) {
        when (val credential = result.credential) {
            is CustomCredential -> {
                if (credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL) {
                    try {
                        val googleIdTokenCredential = GoogleIdTokenCredential.createFrom(credential.data)
                        val idToken = googleIdTokenCredential.idToken

                        val firebaseCredential = GoogleAuthProvider.getCredential(idToken, null)
                        auth.signInWithCredential(firebaseCredential).addOnCompleteListener { task ->
                            if (task.isSuccessful) {
                                Toast.makeText(this, "Successfully signed in with Google", Toast.LENGTH_SHORT).show()
                                // Save user data for Google sign-in
                                saveGoogleUserData(googleIdTokenCredential)
                                startActivity(Intent(this, MainActivity::class.java))
                                finish()
                            } else {
                                Toast.makeText(this, "Sign in failed", Toast.LENGTH_SHORT).show()
                                Log.e("GoogleSignIn", "Firebase auth failed", task.exception)
                            }
                        }
                    } catch (e: Exception) {
                        Log.e("GoogleSignIn", "Error parsing credential", e)
                        Toast.makeText(this, "Sign in failed", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Log.e("GoogleSignIn", "Unexpected credential type")
                }
            }
            else -> {
                Log.e("GoogleSignIn", "Unexpected credential type")
            }
        }
    }

    private fun createAccount(email: String, password: String) {
        auth.createUserWithEmailAndPassword(email, password).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                Toast.makeText(this, "Account Created", Toast.LENGTH_SHORT).show()
                saveUserData()
                startActivity(Intent(this, LoginActivity::class.java))
                finish()
            } else {
                Toast.makeText(this, "Account Creation Failed", Toast.LENGTH_SHORT).show()
                Log.d("Account", "createAccount:Failure", task.exception)
            }
        }
    }

    private fun saveUserData() {
        username = binding.editName.text.toString()
        email = binding.editEmailAddress.text.toString().trim()
        password = binding.editPassword.text.toString().trim()

        val user = UserModel(username, email, password)
        val userId = FirebaseAuth.getInstance().currentUser!!.uid
        database.child("user").child(userId).setValue(user)
            .addOnSuccessListener {
                Log.d("Database", "User data saved successfully")
            }
            .addOnFailureListener { e ->
                Log.e("Database", "Failed to save user data", e)
            }
    }

    private fun saveGoogleUserData(googleIdTokenCredential: GoogleIdTokenCredential) {
        val username = googleIdTokenCredential.displayName ?: "Google User"
        val email = googleIdTokenCredential.id // This is the email
        val password = "" // No password for Google sign-in

        val user = UserModel(username, email, password)
        val userId = FirebaseAuth.getInstance().currentUser!!.uid
        database.child("user").child(userId).setValue(user)
            .addOnSuccessListener {
                Log.d("Database", "Google user data saved successfully")
            }
            .addOnFailureListener { e ->
                Log.e("Database", "Failed to save Google user data", e)
            }
    }
}