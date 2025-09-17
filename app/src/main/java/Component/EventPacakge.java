package Component;

import android.app.Activity;
import android.util.Log;
import android.widget.Toast;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class EventPacakge implements Serializable {

    private String eventType;
    private String pacakageName;
    private String pacakgeId;
    int pacakageCost;
     Boolean isSize=false;
      Boolean isQnty=false;
    ArrayList<Integer> pacakageSize;
    int pacakageQuantitiy=-1;
    private int pacakageBasePrice;
    private ArrayList<String> pacakageDiscPoint;
    private ArrayList<String> pacakageImagePath;


    public EventPacakge(String eventType, String pacakageName, String pacakgeId, Boolean isSize, Boolean isQnty, int pacakageBasePrice, ArrayList<String> pacakageDiscPoint, ArrayList<String> pacakageImagePath) {
        this.eventType = eventType;
        this.pacakageName = pacakageName;
        this.pacakgeId = pacakgeId;
        this.isSize = isSize;
        this.isQnty = isQnty;
        this.pacakageBasePrice = pacakageBasePrice;
        this.pacakageDiscPoint = pacakageDiscPoint;
        this.pacakageImagePath = pacakageImagePath;

    }


    public EventPacakge() {
    }



    public void setPacakageCost(List<Integer> PacakageSize) {
        // implement in future
        Log.w("warning", "setPacakageCost {List<Integer>} : set formula");
        Log.i("info", "setPacakageCost: not implemented yet ");
    }

    public void setPacakageCost(int PacakageQuantity) {
        pacakageCost = PacakageQuantity * pacakageBasePrice;
    }

    private void setPacakageCost() {
        pacakageCost = pacakageBasePrice;
    }

    public String getTitle() {
        return pacakageName;
    }

    public String getFinalPrice() {
        return "$" + pacakageCost;
    }

    public ArrayList<String> getimageUrl() {
        return pacakageImagePath;
    }

    public String getEventType() {
        return eventType;
    }

    public String getPacakgeId(){
        return  pacakgeId;
    }

    public ArrayList<String> getDiscp() {
        return pacakageDiscPoint;
    }

    public Boolean getisSize() {
      return  isSize;

    }

    public  Boolean getisQnty(){
        return isQnty;
    }

}


