package com.example.product_viewer

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.product_viewer.ui.theme.Product_viewerTheme
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.style.TextAlign

@Composable
fun productDetail(product:Product){
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFF121212)
    ) {
        Column(Modifier.padding(16.dp)) {
            Image(
                painter = rememberAsyncImagePainter(model = product.images.firstOrNull()),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = product.title,
                color = Color.White
            )
            Text(
                text = "$${product.price}",
                color = Color(0xFFBB86FC)
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                modifier = Modifier.padding(horizontal = 16.dp),
                text = product.description,
                color = Color.LightGray.copy(alpha = 0.9f),
                fontSize = 14.sp,
                lineHeight = 20.sp,
                textAlign = TextAlign.Center

            )
        }
    }
}


@Preview
@Composable
fun PreviewproductDetail() {
    val sampleProduct = Product(
        id = 1,
        title = "T-shirt",
        price = 100.0,
        description = "T-shirt.",
        images = listOf("https://i.imgur.com/hKcMNJs.jpeg")
    )

    Product_viewerTheme {
        productDetail(product = sampleProduct)
    }
}