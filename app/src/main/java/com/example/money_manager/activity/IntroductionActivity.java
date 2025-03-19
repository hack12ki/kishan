package com.example.money_manager.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.ViewPager;

import com.example.money_manager.Adapter.IntroViewPagerAdapter;
import com.example.money_manager.Models.IntroScreenItem;
import com.example.money_manager.R;

import java.util.ArrayList;
import java.util.List;

public class IntroductionActivity extends AppCompatActivity {

    ViewPager viewPagerIntro;
    ImageView imgIntro2,imgIntro1;
    ImageView[] dot;
    int dotCount;
    LinearLayout llTabIndicator;
    TextView btnGotIt;
    List<IntroScreenItem> listScreen;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_introduction);

        viewPagerIntro = findViewById(R.id.viewPagerIntro);
        imgIntro1 = findViewById(R.id.imgIntro1);
        imgIntro2 = findViewById(R.id.imgIntro2);
        btnGotIt = findViewById(R.id.btnGotIt);
        llTabIndicator = findViewById(R.id.llTabIndicator);

        listScreen =new ArrayList<>();

        listScreen.add(new IntroScreenItem(R.drawable.intro_img1,getResources().getString(R.string.intro_screen_title1),getResources().getString(R.string.intro_screen_text1)));
        listScreen.add(new IntroScreenItem(R.drawable.intro_img2,getResources().getString(R.string.intro_screen_title2),getResources().getString(R.string.intro_screen_text2)));
        listScreen.add(new IntroScreenItem(R.drawable.intro_img3,getResources().getString(R.string.intro_screen_title3),getResources().getString(R.string.intro_screen_text3)));

        IntroViewPagerAdapter introViewPagerAdapter = new IntroViewPagerAdapter(this,listScreen);
        viewPagerIntro.setAdapter(introViewPagerAdapter);

        btnInit();

        viewPagerIntro.setOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
                for(int i=0;i<dotCount;i++){
                    dot[i].setImageDrawable(ContextCompat.getDrawable(IntroductionActivity.this.getApplicationContext(),R.drawable.indicator_default));
                }
                if(position == 0){
                    changedTo1();
                }
                else if(position == 1){
                    changedTo2();
                }
                else if(position == 2){
                    changedTo3();
                }
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });

        imgIntro1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                viewPagerIntro.setCurrentItem(1,true);
            }
        });
        imgIntro2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                viewPagerIntro.setCurrentItem(2,true);
            }
        });

//        btnGotIt.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
                Intent iHome=new Intent(IntroductionActivity.this, HomeActivity.class);
                startActivity(iHome);
                finish();
//            }
//        });
    }

    private void changedTo1(){
        llTabIndicator.setVisibility(View.VISIBLE);
        dot[0].setImageResource(R.drawable.indicator_selected_blue);
        imgIntro1.setVisibility(View.VISIBLE);
        imgIntro2.setVisibility(View.GONE);
        btnGotIt.setVisibility(View.GONE);
    }
    private void changedTo2(){
        llTabIndicator.setVisibility(View.VISIBLE);
        dot[1].setImageResource(R.drawable.indicator_selected_red);
        imgIntro1.setVisibility(View.GONE);
        imgIntro2.setVisibility(View.VISIBLE);
        btnGotIt.setVisibility(View.GONE);

    }
    private void changedTo3(){
        llTabIndicator.setVisibility(View.GONE);
        imgIntro1.setVisibility(View.GONE);
        imgIntro2.setVisibility(View.GONE);
        btnGotIt.setVisibility(View.VISIBLE);
    }

    private void btnInit(){

        dotCount= listScreen.size();
        dot=new ImageView[dotCount];

        for(int i=0;i<dotCount;i++){
            dot[i]= new ImageView(IntroductionActivity.this);
            dot[i].setImageDrawable(ContextCompat.getDrawable(IntroductionActivity.this.getApplicationContext(),R.drawable.indicator_default));

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,ViewGroup.LayoutParams.MATCH_PARENT,1);
            params.setMargins(0,0,0,0);
            llTabIndicator.addView(dot[i],params);
        }
        dot[0].setImageDrawable(ContextCompat.getDrawable(IntroductionActivity.this.getApplicationContext(),R.drawable.indicator_selected_blue));
    }
}