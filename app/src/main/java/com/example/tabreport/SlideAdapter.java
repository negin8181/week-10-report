
package com.example.tabreport;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class SlideAdapter extends
        RecyclerView.Adapter<SlideAdapter.ViewHolder> {

    private final String[] pages = {
            "1 Page",
            "2 Page",
            "3 Page",
            "4 Page"
    };

    private final String[] colors = {
            "#AA66CC",
            "#0099CC",
            "#669900",
            "#CC0000"
    };

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_page, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder, int position) {

        holder.pageText.setText(pages[position]);

        holder.pageLayout.setBackgroundColor(
                Color.parseColor(colors[position]));
    }

    @Override
    public int getItemCount() {
        return pages.length;
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        LinearLayout pageLayout;
        TextView pageText;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            pageLayout = itemView.findViewById(R.id.pageLayout);
            pageText = itemView.findViewById(R.id.pageText);
        }
    }
}

