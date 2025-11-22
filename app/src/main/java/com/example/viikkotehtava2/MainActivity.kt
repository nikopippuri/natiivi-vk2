package com.example.viikkotehtava2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.viikkotehtava2.ui.theme.Viikkotehtava2Theme
import kotlinx.coroutines.sync.Mutex

class MainActivity : ComponentActivity() {




    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Viikkotehtava2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                LoginScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun LoginScreen(modifier: Modifier = Modifier) {

    val email = rememberSaveable { mutableStateOf("") }
    val password = rememberSaveable { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            //border()
            .border(2.dp, androidx.compose.ui.graphics.Color.Red)
            .padding(24.dp), // <- lisää reunoille tilaa
        horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally

    ) {

        Text(
            modifier = Modifier.border(2.dp, androidx.compose.ui.graphics.Color.Red),
            text = "Login",
            color = MaterialTheme.colorScheme.primary,
            fontSize = 32.sp
            //text colour to primary
            //color = MaterialTheme.colorScheme.primary
            //color = MaterialTheme.colorScheme.onPrimary



        )

        Spacer(
            modifier = Modifier
                .padding(24.dp)


        )



        OutlinedTextField(
            value = email.value,
            onValueChange = { email.value = it },
            label = { Text("Email") },
            modifier = Modifier
                .fillMaxWidth(),
            trailingIcon = {
                Icon(
                    imageVector = Icons.Filled.Email,
                    contentDescription = "Email icon"
                )},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),


        )

        OutlinedTextField(
            value = password.value,
            onValueChange = { password.value = it },
            label = { Text("Password") },
            modifier = Modifier
                .fillMaxWidth(),
            trailingIcon = {
                Icon(
                    imageVector = Icons.Filled.Lock,
                    contentDescription = "Lock icon"
                )},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            visualTransformation = PasswordVisualTransformation()
                    //password not visible

        )

        Button(
            onClick = { /*TODO*/ },
            modifier = Modifier
                .padding(top = 24.dp)
                .fillMaxWidth()
        ) {
            Text("Submit")
        }

        // just for info show email ja password

        // more space between text and button

        Spacer(
            modifier = Modifier
                .padding(24.dp)
        )


        Text(
            text = "Email: ${email.value}\nPassword: ${password.value}",
            textAlign = TextAlign.Center,
        )


    }
}




