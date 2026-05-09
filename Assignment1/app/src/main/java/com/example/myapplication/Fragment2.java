package com.example.myapplication;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.example.myapplication.databinding.Fragment2Binding;

public class Fragment2 extends Fragment {

    Fragment2Binding fragment2Binding;

    interface OnDataSend {
        void sendName(String name);
    }

    OnDataSend listener;

    public Fragment2() {}

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);

        if (context instanceof OnDataSend) {
            listener = (OnDataSend) context;
        } else {
            throw new RuntimeException("Activity must implement OnDataSend");
        }
    }

    @Override
    public android.view.View onCreateView(
            android.view.LayoutInflater inflater,
            android.view.ViewGroup container,
            Bundle savedInstanceState) {

        fragment2Binding = Fragment2Binding.inflate(inflater, container, false);

        fragment2Binding.buttonContinue.setOnClickListener(v -> {

            String name = fragment2Binding.editText.getText().toString();

            if (!name.isEmpty()) {
                listener.sendName(name);
            } else {
                fragment2Binding.editText.setError("Enter name");
            }

        });

        return fragment2Binding.getRoot();
    }
}