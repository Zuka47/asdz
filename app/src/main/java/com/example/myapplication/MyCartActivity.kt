import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.R
class MyCartActivity : AppCompatActivity() {


    private var productPrice: Int = 0
    private var quantity: Int = 1


    private lateinit var totalTextView: TextView
    private lateinit var quantityTextView: TextView
    private lateinit var addButton: Button
    private lateinit var subtractButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_cart)


        val priceTextView: TextView = findViewById(R.id.tv_item_price)
        totalTextView = findViewById(R.id.tv_total_price)
        quantityTextView = findViewById(R.id.tv_quantity)
        addButton = findViewById(R.id.btn_add)
        subtractButton = findViewById(R.id.btn_subtract)

        productPrice = intent.getIntExtra(EXTRA_PRODUCT_PRICE, 0)

        priceTextView.text = "$${productPrice}"
        quantityTextView.text = quantity.toString()
        updateTotal()

        setupQuantityControls()
        setupNavigation()
    }

    private fun updateTotal() {
        val total = productPrice * quantity
        // The format should be "Total: $360"
        totalTextView.text = "Total: $$total"
    }


    private fun setupQuantityControls() {
        addButton.setOnClickListener {
            quantity++
            quantityTextView.text = quantity.toString()
            updateTotal()
        }

        // '-' Button Listener
        subtractButton.setOnClickListener {
            if (quantity > 1) {
                quantity--
                quantityTextView.text = quantity.toString()
                updateTotal()
            }
        }
    }

    private fun setupNavigation() {
        val backArrow: ImageView = findViewById(R.id.img_back)
        backArrow.setOnClickListener {
            finish()
        }

        val placeOrderButton: Button = findViewById(R.id.btn_place_order)
        placeOrderButton.setOnClickListener {
            val intent = Intent(this, SuccessActivity::class.java)
            startActivity(intent)
        }
    }
}