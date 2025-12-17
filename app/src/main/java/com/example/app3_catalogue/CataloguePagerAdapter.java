package com.example.app3_catalogue;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class CataloguePagerAdapter extends RecyclerView.Adapter<CataloguePagerAdapter.PageViewHolder> {

    private ArrayList<CatalogueItem> items;

    public CataloguePagerAdapter(ArrayList<CatalogueItem> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public PageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.catalogue_item_card, parent, false);
        return new PageViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PageViewHolder holder, int position) {
        CatalogueItem item = items.get(position);
        holder.title.setText(item.title);
        holder.description.setText(item.description);
        holder.image.setImageResource(item.imageResId);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class PageViewHolder extends RecyclerView.ViewHolder {
        TextView title;
        TextView description;
        ImageView image;

        PageViewHolder(View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.textViewTitle);
            description = itemView.findViewById(R.id.textViewDescription);
            image = itemView.findViewById(R.id.imgMain);
        }
    }
}
