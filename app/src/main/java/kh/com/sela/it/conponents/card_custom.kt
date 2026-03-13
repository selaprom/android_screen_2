package kh.com.sela.it.conponents

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kh.com.sela.it.R

@Composable
fun Card(
     label: String,
     icon: ImageVector, // More flexible
     primaryColor: Color,
     secondaryColor: Color
){
    return Box(modifier = Modifier
        .height(220.dp)
        .fillMaxWidth()
        .background(shape = RoundedCornerShape(15.dp), color = colorResource(R.color.teal_700))) {

        Column(
            // modifier = Modifier.padding(10.dp)
        ) {
            Box(

                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .background(color = primaryColor, shape = RoundedCornerShape(topStart = 15.dp, topEnd = 15.dp))

            ) {
                Row(
                    verticalAlignment = Alignment.Bottom,
                    modifier = Modifier.padding(15.dp)) {
                    Column(


                    ) {
                        IconButton(onClick = {}, modifier = Modifier.background(shape = RoundedCornerShape(size = 20.dp), color = Color.White)) {
                            Icon(icon,contentDescription = null, modifier = Modifier.size(60.dp))
                        }
                        Spacer(modifier = Modifier.weight(1f))
                        Text(label, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    Card(
                        modifier = Modifier.height(65.dp)
                            .width(80.dp)
                            .background(color = colorResource(R.color.greenBackground), shape = RoundedCornerShape(10.dp))
                            .padding(10.dp)
                            .fillMaxWidth()
                        ,
                        colors = CardDefaults.cardColors(containerColor = colorResource(R.color.greenBackground)),
                        content = {
                            Column(
                                modifier = Modifier.fillMaxSize(),
                                horizontalAlignment = Alignment.Start,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text("Up to", color = Color.White, fontSize = 12.sp)
                                Text("1.25%", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                            }
                        },
                        )}
            }
            Box(

                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxSize()
                    .height(70.dp)
                    .background(color = secondaryColor, shape = RoundedCornerShape(bottomStart = 15.dp, bottomEnd = 15.dp))

            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                    , modifier = Modifier.fillMaxSize().padding(12.dp)
                ) {
                    Column(

                    ) {
                        Text(color = MaterialTheme.colorScheme.surface,fontSize = 15.sp, text = "Premier Account provides a flexible")
                        Text("financial solution for your day-to-day", color = MaterialTheme.colorScheme.surface, fontSize = 15.sp)
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    Button(onClick = {}, colors = ButtonDefaults.buttonColors(containerColor = colorResource(R.color.white)) ){
                        Text("Open Now", color = colorResource(R.color.black), fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}