package kh.com.sela.it.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import kh.com.sela.it.R
import kh.com.sela.it.conponents.Card
import kh.com.sela.it.model.CardObject

val cardObjects = listOf(
    CardObject(
        label = "Premier Account",
        icon = Icons.Default.Person,
        primaryColor = Color(0xFF6200EE),
        secondaryColor = Color(0xFF3700B3)
    ),
    CardObject(
        label = "Chumnounh Account",
        icon = Icons.Filled.Star,
        primaryColor = Color(0xFF018786),
        secondaryColor = Color(0xFF016B65)
    )
)



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Screen(){
    Scaffold(

       // containerColor = colorResource(id = R.color.greenBackground)
         topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(colorResource(R.color.greenBackground)),
                title = {Text("Account Opening", color = Color.White)},
                actions = {},

                navigationIcon = {IconButton(onClick = {

                }) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack,contentDescription = null, tint = Color.White)
                }})

        },


    ) {paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .background(colorResource(R.color.greenBackground)),

        ) {
            Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                Text("Open your account easily in minutes. Explore our", fontSize = 15.sp,color = Color.White)
                Text("account options.", fontSize = 15.sp, color = Color.White)
            }
            Spacer(modifier = Modifier.height(20.dp))
            Box(

                modifier = Modifier

                    .background(color = Color.White, shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp))
                    .fillMaxWidth()
                    .fillMaxHeight()


            ){
                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier

                    .verticalScroll(state = rememberScrollState())
                    .padding(16.dp)) {
                    Text("Current And Savings", fontSize = 20.sp, fontWeight = FontWeight.Bold)

                    for (i in cardObjects){
                        Card(
                            label = i.label,
                            icon = i.icon,
                            primaryColor = i.primaryColor,
                            secondaryColor = i.secondaryColor
                        )
                    }




                    Text("Term Deposit", fontSize = 20.sp, fontWeight = FontWeight.Bold)

                    for (i in cardObjects){
                        Card(
                            label = i.label,
                            icon = i.icon,
                            primaryColor = i.primaryColor,
                            secondaryColor = i.secondaryColor
                        )
                    }

                }

                
            }
        }
    }
}
@Composable
@Preview(showBackground = true)
fun ShowPreview(){
    Screen()
}