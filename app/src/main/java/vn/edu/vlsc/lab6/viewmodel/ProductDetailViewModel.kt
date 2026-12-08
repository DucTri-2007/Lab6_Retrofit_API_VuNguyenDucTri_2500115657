package vn.edu.vlsc.lab6.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import vn.edu.vlsc.lab6.model.ProductDetail
import vn.edu.vlsc.lab6.repository.ProductRepository

class ProductDetailViewModel : ViewModel() {

    private val repository = ProductRepository()

    private val _product = MutableLiveData<ProductDetail>()
    val product: LiveData<ProductDetail> get() = _product

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> get() = _isLoading

    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> get() = _errorMessage

    fun loadProductDetail(productId: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                _product.value = repository.fetchProductById(productId)
            } catch (e: Exception) {
                _errorMessage.value = e.localizedMessage ?: "Unknown error"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
