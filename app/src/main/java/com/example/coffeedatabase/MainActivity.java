package com.example.coffeedatabase;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private DatabaseHandler dbHandler;
    private RecyclerView recyclerView;
    private CoffeeAdapter coffeeAdapter;
    private TextView resultTextView;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize database handler
        dbHandler = new DatabaseHandler(this);

        // Initialize UI components
        recyclerView = findViewById(R.id.coffeeRecyclerView);
        resultTextView = findViewById(R.id.resultTextView);
        
        // Set up RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        List<Coffee> coffeeList = dbHandler.getAllCoffees();
        coffeeAdapter = new CoffeeAdapter(coffeeList);
        recyclerView.setAdapter(coffeeAdapter);

        // Initialize buttons
        Button btnShowByPrice = findViewById(R.id.btnShowByPrice);
        Button btnShowByPackaging = findViewById(R.id.btnShowByPackaging);
        Button btnShowByMassAndPrice = findViewById(R.id.btnShowByMassAndPrice);
        Button btnShowAlphabetically = findViewById(R.id.btnShowAlphabetically);
        Button btnShowAll = findViewById(R.id.btnShowAll);

        // Set click listeners for buttons
        btnShowByPrice.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showByPrice();
            }
        });

        btnShowByPackaging.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showByPackaging();
            }
        });

        btnShowByMassAndPrice.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showByMassAndPrice();
            }
        });

        btnShowAlphabetically.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showAlphabetically();
            }
        });

        btnShowAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showAll();
            }
        });

        // Show initial results
        showAll();
    }

    // Display coffees by increasing price
    private void showByPrice() {
        List<Coffee> coffees = dbHandler.getCoffeeByIncreasingPrice();
        String result = "Coffees by increasing price:\n";
        for (Coffee coffee : coffees) {
            result += coffee.getBrand() + " - " + coffee.getPrice() + " rub\n";
        }
        resultTextView.setText(result);
        updateRecyclerView(coffees);
    }

    // Display coffees by packaging type
    private void showByPackaging() {
        List<Coffee> packetCoffees = dbHandler.getCoffeeByPackaging("пакет");
        List<Coffee> glassCoffees = dbHandler.getCoffeeByPackaging("стекло");
        
        String result = "Coffees in packets:\n";
        for (Coffee coffee : packetCoffees) {
            result += coffee.getBrand() + "\n";
        }
        result += "\nCoffees in glass:\n";
        for (Coffee coffee : glassCoffees) {
            result += coffee.getBrand() + "\n";
        }
        
        resultTextView.setText(result);
        // Show all coffees in the RecyclerView for this example
        updateRecyclerView(dbHandler.getAllCoffees());
    }

    // Display coffees with mass >= 150g and price <= 200 rub
    private void showByMassAndPrice() {
        List<Coffee> coffees = dbHandler.getCoffeeByMassAndPrice();
        String result = "Coffees with mass >= 150g and price <= 200 rub:\n";
        for (Coffee coffee : coffees) {
            result += coffee.getBrand() + " (" + coffee.getMass() + "g, " + coffee.getPrice() + " rub)\n";
        }
        resultTextView.setText(result);
        updateRecyclerView(coffees);
    }

    // Display coffees alphabetically
    private void showAlphabetically() {
        List<Coffee> coffees = dbHandler.getCoffeeAlphabetically();
        String result = "Coffees alphabetically:\n";
        for (Coffee coffee : coffees) {
            result += coffee.getBrand() + "\n";
        }
        resultTextView.setText(result);
        updateRecyclerView(coffees);
    }

    // Show all coffees
    private void showAll() {
        List<Coffee> coffees = dbHandler.getAllCoffees();
        String result = "All coffees:\n";
        for (Coffee coffee : coffees) {
            result += coffee.getBrand() + " - " + coffee.getPackaging() + " - " + 
                    coffee.getMass() + "g - " + coffee.getPrice() + " rub\n";
        }
        resultTextView.setText(result);
        updateRecyclerView(coffees);
    }

    // Update RecyclerView with new data
    private void updateRecyclerView(List<Coffee> coffees) {
        coffeeAdapter.updateCoffeeList(coffees);
    }
}