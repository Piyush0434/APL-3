package com.androidlab;

import android.util.Log;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;

public class MyLifecycleObserver implements DefaultLifecycleObserver {

    @Override
    public void onCreate(LifecycleOwner owner) {
        Log.d("LIFECYCLE", "Fragment ON_CREATE");
    }

    @Override
    public void onStart(LifecycleOwner owner) {
        Log.d("LIFECYCLE", "Fragment ON_START");
    }

    @Override
    public void onResume(LifecycleOwner owner) {
        Log.d("LIFECYCLE", "Fragment ON_RESUME");
    }

    @Override
    public void onPause(LifecycleOwner owner) {
        Log.d("LIFECYCLE", "Fragment ON_PAUSE");
    }

    @Override
    public void onStop(LifecycleOwner owner) {
        Log.d("LIFECYCLE", "Fragment ON_STOP");
    }

    @Override
    public void onDestroy(LifecycleOwner owner) {
        Log.d("LIFECYCLE", "Fragment ON_DESTROY");
    }
}
