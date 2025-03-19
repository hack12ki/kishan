package com.example.money_manager.activity;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.viewpager.widget.ViewPager;

import com.example.money_manager.Adapter.HomeViewPagerAdapter;
import com.example.money_manager.CustomClasses.NonSwipeableViewPager;
import com.example.money_manager.R;

import java.util.ArrayList;
import java.util.Stack;

public class HomeActivity extends AppCompatActivity {

    NonSwipeableViewPager viewPager;
    ImageView[] imgBtmNavigation;
    TextView[] txtBtmNavigation;
    LinearLayout[] llBtmNavigation;
    Stack<Integer> fragmentStack;

    long backPressedTime=-3000;
    private final String STARTING_FRAGMENT="com.example.money_manager.Fragment.TransactionFragment";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        imgBtmNavigation = new ImageView[4];
        txtBtmNavigation = new TextView[4];
        llBtmNavigation = new LinearLayout[4];
        fragmentStack = new Stack<>();

        viewPager = findViewById(R.id.viewPager);
        imgBtmNavigation[0] = findViewById(R.id.imgBtmNavigation1);
        imgBtmNavigation[1] = findViewById(R.id.imgBtmNavigation2);
        imgBtmNavigation[2] = findViewById(R.id.imgBtmNavigation3);
        imgBtmNavigation[3] = findViewById(R.id.imgBtmNavigation4);
        txtBtmNavigation[0] = findViewById(R.id.txtBtmNavigation1);
        txtBtmNavigation[1] = findViewById(R.id.txtBtmNavigation2);
        txtBtmNavigation[2] = findViewById(R.id.txtBtmNavigation3);
        txtBtmNavigation[3] = findViewById(R.id.txtBtmNavigation4);
        llBtmNavigation[0] = findViewById(R.id.llBtmNavigation1);
        llBtmNavigation[1] = findViewById(R.id.llBtmNavigation2);
        llBtmNavigation[2] = findViewById(R.id.llBtmNavigation3);
        llBtmNavigation[3] = findViewById(R.id.llBtmNavigation4);

        HomeViewPagerAdapter adapter =new HomeViewPagerAdapter(getSupportFragmentManager());
        viewPager.setAdapter(adapter);
        fragmentStack.push(0);

        viewPager.setOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
                switch (position){
                    case 0:
                        resetBottomNav();
                        imgBtmNavigation[0].setImageResource(R.drawable.bottom_nav_1b);
                        txtBtmNavigation[0].setTextColor(getColor(R.color.blue));
                        break;
                    case 1:
                        resetBottomNav();
                        imgBtmNavigation[1].setImageResource(R.drawable.bottom_nav_2b);
                        txtBtmNavigation[1].setTextColor(getColor(R.color.blue));
                        break;
                    case 2:
                        resetBottomNav();
                        imgBtmNavigation[2].setImageResource(R.drawable.bottom_nav_3b);
                        txtBtmNavigation[2].setTextColor(getColor(R.color.blue));
                        break;
                    case 3:
                        resetBottomNav();
                        imgBtmNavigation[3].setImageResource(R.drawable.bottom_nav_4b);
                        txtBtmNavigation[3].setTextColor(getColor(R.color.blue));
                }
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });

        llBtmNavigation[0].setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                navigateToFragment(0);
            }
        });
        llBtmNavigation[1].setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                navigateToFragment(1);
            }
        });
        llBtmNavigation[2].setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                navigateToFragment(2);
            }
        });
        llBtmNavigation[3].setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                navigateToFragment(3);
            }
        });


    }

    private void resetBottomNav(){
        imgBtmNavigation[0].setImageResource(R.drawable.bottom_nav_1);
        imgBtmNavigation[1].setImageResource(R.drawable.bottom_nav_2);
        imgBtmNavigation[2].setImageResource(R.drawable.bottom_nav_3);
        imgBtmNavigation[3].setImageResource(R.drawable.bottom_nav_4);
        txtBtmNavigation[0].setTextColor(getColor(R.color.stroke));
        txtBtmNavigation[1].setTextColor(getColor(R.color.stroke));
        txtBtmNavigation[2].setTextColor(getColor(R.color.stroke));
        txtBtmNavigation[3].setTextColor(getColor(R.color.stroke));
    }

    private void navigateToFragment(int fragmentId){
        if(fragmentStack.contains(fragmentId)){
            Log.d("CHECKING", "navigateToFragment: "+fragmentId);
            while(!fragmentStack.empty() && fragmentStack.peek()!=fragmentId){
                fragmentStack.pop();
            }
            fragmentStack.pop();
        }
        fragmentStack.push(fragmentId);
        viewPager.setCurrentItem(fragmentId,false);

    }

    public void onBackPressed(){
        if(fragmentStack.size()>1){
            fragmentStack.pop();
            int prevFragment = fragmentStack.peek();
            Log.d("CHECKING", "onBackPressed: "+prevFragment);
            navigateToFragment(prevFragment);
        }
        else{
            long currentTime = System.currentTimeMillis();
            if(backPressedTime+2000<currentTime){
                Toast.makeText(this, "Press the Back button again to exit", Toast.LENGTH_SHORT).show();
                backPressedTime = currentTime;
            }
            else{
                super.onBackPressed();
            }
        }
    }



}