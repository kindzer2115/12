package com.example.a12grid5;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView usersRecyclerView;
    private UsersAdapter usersAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        usersRecyclerView = findViewById(R.id.usersRecyclerView);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2);
        usersRecyclerView.setLayoutManager(gridLayoutManager);

        usersAdapter = new UsersAdapter(getUsersList());
        usersRecyclerView.setAdapter(usersAdapter);
    }

    private List<User> getUsersList() {
        List<User> users = new ArrayList<>();
        users.add(new User("Jan", "Kowalski"));
        users.add(new User("Anna", "Nowak"));
        users.add(new User("Piotr", "Wiśniewski"));
        users.add(new User("Kasia", "Lewandowska"));
        return users;
    }
}
