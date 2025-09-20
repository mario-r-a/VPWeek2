//MARIO RUBY ARIESUSANDI / 0706012410028 / VISUAL PROGRAMMING A

package com.mario.week2.ui.view

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.paddingFromBaseline
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mario.week2.R

@Composable
fun Soal1View(
    modifier: Modifier = Modifier
        .background(Color(0xFFf8f8f8))
        .fillMaxSize()
){
    Column(
        modifier = modifier
            .paddingFromBaseline(top = 48.dp, bottom = 8.dp)
            .padding(horizontal = 16.dp, vertical = 20.dp)

    ){
        Row(
            verticalAlignment = CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        ){
            Icon(
                imageVector = Icons.Filled.Menu,
                contentDescription = "IconMenu"
            )
            Button(
                onClick = {},
                shape = RoundedCornerShape(corner = CornerSize(10.dp)),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFffefdd),
                    contentColor = Color(0xFFe5a64c)
                ),
                contentPadding = PaddingValues(
                    horizontal = 16.dp,
                    vertical = 6.dp
                )
            ) {
                Row(
                    verticalAlignment = CenterVertically
                ){
                    Icon(
                        imageVector = Icons.Filled.ShoppingCart,
                        contentDescription = "IconCart",
                    )
                    Spacer(modifier = Modifier.padding(horizontal = 4.dp))
                    Text(
                        text = "My Basket",
                        fontWeight = FontWeight.SemiBold,
                    )
                }
            }
        }
        Text(
            text = "Hello Bella,",
            fontSize = 18.sp,
            modifier = Modifier
                .padding(bottom = 6.dp)
        )
        Text(
            text = "What fruit salad combo today do you want today?",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(bottom = 20.dp)
        )
        TextField(
            value = "",
            onValueChange = {},
            placeholder = {
                Icon(
                    imageVector = Icons.Filled.Search,
                    contentDescription = "IconSearch",
                    tint = Color(0xFF9e9e9e)
                )
                Text(
                    text = "Search for fruit salad combos",
                    modifier = Modifier.padding(start = 32.dp),
                    color = Color(0xFF9e9e9e),
                    letterSpacing = (-0.1).sp
                )
            },
            modifier = Modifier
                .padding(bottom = 32.dp)
                .fillMaxWidth(),
            shape = RoundedCornerShape(size = 20.dp),
            colors = TextFieldDefaults.colors(
                unfocusedContainerColor = Color.White,
                unfocusedIndicatorColor = Color.Transparent
            )
        )
        Text(
            text = "Recommended Combo",
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier
                .padding(bottom = 12.dp)
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ){
            recommendedCombo(
                productName = "Honey Lime Combo",
                productPrice = "Rp 70.000",
                imageResID = R.drawable.honey_lime_peach_fruit_salad_removebg
            )
            recommendedCombo(
                productName = "Berry Mango Combo",
                productPrice = "Rp 80.000",
                imageResID = R.drawable.honey_lime_peach_fruit_salad_removebg
            )
        }
        Row(
            horizontalArrangement = Arrangement.spacedBy(18.dp),
            modifier = Modifier
                .padding(top = 28.dp)
        ){
            Text(
                text = "Hottest",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
            )
            Text(
                text = "Popular",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF9e9e9e)
            )
            Text(
                text = "New combo",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF9e9e9e)
            )
            Text(
                text = "Top",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF9e9e9e)
            )
        }
        Box(
            modifier = Modifier
                .padding(top = 2.dp)
                .height(3.dp)
                .width(40.dp)
                .clip(RoundedCornerShape(percent = 50))
                .background(Color(0xFFe5a64c))
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .padding(top = 16.dp)
                .horizontalScroll(rememberScrollState())
        ){
            hottest(
                productName = "Quinoa Fruit Salad",
                productPrice = "Rp 100.000",
                imageResID = R.drawable.quinoa_fruit_salad_removebg,
                backgroundColor = Color(0xFFfffbe6)
            )
            hottest(
                productName = "Tropical Fruit Salad",
                productPrice = "Rp 97.000",
                imageResID = R.drawable.honey_lime_peach_fruit_salad_removebg,
                backgroundColor = Color(0xFFfdf2f8)
            )
            hottest(
                productName = "Melon Fruit Salad",
                productPrice = "Rp 120.000",
                imageResID = R.drawable.honey_lime_peach_fruit_salad_removebg,
                backgroundColor = Color(0xFFf0f9ff)
            )
            hottest(
                productName = "Berry Fruit Salad",
                productPrice = "Rp 110.000",
                imageResID = R.drawable.honey_lime_peach_fruit_salad_removebg,
                backgroundColor = Color(0xFFfffbe6)
            )
        }
    }
}

@Composable
fun recommendedCombo(productName : String, productPrice : String, @DrawableRes imageResID : Int){
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(Color.White)
            .width(152.dp)
            .padding(vertical = 12.dp, horizontal = 10.dp)
    ){
        Icon(
            imageVector = Icons.Filled.FavoriteBorder,
            contentDescription = "IconFavoriteBorder",
            tint = Color(0xFFe5a64c),
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(end = 4.dp)
        )
        Image(
            painter = painterResource(
                id = imageResID
            ),
            contentDescription = "ImageRecommendedCombo",
            modifier = Modifier
                .size(96.dp)
                .align(Alignment.TopCenter),
            contentScale = ContentScale.Fit
        )
        Text(
            text = productName,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier
                .padding(start = 8.dp, top = 108.dp)
                .widthIn(max = 120.dp)
                .fillMaxWidth()
        )
        Row(
            verticalAlignment = CenterVertically,
            modifier = Modifier
                .padding(bottom = 4.dp, start = 8.dp, top = 156.dp)
        ){
            Text(
                text = productPrice,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFFe5a64c),
                modifier = Modifier
            )
            Spacer(modifier = Modifier.padding(horizontal = 10.dp))
            Icon(
                imageVector = Icons.Filled.Add,
                contentDescription = "IconAdd",
                tint = Color(0xFFe5a64c),
                modifier = Modifier
            )
        }
    }
}

@Composable
fun hottest(productName : String, productPrice : String, @DrawableRes imageResID : Int, backgroundColor : Color){
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(backgroundColor)
            .width(140.dp)
            .padding(vertical = 12.dp, horizontal = 10.dp)
    ){
        Icon(
            imageVector = Icons.Filled.FavoriteBorder,
            contentDescription = "IconFavoriteBorder",
            tint = Color(0xFFe5a64c),
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(end = 1.dp)
                .size(20.dp)
        )
        Image(
            painter = painterResource(
                id = imageResID
            ),
            contentDescription = "ImageHottest",
            modifier = Modifier
                .size(72.dp)
                .align(Alignment.TopCenter),
            contentScale = ContentScale.Fit
        )
        Text(
            text = productName,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier
                .padding(top = 84.dp, start = 2.dp)
                .widthIn(max = 120.dp)
                .fillMaxWidth()
        )
        Row(
            verticalAlignment = CenterVertically,
            modifier = Modifier
                .padding(bottom = 4.dp, start = 2.dp, top = 108.dp)
        ){
            Text(
                text = productPrice,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFFe5a64c),
            )
            Spacer(modifier = Modifier.padding(horizontal = 14.dp))
            Icon(
                imageVector = Icons.Filled.Add,
                contentDescription = "IconAdd",
                tint = Color(0xFFe5a64c),
                modifier = Modifier
                    .size(20.dp)
            )
        }
    }
}



@Composable
@Preview(showBackground = true, showSystemUi = true)
fun Soal1Preview(){
    Soal1View()
}