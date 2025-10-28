package com.example.a12produkty2;

import android.os.Bundle;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView listView = findViewById(R.id.productListView);

        List<Product> products = new ArrayList<>();
        products.add(new Product("Mleko", 2.5f));
        products.add(new Product("Chleb", 1.8f));
        products.add(new Product("Ser", 4.2f));
        products.add(new Product("Jajka", 3.5f));
        products.add(new Product("Masło", 5.0f));
        products.add(new Product("Pomarańcze", 3.0f));
        products.add(new Product("Banany", 2.2f));
        products.add(new Product("Kurczak", 8.5f));
        products.add(new Product("Ryż", 2.9f));
        products.add(new Product("Czekolada", 1.5f));

        ProductAdapter adapter = new ProductAdapter(this, products);
        listView.setAdapter(adapter);
    }
}
