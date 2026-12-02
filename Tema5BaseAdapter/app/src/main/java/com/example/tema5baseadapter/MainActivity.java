package com.example.tema5baseadapter;

import android.content.Context;
import android.os.Bundle;
import android.widget.BaseAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ListView listView;
    private CustomAdapter adapter;
    private List<ListItem> items;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        listView=findViewById(R.id.listView);

        items=new ArrayList<>();
        items.add(new ListItem(R.drawable.ic_launcher_foreground, "Titulo 1", "Contenido del elemento 1"));
        items.add(new ListItem(R.drawable.ic_launcher_foreground, "Titulo 2", "Contenido del elemento 2"));
        items.add(new ListItem(R.drawable.ic_launcher_foreground, "Titulo 3", "Contenido del elemento 3"));
        items.add(new ListItem(R.drawable.ic_launcher_foreground, "Titulo 4", "Contenido del elemento 4"));

        adapter= new CustomAdapter(this, items);
        listView.setAdapter(adapter);
    }
}