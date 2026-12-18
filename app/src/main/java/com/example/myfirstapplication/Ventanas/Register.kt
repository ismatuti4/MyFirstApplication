package com.example.myfirstapplication

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.material3.IconButton
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.filled.Visibility


@Composable
fun Register() {

    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var nombreCompleto by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }

    Scaffold(modifier = Modifier
        .padding(15.dp)
    ) { innerPadding ->

        Column(modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding),
            verticalArrangement = Arrangement.Center
        ) {
            Row(modifier = Modifier
                .fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.apullum),
                    contentDescription = "Apulum Real State",
                    modifier = Modifier
                        .width(200.dp)
                        .height(200.dp),
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            //TextField Nombre y apellidos
            Row(modifier = Modifier
                .fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {

                TextField(modifier = Modifier.fillMaxWidth(),
                    value = nombreCompleto,
                    onValueChange = {nombreCompleto=it},
                    label = {Text("Nombre y Apellidos")}
                )
            }

            Spacer(modifier = Modifier.height(20.dp))


            //TextField Usuario
            Row(modifier = Modifier
                .fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {

                TextField(modifier = Modifier.fillMaxWidth(),
                    value = username,
                    onValueChange = {username = it},
                    label = {
                        Row(modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = "Usuario"
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text("Usuario")
                        }
                    }
                )
            }

            Spacer(modifier = Modifier.height(30.dp))

            //TextField Correo
            Row(modifier = Modifier
                .fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {

                TextField(modifier = Modifier.fillMaxWidth(),
                    value = correo,
                    onValueChange = {correo = it},
                    label = {
                        Row(modifier = Modifier.fillMaxWidth()) {
                            Icon(
                                imageVector = Icons.Default.Email,
                                contentDescription = "Email"
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text("Correo")
                        }
                    }
                )
            }

            Spacer(modifier = Modifier.height(30.dp))

            //TextField Contraseña
            Row(modifier = Modifier
                .fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {

                TextField(modifier = Modifier.fillMaxWidth(),
                    value = password,
                    onValueChange = { password = it},
                    label = {
                        Row(modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = "Contraseña"
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text("Contraseña")
                        }
                    },
                    visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),

                    trailingIcon = {
                        val image = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff
                        IconButton(onClick = { passwordVisible = !passwordVisible }) {
                            Icon(imageVector = image, contentDescription = null)
                        }
                    }
                )
            }

            Spacer(modifier = Modifier.height(30.dp))

            //TextField confirmar Contraseña
            Row(modifier = Modifier
                .fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {

                TextField(modifier = Modifier.fillMaxWidth(),
                    value = password,
                    onValueChange = { password = it},
                    label = {
                        Row(modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = "Confirmar contraseña"
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text("Confirmar contraseña")
                        }
                    },
                    visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),

                    trailingIcon = {
                        val image = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff
                        IconButton(onClick = { passwordVisible = !passwordVisible }) {
                            Icon(imageVector = image, contentDescription = null)
                        }
                    }
                )
            }

            Spacer(modifier = Modifier.height(30.dp))

            //Boton entrar
            Row( modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Button(modifier = Modifier,
                    onClick = {},
                    colors = ButtonColors(
                        containerColor = Color(0xFFFFA500),
                        contentColor = Color.White,
                        disabledContentColor = Color.Gray,
                        disabledContainerColor = Color.Black
                    )
                ) {
                    Text("Registrarme")
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Row( modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                TextButton(
                    onClick = {}
                ) {
                    Text(text = "¿Ya tienes cuenta?, Inicia sesión aqui",
                        fontSize = 12.sp)
                }
            }
        }
    }

}

@Preview(showBackground = true)
@Composable
fun RegisterPreview() {
    Register()
}
