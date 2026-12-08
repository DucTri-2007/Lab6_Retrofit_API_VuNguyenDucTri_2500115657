package vn.edu.vlsc.lab6.ui

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import coil.load
import vn.edu.vlsc.lab6.R
import vn.edu.vlsc.lab6.databinding.ActivityDetailBinding
import vn.edu.vlsc.lab6.viewmodel.ProductDetailViewModel

class DetailActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_PRODUCT_ID = "extra_product_id"
    }

    private lateinit var binding: ActivityDetailBinding
    private val viewModel: ProductDetailViewModel by viewModels()
    private var productId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        applyWindowInsets()

        productId = intent.getIntExtra(EXTRA_PRODUCT_ID, -1)

        binding.btnBack.setOnClickListener {
            finish()
        }

        binding.btnRetry.setOnClickListener {
            if (productId != -1) {
                viewModel.loadProductDetail(productId)
            }
        }

        observeViewModel()

        if (productId == -1) {
            binding.tvError.text = getString(R.string.error_invalid_product)
            binding.layoutError.visibility = View.VISIBLE
            binding.scrollDetail.visibility = View.GONE
            binding.btnRetry.visibility = View.GONE
        } else if (savedInstanceState == null) {
            viewModel.loadProductDetail(productId)
        }
    }

    private fun applyWindowInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.detailMain) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun observeViewModel() {
        viewModel.product.observe(this) { product ->
            binding.apply {
                imgDetailProduct.contentDescription =
                    getString(R.string.product_image_desc, product.title)
                imgDetailProduct.load(product.imageUrl) {
                    crossfade(true)
                }
                tvDetailCategory.text = product.category
                tvDetailTitle.text = product.title
                tvDetailPrice.text = getString(R.string.product_price, product.price)
                val rate = product.rating?.rate ?: 0.0
                val count = product.rating?.count ?: 0
                tvDetailRating.text = getString(R.string.product_rating, rate, count)
                tvDetailDescription.text = product.description

                scrollDetail.visibility = View.VISIBLE
                layoutError.visibility = View.GONE
            }
        }

        viewModel.isLoading.observe(this) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }

        viewModel.errorMessage.observe(this) { errorMsg ->
            if (errorMsg != null) {
                binding.tvError.text = getString(R.string.error_network_prefix, errorMsg)
                binding.layoutError.visibility = View.VISIBLE
                binding.scrollDetail.visibility = View.GONE
            } else {
                binding.layoutError.visibility = View.GONE
            }
        }
    }
}

