package com.example.coffeedatabase;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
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
        Button btnDelete = findViewById(R.id.btnDelete);
        Button btnGetById = findViewById(R.id.btnGetById);
        Button btnUpdate = findViewById(R.id.btnUpdate);
        Button btnShowAll = findViewById(R.id.btnShowAll);
        Button btnSearch = findViewById(R.id.btnSearch);
        Button btnShowByPrice = findViewById(R.id.btnShowByPrice);
        Button btnShowByPackaging = findViewById(R.id.btnShowByPackaging);
        Button btnShowByMassAndPrice = findViewById(R.id.btnShowByMassAndPrice);
        Button btnShowAlphabetically = findViewById(R.id.btnShowAlphabetically);

        // Set click listeners for buttons
        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showAddDialog();
            }
        });

        btnGetById.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showGetByIdDialog();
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

        btnShowAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showAll();
            }
        });

        btnSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dynamicSearch();
            }
        });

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

        // Show initial results
        showAll();
    }

    // Show dialog for adding a new coffee record
    private void showAddDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Add New Coffee");

        View viewInflated = getLayoutInflater().inflate(R.layout.add_update_dialog, null, false);
        EditText brandInput = viewInflated.findViewById(R.id.brandInput);
        Spinner packagingSpinner = viewInflated.findViewById(R.id.packagingSpinner);
        EditText massInput = viewInflated.findViewById(R.id.massInput);
        EditText priceInput = viewInflated.findViewById(R.id.priceInput);

        // Set up spinner with packaging options
        String[] packagingOptions = {"пакет", "стекло"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, 
                android.R.layout.simple_spinner_item, packagingOptions);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        packagingSpinner.setAdapter(adapter);

        builder.setView(viewInflated);

        builder.setPositiveButton("Add", (dialog, which) -> {
            String brand = brandInput.getText().toString().trim();
            String packaging = packagingSpinner.getSelectedItem().toString();
            String massStr = massInput.getText().toString().trim();
            String priceStr = priceInput.getText().toString().trim();

            if (TextUtils.isEmpty(brand) || TextUtils.isEmpty(massStr) || TextUtils.isEmpty(priceStr)) {
                Toast.makeText(MainActivity.this, "Please fill all required fields", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                int mass = Integer.parseInt(massStr);
                int price = Integer.parseInt(priceStr);
                
                Coffee coffee = new Coffee(brand, packaging, mass, price);
                long id = dbHandler.addCoffee(coffee);
                
                if (id != -1) {
                    Toast.makeText(MainActivity.this, "Coffee added successfully", Toast.LENGTH_SHORT).show();
                    updateRecyclerView(dbHandler.getAllCoffees());
                    showAll(); // Refresh display
                } else {
                    Toast.makeText(MainActivity.this, "Error adding coffee", Toast.LENGTH_SHORT).show();
                }
            } catch (NumberFormatException e) {
                Toast.makeText(MainActivity.this, "Please enter valid numbers for mass and price", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());

        builder.show();
    }

    // Show dialog for getting coffee by ID
    private void showGetByIdDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Get Coffee by ID");

        View viewInflated = getLayoutInflater().inflate(R.layout.add_update_dialog, null, false);
        EditText idInput = viewInflated.findViewById(R.id.idInput);
        idInput.setVisibility(View.VISIBLE);
        idInput.setHint("Enter ID");

        // Hide other fields since we only need ID
        viewInflated.findViewById(R.id.brandInput).setVisibility(View.GONE);
        viewInflated.findViewById(R.id.packagingSpinner).setVisibility(View.GONE);
        viewInflated.findViewById(R.id.massInput).setVisibility(View.GONE);
        viewInflated.findViewById(R.id.priceInput).setVisibility(View.GONE);

        builder.setView(viewInflated);

        builder.setPositiveButton("Get", (dialog, which) -> {
            String idStr = idInput.getText().toString().trim();
            
            if (TextUtils.isEmpty(idStr)) {
                Toast.makeText(MainActivity.this, "Please enter an ID", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                int id = Integer.parseInt(idStr);
                Coffee coffee = dbHandler.getCoffee(id);
                
                if (coffee != null) {
                    String result = "Coffee Information:\n";
                    result += "ID: " + coffee.getId() + "\n";
                    result += "Brand: " + coffee.getBrand() + "\n";
                    result += "Packaging: " + coffee.getPackaging() + "\n";
                    result += "Mass: " + coffee.getMass() + "g\n";
                    result += "Price: " + coffee.getPrice() + " rub\n";
                    
                    resultTextView.setText(result);
                    // Also update RecyclerView to show just this coffee
                    updateRecyclerView(List.of(coffee));
                } else {
                    Toast.makeText(MainActivity.this, "No coffee found with ID: " + id, Toast.LENGTH_SHORT).show();
                    resultTextView.setText("No coffee found with ID: " + id);
                }
            } catch (NumberFormatException e) {
                Toast.makeText(MainActivity.this, "Please enter a valid ID", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());

        builder.show();
    }

    // Show dialog for updating a coffee record
    private void showUpdateDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Update Coffee");

        View viewInflated = getLayoutInflater().inflate(R.layout.add_update_dialog, null, false);
        EditText idInput = viewInflated.findViewById(R.id.idInput);
        idInput.setVisibility(View.VISIBLE);
        idInput.setHint("Enter ID to update");
        EditText brandInput = viewInflated.findViewById(R.id.brandInput);
        Spinner packagingSpinner = viewInflated.findViewById(R.id.packagingSpinner);
        EditText massInput = viewInflated.findViewById(R.id.massInput);
        EditText priceInput = viewInflated.findViewById(R.id.priceInput);

        // Set up spinner with packaging options
        String[] packagingOptions = {"пакет", "стекло"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, 
                android.R.layout.simple_spinner_item, packagingOptions);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        packagingSpinner.setAdapter(adapter);

        builder.setView(viewInflated);

        builder.setPositiveButton("Update", (dialog, which) -> {
            String idStr = idInput.getText().toString().trim();
            String brand = brandInput.getText().toString().trim();
            String packaging = packagingSpinner.getSelectedItem().toString();
            String massStr = massInput.getText().toString().trim();
            String priceStr = priceInput.getText().toString().trim();

            if (TextUtils.isEmpty(idStr) || TextUtils.isEmpty(brand) || TextUtils.isEmpty(massStr) || TextUtils.isEmpty(priceStr)) {
                Toast.makeText(MainActivity.this, "Please fill all required fields", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                int id = Integer.parseInt(idStr);
                int mass = Integer.parseInt(massStr);
                int price = Integer.parseInt(priceStr);
                
                Coffee coffee = new Coffee(id, brand, packaging, mass, price);
                int result = dbHandler.updateCoffee(coffee);
                
                if (result > 0) {
                    Toast.makeText(MainActivity.this, "Coffee updated successfully", Toast.LENGTH_SHORT).show();
                    updateRecyclerView(dbHandler.getAllCoffees());
                    showAll(); // Refresh display
                } else {
                    Toast.makeText(MainActivity.this, "Error updating coffee", Toast.LENGTH_SHORT).show();
                }
            } catch (NumberFormatException e) {
                Toast.makeText(MainActivity.this, "Please enter valid numbers for ID, mass and price", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());

        builder.show();
    }

    // Show dialog for deleting a coffee record
    private void showDeleteDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Delete Coffee");

        View viewInflated = getLayoutInflater().inflate(R.layout.add_update_dialog, null, false);
        EditText idInput = viewInflated.findViewById(R.id.idInput);
        idInput.setVisibility(View.VISIBLE);
        idInput.setHint("Enter ID to delete");

        // Hide other fields since we only need ID
        viewInflated.findViewById(R.id.brandInput).setVisibility(View.GONE);
        viewInflated.findViewById(R.id.packagingSpinner).setVisibility(View.GONE);
        viewInflated.findViewById(R.id.massInput).setVisibility(View.GONE);
        viewInflated.findViewById(R.id.priceInput).setVisibility(View.GONE);

        builder.setView(viewInflated);

        builder.setPositiveButton("Delete", (dialog, which) -> {
            String idStr = idInput.getText().toString().trim();
            
            if (TextUtils.isEmpty(idStr)) {
                Toast.makeText(MainActivity.this, "Please enter an ID", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                int id = Integer.parseInt(idStr);
                Coffee coffee = dbHandler.getCoffee(id);
                
                if (coffee != null) {
                    dbHandler.deleteCoffee(coffee);
                    Toast.makeText(MainActivity.this, "Coffee deleted successfully", Toast.LENGTH_SHORT).show();
                    updateRecyclerView(dbHandler.getAllCoffees());
                    showAll(); // Refresh display
                } else {
                    Toast.makeText(MainActivity.this, "No coffee found with ID: " + id, Toast.LENGTH_SHORT).show();
                }
            } catch (NumberFormatException e) {
                Toast.makeText(MainActivity.this, "Please enter a valid ID", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());

        builder.show();
    }

    // Dynamic search by brand
    private void dynamicSearch() {
        String searchTerm = searchInput.getText().toString().trim();
        
        if (TextUtils.isEmpty(searchTerm)) {
            Toast.makeText(this, "Please enter a search term", Toast.LENGTH_SHORT).show();
            return;
        }

        List<Coffee> coffees = dbHandler.searchByBrand(searchTerm);
        String result = "Search results for: " + searchTerm + "\n";
        
        if (coffees.isEmpty()) {
            result += "No matching records found.";
        } else {
            for (Coffee coffee : coffees) {
                result += "ID: " + coffee.getId() + " - " + coffee.getBrand() + 
                        " (" + coffee.getPackaging() + ", " + coffee.getMass() + "g, " + 
                        coffee.getPrice() + " rub)\n";
            }
        }
        
        resultTextView.setText(result);
        updateRecyclerView(coffees);
    }

    // Display coffees by increasing price
    private void showByPrice() {
        List<Coffee> coffees = dbHandler.getCoffeeByIncreasingPrice();
        String result = "Coffees by increasing price:\n";
        for (Coffee coffee : coffees) {
            result += "ID: " + coffee.getId() + " - " + coffee.getBrand() + " - " + coffee.getPrice() + " rub\n";
        }
        resultTextView.setText(result);
        updateRecyclerView(coffees);
    }

    // Display coffees by packaging type
    private void showByPackaging() {
        List<Coffee> packetCoffees = dbHandler.getCoffeeByPackaging("пакет");
        List<Coffee> glassCoffees = dbHandler.getCoffeeByPackaging("стекло");
        
        String result = "Coffees in packets:\n";
        if (packetCoffees.isEmpty()) {
            result += "No packet coffees found.\n";
        } else {
            for (Coffee coffee : packetCoffees) {
                result += "ID: " + coffee.getId() + " - " + coffee.getBrand() + "\n";
            }
        }
        
        result += "\nCoffees in glass:\n";
        if (glassCoffees.isEmpty()) {
            result += "No glass coffees found.\n";
        } else {
            for (Coffee coffee : glassCoffees) {
                result += "ID: " + coffee.getId() + " - " + coffee.getBrand() + "\n";
            }
        }
        
        resultTextView.setText(result);
        // Show all coffees in the RecyclerView for this example
        updateRecyclerView(dbHandler.getAllCoffees());
    }

    // Display coffees with mass >= 150g and price <= 200 rub
    private void showByMassAndPrice() {
        List<Coffee> coffees = dbHandler.getCoffeeByMassAndPrice();
        String result = "Coffees with mass >= 150g and price <= 200 rub:\n";
        if (coffees.isEmpty()) {
            result += "No matching records found.";
        } else {
            for (Coffee coffee : coffees) {
                result += "ID: " + coffee.getId() + " - " + coffee.getBrand() + 
                        " (" + coffee.getMass() + "g, " + coffee.getPrice() + " rub)\n";
            }
        }
        resultTextView.setText(result);
        updateRecyclerView(coffees);
    }

    // Display coffees alphabetically
    private void showAlphabetically() {
        List<Coffee> coffees = dbHandler.getCoffeeAlphabetically();
        String result = "Coffees alphabetically:\n";
        for (Coffee coffee : coffees) {
            result += "ID: " + coffee.getId() + " - " + coffee.getBrand() + "\n";
        }
        resultTextView.setText(result);
        updateRecyclerView(coffees);
    }

    // Show all coffees
    private void showAll() {
        List<Coffee> coffees = dbHandler.getAllCoffees();
        String result = "All coffees:\n";
        for (Coffee coffee : coffees) {
            result += "ID: " + coffee.getId() + " - " + coffee.getBrand() + " - " + 
                    coffee.getPackaging() + " - " + coffee.getMass() + "g - " + 
                    coffee.getPrice() + " rub\n";
        }
        resultTextView.setText(result);
        updateRecyclerView(coffees);
    }

    // Update RecyclerView with new data
    private void updateRecyclerView(List<Coffee> coffees) {
        coffeeAdapter.updateCoffeeList(coffees);
    }
}