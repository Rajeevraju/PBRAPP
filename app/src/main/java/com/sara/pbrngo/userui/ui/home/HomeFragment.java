package com.sara.pbrngo.userui.ui.home;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;

import com.sara.pbrngo.Adapter.GridAdapter;
import com.sara.pbrngo.Adapter.ImageSliderAdapter;
import com.sara.pbrngo.R;
import com.sara.pbrngo.bprui.AddDataActivity;
import com.sara.pbrngo.bprui.MapsActivity;
import com.sara.pbrngo.bprui.UploadDataActivity;
import com.sara.pbrngo.bprui.ViewDataActivity;
import com.sara.pbrngo.databinding.FragmentHomeBinding;

import java.util.Arrays;
import java.util.List;

public class HomeFragment extends Fragment {
    private RecyclerView recyclerView;

    // Placeholder if you plan to use a slider later
    // private Slider slider;
    // private int[] sliderImages = {}; // Not used now, safe to remove

    private int[] gridIcons = {
            R.drawable.fillup,
            R.drawable.view,
            R.drawable.file,
            R.drawable.internet,
            R.drawable.map,
            R.drawable.closebutton,
    };

    private String[] gridLabels = {
            "Open Entry Form",
            "View offline Data",
            "Upload offline Data",
            "View Upload data",
            "View on Map",
            "Close",

    };

    private FragmentHomeBinding binding;
    private int[] sliderImages = {R.drawable.logo, R.drawable.logo, R.drawable.logo};
    private int currentPage = 0;
    private final long slideDelay = 3000; // 3 seconds
    private final android.os.Handler sliderHandler = new android.os.Handler();

    private final Runnable sliderRunnable = new Runnable() {
        @Override
        public void run() {
            if (binding.viewPager.getAdapter() != null) {
                currentPage = (currentPage + 1) % sliderImages.length;
                binding.viewPager.setCurrentItem(currentPage, true);
                sliderHandler.postDelayed(this, slideDelay);
            }
        }
    };

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);

        List<Integer> images = Arrays.asList(
                R.drawable.a,
               R.drawable.c,
               R.drawable.b
        );

        ImageSliderAdapter adapter = new ImageSliderAdapter(images);
        binding.viewPager.setAdapter(adapter);

        // Start auto-slide
        sliderHandler.postDelayed(sliderRunnable, slideDelay);

        View root = binding.getRoot();


        recyclerView = root.findViewById(R.id.recyclerView);

        // Set up a 3-column grid layout
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
        recyclerView.setAdapter(new GridAdapter(getContext(), gridIcons, gridLabels));

        GridAdapter adapter1 = new GridAdapter(getContext(), gridIcons, gridLabels);
        adapter1.setOnItemClickListener(position -> {
            // Handle click based on position
            switch (position) {
                case 0:
                    // Open Add Users
                    Intent intent = new Intent(getActivity(), AddDataActivity.class);
                    startActivity(intent);
                    break;
                case 1:
                    // Sync
                    Intent intentview = new Intent(getActivity(), ViewDataActivity.class);
                    startActivity(intentview);
                    break;
                case 2:
                    // Sync
                    Intent intentupload = new Intent(getActivity(), UploadDataActivity.class);
                    startActivity(intentupload);

                    break;
                case 3:
                    // Pre-Measurement
                    Intent intentupload1 = new Intent(getActivity(), UploadDataActivity.class);
                    startActivity(intentupload1);

                    break;
                case 4:
                    Intent intentuploadmap = new Intent(getActivity(), MapsActivity.class);
                    startActivity(intentuploadmap);

                    break;
                case 5:
                    if (getActivity() != null) {
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN) {
                            getActivity().finishAffinity();
                        } else {
                            getActivity().finish();
                        }
                    }
                    break;
            }
        });
        recyclerView.setAdapter(adapter1);



        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        sliderHandler.removeCallbacks(sliderRunnable); // stop auto-slide
        binding = null;
    }
}
