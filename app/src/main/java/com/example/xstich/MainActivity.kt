 package com.example.xstich

 import androidx.compose.ui.unit.sp
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.xstich.ui.theme.XStichTheme

import com.example.xstich.ui.theme.Cream
import com.example.xstich.ui.theme.DarkBrown
 import com.example.xstich.ui.theme.WarmWhite
 import com.example.xstich.ui.theme.Olive
 import com.example.xstich.ui.theme.DarkOlive
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
 import com.example.xstich.ui.theme.Lora
 import com.example.xstich.ui.theme.Nunito
 import androidx.compose.foundation.Image
 import androidx.compose.ui.res.painterResource
 import androidx.compose.ui.unit.dp
 import androidx.compose.ui.text.font.FontWeight
 import androidx.compose.foundation.layout.size
 import androidx.compose.foundation.layout.Column
 import androidx.compose.foundation.layout.Arrangement
 import androidx.compose.foundation.layout.width
 import androidx.compose.foundation.layout.padding
 import androidx.compose.ui.text.style.TextAlign

 import androidx.compose.runtime.LaunchedEffect
 import androidx.compose.runtime.mutableStateOf
 import androidx.compose.runtime.remember
 import androidx.compose.runtime.getValue
 import androidx.compose.runtime.setValue
 import kotlinx.coroutines.delay
