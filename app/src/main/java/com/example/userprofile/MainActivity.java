package com.example.userprofile;

import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;
import android.widget.TextView;

import com.example.userprofile.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    // Used to load the 'userprofile' library on application startup.
    static {
        System.loadLibrary("userprofile");
    }

    private ActivityMainBinding binding;
    private UserViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = DataBindingUtil.setContentView(this, R.layout.activity_main);

        viewModel = new ViewModelProvider(this).get(UserViewModel.class);

        binding.setViewModel(viewModel);
        binding.setLifecycleOwner(this);
    }
}