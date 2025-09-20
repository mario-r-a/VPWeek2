//MARIO RUBY ARIESUSANDI / 0706012410028 / VISUAL PROGRAMMING A

package com.mario.week2.ui.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.paddingFromBaseline
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mario.week2.R

@Composable
fun Soal2View(
){
    Column(
        modifier = Modifier
    ){
        Row(
            verticalAlignment = CenterVertically,
            modifier = Modifier
                .background(Color(0xFFe5a64c))
                .fillMaxWidth()
                .paddingFromBaseline(top = 72.dp, bottom = 8.dp)
                .padding(horizontal = 16.dp, vertical = 20.dp)
        ){
            Button(
                onClick = {},
                shape = RoundedCornerShape(corner = CornerSize(percent = 50)),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFeab86f),
                    contentColor = Color(0xFFffffff)
                ),
                contentPadding = PaddingValues(
                    horizontal = 12.dp,
                )
            ) {
                Row(
                    verticalAlignment = CenterVertically
                ){
                    Icon(
                        imageVector = Icons.Filled.ArrowBack,
                        contentDescription = "IconCart",
                        modifier = Modifier
                            .size(14.dp)
                    )
                    Spacer(modifier = Modifier.padding(horizontal = 2.dp))
                    Text(
                        text = "Go back",
                        fontWeight = FontWeight.Normal,
                        fontSize = 14.sp
                    )
                }
            }
            Text(
                text = "My Basket",
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFFffffff),
                modifier = Modifier
                    .padding(start = 52.dp)

            )
        }
        Row(
            verticalAlignment = CenterVertically,
            horizontalArrangement = Arrangement.Start,
            modifier = Modifier
                .background(Color(0xFFbdbdbd))
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .paddingFromBaseline(top = 40.dp, bottom = 28.dp)
        ){
            Image(
                painter = painterResource(
                    id = R.drawable.quinoa_fruit_salad_removebg
                ),
                contentDescription = "ImageQuinoaFruitSalad",
                modifier = Modifier
                    .size(48.dp),
                contentScale = ContentScale.Fit
            )
            Column(){
                Text(
                    text = "Quinoa fruit salad",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .paddingFromBaseline(top = 24.dp)
                        .padding(start = 16.dp)
                )
                Text(
                    text = "2 x Rp 100.000",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF949494),
                    modifier = Modifier
                        .paddingFromBaseline(top = 14.dp)
                        .padding(start = 16.dp)
                )
            }
            Text(
                text = "Rp 200.000",
                fontSize = 16.sp,
                fontWeight = FontWeight.Black,
                modifier = Modifier
                    .paddingFromBaseline(top = 24.dp)
                    .padding(start = 80.dp)
            )
        }
        Column(
            modifier = Modifier
                .padding(horizontal = 24.dp)
                .paddingFromBaseline(top = 32.dp, bottom = 16.dp)
        ){
            Box(
                modifier = Modifier.fillMaxWidth()
            ){
                Icon(
                    imageVector = Icons.Filled.Close,
                    contentDescription = "Close",
                    tint = Color(0xFF888888),
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(top = 24.dp, bottom = 52.dp)
                )
            }
            Text(
                text = "Card Holders Name",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier
                    .padding(end = 24.dp, bottom = 8.dp)
            )
            TextField(
                value = "",
                onValueChange = {},
                placeholder = {
                    Text(
                        text = "Bella Hadid",
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF8a8a8a)
                    )
                },
                modifier = Modifier
                    .padding(bottom = 24.dp)
                    .fillMaxWidth()
                    .border(
                        width = 1.5.dp,
                        color = Color(0xFFd5d5d5),
                        shape = RoundedCornerShape(size = 10.dp)
                    ),
                shape = RoundedCornerShape(size = 20.dp),
                colors = TextFieldDefaults.colors(
                    unfocusedContainerColor = Color(0xFFf5f5f5),
                    unfocusedIndicatorColor = Color(0xFFf5f5f5)
                )
            )
            Text(
                text = "Card Number",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier
                    .padding(end = 24.dp, bottom = 8.dp)
            )
            TextField(
                value = "",
                onValueChange = {},
                placeholder = {
                    Text(
                        text = "1234 5678 9012 1314",
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF8a8a8a)
                    )
                },
                modifier = Modifier
                    .padding(bottom = 32.dp)
                    .fillMaxWidth()
                    .border(
                        width = 1.5.dp,
                        color = Color(0xFFd5d5d5),
                        shape = RoundedCornerShape(size = 10.dp)
                    ),
                shape = RoundedCornerShape(size = 20.dp),
                colors = TextFieldDefaults.colors(
                    unfocusedContainerColor = Color(0xFFf5f5f5),
                    unfocusedIndicatorColor = Color(0xFFf5f5f5)
                )
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "Date",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black,
                        modifier = Modifier
                            .padding(bottom = 8.dp)
                    )
                    TextField(
                        value = "",
                        onValueChange = {},
                        placeholder = {
                            Text(
                                text = "10/30",
                                fontWeight = FontWeight.Medium,
                                color = Color(0xFF8a8a8a)
                            )
                        },
                        modifier = Modifier
                            .padding(bottom = 32.dp)
                            .fillMaxWidth()
                            .border(
                                width = 2.dp,
                                color = Color(0xFFd5d5d5),
                                shape = RoundedCornerShape(size = 10.dp)
                            ),
                        shape = RoundedCornerShape(size = 20.dp),
                        colors = TextFieldDefaults.colors(
                            unfocusedContainerColor = Color(0xFFf5f5f5),
                            unfocusedIndicatorColor = Color(0xFFf5f5f5)
                        )
                    )
                }

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "CCV",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black,
                        modifier = Modifier
                            .padding(bottom = 8.dp)
                    )
                    TextField(
                        value = "",
                        onValueChange = {},
                        placeholder = {
                            Text(
                                text = "123",
                                fontWeight = FontWeight.Medium,
                                color = Color(0xFF8a8a8a)
                            )
                        },
                        modifier = Modifier
                            .padding(bottom = 36.dp)
                            .fillMaxWidth()
                            .border(
                                width = 2.dp,
                                color = Color(0xFFd5d5d5),
                                shape = RoundedCornerShape(size = 10.dp)
                            ),
                        shape = RoundedCornerShape(size = 20.dp),
                        colors = TextFieldDefaults.colors(
                            unfocusedContainerColor = Color(0xFFf5f5f5),
                            unfocusedIndicatorColor = Color(0xFFf5f5f5)
                        )
                    )
                }
            }
            Button(
                onClick = {},
                shape = RoundedCornerShape(corner = CornerSize(16.dp)),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFe5a64c),
                    contentColor = Color(0xFFffffff)
                ),
                contentPadding = PaddingValues(
                    horizontal = 12.dp,
                    vertical = 16.dp,
                ),
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Row(
                    verticalAlignment = CenterVertically
                ){
                    Text(
                        text = "Complete Order",
                        fontWeight = FontWeight.Medium,
                        fontSize = 16.sp
                    )
                }
            }
        }
    }
}

@Composable
@Preview(showBackground = true, showSystemUi = true)
fun Soal2Preview(){
    Soal2View()
}