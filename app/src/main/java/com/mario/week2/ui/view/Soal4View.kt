//MARIO RUBY ARIESUSANDI / 0706012410028 / VISUAL PROGRAMMING A

package com.mario.week2.ui.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.CenterVertically
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mario.week2.ui.theme.myFontFamily
import com.mario.week2.R

@Composable
fun Soal4View(
){
    Column(
        modifier = Modifier
    ){
        Box(
            modifier = Modifier
                .fillMaxSize()
        ) {
            Image(
                painter = painterResource(R.drawable.beautiful_sydney),
                contentDescription = "ImageBeautifulSydney",
                modifier = Modifier
                    .fillMaxHeight(0.45f)
                    .fillMaxWidth(),
                contentScale = ContentScale.Crop
            )
            Column(){
                //BROWN COLUMN
                Column(
                    modifier = Modifier
                        .padding(top = 360.dp)
                        .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                        .fillMaxSize()
                        .background(Color(0xFF87726d))
                ){
                    //COLUMN CONTENT
                    Column(
                        modifier = Modifier
                            .padding(horizontal = 28.dp)
                    ){
                        Text(
                            text = "My Travel Log",
                            fontSize = 34.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 32.dp, bottom = 8.dp),
                            style = androidx.compose.ui.text.TextStyle(
                                fontFamily = FontFamily(
                                    Font(R.font.poppins_bold)
                                )
                            )
                        )
                        Text(
                            text = "Sydney Opera House",
                            fontSize = 16.sp,
                            color = Color.White,
                            textAlign = TextAlign.Justify,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 12.dp),
                            style = androidx.compose.ui.text.TextStyle(
                                fontFamily = FontFamily(
                                    Font(R.font.poppins_bold)
                                )
                            )
                        )
                        Row(
                            modifier = Modifier
                                .padding(bottom = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ){
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = "IconLocation",
                                tint = Color(0xFF652b38),
                            )
                            Text(
                                text = "Sydney, Australia",
                                fontSize = 16.sp,
                                color = Color.White,
                                modifier = Modifier
                                    .fillMaxWidth(),
                                style = androidx.compose.ui.text.TextStyle(
                                    fontFamily = FontFamily(
                                        Font(R.font.poppins_regular)
                                    )
                                )
                            )
                        }

                        //BINTANG 4
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Star,
                                contentDescription = "fullStar",
                                tint = Color(0xFFEAB44B),
                                modifier = Modifier
                                    .size(24.dp)
                            )
                            Icon(
                                imageVector = Icons.Filled.Star,
                                contentDescription = "fullStar",
                                tint = Color(0xFFEAB44B),
                                modifier = Modifier
                                    .size(24.dp)
                            )
                            Icon(
                                imageVector = Icons.Filled.Star,
                                contentDescription = "fullStar",
                                tint = Color(0xFFEAB44B),
                                modifier = Modifier
                                    .size(24.dp)
                            )
                            Icon(
                                imageVector = Icons.Filled.Star,
                                contentDescription = "fullStar",
                                tint = Color(0xFFEAB44B),
                                modifier = Modifier
                                    .size(24.dp)
                            )
                            Icon(
                                imageVector = Icons.Filled.StarBorder,
                                contentDescription = "borderStar",
                                tint = Color(0xFFEAB44B),
                                modifier = Modifier
                                    .size(24.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                "4.0",
                                color = Color.White,
                                fontSize = 16.sp,
                                style = androidx.compose.ui.text.TextStyle(
                                    fontFamily = FontFamily(
                                        Font(R.font.poppins_regular)
                                    )
                                )
                            )
                        }

                        Column(
                            modifier = Modifier.padding(top = 8.dp, bottom = 12.dp)
                        ) {
                            TextField(
                                value = "",
                                onValueChange = {},
                                modifier = Modifier
                                    .padding(vertical = 4.dp)
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp)),
                                colors = TextFieldDefaults.colors(
                                        unfocusedContainerColor = Color.White.copy(0.2f),
                                        unfocusedIndicatorColor = Color(0xFFFADCDC)
                                    ),
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Filled.ThumbUp,
                                        contentDescription = "IconThumbUp",
                                        tint = Color(0xFFFADCDC)
                                    )
                                },
                                placeholder = {
                                    Text(
                                        text = "What did you enjoy most about your trip?",
                                        color = Color.White,
                                        style = androidx.compose.ui.text.TextStyle(
                                            fontFamily = FontFamily(
                                                Font(R.font.poppins_regular)
                                            )
                                        ),
                                        fontSize = 14.sp
                                    )
                                }
                            )
                            TextField(
                                value = "",
                                onValueChange = {},
                                modifier = Modifier
                                    .padding(vertical = 4.dp)
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp)),
                                colors = TextFieldDefaults.colors(
                                    unfocusedContainerColor = Color.White.copy(0.2f),
                                    unfocusedIndicatorColor = Color(0xFFFADCDC)
                                ),
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Filled.Favorite,
                                        contentDescription = "IconFavorite",
                                        tint = Color(0xFFFADCDC)
                                    )
                                },
                                placeholder = {
                                    Text(
                                        text = "What was your favorite spot?",
                                        color = Color.White,
                                        style = androidx.compose.ui.text.TextStyle(
                                            fontFamily = FontFamily(
                                                Font(R.font.poppins_regular)
                                            )
                                        ),
                                        fontSize = 14.sp
                                    )
                                }
                            )
                            TextField(
                                value = "",
                                onValueChange = {},
                                modifier = Modifier
                                    .padding(vertical = 4.dp)
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp)),
                                colors = TextFieldDefaults.colors(
                                    unfocusedContainerColor = Color.White.copy(0.2f),
                                    unfocusedIndicatorColor = Color(0xFFFADCDC)
                                ),
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Filled.Info,
                                        contentDescription = "IconInfo",
                                        tint = Color(0xFFFADCDC)
                                    )
                                },
                                placeholder = {
                                    Text(
                                        text = "Anything else you'd like to add?",
                                        color = Color.White,
                                        style = androidx.compose.ui.text.TextStyle(
                                            fontFamily = FontFamily(
                                                Font(R.font.poppins_regular)
                                            )
                                        ),
                                        fontSize = 14.sp
                                    )
                                }
                            )
                        }

                        //BUTTON
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp),
                            verticalAlignment = CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ){
                            Button(
                                onClick = {},
                                shape = RoundedCornerShape(10.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFFff0000),
                                    contentColor = Color(0xFFffffff)
                                ),
                                contentPadding = PaddingValues(
                                    horizontal = 36.dp,
                                    vertical = 16.dp
                                )
                            ){
                                Row(
                                    verticalAlignment = CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                                ){
                                    Text(
                                        text = "Discard",
                                        fontSize = 16.sp,
                                        style = androidx.compose.ui.text.TextStyle(
                                            fontFamily = FontFamily(
                                                Font(R.font.poppins_regular)
                                            )
                                        )
                                    )
                                }
                            }
                            Button(
                                onClick = {},
                                shape = RoundedCornerShape(10.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFF9e8883),
                                    contentColor = Color(0xFF4a4949)
                                ),
                                contentPadding = PaddingValues(
                                    horizontal = 36.dp,
                                    vertical = 16.dp
                                )
                            ){
                                Row(
                                    verticalAlignment = CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                                ){
                                    Text(
                                        text = "Discard",
                                        fontSize = 16.sp,
                                        style = androidx.compose.ui.text.TextStyle(
                                            fontFamily = FontFamily(
                                                Font(R.font.poppins_regular)
                                            )
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
        Text(
            text = "Hello World",
            fontFamily = myFontFamily,
            color = Color.White
        )
    }
}

@Composable
@Preview(showBackground = true, showSystemUi = true)
fun Soal4Preview(){
    Soal4View()
}