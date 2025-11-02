package com.example.coffeedatabase;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private DatabaseHandler dbHandler;
    private RecyclerView recyclerView;
    private CoffeeAdapter coffeeAdapter;
    private TextView resultTextView;
    private EditText searchInput;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize database handler
        dbHandler = new DatabaseHandler(this);

        // Initialize UI components
        recyclerView = findViewById(R.id.coffeeRecyclerView);
        resultTextView = findViewById(R.id.resultTextView);
        searchInput = findViewById(R.id.searchInput);
        
        // Set up RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        List<Coffee> coffeeList = dbHandler.getAllCoffees();
        coffeeAdapter = new CoffeeAdapter(coffeeList);
        recyclerView.setAdapter(coffeeAdapter);

        // Initialize buttons
        Button btnAdd = findViewById(R.id.btnAdd);
        Button btnUpdate = findViewById(R.id.btnUpdate);
        Button btnDelete = findViewById(R.id.btnDelete);
        Button btnSearch = findViewById(R.id.btnSearch);
        Button btnShowByPrice = findViewById(R.id.btnShowByPrice);
        Button btnShowByPackaging = findViewById(R.id.btnShowByPackaging);
        Button btnShowByMassAndPrice = findViewById(R.id.btnShowByMassAndPrice);
        Button btnShowAlphabetically = findViewById(R.id.btnShowAlphabetically);
        Button btnShowAll = findViewById(R.id.btnShowAll);
        Button btnAdvancedSearch = findViewById(R.id.btnAdvancedSearch);

        // Set click listeners for management buttons
        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showAddDialog();
            }
        });

        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showUpdateDialog();
            }
        });

        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDeleteDialog();
            }
        });

        btnSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                performSearch();
            }
        });

        // Set click listeners for display buttons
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

        btnAdvancedSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showAdvancedSearchDialog();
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

    // Show dialog for adding a new coffee record
    private void showAddDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = getLayoutInflater().inflate(R.layout.add_update_dialog, null);
        builder.setView(dialogView);
        
        EditText brandInput = dialogView.findViewById(R.id.brandInput);
        EditText packagingInput = dialogView.findViewById(R.id.packagingInput);
        EditText massInput = dialogView.findViewById(R.id.massInput);
        EditText priceInput = dialogView.findViewById(R.id.priceInput);
        
        builder.setTitle("Add New Coffee")
                .setPositiveButton("Add", (dialog, which) -> {
                    String brand = brandInput.getText().toString().trim();
                    String packaging = packagingInput.getText().toString().trim();
                    String massStr = massInput.getText().toString().trim();
                    String priceStr = priceInput.getText().toString().trim();
                    
                    if (TextUtils.isEmpty(brand) || TextUtils.isEmpty(packaging) || 
                        TextUtils.isEmpty(massStr) || TextUtils.isEmpty(priceStr)) {
                        Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    
                    try {
                        int mass = Integer.parseInt(massStr);
                        int price = Integer.parseInt(priceStr);
                        
                        Coffee newCoffee = new Coffee(brand, packaging, mass, price);
                        long result = dbHandler.addCoffee(newCoffee);
                        
                        if (result != -1) {
                            Toast.makeText(this, "Coffee added successfully", Toast.LENGTH_SHORT).show();
                            updateRecyclerView(dbHandler.getAllCoffees());
                            showAll(); // Refresh the display
                        } else {
                            Toast.makeText(this, "Error adding coffee", Toast.LENGTH_SHORT).show();
                        }
                    } catch (NumberFormatException e) {
                        Toast.makeText(this, "Please enter valid numbers for mass and price", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    // Show dialog for updating an existing coffee record
    private void showUpdateDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = getLayoutInflater().inflate(R.layout.add_update_dialog, null);
        builder.setView(dialogView);
        
        EditText idInput = new EditText(this);
        idInput.setHint("Enter Coffee ID to update");
        
        EditText brandInput = dialogView.findViewById(R.id.brandInput);
        EditText packagingInput = dialogView.findViewById(R.id.packagingInput);
        EditText massInput = dialogView.findViewById(R.id.massInput);
        EditText priceInput = dialogView.findViewById(R.id.priceInput);
        
        // Create layout for ID input
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(LinearLayout.VERTICAL);
        linearLayout.addView(idInput);
        linearLayout.addView(dialogView);
        
        builder.setTitle("Update Coffee")
                .setView(linearLayout)
                .setPositiveButton("Update", (dialog, which) -> {
                    String idStr = idInput.getText().toString().trim();
                    String brand = brandInput.getText().toString().trim();
                    String packaging = packagingInput.getText().toString().trim();
                    String massStr = massInput.getText().toString().trim();
                    String priceStr = priceInput.getText().toString().trim();
                    
                    if (TextUtils.isEmpty(idStr) || TextUtils.isEmpty(brand) || TextUtils.isEmpty(packaging) || 
                        TextUtils.isEmpty(massStr) || TextUtils.isEmpty(priceStr)) {
                        Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    
                    try {
                        int id = Integer.parseInt(idStr);
                        int mass = Integer.parseInt(massStr);
                        int price = Integer.parseInt(priceStr);
                        
                        Coffee coffee = dbHandler.getCoffee(id);
                        if (coffee != null) {
                            coffee.setBrand(brand);
                            coffee.setPackaging(packaging);
                            coffee.setMass(mass);
                            coffee.setPrice(price);
                            
                            int result = dbHandler.updateCoffee(coffee);
                            
                            if (result > 0) {
                                Toast.makeText(this, "Coffee updated successfully", Toast.LENGTH_SHORT).show();
                                updateRecyclerView(dbHandler.getAllCoffees());
                                showAll(); // Refresh the display
                            } else {
                                Toast.makeText(this, "Error updating coffee", Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            Toast.makeText(this, "Coffee with ID " + id + " not found", Toast.LENGTH_SHORT).show();
                        }
                    } catch (NumberFormatException e) {
                        Toast.makeText(this, "Please enter valid numbers for ID, mass and price", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    // Show dialog for deleting a coffee record
    private void showDeleteDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        EditText idInput = new EditText(this);
        idInput.setHint("Enter Coffee ID to delete");
        
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(LinearLayout.VERTICAL);
        linearLayout.setPadding(32, 32, 32, 32);
        linearLayout.addView(idInput);
        
        builder.setTitle("Delete Coffee")
                .setView(linearLayout)
                .setPositiveButton("Delete", (dialog, which) -> {
                    String idStr = idInput.getText().toString().trim();
                    
                    if (TextUtils.isEmpty(idStr)) {
                        Toast.makeText(this, "Please enter an ID", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    
                    try {
                        int id = Integer.parseInt(idStr);
                        
                        Coffee coffee = dbHandler.getCoffee(id);
                        if (coffee != null) {
                            dbHandler.deleteCoffee(coffee);
                            Toast.makeText(this, "Coffee deleted successfully", Toast.LENGTH_SHORT).show();
                            updateRecyclerView(dbHandler.getAllCoffees());
                            showAll(); // Refresh the display
                        } else {
                            Toast.makeText(this, "Coffee with ID " + id + " not found", Toast.LENGTH_SHORT).show();
                        }
                    } catch (NumberFormatException e) {
                        Toast.makeText(this, "Please enter a valid ID number", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    // Perform search based on the search input
    private void performSearch() {
        String query = searchInput.getText().toString().trim();
        
        if (TextUtils.isEmpty(query)) {
            Toast.makeText(this, "Please enter search query", Toast.LENGTH_SHORT).show();
            return;
        }
        
        // First try searching by brand
        List<Coffee> results = dbHandler.searchByBrand(query);
        
        // If no results found by brand, try searching by packaging
        if (results.isEmpty()) {
            results = dbHandler.searchByPackaging(query);
        }
        
        if (results.isEmpty()) {
            try {
                // Try searching by mass if the query is a number
                int mass = Integer.parseInt(query);
                results = dbHandler.searchByMass(mass, mass); // exact match
            } catch (NumberFormatException e) {
                // Not a number, continue
            }
        }
        
        if (results.isEmpty()) {
            try {
                // Try searching by price if the query is a number
                int price = Integer.parseInt(query);
                results = dbHandler.searchByPrice(price, price); // exact match
            } catch (NumberFormatException e) {
                // Not a number, continue
            }
        }
        
        if (results.isEmpty()) {
            Toast.makeText(this, "No results found", Toast.LENGTH_SHORT).show();
        } else {
            updateRecyclerView(results);
            String resultText = "Search results (" + results.size() + "):\n";
            for (Coffee coffee : results) {
                resultText += coffee.getBrand() + " - " + coffee.getPackaging() + " - " + 
                        coffee.getMass() + "g - " + coffee.getPrice() + " rub\n";
            }
            resultTextView.setText(resultText);
        }
    }
    
    // Perform advanced search by all fields
    private void performAdvancedSearch(String brand, String packaging, Integer minMass, Integer maxMass, Integer minPrice, Integer maxPrice) {
        List<Coffee> results = dbHandler.searchCoffees(brand, packaging, minMass, maxMass, minPrice, maxPrice);
        
        if (results.isEmpty()) {
            Toast.makeText(this, "No results found", Toast.LENGTH_SHORT).show();
        } else {
            updateRecyclerView(results);
            String resultText = "Advanced search results (" + results.size() + "):\n";
            for (Coffee coffee : results) {
                resultText += coffee.getBrand() + " - " + coffee.getPackaging() + " - " + 
                        coffee.getMass() + "g - " + coffee.getPrice() + " rub\n";
            }
            resultTextView.setText(resultText);
        }
    }
    
    // Show dialog for advanced search by all fields
    private void showAdvancedSearchDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = getLayoutInflater().inflate(R.layout.advanced_search_dialog, null);
        builder.setView(dialogView);
        
        EditText brandInput = dialogView.findViewById(R.id.brandSearchInput);
        EditText packagingInput = dialogView.findViewById(R.id.packagingSearchInput);
        EditText minMassInput = dialogView.findViewById(R.id.minMassInput);
        EditText maxMassInput = dialogView.findViewById(R.id.maxMassInput);
        EditText minPriceInput = dialogView.findViewById(R.id.minPriceInput);
        EditText maxPriceInput = dialogView.findViewById(R.id.maxPriceInput);
        
        builder.setTitle("Advanced Search")
                .setPositiveButton("Search", (dialog, which) -> {
                    String brand = brandInput.getText().toString().trim();
                    String packaging = packagingInput.getText().toString().trim();
                    String minMassStr = minMassInput.getText().toString().trim();
                    String maxMassStr = maxMassInput.getText().toString().trim();
                    String minPriceStr = minPriceInput.getText().toString().trim();
                    String maxPriceStr = maxPriceInput.getText().toString().trim();
                    
                    Integer minMass = null;
                    Integer maxMass = null;
                    Integer minPrice = null;
                    Integer maxPrice = null;
                    
                    if (!TextUtils.isEmpty(minMassStr)) {
                        try {
                            minMass = Integer.parseInt(minMassStr);
                        } catch (NumberFormatException e) {
                            Toast.makeText(this, "Invalid minimum mass value", Toast.LENGTH_SHORT).show();
                            return;
                        }
                    }
                    
                    if (!TextUtils.isEmpty(maxMassStr)) {
                        try {
                            maxMass = Integer.parseInt(maxMassStr);
                        } catch (NumberFormatException e) {
                            Toast.makeText(this, "Invalid maximum mass value", Toast.LENGTH_SHORT).show();
                            return;
                        }
                    }
                    
                    if (!TextUtils.isEmpty(minPriceStr)) {
                        try {
                            minPrice = Integer.parseInt(minPriceStr);
                        } catch (NumberFormatException e) {
                            Toast.makeText(this, "Invalid minimum price value", Toast.LENGTH_SHORT).show();
                            return;
                        }
                    }
                    
                    if (!TextUtils.isEmpty(maxPriceStr)) {
                        try {
                            maxPrice = Integer.parseInt(maxPriceStr);
                        } catch (NumberFormatException e) {
                            Toast.makeText(this, "Invalid maximum price value", Toast.LENGTH_SHORT).show();
                            return;
                        }
                    }
                    
                    if (minMass != null && maxMass != null && minMass > maxMass) {
                        Toast.makeText(this, "Minimum mass cannot be greater than maximum mass", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    
                    if (minPrice != null && maxPrice != null && minPrice > maxPrice) {
                        Toast.makeText(this, "Minimum price cannot be greater than maximum price", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    
                    performAdvancedSearch(brand, packaging, minMass, maxMass, minPrice, maxPrice);
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}