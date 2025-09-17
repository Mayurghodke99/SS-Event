package Controller;

import android.graphics.Color;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ssevent.R;

import java.util.List;

import Component.Category;
import Component.EventPacakge;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.ViewHolder> {
    private List<EventPacakge> cartitem;

    public CartAdapter(List<EventPacakge> cartitem) {
        this.cartitem = cartitem;

    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.cart_item, parent, false);
        return new CartAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(CartAdapter.ViewHolder holder, int position) {
        holder.bind(cartitem.get(position), position);
    }

    @Override
    public int getItemCount() {
        return cartitem.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        TextView CartTitle;
        TextView CartPrice;
        TextView CartQunatity;
        TextView CartSizeX,CartSizeY;
        ImageView CartImage;


        ViewHolder(View itemView) {
            super(itemView);
            CartTitle = itemView.findViewById(R.id.CartTitle);
            CartPrice = itemView.findViewById(R.id.CartPrice);
            CartImage=itemView.findViewById(R.id.CartImage);
            CartQunatity = itemView.findViewById(R.id.CartQuntantiy);
            CartSizeX = itemView.findViewById(R.id.CartSizeX);
            CartSizeY = itemView.findViewById(R.id.CartSizeY);

//            itemView.setOnClickListener(v -> {
//                selectedPosition = getAdapterPosition();
//                listener.onCategoryClick(selectedPosition);
//                notifyDataSetChanged();
//            });
        }

        void bind(EventPacakge cartitem, int position) {
            CartTitle.setText(cartitem.getTitle());
            CartPrice.setText(cartitem.getFinalPrice());



        }
    }

}
