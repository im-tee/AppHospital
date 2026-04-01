package com.example.hospitalmanagementsystem.ui.theme.screens.register

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.hospitalmanagementsystem.R
import androidx.navigation.compose.rememberNavController
import androidx.compose.foundation.shape.RoundedCornerShape

    @Composable
    fun RegisterScreen(navController: NavController){

        var name by remember { mutableStateOf("") }
        var email by remember { mutableStateOf("") }
        var password by remember {mutableStateOf("")}
        var confirmpassword by remember {mutableStateOf("")}

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .background(
                    brush = Brush.verticalGradient(colors = listOf(
                        Color(0xFFEEF2FF),
                        Color(0xFFE0F7FA),
                        Color(0xFFFFFFF)
                    ))
                ),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ){
            Image(painter = painterResource(id = R.drawable.waah),
                contentDescription = "Logo",
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape)
                    .border(3.dp, Color(0xFFEE3F2DFD), CircleShape)
                    .shadow(12.dp, CircleShape)
            )
            Spacer(modifier = Modifier.size(12.dp))

            Text( text = "Register Here",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1A1A1A))
            Text ( text = "Register to Continue",
                fontSize = 14.sp,
                color = Color.Gray)
            Spacer(modifier = Modifier.size(20.dp))

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Name") },
                placeholder = { Text("Enter your name") },
                leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
            )

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                placeholder = { Text("Enter your Email") },
                leadingIcon = { Icon(Icons.Default.Email, contentDescription = null) },
                modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)
            )
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = {Text("Password")},
                placeholder = {Text("Enter Password")},
                leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null)},
                modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)
            )
            OutlinedTextField(
                value = confirmpassword,
                onValueChange = { confirmpassword = it },
                label = {Text("Confirm Password")},
                placeholder = {Text("re-enter Password")},
                leadingIcon = {Icon( Icons.Default.Check, contentDescription = null )},
                modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)
            )

            Spacer(modifier = Modifier.size(16.dp))

            Button(
                onClick = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(14.dp)
            ){
                Text("Create Account",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold)
            }
            Spacer(modifier = Modifier.size(14.dp))

            Row (verticalAlignment = Alignment.CenterVertically){
                Text(text = "Already Registered?", color = Color.Gray)
                Spacer(modifier = Modifier.width(6.dp))
                Text(text = "Login Here", color = Color.Blue)
            }
        }
    }

    @Preview(showBackground = true, showSystemUi = true)
    @Composable
    fun RegisterScreenPreview(){
        RegisterScreen(rememberNavController())
    }
