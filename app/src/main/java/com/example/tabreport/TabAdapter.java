
package com.example.tabreport;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class TabAdapter extends
        RecyclerView.Adapter<TabAdapter.ViewHolder> {

    private final String[] titles = {
            "첫번째 TAB",
            "두번째 TAB",
            "세번째 TAB",
            "네번째 TAB"
    };

    private final String[] colors = {
            "#8BC34A",
            "#03A9F4",
            "#FFC107",
            "#E91E63"
    };

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_tab, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder, int position) {

        holder.tabButton.setText(titles[position]);

        holder.tabPageLayout.setBackgroundColor(
                Color.parseColor(colors[position]));

        holder.tabButton.setOnClickListener(v ->
                Toast.makeText(v.getContext(),
                        titles[position],
                        Toast.LENGTH_SHORT).show());
    }

    @Override
    public int getItemCount() {
        return titles.length;
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        LinearLayout tabPageLayout;
        Button tabButton;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tabPageLayout = itemView.findViewById(
                    R.id.tabPageLayout);

            tabButton = itemView.findViewById(
                    R.id.tabButton);
        }
    }
}
