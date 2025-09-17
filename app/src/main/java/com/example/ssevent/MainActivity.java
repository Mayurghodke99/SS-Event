package com.example.ssevent;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.GridView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.GenericTypeIndicator;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

import Component.Category;
import Component.EventPacakge;
import Controller.CategoryAdapter;
import Controller.PacakageAdapter;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private GridView gridView;
    private Button cartBtn,profileBrtn;
    private CategoryAdapter categoryAdapter;
    private PacakageAdapter itemAdapter;
    List<Category> categories = new ArrayList<>();
    private ArrayList<EventPacakge> itemList = new ArrayList<>();


    FirebaseDatabase database;
    DatabaseReference reference;
    private int secelctedcategory=0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        database=FirebaseDatabase.getInstance("https://eventmangment-8cb2b-default-rtdb.asia-southeast1.firebasedatabase.app");
        reference=database.getReference("Data");



        recyclerView = findViewById(R.id.EventType_RecycleView);
        gridView = findViewById(R.id.grid_view);
        cartBtn=findViewById(R.id.cartbutton);
        profileBrtn=findViewById(R.id.profilebutton);

        reference.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                for (DataSnapshot snapshot:dataSnapshot.getChildren()) {
                    String Key=snapshot.getKey();
                    categories.add(new Category(Key));
                }
                setupCategories();
                setupGridView();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(MainActivity.this, error.toString(), Toast.LENGTH_SHORT).show();

            }
        });

//        setupGridView();



        cartBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(MainActivity.this,CartScreen.class);
                startActivity(intent);
            }
        });

        profileBrtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(MainActivity.this,ProfileScreen.class);
                startActivity(intent);
            }
        });




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void setupCategories() {

        categoryAdapter = new CategoryAdapter(categories, position -> {
            // Load items based on the selected category

            loadItemsForCategory(position);
            categoryAdapter.setSelectedPosition(position);
            secelctedcategory=position;
            setupCategories();
        });

        Toast.makeText(this, "Total Event"+categories.size(), Toast.LENGTH_SHORT).show();
        recyclerView.setAdapter(categoryAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        categoryAdapter.setSelectedPosition(secelctedcategory);
    }

    private void loadItemsForCategory(int position) {
        // Dummy data for items based on category
       itemList.clear();
//        List<String> discppoints=Arrays.asList("random dara","other one");
        Category ClickCategory=categories.get(position);


        Toast.makeText(MainActivity.this,ClickCategory.getName() , Toast.LENGTH_SHORT).show();


        reference.child(ClickCategory.getName()).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {

                for (DataSnapshot snapshot:dataSnapshot.getChildren()) {
//                    CloudDatabase cloudDatabase=;
                    GenericTypeIndicator<ArrayList<String>> gtimage=new GenericTypeIndicator<ArrayList<String>>() {};
                    GenericTypeIndicator<ArrayList<String>> gtDiscp=new GenericTypeIndicator<ArrayList<String>>() {};
                    String PacakgeTitle=snapshot.child("Title").getValue(String.class);
                    String PacakgeId=snapshot.child("id").getValue(String.class);
                    ArrayList<String> PacakgeDiscp=snapshot.child("Discp").getValue(gtDiscp);
                    ArrayList<String> PacakgeUrl=snapshot.child("Url").getValue(gtimage);
                    Integer PacakgeBasePrice=snapshot.child("BasePrice").getValue(Integer.class);
                    Boolean PacakgeIsSize=snapshot.child("IsSize").getValue(Boolean.class);
                    Boolean PacakgeIsQnty=snapshot.child("IsQnty").getValue(Boolean.class);
                    EventPacakge eventPacakge=new EventPacakge(snapshot.getKey(),PacakgeTitle,PacakgeId,PacakgeIsSize,PacakgeIsQnty,PacakgeBasePrice,PacakgeDiscp,PacakgeUrl);
                    Log.i("cloud",PacakgeTitle);
                    itemList.add(eventPacakge);



                    setupGridView();


                }


//                    Toast.makeText(MainActivity.this,snapshot.getKey() , Toast.LENGTH_SHORT).show();
//                    Toast.makeText(MainActivity.this, snapshot.toString(), Toast.LENGTH_SHORT).show();

            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

//        if (position == 0) {
//                ArrayList<String> discp=new ArrayList<String>();
//                discp.add("one");
//                discp.add("vale");
//                ArrayList<String> imge=new ArrayList<String>();
//                imge.add("https://picsum.photos/id/237/200/300");
//                imge.add("https://picsum.photos/id/237/200/300");
//
//              itemList.add(new EventPacakge("Birthday","Ballon","traa",false,false,10,discp,imge));
////
//        } else {
//            itemList.add(new EventPacakge("Birthday","Ballon",1,discppoints,""));
//            itemList.add(new EventPacakge("Birthday","Ballon",1,discppoints,""));
//            itemList.add(new EventPacakge("Birthday","Ballon",1,discppoints,""));
//        }

//        itemAdapter.notifyDataSetChanged();


    }

    private void setupGridView() {

        itemAdapter = new PacakageAdapter(this, itemList);
        itemAdapter.notifyDataSetChanged();
        gridView.setAdapter(itemAdapter);
    }

}