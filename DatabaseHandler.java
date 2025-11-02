package com.example.coffeedatabase;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHandler extends SQLiteOpenHelper {
    // Database Version
    private static final int DATABASE_VERSION = 1;

    // Database Name
    private static final String DATABASE_NAME = "coffeeManager";

    // Table name
    private static final String TABLE_COFFEE = "coffee";

    // Column names
    private static final String KEY_ID = "id";
    private static final String KEY_BRAND = "brand";
    private static final String KEY_PACKAGING = "packaging";
    private static final String KEY_MASS = "mass";
    private static final String KEY_PRICE = "price";

    public DatabaseHandler(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create table SQL query
        String CREATE_COFFEE_TABLE = "CREATE TABLE " + TABLE_COFFEE + "("
                + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," 
                + KEY_BRAND + " TEXT NOT NULL,"
                + KEY_PACKAGING + " TEXT NOT NULL,"
                + KEY_MASS + " INTEGER NOT NULL,"
                + KEY_PRICE + " INTEGER NOT NULL" + ")";
        
        db.execSQL(CREATE_COFFEE_TABLE);
        
        // Insert initial data
        insertInitialData(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Drop older table if existed
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_COFFEE);

        // Create tables again
        onCreate(db);
    }

    // Insert initial data as per the assignment
    private void insertInitialData(SQLiteDatabase db) {
        ContentValues values = new ContentValues();
        
        // 1. Jacobs, пакет, 95, 139
        values.put(KEY_BRAND, "Jacobs");
        values.put(KEY_PACKAGING, "пакет");
        values.put(KEY_MASS, 95);
        values.put(KEY_PRICE, 139);
        db.insert(TABLE_COFFEE, null, values);
        
        // 2. Carte Noire, стекло, 95, 283
        values.put(KEY_BRAND, "Carte Noire");
        values.put(KEY_PACKAGING, "стекло");
        values.put(KEY_MASS, 95);
        values.put(KEY_PRICE, 283);
        db.insert(TABLE_COFFEE, null, values);
        
        // 3. Ambassador, стекло, 100, 189
        values.put(KEY_BRAND, "Ambassador");
        values.put(KEY_PACKAGING, "стекло");
        values.put(KEY_MASS, 100);
        values.put(KEY_PRICE, 189);
        db.insert(TABLE_COFFEE, null, values);
        
        // 4. Moccona, стекло, 200, 349
        values.put(KEY_BRAND, "Moccona");
        values.put(KEY_PACKAGING, "стекло");
        values.put(KEY_MASS, 200);
        values.put(KEY_PRICE, 349);
        db.insert(TABLE_COFFEE, null, values);
        
        // 5. Nescafe, пакет, 170, 193
        values.put(KEY_BRAND, "Nescafe");
        values.put(KEY_PACKAGING, "пакет");
        values.put(KEY_MASS, 170);
        values.put(KEY_PRICE, 193);
        db.insert(TABLE_COFFEE, null, values);
        
        // 6. Jokey, пакет, 170, 135
        values.put(KEY_BRAND, "Jokey");
        values.put(KEY_PACKAGING, "пакет");
        values.put(KEY_MASS, 170);
        values.put(KEY_PRICE, 135);
        db.insert(TABLE_COFFEE, null, values);
        
        // 7. Elite, стекло, 200, 284
        values.put(KEY_BRAND, "Elite");
        values.put(KEY_PACKAGING, "стекло");
        values.put(KEY_MASS, 200);
        values.put(KEY_PRICE, 284);
        db.insert(TABLE_COFFEE, null, values);
        
        // 8. Imperial, стекло, 90, 146
        values.put(KEY_BRAND, "Imperial");
        values.put(KEY_PACKAGING, "стекло");
        values.put(KEY_MASS, 90);
        values.put(KEY_PRICE, 146);
        db.insert(TABLE_COFFEE, null, values);
    }

    /**
     * Adding new coffee
     */
    public long addCoffee(Coffee coffee) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(KEY_BRAND, coffee.getBrand());
        values.put(KEY_PACKAGING, coffee.getPackaging());
        values.put(KEY_MASS, coffee.getMass());
        values.put(KEY_PRICE, coffee.getPrice());

        // Inserting Row
        long id = db.insert(TABLE_COFFEE, null, values);
        db.close(); // Closing database connection
        return id;
    }

    /**
     * Getting single coffee
     */
    public Coffee getCoffee(int id) {
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(TABLE_COFFEE, 
                new String[] { KEY_ID, KEY_BRAND, KEY_PACKAGING, KEY_MASS, KEY_PRICE }, 
                KEY_ID + "=?",
                new String[] { String.valueOf(id) }, null, null, null, null);

        if (cursor != null) {
            cursor.moveToFirst();
        }

        if (cursor != null && cursor.getCount() > 0) {
            Coffee coffee = new Coffee(
                    cursor.getInt(0), // id
                    cursor.getString(1), // brand
                    cursor.getString(2), // packaging
                    cursor.getInt(3), // mass
                    cursor.getInt(4) // price
            );
            cursor.close();
            db.close();
            return coffee;
        } else {
            if (cursor != null) cursor.close();
            db.close();
            return null;
        }
    }

    /**
     * Getting all coffees
     */
    public List<Coffee> getAllCoffees() {
        List<Coffee> coffeeList = new ArrayList<Coffee>();
        String selectQuery = "SELECT * FROM " + TABLE_COFFEE;

        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Coffee coffee = new Coffee();
                coffee.setId(cursor.getInt(0));
                coffee.setBrand(cursor.getString(1));
                coffee.setPackaging(cursor.getString(2));
                coffee.setMass(cursor.getInt(3));
                coffee.setPrice(cursor.getInt(4));

                coffeeList.add(coffee);
            } while (cursor.moveToNext());
        }
        
        cursor.close();
        db.close();
        return coffeeList;
    }

    /**
     * Updating single coffee
     */
    public int updateCoffee(Coffee coffee) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(KEY_BRAND, coffee.getBrand());
        values.put(KEY_PACKAGING, coffee.getPackaging());
        values.put(KEY_MASS, coffee.getMass());
        values.put(KEY_PRICE, coffee.getPrice());

        // Updating row
        int result = db.update(TABLE_COFFEE, values, KEY_ID + " = ?",
                new String[] { String.valueOf(coffee.getId()) });
        db.close();
        return result;
    }

    /**
     * Deleting single coffee
     */
    public void deleteCoffee(Coffee coffee) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_COFFEE, KEY_ID + " = ?",
                new String[] { String.valueOf(coffee.getId()) });
        db.close();
    }

    /**
     * Getting coffees count
     */
    public int getCoffeesCount() {
        String countQuery = "SELECT * FROM " + TABLE_COFFEE;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(countQuery, null);
        int count = cursor.getCount();
        cursor.close();
        db.close();
        return count;
    }

    /**
     * Dynamic search by brand
     */
    public List<Coffee> searchByBrand(String brand) {
        List<Coffee> coffeeList = new ArrayList<Coffee>();
        String selectQuery = "SELECT * FROM " + TABLE_COFFEE + 
                " WHERE " + KEY_BRAND + " LIKE ?";

        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"%" + brand + "%"});

        if (cursor.moveToFirst()) {
            do {
                Coffee coffee = new Coffee();
                coffee.setId(cursor.getInt(0));
                coffee.setBrand(cursor.getString(1));
                coffee.setPackaging(cursor.getString(2));
                coffee.setMass(cursor.getInt(3));
                coffee.setPrice(cursor.getInt(4));

                coffeeList.add(coffee);
            } while (cursor.moveToNext());
        }
        
        cursor.close();
        db.close();
        return coffeeList;
    }

    /**
     * Dynamic search by packaging
     */
    public List<Coffee> searchByPackaging(String packaging) {
        List<Coffee> coffeeList = new ArrayList<Coffee>();
        String selectQuery = "SELECT * FROM " + TABLE_COFFEE + 
                " WHERE " + KEY_PACKAGING + " LIKE ?";

        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"%" + packaging + "%"});

        if (cursor.moveToFirst()) {
            do {
                Coffee coffee = new Coffee();
                coffee.setId(cursor.getInt(0));
                coffee.setBrand(cursor.getString(1));
                coffee.setPackaging(cursor.getString(2));
                coffee.setMass(cursor.getInt(3));
                coffee.setPrice(cursor.getInt(4));

                coffeeList.add(coffee);
            } while (cursor.moveToNext());
        }
        
        cursor.close();
        db.close();
        return coffeeList;
    }

    /**
     * Dynamic search by mass range
     */
    public List<Coffee> searchByMass(int minMass, int maxMass) {
        List<Coffee> coffeeList = new ArrayList<Coffee>();
        String selectQuery = "SELECT * FROM " + TABLE_COFFEE + 
                " WHERE " + KEY_MASS + " BETWEEN ? AND ?";

        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{String.valueOf(minMass), String.valueOf(maxMass)});

        if (cursor.moveToFirst()) {
            do {
                Coffee coffee = new Coffee();
                coffee.setId(cursor.getInt(0));
                coffee.setBrand(cursor.getString(1));
                coffee.setPackaging(cursor.getString(2));
                coffee.setMass(cursor.getInt(3));
                coffee.setPrice(cursor.getInt(4));

                coffeeList.add(coffee);
            } while (cursor.moveToNext());
        }
        
        cursor.close();
        db.close();
        return coffeeList;
    }

    /**
     * Dynamic search by price range
     */
    public List<Coffee> searchByPrice(int minPrice, int maxPrice) {
        List<Coffee> coffeeList = new ArrayList<Coffee>();
        String selectQuery = "SELECT * FROM " + TABLE_COFFEE + 
                " WHERE " + KEY_PRICE + " BETWEEN ? AND ?";

        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{String.valueOf(minPrice), String.valueOf(maxPrice)});

        if (cursor.moveToFirst()) {
            do {
                Coffee coffee = new Coffee();
                coffee.setId(cursor.getInt(0));
                coffee.setBrand(cursor.getString(1));
                coffee.setPackaging(cursor.getString(2));
                coffee.setMass(cursor.getInt(3));
                coffee.setPrice(cursor.getInt(4));

                coffeeList.add(coffee);
            } while (cursor.moveToNext());
        }
        
        cursor.close();
        db.close();
        return coffeeList;
    }

    /**
     * Dynamic search by all fields
     */
    public List<Coffee> searchCoffees(String brand, String packaging, Integer minMass, Integer maxMass, Integer minPrice, Integer maxPrice) {
        List<Coffee> coffeeList = new ArrayList<Coffee>();
        
        StringBuilder selectQuery = new StringBuilder("SELECT * FROM " + TABLE_COFFEE + " WHERE 1=1");
        List<String> args = new ArrayList<>();
        
        if (brand != null && !brand.isEmpty()) {
            selectQuery.append(" AND ").append(KEY_BRAND).append(" LIKE ?");
            args.add("%" + brand + "%");
        }
        
        if (packaging != null && !packaging.isEmpty()) {
            selectQuery.append(" AND ").append(KEY_PACKAGING).append(" LIKE ?");
            args.add("%" + packaging + "%");
        }
        
        if (minMass != null) {
            selectQuery.append(" AND ").append(KEY_MASS).append(" >= ?");
            args.add(String.valueOf(minMass));
        }
        
        if (maxMass != null) {
            selectQuery.append(" AND ").append(KEY_MASS).append(" <= ?");
            args.add(String.valueOf(maxMass));
        }
        
        if (minPrice != null) {
            selectQuery.append(" AND ").append(KEY_PRICE).append(" >= ?");
            args.add(String.valueOf(minPrice));
        }
        
        if (maxPrice != null) {
            selectQuery.append(" AND ").append(KEY_PRICE).append(" <= ?");
            args.add(String.valueOf(maxPrice));
        }

        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery.toString(), args.toArray(new String[0]));

        if (cursor.moveToFirst()) {
            do {
                Coffee coffee = new Coffee();
                coffee.setId(cursor.getInt(0));
                coffee.setBrand(cursor.getString(1));
                coffee.setPackaging(cursor.getString(2));
                coffee.setMass(cursor.getInt(3));
                coffee.setPrice(cursor.getInt(4));

                coffeeList.add(coffee);
            } while (cursor.moveToNext());
        }
        
        cursor.close();
        db.close();
        return coffeeList;
    }

    /**
     * Get brands in order of increasing price
     */
    public List<Coffee> getCoffeeByIncreasingPrice() {
        List<Coffee> coffeeList = new ArrayList<Coffee>();
        String selectQuery = "SELECT * FROM " + TABLE_COFFEE + " ORDER BY " + KEY_PRICE + " ASC";

        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Coffee coffee = new Coffee();
                coffee.setId(cursor.getInt(0));
                coffee.setBrand(cursor.getString(1));
                coffee.setPackaging(cursor.getString(2));
                coffee.setMass(cursor.getInt(3));
                coffee.setPrice(cursor.getInt(4));

                coffeeList.add(coffee);
            } while (cursor.moveToNext());
        }
        
        cursor.close();
        db.close();
        return coffeeList;
    }

    /**
     * Get brands in packets and glass separately
     */
    public List<Coffee> getCoffeeByPackaging(String packaging) {
        List<Coffee> coffeeList = new ArrayList<Coffee>();
        String selectQuery = "SELECT * FROM " + TABLE_COFFEE + 
                " WHERE " + KEY_PACKAGING + " = '" + packaging + "'";

        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Coffee coffee = new Coffee();
                coffee.setId(cursor.getInt(0));
                coffee.setBrand(cursor.getString(1));
                coffee.setPackaging(cursor.getString(2));
                coffee.setMass(cursor.getInt(3));
                coffee.setPrice(cursor.getInt(4));

                coffeeList.add(coffee);
            } while (cursor.moveToNext());
        }
        
        cursor.close();
        db.close();
        return coffeeList;
    }

    /**
     * Get coffee with mass >= 150g and price <= 200 rub
     */
    public List<Coffee> getCoffeeByMassAndPrice() {
        List<Coffee> coffeeList = new ArrayList<Coffee>();
        String selectQuery = "SELECT * FROM " + TABLE_COFFEE + 
                " WHERE " + KEY_MASS + " >= 150 AND " + KEY_PRICE + " <= 200";

        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Coffee coffee = new Coffee();
                coffee.setId(cursor.getInt(0));
                coffee.setBrand(cursor.getString(1));
                coffee.setPackaging(cursor.getString(2));
                coffee.setMass(cursor.getInt(3));
                coffee.setPrice(cursor.getInt(4));

                coffeeList.add(coffee);
            } while (cursor.moveToNext());
        }
        
        cursor.close();
        db.close();
        return coffeeList;
    }

    /**
     * Get brands in alphabetical order
     */
    public List<Coffee> getCoffeeAlphabetically() {
        List<Coffee> coffeeList = new ArrayList<Coffee>();
        String selectQuery = "SELECT * FROM " + TABLE_COFFEE + " ORDER BY " + KEY_BRAND + " ASC";

        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Coffee coffee = new Coffee();
                coffee.setId(cursor.getInt(0));
                coffee.setBrand(cursor.getString(1));
                coffee.setPackaging(cursor.getString(2));
                coffee.setMass(cursor.getInt(3));
                coffee.setPrice(cursor.getInt(4));

                coffeeList.add(coffee);
            } while (cursor.moveToNext());
        }
        
        cursor.close();
        db.close();
        return coffeeList;
    }
}