package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import android.os.Bundle;

import com.example.myapplication.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity
        implements Fragment2.OnDataSend {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // عرض Fragment1 أول ما التطبيق يفتح
        getSupportFragmentManager()
                .beginTransaction()
                .add(R.id.fragment_container, new Fragment1())
                .commit();

        // زر Continue (ينتقل لـ Fragment2 فقط)
        binding.buttonContinue.setOnClickListener(view -> {

            Fragment currentFragment = getSupportFragmentManager()
                    .findFragmentById(R.id.fragment_container);

            if (currentFragment instanceof Fragment1) {

                // الانتقال إلى Fragment2
                getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragment_container, new Fragment2())
                        .addToBackStack(null)
                        .commit();

            }
        });
    }

    // هذا من Interface (يستقبل الاسم من Fragment2)
    @Override
    public void sendName(String name) {

        Fragment3 fragment3 = new Fragment3();

        Bundle bundle = new Bundle();
        bundle.putString("name", name);

        fragment3.setArguments(bundle);

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment3)
                .addToBackStack(null)
                .commit();
    }
}