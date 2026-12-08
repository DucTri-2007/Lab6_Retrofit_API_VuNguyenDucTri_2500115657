package vn.edu.vlsc.lab6

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test
import vn.edu.vlsc.lab6.model.Product

class ProductParsingTest {

    private val gson = Gson()

    @Test
    fun parseProductListJson_mapsFieldsCorrectly() {
        val json = """
            [
              {
                "id": 1,
                "title": "Fjallraven - Foldsack No. 1 Backpack",
                "price": 109.95,
                "description": "Your perfect pack for everyday use.",
                "category": "men's clothing",
                "image": "https://fakestoreapi.com/img/81fPKd-2AYL._AC_SL1500_.jpg",
                "rating": {
                  "rate": 3.9,
                  "count": 120
                }
              }
            ]
        """.trimIndent()

        val listType = object : TypeToken<List<Product>>() {}.type
        val products: List<Product> = gson.fromJson(json, listType)

        assertEquals(1, products.size)
        val first = products[0]
        assertEquals(1, first.id)
        assertEquals("Fjallraven - Foldsack No. 1 Backpack", first.title)
        assertEquals(109.95, first.price, 0.001)
        assertEquals("https://fakestoreapi.com/img/81fPKd-2AYL._AC_SL1500_.jpg", first.imageUrl)
        assertEquals("Your perfect pack for everyday use.", first.description)
        assertEquals("men's clothing", first.category)
        assertNotNull(first.rating)
        assertEquals(3.9, first.rating!!.rate, 0.001)
        assertEquals(120, first.rating!!.count)
    }

    @Test
    fun parseSingleProductJson_mapsFieldsCorrectly() {
        val json = """
            {
              "id": 2,
              "title": "Mens Casual Premium Slim Fit T-Shirts",
              "price": 22.3,
              "description": "Slim-fitting style, contrast raglan long sleeve.",
              "category": "men's clothing",
              "image": "https://fakestoreapi.com/img/71-3HjGNDUL._AC_SY879._SX._UX._SY._UY_.jpg",
              "rating": {
                "rate": 4.1,
                "count": 259
              }
            }
        """.trimIndent()

        val product: Product = gson.fromJson(json, Product::class.java)

        assertEquals(2, product.id)
        assertEquals("Mens Casual Premium Slim Fit T-Shirts", product.title)
        assertEquals(22.3, product.price, 0.001)
        assertEquals("https://fakestoreapi.com/img/71-3HjGNDUL._AC_SY879._SX._UX._SY._UY_.jpg", product.imageUrl)
        assertEquals("Slim-fitting style, contrast raglan long sleeve.", product.description)
        assertEquals("men's clothing", product.category)
        assertNotNull(product.rating)
        assertEquals(4.1, product.rating!!.rate, 0.001)
        assertEquals(259, product.rating!!.count)
    }
}
