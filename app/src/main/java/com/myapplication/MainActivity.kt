package com.myapplication

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.myapplication.domain.models.Product
import com.myapplication.domain.models.ProductX
import com.myapplication.ui.theme.API_HIt_CleanArchitectureTheme
import com.myapplication.ui.viewmodels.ProductViewModel
import com.myapplication.utils.Response

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            API_HIt_CleanArchitectureTheme {
                Scaffold(modifier = Modifier.fillMaxSize(), topBar =
                    { Box(modifier = Modifier.fillMaxWidth().height(60.dp).background(colorResource(R.color.purple_200))) { } }) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier , viewModel : ProductViewModel = viewModel()) {

    val productState = viewModel.productState.collectAsState()
    val context = LocalContext.current
    when(productState.value)
    {
        is Response.Success ->
        {
            Box(modifier = Modifier.fillMaxSize().padding(20.dp)
                .padding(top = 50.dp))
            {
                LazyColumn(modifier = Modifier.fillMaxWidth()) {
                    items((productState.value as Response.Success<List<ProductX>>).data)
                    {
                        Text(
                            text = it.title , modifier = Modifier.padding(bottom = 5.dp)
                        )
                    }
                }
            }

        }
        is Response.Error ->
        {
            Toast.makeText(context , ((productState.value as Response.Error).error), Toast.LENGTH_SHORT).show()
        }
        is Response.Loading ->
        {
            Box(modifier= Modifier.fillMaxSize() , contentAlignment = Alignment.Center)
            {
                CircularProgressIndicator(modifier = Modifier.wrapContentSize() , strokeWidth = 2.dp , trackColor = colorResource(R.color.teal_700))
            }
        }
    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    API_HIt_CleanArchitectureTheme {
        Greeting("Android")
    }
}