package com.example.project_delta.compose

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material3.*
import androidx.compose.material3.Icon
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue

import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.project_delta.R
import com.example.project_delta.viewmodel.DashBoardViewModel

// Colours in the Screen

val primaryOrange = Color(0xFFFF7043)
val secondaryGreen = Color(0xFF4CAF50)
val background    = Color(0xFFF8F9FB)
val orangeCard    = Color(0xFFFFF3E0)
val greenCard     = Color(0xFFE8F5E9)
val textDark      = Color(0xFF212121)
val textGrey      = Color(0xFF757575)
val dividerColor  = Color(0xFFE0E0E0)

val bgColor = Color(0xFFFAF7F2) // The warm off-white from your image


val hungerFacts = listOf(

    "190 million people in India sleep hungry every night.",

    "India wastes nearly 68 million tons of food annually.",

    "One restaurant's surplus can feed 10–20 people.",

    "Food rescue apps help reduce food waste drastically.")







@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashBoard(navController: NavHostController, dashboardviewModel: DashBoardViewModel= viewModel()){
    Scaffold (
        bottomBar = {
            bottom_bar(navController)
        }
    ){innerpadding->
        insideBody(navController,dashboardviewModel)

    }
}

@Composable
fun insideBody(navController: NavHostController, dashboardviewModel: DashBoardViewModel=viewModel()) {
    val valueType by dashboardviewModel.btn.collectAsState()
    var didYouKnowArticles: Int? = 0
//    post :String = remember { mutableStateOf("").toString() }
//    highlight :String = remember { mutableStateOf("").toString() }
    val hungerFacts = listOf(

        "190 million people in India sleep hungry every night.",

        "India wastes nearly 68 million tons of food annually.",

        "One restaurant's surplus can feed 10–20 people.",

        "Food rescue apps help reduce food waste drastically."

    )
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(bgColor)
            .padding(start = 20.dp, end = 20.dp, top = 24.dp, bottom = 90.dp)
    ) {

        // LOGO
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Image(
                painter = painterResource(id = R.drawable.rescue_anna2 ),
                contentDescription = "Rescue Anna Logo",
                modifier = Modifier
                    .size(100.dp)
            )

            Spacer(Modifier.width(8.dp))

            Text(
                buildAnnotatedString {

                    withStyle(
                        SpanStyle(
                            color = primaryOrange,
                            fontWeight = FontWeight.Bold,
                            fontSize = 22.sp
                        )
                    ) { append("Rescue-Anna") }

                }

            )
        }

        Spacer(Modifier.height(20.dp))

        // TITLE
        Text(
            "Join the Rescue Anna Mission",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = textDark,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(6.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {

            HorizontalDivider(Modifier.width(36.dp), color = dividerColor)

            Text(
                "  Saving Food  ·  Feeding Hope  ",
                fontSize = 13.sp,
                color = textGrey
            )

            HorizontalDivider(Modifier.width(36.dp), color = dividerColor)
        }

        Spacer(Modifier.height(20.dp))

        // STATS ROW
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Card(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = orangeCard)
            ) {

                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(Color.White),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painterResource(android.R.drawable.ic_menu_compass),
                            null,
                            tint = primaryOrange
                        )
                    }

                    Spacer(Modifier.width(10.dp))

                    Column {
                        Text("1,248", fontWeight = FontWeight.Bold)
                        Text("Meals Rescued", fontSize = 11.sp, color = textGrey)
                    }
                }
            }

            Card(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = greenCard)
            ) {

                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(Color.White),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painterResource(R.drawable.leaf),
                            null,
                            tint = secondaryGreen,
                            modifier = Modifier.size(30.dp)
                        )
                    }

                    Spacer(Modifier.width(10.dp))

                    Column {
                        Text("320 kg", fontWeight = FontWeight.Bold)
                        Text("Food Saved", fontSize = 11.sp, color = textGrey)
                    }
                }
            }
        }

        Spacer(Modifier.height(28.dp))

        // ROLE TITLE
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            HorizontalDivider(Modifier.weight(1f))

            Text(
                "  Choose Your Role  ",
                fontWeight = FontWeight.Bold
            )

            HorizontalDivider(Modifier.weight(1f))
        }

        Spacer(Modifier.height(16.dp))

        // ROLE CARDS
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Card(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = orangeCard)
            ) {

                Column(
                    modifier = Modifier.padding(14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Icon(
                        painterResource(R.drawable.donor_img),
                        null,
                        tint = Color.Unspecified,
                        modifier = Modifier.size(72.dp)
                    )

                    Spacer(Modifier.height(10.dp))

                    Text(
                        "Donate Food",
                        fontWeight = FontWeight.Bold,
                        color = primaryOrange
                    )

                    Text(
                        "Share your surplus food",
                        fontSize = 11.sp,
                        textAlign = TextAlign.Center
                    )

                    Spacer(Modifier.height(10.dp))

                    Button(
                        onClick = {
                            dashboardviewModel.updateFoodType("donor")
                            navController.navigate("adddonationscreen")
                        },
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(containerColor = primaryOrange)
                    ) {
                        Text("Become a Donor", textAlign = TextAlign.Center)
                    }
                }
            }

            Card(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = greenCard)
            ) {

                Column(
                    modifier = Modifier.padding(14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Icon(
                        painterResource(R.drawable.recieve_img),
                        null,
                        tint = Color.Unspecified,
                        modifier = Modifier.size(72.dp)
                    )

                    Spacer(Modifier.height(10.dp))

                    Text(
                        "Receive Food",
                        fontWeight = FontWeight.Bold,
                        color = secondaryGreen
                    )

                    Text(
                        "Find available food",
                        fontSize = 11.sp,
                        textAlign = TextAlign.Center
                    )

                    Spacer(Modifier.height(10.dp))

                    Button(

                        onClick = {
                            dashboardviewModel.updateFoodType("receiver")
                            navController.navigate("itemscreen")
                        },

                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(containerColor = secondaryGreen)
                    ) {
                        Text("Find Donations", textAlign = TextAlign.Center)
                    }
                }
            }
        }

        Spacer(Modifier.height(20.dp))

        // DID YOU KNOW HEADER
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(greenCard, RoundedCornerShape(20.dp))
                .padding(14.dp)
        ) {

            // Header Row
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    painterResource(android.R.drawable.ic_menu_info_details),
                    contentDescription = null,
                    tint = secondaryGreen
                )

                Spacer(Modifier.width(8.dp))

                Text(
                    text = "Did You Know?",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }

            Spacer(Modifier.height(10.dp))

            LazyColumn {

                items(hungerFacts.size) { index ->

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        verticalAlignment = Alignment.Top
                    ) {

                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .background(secondaryGreen, CircleShape)
                        )

                        Spacer(Modifier.width(10.dp))

                        Text(
                            text = hungerFacts[index],
                            fontSize = 14.sp,
                            color = textDark
                        )
                    }
                }
            }
        }
    }
}