package com.example.orderpizza;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    RadioGroup rgSize;
    RadioGroup rgCrust;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        rgSize = findViewById(R.id.rgSize);
        rgCrust = findViewById(R.id.rgCrust);


        Button btnOrder = findViewById(R.id.btnOrder);
        btnOrder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int checkedId = rgSize.getCheckedRadioButtonId();


                String size;
                if (checkedId == R.id.rbSmall) {
                    size = "קטנה";
                } else if (checkedId == R.id.rbMedium) {
                    size = "בינונית";
                } else {
                    size = "משפחתית";
                }

                int crustId = rgCrust.getCheckedRadioButtonId();

                if (crustId == -1) {
                    Toast.makeText(MainActivity.this, "בחרו סוג בצק לפני ההזמנה", Toast.LENGTH_SHORT).show();
                    return;
                }

                String crust;
                if (crustId == R.id.rbThin) {
                    crust = "דק";
                } else {
                    crust = "עבה";
                }

                Toast.makeText(MainActivity.this, "נבחר: " + size + ", " + crust, Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(MainActivity.this, SummaryActivity.class);
                intent.putExtra("size", size);
                intent.putExtra("crust", crust);
                startActivity(intent);
            }
        });
    }




}