package com.myapplication.ui.viewmodels

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.myapplication.domain.models.Product
import com.myapplication.domain.models.ProductX
import com.myapplication.data.repository.ProductRepoImpl
import com.myapplication.domain.ProductUseCase
import com.myapplication.utils.Constants
import com.myapplication.utils.Response
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {

    val repo = ProductRepoImpl()
    val useCase = ProductUseCase(repo)

    var _productsState  = MutableStateFlow<Response<List<ProductX>>>(Response.Loading)
    val productState  = _productsState

    init {
        getProducts()
    }
    fun getProducts()
    {
        viewModelScope.launch(Dispatchers.IO) {

            try {
                _productsState.value  = Response.Loading
               val result = useCase.getProducts()
                   _productsState.value = Response.Success(result.products) as Response<List<ProductX>>
            }
            catch (e : Exception)
            {
                _productsState.value = Response.Error(e.toString())
            }
        }
    }
}