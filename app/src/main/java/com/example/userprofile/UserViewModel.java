package com.example.userprofile;


import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class UserViewModel extends ViewModel {

    private MutableLiveData<User> user = new MutableLiveData<>();

    public UserViewModel() {

        user.setValue(new User("Ari Saputro", "ari@example.com"));
    }

    public LiveData<User> getUser() {
        return user;
    }

    public void updateUser(String name, String email) {
        user.setValue(new User(name, email));
    }
}
