
package com.example.tabreport;

import android.os.Bundle;
import android.graphics.Color;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {

    private LinearLayout first, second;
    private ViewPager2 viewPager2, viewPager;
    private Button btnToggle;
    private CheckBox checkBox;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        LinearLayout main = findViewById(R.id.main);

        ViewCompat.setOnApplyWindowInsetsListener(main,
                (v, insets) -> {
                    androidx.core.graphics.Insets bars =
                            insets.getInsets(
                                    WindowInsetsCompat.Type.systemBars());

                    v.setPadding(bars.left, bars.top,
                            bars.right, bars.bottom);

                    return insets;
                });

        first = findViewById(R.id.first);
        second = findViewById(R.id.second);

        btnToggle = findViewById(R.id.btnToggle);
        viewPager2 = findViewById(R.id.viewPager2);
        viewPager = findViewById(R.id.viewPager);

        TabLayout tabLayout = findViewById(R.id.tabLayout);

        // Toolbar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        Toolbar toolbar = new Toolbar(this);
        toolbar.setBackgroundColor(Color.parseColor("#222222"));
        toolbar.setTitle("ViewPager2");
        toolbar.setTitleTextColor(Color.WHITE);

        checkBox = new CheckBox(this);
        checkBox.setText("새로운 슬라이드");
        checkBox.setTextColor(Color.BLACK);
        checkBox.setBackgroundColor(Color.WHITE);

        Toolbar.LayoutParams params =
                new Toolbar.LayoutParams(
                        Toolbar.LayoutParams.WRAP_CONTENT,
                        Toolbar.LayoutParams.WRAP_CONTENT);

        params.gravity = android.view.Gravity.END
                | android.view.Gravity.CENTER_VERTICAL;

        toolbar.addView(checkBox, params);

        main.addView(toolbar, 0,
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        (int) (56 * getResources()
                                .getDisplayMetrics().density)));

        View content = main.getChildAt(1);

        content.setLayoutParams(
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        0, 1f));

        // First ViewPager2
        SlideAdapter slideAdapter = new SlideAdapter();
        viewPager2.setAdapter(slideAdapter);

        viewPager2.setOrientation(
                ViewPager2.ORIENTATION_HORIZONTAL);

        btnToggle.setOnClickListener(v -> {

            if (viewPager2.getOrientation()
                    == ViewPager2.ORIENTATION_HORIZONTAL) {

                viewPager2.setOrientation(
                        ViewPager2.ORIENTATION_VERTICAL);

                btnToggle.setText("세로로 슬라이드");

            } else {

                viewPager2.setOrientation(
                        ViewPager2.ORIENTATION_HORIZONTAL);

                btnToggle.setText("가로로 슬라이드");
            }
        });

        // Second ViewPager2
        TabAdapter tabAdapter = new TabAdapter();
        viewPager.setAdapter(tabAdapter);

        String[] titles = {
                "HOME",
                "CHATTING",
                "NEWS",
                "SETTING"
        };

        int[] icons = {
                R.drawable.ic_home,
                R.drawable.ic_chat,
                R.drawable.ic_news,
                R.drawable.ic_settings
        };

        new TabLayoutMediator(
                tabLayout,
                viewPager,
                (tab, position) -> {
                    tab.setText(titles[position]);
                    tab.setIcon(icons[position]);
                }).attach();

        // Change screen
        checkBox.setOnCheckedChangeListener(
                (buttonView, isChecked) -> {

                    if (isChecked) {

                        first.setVisibility(View.INVISIBLE);
                        second.setVisibility(View.VISIBLE);
                        toolbar.setTitle("Report02");

                    } else {

                        first.setVisibility(View.VISIBLE);
                        second.setVisibility(View.INVISIBLE);
                        toolbar.setTitle("ViewPager2");
                    }
                });
    }
}
