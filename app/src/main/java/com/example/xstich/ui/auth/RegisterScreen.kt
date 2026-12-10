
package com.example.xstich.ui.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.xstich.R
import com.example.xstich.ui.theme.*

@Composable
fun RegisterScreen(
    onRegister: (String, String, (Boolean, String?) -> Unit) -> Unit,
    onOpenLogin: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var message by remember { mutableStateOf<String?>(null) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Cream
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.xstitch_logo),
                contentDescription = "Логотип XStitch",
                modifier = Modifier.size(76.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Создать аккаунт",
                color = DarkBrown,
                fontSize = 30.sp,
                fontFamily = Lora,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Твоя творческая история начинается здесь",
                color = DarkBrown.copy(alpha = 0.7f),
                fontSize = 15.sp,
                fontFamily = Nunito,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(32.dp))

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Электронная почта") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = authFieldColors()
            )

            Spacer(modifier = Modifier.height(14.dp))

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Пароль") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = authFieldColors()
            )

            Spacer(modifier = Modifier.height(14.dp))

            OutlinedTextField(
                value = confirmPassword,
                onValueChange = { confirmPassword = it },
                label = { Text("Повторите пароль") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = authFieldColors()
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    if (password != confirmPassword) {
                        message = "Пароли не совпадают"
                    } else {
                        onRegister(email.trim(), password) { success, error ->
                            message = if (success) {
                                "Аккаунт успешно создан!"
                            } else {
                                error ?: "Не удалось создать аккаунт"
                            }
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Olive,
                    contentColor = WarmWhite
                )
            ) {
                Text(
                    text = "Зарегистрироваться",
                    fontFamily = Nunito,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            message?.let {
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = it,
                    color = DarkBrown,
                    fontFamily = Nunito,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            TextButton(onClick = onOpenLogin) {
                Text(
                    text = "Уже есть аккаунт? Войти",
                    color = Olive,
                    fontFamily = Nunito,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
fun authFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedTextColor = DarkBrown,
    unfocusedTextColor = DarkBrown,
    focusedBorderColor = Olive,
    unfocusedBorderColor = DarkBrown.copy(alpha = 0.3f),
    focusedLabelColor = Olive,
    unfocusedLabelColor = DarkBrown.copy(alpha = 0.65f),
    cursorColor = Olive,
    focusedContainerColor = WarmWhite,
    unfocusedContainerColor = WarmWhite
)