import androidx.compose.foundation.layout.Row
 import androidx.compose.material.icons.Icons
 import androidx.compose.material.icons.outlined.Search
 import androidx.compose.material3.Icon
 import androidx.compose.material3.IconButton

 import androidx.compose.material3.Scaffold
 import androidx.compose.foundation.layout.fillMaxWidth

 import androidx.compose.material3.Card
 import androidx.compose.material3.CardDefaults
 import androidx.compose.foundation.shape.RoundedCornerShape

 import androidx.compose.foundation.layout.Box
 import androidx.compose.foundation.background

 import androidx.compose.foundation.layout.Spacer
 import androidx.compose.foundation.layout.height

 import androidx.compose.foundation.border

 import androidx.compose.foundation.Canvas
 import androidx.compose.ui.graphics.Path
 import androidx.compose.ui.graphics.drawscope.Stroke
 import androidx.compose.ui.graphics.StrokeCap
 import androidx.compose.ui.graphics.StrokeJoin

 import androidx.compose.material3.FloatingActionButton
 import androidx.compose.foundation.shape.CircleShape
 import androidx.compose.material.icons.filled.Add
 import androidx.compose.material.icons.filled.Home
 import androidx.compose.material.icons.outlined.Person
 import androidx.compose.ui.geometry.Offset
 import androidx.compose.foundation.layout.navigationBarsPadding
 import com.example.xstich.data.DatabaseProvider
 import com.example.xstich.data.ProjectDao
 import androidx.compose.runtime.collectAsState

 import com.example.xstich.ui.auth.AuthScreen
 import com.google.firebase.auth.FirebaseAuth

 import com.example.xstich.ui.project.CreateProjectScreen

 class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val database = DatabaseProvider.getDatabase(this)
        val projectDao = database.projectDao()
        setContent {
            XStichTheme {
                var showSplash by remember { mutableStateOf(true) }
                var isLoggedIn by remember {
                    mutableStateOf(FirebaseAuth.getInstance().currentUser != null)
                }
                LaunchedEffect(Unit) {
                    delay(2000)
                    showSplash = false
                }

                if (showSplash) {
                    SplashScreen()
                } else if (isLoggedIn) {
                    HomeScreen(projectDao)
                } else {
                    AuthScreen(
                        onAuthSuccess = {
                            isLoggedIn = true
                        }
                    )
                }
            }
        }
    }
}

 @Composable
 fun SplashScreen(){
     Surface(
         modifier = Modifier.fillMaxSize(),
         color = Cream
     ) {
         Column(
             modifier = Modifier.fillMaxSize(),
             horizontalAlignment = Alignment.CenterHorizontally,
             verticalArrangement = Arrangement.Center
         ){
             Image(
                 painter = painterResource(id = R.drawable.xstitch_logo),
                 contentDescription = "Логотип XStitch" ,
                 modifier = Modifier.size(width = 145.dp, height = 107.dp)
             )

             Text(
                 text = "XStitch",
                 color = DarkBrown,
                 fontSize = 64.sp,
                 fontFamily = Lora,
                 fontWeight = FontWeight.SemiBold
             )

             Text(
                 text = "Маленькие шаги к большим картинам",
                 color = DarkBrown,
                 fontSize = 20.sp,
                 fontFamily = Lora,
                 modifier = Modifier.width(293.dp),
                 textAlign = TextAlign.Center
             )
         }
     }
 }

 @Composable
 fun HomeScreen(projectDao: ProjectDao) {
     var showCreateProject by remember { mutableStateOf(false) }
     val userId = FirebaseAuth.getInstance().currentUser?.uid.orEmpty()
     val projects by projectDao.getAllProjects(userId).collectAsState(initial = emptyList())

     if (showCreateProject) {
         CreateProjectScreen(
             onBack = {
                 showCreateProject = false
             }
         )
         return
     }

     Scaffold(
         containerColor = Cream,
         floatingActionButton = {
             FloatingActionButton(
                 onClick = {
                     showCreateProject = true
                 },
                 modifier = Modifier.size(60.dp),
                 shape = CircleShape,
                 containerColor = Olive,
                 contentColor = WarmWhite
             ) {
                 Icon(
                     imageVector = Icons.Default.Add,
                     contentDescription = "Добавить проект",
                     modifier = Modifier.size(45.dp)
                 )
             }
         },
         bottomBar = {
             Surface(
                 modifier = Modifier
                     .fillMaxWidth(),
                 color = WarmWhite
             ) {
                 Row(
                     modifier = Modifier
                         .fillMaxWidth()
                         .navigationBarsPadding()
                         .padding(top = 19.dp, bottom = 0.dp),
                     horizontalArrangement = Arrangement.SpaceAround,
                     verticalAlignment = Alignment.CenterVertically
                 ) {
                     Column(
                         horizontalAlignment = Alignment.CenterHorizontally
                     ) {
                         Icon(
                             imageVector = Icons.Filled.Home,
                             contentDescription = "Проекты",
                             tint = Olive,
                             modifier = Modifier.size(30.dp)
                         )

                         Text(
                             text = "Проекты",
                             fontFamily = Nunito,
                             fontSize = 14.sp,
                             fontWeight = FontWeight.Bold,
                             color = Olive
                         )
                     }

                     Column(
                         horizontalAlignment = Alignment.CenterHorizontally
                     ) {
                         Canvas(
                             modifier = Modifier.size(30.dp)
                         ) {
                             val stroke = 3.dp.toPx()

                             val xPositions = listOf(3.dp, 9.dp, 15.dp, 21.dp)
                             val heights = listOf(7.dp, 12.dp, 18.dp, 24.dp)

                             xPositions.zip(heights).forEach { (x, height) ->
                                 drawLine(
                                     color = Olive,
                                     start = Offset(x.toPx(), 27.dp.toPx()),
                                     end = Offset(x.toPx(), (27.dp - height).toPx()),
                                     strokeWidth = stroke,
                                     cap = StrokeCap.Round
                                 )
                             }
                         }

                         Text(
                             text = "Статистика",
                             fontFamily = Nunito,
                             fontSize = 14.sp,
                             color = Olive
                         )
                     }

                     Column(
                         horizontalAlignment = Alignment.CenterHorizontally
                     ) {
                         Icon(
                             imageVector = Icons.Outlined.Person,
                             contentDescription = "Профиль",
                             tint = Olive,
                             modifier = Modifier.size(30.dp)
                         )

                         Text(
                             text = "Профиль",
                             fontFamily = Nunito,
                             fontSize = 14.sp,
                             color = Olive
                         )
                     }
                 }
             }
         }

     ) { innerPadding ->
         Column(
             modifier = Modifier
                 .padding(innerPadding)
                 .padding(
                     horizontal = 16.dp,
                     vertical = 24.dp
                 )
         ){
             Row(
                 modifier = Modifier.fillMaxWidth(),
                 verticalAlignment = Alignment.CenterVertically,
                 horizontalArrangement = Arrangement.SpaceBetween
             ) {
                 Text(
                     text = "XStich",
                     fontSize = 36.sp,
                     color = DarkBrown,
                     fontWeight = FontWeight.SemiBold,
                     fontFamily = Lora
                 )

                 IconButton(
                     onClick = {

                     }
                 ) {
                     Icon(
                         modifier = Modifier.size(34.dp),
                         imageVector = Icons.Outlined.Search,
                         contentDescription = "Поиск проектов",
                         tint = DarkBrown
                     )
                 }
             }
             if (projects.isEmpty()) {
                 Box(
                     modifier = Modifier
                         .fillMaxWidth()
                         .weight(1f),
                     contentAlignment = Alignment.Center
                 ) {
                     Text(
                         text = "Здесь пока нет проектов.\nДобавь свой первый проект!",
                         color = DarkBrown,
                         fontSize = 18.sp,
                         fontFamily = Lora,
                         textAlign = TextAlign.Center
                     )
                 }
             } else {
                 Text(
                     text = "У вас ${projects.size} проекта",
                     color = DarkBrown,
                     fontSize = 16.sp,
                     fontFamily = Nunito,
                     fontWeight = FontWeight.SemiBold,
                     modifier = Modifier.padding(
                         top = 16.dp,
                         bottom = 16.dp
                     )
                 )
                 Card(
                     modifier = Modifier
                         .fillMaxWidth()
                         .border(
                             width = 1.dp,
                             color = DarkOlive,
                             shape = RoundedCornerShape(16.dp)
                         ),
                     shape = RoundedCornerShape(16.dp),
                     colors = CardDefaults.cardColors(
                         containerColor = WarmWhite
                     )
                 ) {
                     Row(
                         modifier = Modifier.padding(12.dp),
                         verticalAlignment = Alignment.CenterVertically
                     ) {
                         Box(
                             modifier = Modifier
                                 .size(
                                     width = 88.dp,
                                     height = 96.dp
                                 )
                                 .background(
                                     color = Cream,
                                     shape = RoundedCornerShape(12.dp)
                                 ),
                             contentAlignment = Alignment.Center
                         ) {
                             Text(
                                 text = "Фото",
                                 color = DarkBrown,
                                 fontFamily = Nunito,
                                 fontSize = 12.sp
                             )
                         }

                         Column(
                             modifier = Modifier
                                 .padding(start = 12.dp)
                                 .height(96.dp),
                             verticalArrangement = Arrangement.SpaceBetween
                         ) {
                             Column(){
                                 Text(
                                     text = "Мурчащее лето",
                                     color = DarkBrown,
                                     fontFamily = Nunito,
                                     fontSize = 16.sp,
                                     fontWeight = FontWeight.SemiBold
                                 )
                                 Spacer(modifier = Modifier.height(4.dp))
                                 Text(
                                     text = "Старт: 13.06.2026",
                                     color = DarkBrown,
                                     fontFamily = Nunito,
                                     fontSize = 14.sp
                                 )
                             }


                             Spacer(
                                 modifier = Modifier.height(8.dp)
                             )

                             Text(
                                 text = "Вышито 2340 крестиков",
                                 color = DarkBrown,
                                 fontFamily = Nunito,
                                 fontSize = 14.sp
                             )
                         }
                         Spacer(modifier = Modifier.weight(1f))
                         Canvas(
                             modifier = Modifier.size(
                                 width = 7.dp,
                                 height = 14.dp
                             )
                         ) {
                             val stroke = 2.dp.toPx()

                             val path = Path().apply {
                                 moveTo(0f, 0f)
                                 lineTo(size.width, size.height / 2)
                                 lineTo(0f, size.height)
                             }

                             drawPath(
                                 path = path,
                                 color = Olive,
                                 style = Stroke(
                                     width = stroke,
                                     cap = StrokeCap.Round,
                                     join = StrokeJoin.Round
                                 )
                             )
                         }
                     }
                 }
             }
         }
     }
 }