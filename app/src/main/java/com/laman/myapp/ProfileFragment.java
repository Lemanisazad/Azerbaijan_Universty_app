package com.laman.myapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ProfileFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profiles, container, false);

        setupMenu(view, R.id.menu_personal, R.id.layout_personal_details);
        setupMenu(view, R.id.menu_memory, R.id.details_memory);
        setupMenu(view, R.id.menu_tuition, R.id.details_tuition);
        setupMenu(view, R.id.menu_transcript, R.id.details_transcript);
        setupMenu(view, R.id.menu_schedule, R.id.details_schedule);
        setupMenu(view, R.id.menu_orders, R.id.details_orders);
        setupMenu(view, R.id.menu_inquiry, R.id.details_inquiry);
        setupMenu(view, R.id.menu_calculator, R.id.details_calculator);

        return view;
    }

    private void setupMenu(View parentView, int menuId, int detailsId) {
        View menuBtn = parentView.findViewById(menuId);
        View detailsLayout = parentView.findViewById(detailsId);

        if (menuBtn != null && detailsLayout != null) {
            menuBtn.setOnClickListener(v -> {
                if (detailsLayout.getVisibility() == View.VISIBLE) {
                    detailsLayout.setVisibility(View.GONE);
                } else {
                    detailsLayout.setVisibility(View.VISIBLE);
                }
            });
        }
    }
}