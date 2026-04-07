package com.example.serverapp;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;

import com.example.calculator.ICalculator;



public class CalculatorService extends Service {

    private final ICalculator.Stub binder = new ICalculator.Stub() {

        @Override
        public int add(int a, int b) {
            return a + b;
        }

        @Override
        public int subtract(int a, int b) {
            return a - b;
        }

        @Override
        public int multiply(int a, int b) {
            return a * b;
        }

        @Override
        public int divide(int a, int b) throws RemoteException {
            if (b == 0) return 0;
            return a / b;
        }
    };

    @Override
    public IBinder onBind(Intent intent) {
        Log.d("SERVER", "Service Bound ✅");
        return binder;
    }
}