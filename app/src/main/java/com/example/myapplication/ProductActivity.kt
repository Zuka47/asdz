import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
// ⚠️ FIX: Ensure this import points to your package name (e.g., com.example.myapplication.R)
import com.example.myapplication.R

// CONSTANT defined outside the class to be accessible by other Activities
const val EXTRA_PRODUCT_PRICE = "product_price"

class ProductActivity : AppCompatActivity() {
    // The fixed price required by the assignment
    private val FIXED_PRICE = 120

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product)

        val addToCartButton: Button = findViewById(R.id.btn_add_to_cart)

        addToCartButton.setOnClickListener {
            val intent = Intent(this, MyCartActivity::class.java)

            // Data Passing: Standard Kotlin syntax for putExtra
            intent.putExtra(EXTRA_PRODUCT_PRICE, FIXED_PRICE)

            startActivity(intent)
        }
    }
}