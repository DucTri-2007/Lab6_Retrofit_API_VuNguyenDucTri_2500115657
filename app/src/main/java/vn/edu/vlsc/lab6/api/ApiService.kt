package vn.edu.vlsc.lab6.api

import retrofit2.http.GET
import vn.edu.vlsc.lab6.model.Product

interface ApiService {
    @GET("products")
    suspend fun getProducts(): List<Product>
}
