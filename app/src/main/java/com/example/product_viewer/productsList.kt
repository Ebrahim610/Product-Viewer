package com.example.product_viewer

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.product_viewer.ui.theme.Product_viewerTheme

@Composable
fun productsList(products:List<Product>,onProductClick:(Product)->Unit){


    Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF121212)) {
        LazyColumn {
            items(products) { product ->
                Card(
                    modifier = Modifier
                        .padding(10.dp)
                        .fillMaxWidth()
                        .clickable { onProductClick(product) },
                    elevation = CardDefaults.cardElevation(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF1F1F1F))
                ) {
                    Row(Modifier.padding(10.dp)) {
                        Image(
                            painter = rememberAsyncImagePainter(model = product.images.firstOrNull()),
                            contentDescription = null,
                            modifier = Modifier.size(80.dp),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = product.title,

                                color = Color.White
                            )
                            Text(
                                text = "$${product.price}",

                                color = Color.LightGray
                            )
                        }
                    }
                }
            }
        }
    }
}


@Preview(showBackground = true,showSystemUi = true)
@Composable
fun PreviewproductsList() {
    val sampleProducts = listOf(
        Product(
            id = 1,
            title = "T-shirt",
            price = 20.5,
            description = "A cool T-shirt.",
            images = listOf("https://i.imgur.com/hKcMNJs.jpeg")
        ),
        Product(
            id = 2,
            title = "Sneakers",
            price = 100.0,
            description = "Comfy running sneakers.",
            images = listOf("https://i.imgur.com/hKcMNJs.jpeg")
        )
    )

    Product_viewerTheme {
        productsList(products = sampleProducts, onProductClick = {})
    }
}



