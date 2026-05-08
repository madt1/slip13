package com.example.slip13b;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SearchView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ArrayList<String> itemList;
    ArrayAdapter<String> adapter;
    ListView listView;
    EditText etItem;
    Button btnAdd, btnDelete;
    SearchView searchView;
    int selectedPosition = -1; // To track which item is clicked

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize UI components
        listView = findViewById(R.id.listView);
        etItem = findViewById(R.id.etItem);
        btnAdd = findViewById(R.id.btnAdd);
        btnDelete = findViewById(R.id.btnDelete);
        searchView = findViewById(R.id.searchView);

        // Initialize Data Source and Adapter
        itemList = new ArrayList<>();
        itemList.add("Android");
        itemList.add("iPhone");
        itemList.add("Windows");

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, itemList);
        listView.setAdapter(adapter);

        // --- INSERT OPERATION ---
        btnAdd.setOnClickListener(v -> {
            String newItem = etItem.getText().toString().trim();
            if (!newItem.isEmpty()) {
                itemList.add(newItem);
                adapter.notifyDataSetChanged(); // Refresh the list
                etItem.setText("");
                Toast.makeText(this, "Added: " + newItem, Toast.LENGTH_SHORT).show();
            }
        });

        // Track selection for deletion
        listView.setOnItemClickListener((parent, view, position, id) -> {
            selectedPosition = position;
            String itemValue = (String) listView.getItemAtPosition(position);
            etItem.setText(itemValue); // Put text in entry for editing or reference
        });

        // --- DELETE OPERATION ---
        btnDelete.setOnClickListener(v -> {
            if (selectedPosition != -1 && !itemList.isEmpty()) {
                String removedItem = itemList.get(selectedPosition);
                itemList.remove(selectedPosition);
                adapter.notifyDataSetChanged();
                etItem.setText("");
                selectedPosition = -1; // Reset selection
                Toast.makeText(this, "Deleted: " + removedItem, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Select an item first", Toast.LENGTH_SHORT).show();
            }
        });

        // --- SEARCH OPERATION ---
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                adapter.getFilter().filter(newText); // Filter the adapter in real-time
                return false;
            }
        });
    }
}