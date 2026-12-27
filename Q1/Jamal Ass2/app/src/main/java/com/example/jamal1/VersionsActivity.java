package com.example.jamal1;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class VersionsActivity extends AppCompatActivity {

    private AndroidVersionAdapter adapter;
    private List<AndroidVersion> androidVersions;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_android_versions);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        Button btnSortName = findViewById(R.id.btnSortName);
        Button btnSortVersion = findViewById(R.id.btnSortVersion);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        androidVersions = new ArrayList<>();
        androidVersions.add(new AndroidVersion(R.drawable.ic_android_eclair, "Donut", "1.6"));
        androidVersions.add(new AndroidVersion(R.drawable.ic_android_eclair, "Éclair", "2.0-2.1"));
        androidVersions.add(new AndroidVersion(R.drawable.ic_android_froyo, "Froyo", "2.2-2.2.3"));
        androidVersions.add(new AndroidVersion(R.drawable.ic_android_gingerbread, "Gingerbread", "2.3-2.3.7"));
        androidVersions.add(new AndroidVersion(R.drawable.ic_android_honeycomb, "Honeycomb", "3.0-3.2.6"));
        androidVersions.add(new AndroidVersion(R.drawable.ic_android_ics, "Ice Cream Sandwich", "4.0-4.0.4"));
        androidVersions.add(new AndroidVersion(R.drawable.ic_android_jellybean, "Jelly Bean", "4.1-4.3.1"));
        androidVersions.add(new AndroidVersion(R.drawable.ic_android_kitkat, "KitKat", "4.4-4.4.4"));
        androidVersions.add(new AndroidVersion(R.drawable.ic_android_lollipop, "Lollipop", "5.0-5.1.1"));
        androidVersions.add(new AndroidVersion(R.drawable.ic_android_marshmallow, "Marshmallow", "6.0-6.0.1"));
        androidVersions.add(new AndroidVersion(R.drawable.ic_android_nougat, "Nougat", "7.0-7.1.2"));
        androidVersions.add(new AndroidVersion(R.drawable.ic_android_oreo, "Oreo", "8.0-8.1"));

        adapter = new AndroidVersionAdapter(this, androidVersions);
        recyclerView.setAdapter(adapter);

        btnSortName.setOnClickListener(v -> {
            Collections.sort(androidVersions, Comparator.comparing(AndroidVersion::getCodeName));
            adapter.notifyDataSetChanged();
        });

        btnSortVersion.setOnClickListener(v -> {
            Collections.sort(androidVersions, (a, b) -> Double.compare(b.getNumericVersion(), a.getNumericVersion()));
            adapter.notifyDataSetChanged();
        });
    }
}