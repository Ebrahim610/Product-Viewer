package com.example.product_viewer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.product_viewer.ui.theme.Product_viewerTheme
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val vm: ProductViewModel = viewModel()
            var selectedProduct by remember { mutableStateOf<Product?>(null) }

            Product_viewerTheme {
                Surface {
                    if (selectedProduct == null) {
                        productsList(vm.products.collectAsState().value) {
                            selectedProduct = it
                        }
                    } else {
                        productDetail(product = selectedProduct!!)
                    }
                }
            }
        }
    }
}

