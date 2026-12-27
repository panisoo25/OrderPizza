package com.example.orderpizza;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PaymentActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_payment);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView tvPaymentOrder = findViewById(R.id.tvPaymentOrder);
        final RadioGroup rgPayment = findViewById(R.id.rgPayment);
        Button btnFinish = findViewById(R.id.btnFinish);

        final String size = getIntent().getStringExtra("size");
        final String crust = getIntent().getStringExtra("crust");

        tvPaymentOrder.setText("פיצה " + size + ", בצק " + crust);

        btnFinish.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int paymentId = rgPayment.getCheckedRadioButtonId();

                if (paymentId == -1) {
                    Toast.makeText(PaymentActivity.this, "בחרו אמצעי תשלום", Toast.LENGTH_SHORT).show();
                    return;
                }

                String paymentMethod;
                if (paymentId == R.id.rbCash) {
                    paymentMethod = "מזומן";
                } else {
                    paymentMethod = "אשראי";
                }

                Toast.makeText(PaymentActivity.this, "שולם ב" + paymentMethod + "! תודה!", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}