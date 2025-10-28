package com.example.a12listakraj1;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvCountries;
    private CountryAdapter adapter;
    private List<Country> countryList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rvCountries = findViewById(R.id.rvCountries);
        rvCountries.setLayoutManager(new LinearLayoutManager(this));


        countryList = new ArrayList<>();
        countryList.add(new Country("Polska"));
        countryList.add(new Country("Niemcy"));
        countryList.add(new Country("Francja"));
        countryList.add(new Country("Włochy"));
        countryList.add(new Country("Hiszpania"));
        countryList.add(new Country("Norwegia"));
        countryList.add(new Country("Szwecja"));
        countryList.add(new Country("Japonia"));
        countryList.add(new Country("Chiny"));
        countryList.add(new Country("Brazylia"));

        adapter = new CountryAdapter(countryList);
        rvCountries.setAdapter(adapter);
    }
}
