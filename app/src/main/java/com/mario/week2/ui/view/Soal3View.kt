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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.paddingFromBaseline
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.CenterVertically
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mario.week2.R

@Composable
fun Soal3View(
){
    Column(
        modifier = Modifier
            .background(Color(0xFF325f58))
            .fillMaxHeight()
    ){
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .paddingFromBaseline(top = 24.dp, bottom = 8.dp)
                .padding(horizontal = 8.dp, vertical = 32.dp)
        ){
            Row(
                verticalAlignment = CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 32.dp)
            ){
                Text(
                    text = "Beranda",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFffffff),
                )
                Icon(
                    imageVector = Icons.Filled.Notifications,
                    contentDescription = "IconNotifications",
                    tint = Color(0xFFffffff),
                    modifier = Modifier
                )
            }
            Image(
                painter = painterResource(
                    id = R.drawable.green_simple_welcome_banner
                ),
                contentDescription = "ImageWelcome",
                modifier = Modifier
                    .padding(bottom = 32.dp)
                    .clip(RoundedCornerShape(10.dp)),
                contentScale = ContentScale.Fit
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ){
                Box(
                    modifier = Modifier
                        .padding(horizontal = 4.dp)
                        .height(8.dp)
                        .width(8.dp)
                        .clip(RoundedCornerShape(percent = 50))
                        .background(Color.White)
                )
                Box(
                    modifier = Modifier
                        .padding(horizontal = 4.dp)
                        .height(8.dp)
                        .width(8.dp)
                        .clip(RoundedCornerShape(percent = 50))
                        .background(Color(0xFF888888))
                )
            }
        }

        //WHITE COLUMN MID-BOT
        Column(
            modifier = Modifier
                .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                .fillMaxWidth()
                .fillMaxHeight()
                .background(Color.White)

        ){
            //COLUMN CONTENT
            Column(
                modifier = Modifier
                    .padding(horizontal = 28.dp)
            ){
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp, bottom = 2.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Box(
                        modifier = Modifier
                            .height(6.dp)
                            .width(72.dp)
                            .clip(RoundedCornerShape(percent = 50))
                            .background(Color(0xFFcccccc))
                    )
                }
                Text(
                    text = "Pengajuan Permohonan\ndan Status",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF12375c),
                    modifier = Modifier
                        .padding(top = 16.dp, bottom = 16.dp)
                )
                Button(
                    onClick = {},
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF12375c),
                        contentColor = Color(0xFFffffff)
                    ),
                    contentPadding = PaddingValues(
                        horizontal = 12.dp,
                        vertical = 14.dp
                    ),
                    modifier = Modifier
                        .padding(bottom = 20.dp)
                ){
                    Row(
                        verticalAlignment = CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ){
                        Text(
                            text = "Pengajuan Permohonan",
                            fontWeight = FontWeight.Medium,
                            fontSize = 16.sp,
                            letterSpacing = (0.7).sp
                        )
                        Icon(
                            imageVector = Icons.Filled.AddCircle,
                            contentDescription = "IconAdd",
                            modifier = Modifier
                                .size(28.dp)
                        )
                    }
                }

                //BOX HIJAU
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(Color(0xFF325f58))
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 16.dp)
                ){
                    Column(
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ){
                        Row(
                            verticalAlignment = CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 4.dp, bottom = 12.dp)
                        ){
                            Text(
                                text = "MARIO RUBY ARIESUSANDI",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Normal,
                                color = Color.White,
                                letterSpacing = (0.6.sp),
                            )
                            Icon(
                                imageVector = Icons.Filled.ArrowForwardIos,
                                contentDescription = "IconAdd",
                                tint = Color.White,
                                modifier = Modifier
                                    .size(20.dp)
                            )
                        }

                        //ROW JUMLAH PEMOHON
                        Row(
                            verticalAlignment = CenterVertically,
                            modifier = Modifier
                                .padding(bottom = 6.dp)
                        ){
                            Text(
                                text = "Jumlah Pemohon",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color.White,
                                letterSpacing = (0.6).sp,
                                modifier = Modifier
                                    .width(144.dp)
                            )
                            Text(
                                text = ":",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color.White,
                                modifier = Modifier
                                    .padding(end = 4.dp)
                            )
                            Text(
                                text = "1 orang",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Normal,
                                color = Color.White
                            )
                        }

                        //ROW TANGGAL KEDATANGAN
                        Row(
                            verticalAlignment = CenterVertically,
                            modifier = Modifier
                                .padding(bottom = 6.dp)
                        ){
                            Text(
                                text = "Tanggal Kedatangan",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color.White,
                                letterSpacing = (0.6).sp,
                                modifier = Modifier
                                    .width(144.dp)
                            )
                            Text(
                                text = ":",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color.White,
                                modifier = Modifier
                                    .padding(end = 4.dp)
                            )
                            Text(
                                text = "Selasa, 2 September 2025",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Normal,
                                color = Color.White
                            )
                        }

                        //ROW JAM KEDATANGAN
                        Row(
                            verticalAlignment = CenterVertically,
                            modifier = Modifier
                                .padding(bottom = 6.dp)
                        ){
                            Text(
                                text = "Jam Kedatangan",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color.White,
                                letterSpacing = (0.6).sp,
                                modifier = Modifier
                                    .width(144.dp)
                            )
                            Text(
                                text = ":",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color.White,
                                modifier = Modifier
                                    .padding(end = 4.dp)
                            )
                            Text(
                                text = "(10:01-11:00)",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Normal,
                                color = Color.White
                            )
                        }

                        Box(
                            modifier = Modifier
                                .height(1.dp)
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(percent = 50))
                                .background(Color(0xFF48706a))
                        )

                        //ROW STATUS
                        Row(
                            verticalAlignment = CenterVertically,
                            modifier = Modifier
                                .padding(top = 6.dp)
                        ){
                            Text(
                                text = "Status",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color.White,
                                letterSpacing = (0.6).sp,
                                modifier = Modifier
                                    .width(144.dp)
                            )
                            Text(
                                text = ":",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color.White,
                                modifier = Modifier
                                    .padding(end = 4.dp)
                            )
                            Text(
                                text = "SUDAH TERBAYAR",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Normal,
                                color = Color.White
                            )
                        }
                    }
                }
            }

            //JARAK KE NAVBAR
            Spacer(
                modifier = Modifier
                    .padding(bottom = 28.dp)
            )

            //NAVBAR
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                    .fillMaxWidth()
                    .fillMaxHeight()
                    .background(Color(0xFF12375c)),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ){
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                ){
                    Icon(
                        imageVector = Icons.Filled.Home,
                        contentDescription = "IconHome",
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Beranda",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Normal,
                        color = Color.White,
                        letterSpacing = (0.4.sp)
                    )
                }
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                ){
                    Icon(
                        imageVector = Icons.Filled.Book,
                        contentDescription = "IconBook",
                        tint = Color(0xFF888888),
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Riwayat",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Normal,
                        color = Color(0xFF888888),
                        letterSpacing = (0.4.sp)
                    )
                }
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                ){
                    Icon(
                        imageVector = Icons.Filled.Info,
                        contentDescription = "IconInfo",
                        tint = Color(0xFF888888),
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Informasi",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Normal,
                        color = Color(0xFF888888),
                        letterSpacing = (0.4.sp)
                    )
                }
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                ){
                    Icon(
                        imageVector = Icons.Filled.AccountCircle,
                        contentDescription = "IconAccountCircle",
                        tint = Color(0xFF888888),
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Profile",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Normal,
                        color = Color(0xFF888888),
                        letterSpacing = (0.4.sp)
                    )
                }
            }
        }
        //INI YG WHITE COLUMN

    }
}

@Composable
@Preview(showBackground = true, showSystemUi = true)
fun Soal3Preview(){
    Soal3View()
}