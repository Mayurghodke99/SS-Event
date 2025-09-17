package com.example.ssevent;

import android.content.Intent;
import android.media.Image;
import android.os.Bundle;
import android.transition.Slide;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.constants.ScaleTypes;
import com.denzcoskun.imageslider.models.SlideModel;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.ncorti.slidetoact.SlideToActView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import Component.EventPacakge;

public class PacakgeDetailScreen extends AppCompatActivity {
    private ArrayList<String > Discp,ImageUrl;
    private String Title;
    private Boolean isSize,isQnty;
    private String price;

    private ListView listView;
    private ImageSlider imageSlider;
    private SlideToActView slideButton;
    private TextView packageName,pacakagePrice;
    private LinearLayout sizecontainer,quntycontainer;
    private EventPacakge eventPacakge;

    ArrayList<SlideModel> imaglist=new ArrayList<>();



   public PacakgeDetailScreen(){
        super();



    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);



        Intent intent = getIntent(); // Get the intent that started this activity
        if (intent != null) {
             eventPacakge=(EventPacakge) intent.getSerializableExtra("DETAILINFO");
            Title=eventPacakge.getTitle();
            Discp=eventPacakge.getDiscp();
            ImageUrl=eventPacakge.getimageUrl();
            isSize=false;
            isQnty=true;
            price=eventPacakge.getFinalPrice();

        } else {
            Log.d("PackageDetailScreen", "Intent is null.");
        }

        setContentView(R.layout.activity_pacakge_detail_screen);
        listView=findViewById(R.id.discpList);
        imageSlider=findViewById(R.id.pacakgeimage);
        slideButton=findViewById(R.id.SliderCart);
        packageName=findViewById(R.id.packageTitle);
        sizecontainer=findViewById(R.id.SizeContiatner);
        quntycontainer=findViewById(R.id.QuntyContainer);
        pacakagePrice=findViewById(R.id.pacakgefinalprice);

        // pacakgeName

        packageName.setText(Title);

        // size?quantity

        if(!isSize){
            sizecontainer.setVisibility(View.INVISIBLE);
        }
        if(!isQnty){
            quntycontainer.setVisibility(View.INVISIBLE);
        }

        //pacakge price
        pacakagePrice.setText(price);

        // Discp
        ArrayAdapter<String> discppoints=new ArrayAdapter<>(this,R.layout.discp_textview,Discp);
        listView.setAdapter(discppoints);

        // image
        for (int i = 0; i <ImageUrl.size() ; i++) {
            SlideModel img= new SlideModel(ImageUrl.get(i), ScaleTypes.CENTER_CROP);
            imaglist.add(img);
        }
        imageSlider.setImageList(imaglist);

        // slider button

        slideButton.setOnSlideCompleteListener(new SlideToActView.OnSlideCompleteListener() {
            @Override
            public void onSlideComplete(@NonNull SlideToActView slideToActView) {
                Toast.makeText(PacakgeDetailScreen.this, "item added to cart of firebase", Toast.LENGTH_SHORT).show();

            }
        });

        slideButton.setOnSlideUserFailedListener(new SlideToActView.OnSlideUserFailedListener() {
            @Override
            public void onSlideFailed(@NonNull SlideToActView slideToActView, boolean b) {
                Toast.makeText(PacakgeDetailScreen.this, "user faild to slide", Toast.LENGTH_SHORT).show();
            }
        });

        slideButton.setOnSlideToActAnimationEventListener(new SlideToActView.OnSlideToActAnimationEventListener() {
            @Override
            public void onSlideCompleteAnimationStarted(@NonNull SlideToActView slideToActView, float v) {
                Toast.makeText(PacakgeDetailScreen.this, "check user is present", Toast.LENGTH_SHORT).show();
                addItemToCart();
            }

            @Override
            public void onSlideCompleteAnimationEnded(@NonNull SlideToActView slideToActView) {
            //    Toast.makeText(PacakgeDetailScreen.this, "user is present", Toast.LENGTH_SHORT).show();

            }

            @Override
            public void onSlideResetAnimationStarted(@NonNull SlideToActView slideToActView) {

            }

            @Override
            public void onSlideResetAnimationEnded(@NonNull SlideToActView slideToActView) {

            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    private String sanitizeForFirebaseKey(String key) {
        return key.replaceAll("[.#$\\[\\]]", "_");
    }
    private void addItemToCart() {
        FirebaseAuth auth = FirebaseAuth.getInstance();
        FirebaseUser user = auth.getCurrentUser();
       // Log.i("user",user.toString());

        if (user != null) {
            String phone = user.getPhoneNumber(); // or user.getUid() if using UID
            DatabaseReference cartRef = FirebaseDatabase.getInstance()
                    .getReference("Users")
                    .child(phone)
                    .child("cart");

            // Get original ID and sanitize it
            String originalId = eventPacakge.getPacakgeId(); // e.g., "B#121"
            String safeKey = sanitizeForFirebaseKey(originalId); // e.g., "B_121"

            // Optional: store the original ID in the package before saving (if not already inside the object)
           // eventPacakge.setPacakgeId(originalId); // make sure the object carries the original ID

            // Save the item under a safe key
            cartRef.child(safeKey).setValue(eventPacakge)
                    .addOnSuccessListener(unused -> {
                        Toast.makeText(this, "Added to Cart", Toast.LENGTH_SHORT).show();
                    })
                    .addOnFailureListener(e -> {
                        Toast.makeText(this, "Failed to add to cart", Toast.LENGTH_SHORT).show();
                        Log.e("FirebaseError", "Failed to add item: " + e.getMessage());
                    });

        } else {
            // Not logged in
            Intent loginIntent = new Intent(this, LoginActivity.class);
            startActivity(loginIntent);
        }
    }





}