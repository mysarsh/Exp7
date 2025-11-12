package com.example.exp7;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link First#newInstance} factory method to
 * create an instance of this fragment.
 */
public class First extends Fragment {

    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    private String mParam1;
    private String mParam2;

    public First() {
        // Required empty public constructor
    }
    public static First newInstance(String param1, String param2) {
        First fragment = new First();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_first, container, false);
    }
    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState)
    { super.onActivityCreated(savedInstanceState);
        final second.communicator communicator = (second.communicator)getActivity();
        Button button = (Button) getActivity().findViewById(R.id.button); final int[] i = {0};
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                i[0]++; communicator.respond("the button is clicked "+ i[0] +" times");
            }
        });
    }
}