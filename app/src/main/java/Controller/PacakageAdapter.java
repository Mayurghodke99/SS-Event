package Controller;

import static androidx.core.content.ContextCompat.startActivity;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.example.ssevent.MainActivity;
import com.example.ssevent.PacakgeDetailScreen;
import com.example.ssevent.R;

import java.util.ArrayList;
import java.util.List;

import Component.EventPacakge;

public class PacakageAdapter extends BaseAdapter {

        private List<EventPacakge> items;
        private Context context;

        public PacakageAdapter(Context context, List<EventPacakge> items) {
            this.context = context;
            this.items = items;
        }

        @Override
        public int getCount() {
            return items.size();
        }

        @Override
        public Object getItem(int position) {
            return items.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(context).inflate(R.layout.cardpacakge, parent, false);
            }

            TextView TitletextView = convertView.findViewById(R.id.title_text);
            TextView PricetextView = convertView.findViewById(R.id.price_text);

            ImageView cardimg=convertView.findViewById(R.id.image_view);
            Glide.with(context)
                            .load(items.get(position).getimageUrl().get(0))
                                    .into(cardimg);

            TitletextView.setText(items.get(position).getTitle());
            PricetextView.setText(items.get(position).getFinalPrice());

            convertView.setOnClickListener(v -> {
                // Handle item click, e.g., open a fragment with details
                Intent intent=new Intent(context, PacakgeDetailScreen.class);
                ArrayList<String> Discppoints;
                EventPacakge eventPacakge=items.get(position);
                intent.putExtra("DETAILINFO",eventPacakge);
                startActivity(context,intent,null);
                Log.w("Click",items.get(position).getTitle());
            });

            return convertView;
        }


}
