package com.example.clientapp;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

import com.example.calculator.ICalculator;

public class MainActivity extends AppCompatActivity {

    // 🔹 Step 1: Create interface reference
    ICalculator calculator;

    // 🔹 Step 2: Define ServiceConnection
    ServiceConnection connection = new ServiceConnection() {

        @Override
        public void onServiceConnected(ComponentName name, IBinder service) {

            Log.d("CLIENT", "Service Connected ✅");

            // 🔥 IMPORTANT: Convert IBinder → Interface (Proxy)
            calculator = ICalculator.Stub.asInterface(service);

            try {
                // 🔥 Call remote method
                int result = calculator.add(10, 30);

                Log.d("CLIENT", "Result = " + result);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override
        public void onServiceDisconnected(ComponentName name) {
            Log.d("CLIENT", "Service Disconnected ❌");
            calculator = null;
        }
    };

    // 🔹 Step 3: Bind service when activity starts
    @Override
    protected void onStart() {
        super.onStart();

        Log.d("CLIENT", "Binding Service...");

        // 🔥 Intent to connect to server app
        Intent intent = new Intent("com.example.calculator.CALC_SERVICE");

        // VERY IMPORTANT → server app package name
        intent.setPackage("com.example.serverapp");

        // 🔥 Actual connection happens here
        bindService(intent, connection, Context.BIND_AUTO_CREATE);
//        Intent intent = new Intent();
//
//// 🔥 DIRECT LINK (NO intent-filter dependency)
//        intent.setClassName(
//                "com.example.serverapp",
//                "com.example.serverapp.CalculatorService"
//        );
//
//        bindService(intent, connection, Context.BIND_AUTO_CREATE);
    }

    // 🔹 Step 4: Unbind (good practice)
    @Override
    protected void onStop() {
        super.onStop();

        try {
            unbindService(connection);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}