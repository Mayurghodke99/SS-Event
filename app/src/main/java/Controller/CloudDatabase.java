package Controller;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;

public class CloudDatabase {
     String Title;
     String id;
    Boolean isSize,isQnty;
     int BasePrice;
     ArrayList<String> Discp;
     ArrayList<String> Url;

    public CloudDatabase(String title, String id, Boolean isSize, Boolean isQnty, int basePrice, ArrayList<String> discp, ArrayList<String> url) {
        this.Title = title;
        this.id = id;
        this.isSize = isSize;
        this.isQnty = isQnty;
        this.BasePrice = basePrice;
        this.Discp = discp;
        this.Url = url;
    }
    public ArrayList<String> getDiscp(){return Discp;}
}
