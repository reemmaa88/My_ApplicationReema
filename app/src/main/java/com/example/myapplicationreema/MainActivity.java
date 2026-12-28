package com.example.myapplicationreema;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private AndroidVersionAdapter adapter;
    private List<AndroidVersion> versionList;
    private Button btnSort;
    private boolean sortByNameAsc = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerViewVersions);
        btnSort = findViewById(R.id.btnSort);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        versionList = createAndroidVersions();

        adapter = new AndroidVersionAdapter(versionList, item -> {
            String message = "You selected: " + item.getCodeName() + " (" + item.getVersion() + ")";
            Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show();
        });

        recyclerView.setAdapter(adapter);

        btnSort.setOnClickListener(v -> {
            if (sortByNameAsc) {
                Collections.sort(versionList, Comparator.comparing(
                        AndroidVersion::getCodeName, String.CASE_INSENSITIVE_ORDER));
                btnSort.setText("Sorted: A → Z (Tap for Version Desc)");
            } else {
                Collections.sort(versionList, (a, b) ->
                        Double.compare(extractMajorVersion(b.getVersion()), extractMajorVersion(a.getVersion())));
                btnSort.setText("Sorted: Version Desc (Tap for A → Z)");
            }
            sortByNameAsc = !sortByNameAsc;
            adapter.notifyDataSetChanged();
        });
    }

    private double extractMajorVersion(String versionStr) {
        try {
            String firstPart = versionStr.split("-")[0].trim();
            String[] parts = firstPart.split("\\.");
            if (parts.length >= 2) {
                return Double.parseDouble(parts[0] + "." + parts[1]);
            }
            return Double.parseDouble(firstPart);
        } catch (Exception e) {
            return 0.0;
        }
    }

    private List<AndroidVersion> createAndroidVersions() {
        List<AndroidVersion> list = new ArrayList<>();


        list.add(new AndroidVersion(R.drawable.ic_donut, "Donut", "1.6"));
        list.add(new AndroidVersion(R.drawable.ic_eclair, "Éclair", "2.0-2.1"));
        list.add(new AndroidVersion(R.drawable.ic_froyo, "Froyo", "2.2-2.2.3"));
        list.add(new AndroidVersion(R.drawable.ic_gingerbread, "Gingerbread", "2.3-2.3.7"));
        list.add(new AndroidVersion(R.drawable.ic_honeycomb, "Honeycomb", "3.0-3.2.6"));
        list.add(new AndroidVersion(R.drawable.ic_ice_cream_sandwich, "Ice Cream Sandwich", "4.0-4.0.4"));
        list.add(new AndroidVersion(R.drawable.ic_jelly_bean, "Jelly Bean", "4.1-4.3.1"));
        list.add(new AndroidVersion(R.drawable.ic_kitkat, "KitKat", "4.4-4.4.4"));
        list.add(new AndroidVersion(R.drawable.ic_lollipop, "Lollipop", "5.0-5.1.1"));
        list.add(new AndroidVersion(R.drawable.ic_marshmallow, "Marshmallow", "6.0-6.0.1"));
        list.add(new AndroidVersion(R.drawable.ic_nougat, "Nougat", "7.0-7.1.2"));
        list.add(new AndroidVersion(R.drawable.ic_oreo, "Oreo", "8.0-8.1"));

        return list;
    }
}