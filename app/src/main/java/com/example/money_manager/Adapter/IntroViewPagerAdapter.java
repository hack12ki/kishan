package com.example.money_manager.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;

import com.example.money_manager.Models.IntroScreenItem;
import com.example.money_manager.R;

import java.util.List;

public class IntroViewPagerAdapter extends PagerAdapter {

    Context context;
    List<IntroScreenItem> listScreen;

    public IntroViewPagerAdapter(Context context, List<IntroScreenItem> listScreen){
        this.context=context;
        this.listScreen=listScreen;
    }

    @NonNull
    @Override
    public Object instantiateItem(@NonNull ViewGroup container, int position) {
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View layoutScreen = inflater.inflate(R.layout.fragment_intro,null);

        ImageView imageView = layoutScreen.findViewById(R.id.imgIntro);
        TextView title = layoutScreen.findViewById(R.id.txtIntroTitle);
        TextView description = layoutScreen.findViewById(R.id.txtIntroDescription);

        imageView.setImageResource(listScreen.get(position).getImageView());
        title.setText(listScreen.get(position).getTitle());
        description.setText(listScreen.get(position).getDescription());

        container.addView(layoutScreen);

        return layoutScreen;
    }

    @Override
    public int getCount() {
        return listScreen.size();
    }

    @Override
    public void destroyItem(@NonNull ViewGroup container, int position, @NonNull Object object) {
        container.removeView((View)object);
    }

    @Override
    public boolean isViewFromObject(@NonNull View view, @NonNull Object object) {
        return view==object;
    }
}
