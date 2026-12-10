package com.example.xstich.ui.project

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.xstich.ui.theme.*
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.foundation.clickable

@Composable
fun CreateProjectScreen(
    onBack: () -> Unit
) {
    var projectName by remember { mutableStateOf("") }
    var authorName by remember { mutableStateOf("") }
    var startDate by remember { mutableStateOf("") }
    var showDatePicker by remember { mutableStateOf(false) }
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Cream,
        shape = RoundedCornerShape(32.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 32.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Назад",
                        tint = DarkBrown
                    )
                }

                Text(
                    text = "Создание проекта",
                    color = DarkBrown,
                    fontSize = 22.sp,
                    fontFamily = Lora,
                    fontWeight = FontWeight.SemiBold
                )

            }
            Spacer(modifier = Modifier.height(32.dp))

            Box(
                modifier = Modifier
                    .size(130.dp)
                    .align(Alignment.CenterHorizontally),
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    shape = RoundedCornerShape(20.dp),
                    color = WarmWhite
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.AddAPhoto,
                            contentDescription = "Добавить фотографию",
                            tint = Olive,
                            modifier = Modifier.size(36.dp)
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Добавить фото",
                            color = DarkBrown,
                            fontFamily = Nunito,
                            fontSize = 12.sp
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "Название проекта",
                color = DarkBrown,
                fontFamily = Nunito,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = projectName,
                onValueChange = { projectName = it },
                placeholder = {
                    Text(
                        text = "Например, Мурчащее лето",
                        color = DarkBrown.copy(alpha = 0.5f),
                        fontFamily = Nunito
                    )
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = DarkBrown,
                    unfocusedTextColor = DarkBrown,
                    focusedBorderColor = Olive,
                    unfocusedBorderColor = DarkBrown.copy(alpha = 0.3f),
                    cursorColor = Olive,
                    focusedContainerColor = WarmWhite,
                    unfocusedContainerColor = WarmWhite
                )
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Автор схемы",
                color = DarkBrown,
                fontFamily = Nunito,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = authorName,
                onValueChange = { authorName = it },
                placeholder = {
                    Text(
                        text = "Имя автора схемы",
                        color = DarkBrown.copy(alpha = 0.5f),
                        fontFamily = Nunito
                    )
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = DarkBrown,
                    unfocusedTextColor = DarkBrown,
                    focusedBorderColor = Olive,
                    unfocusedBorderColor = DarkBrown.copy(alpha = 0.3f),
                    cursorColor = Olive,
                    focusedContainerColor = WarmWhite,
                    unfocusedContainerColor = WarmWhite
                )
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Дата начала",
                color = DarkBrown,
                fontFamily = Nunito,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = startDate,
                onValueChange = {},
                modifier = Modifier.fillMaxWidth(),
                readOnly = true,
                placeholder = {
                    Text(
                        text = "Выберите дату",
                        color = DarkBrown.copy(alpha = 0.5f),
                        fontFamily = Nunito
                    )
                },
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Default.CalendarMonth,
                        contentDescription = "Выбрать дату",
                        tint = Olive
                    )
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = DarkBrown,
                    unfocusedTextColor = DarkBrown,
                    focusedBorderColor = Olive,
                    unfocusedBorderColor = DarkBrown.copy(alpha = 0.3f),
                    focusedContainerColor = WarmWhite,
                    unfocusedContainerColor = WarmWhite
                )
            )
            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {
                    // пока ничего не делаем
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Olive,
                    contentColor = WarmWhite
                )
            ) {
                Text(
                    text = "Создать проект",
                    fontFamily = Nunito,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
        if (showDatePicker) {
            val datePickerState = rememberDatePickerState()

            DatePickerDialog(
                onDismissRequest = {
                    showDatePicker = false
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            datePickerState.selectedDateMillis?.let {
                                val date = java.text.SimpleDateFormat(
                                    "dd.MM.yyyy",
                                    java.util.Locale.getDefault()
                                ).format(java.util.Date(it))

                                startDate = date
                            }

                            showDatePicker = false
                        }
                    ) {
                        Text("Выбрать", color = Olive)
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = {
                            showDatePicker = false
                        }
                    ) {
                        Text("Отмена", color = DarkBrown)
                    }
                }
            ) {
                DatePicker(
                    state = datePickerState,
                    colors = DatePickerDefaults.colors(
                        selectedDayContainerColor = Olive,
                        todayDateBorderColor = Olive,
                        selectedDayContentColor = WarmWhite
                    )
                )
            }
        }
    }
}