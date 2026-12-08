package vn.edu.vlsc.lab6.api

import retrofit2.http.GET
import retrofit2.http.Path
import vn.edu.vlsc.lab6.model.Product
import vn.edu.vlsc.lab6.model.ProductDetail

interface ApiService {
    @GET("products")
    suspend fun getProducts(): List<Product>

    @GET("products/{id}")
    suspend fun getProductById(@Path("id") id: Int): ProductDetail
}
