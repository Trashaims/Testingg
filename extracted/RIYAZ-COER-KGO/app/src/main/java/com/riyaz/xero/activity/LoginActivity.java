package com.riyaz.xero.activity;

import android.Manifest;
import android.app.Dialog;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.provider.Settings;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import android.view.View;

import android.widget.FrameLayout;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import android.os.Process;

import com.riyaz.xero.R;
import com.riyaz.xero.utils.FLog;
import com.riyaz.xero.utils.Prefs;

import org.lsposed.lsparanoid.Obfuscate;
//import com.riyaz.xero.libhelper.DownloadZip;

import java.util.Random;

import android.util.Log;
import android.os.Looper;

@Obfuscate
public class LoginActivity extends AppCompatActivity {

    static {
        try {
            System.loadLibrary("MCoreEsp");
        } catch (UnsatisfiedLinkError w) {
            FLog.error(w.getMessage());
        }
    }

    private static final int REQUEST_MANAGE_STORAGE_PERMISSION = 100;
    private static final int REQUEST_MANAGE_UNKNOWN_APP_SOURCES = 200;
    private static final String PREFS_NAME = "com.riyaz.xero.prefs";
    private static final String PREF_PERMISSIONS_GRANTED = "permissions_granted";

    public static String USERKEY;
    private Button btnSignIn;
    private Dialog loadingDialog;
    private TextView errorTextView;
    private Runnable particleRunnable;
    private FrameLayout particlesContainer;
    private Handler handler;

 //   public static native String FixCrash();
    public static native String Check(Context mContext, String userKey);
    
 

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        checkAndRequestPermissions();
        initDesign();
       // new DownloadZip(LoginActivity.this).startDownload(FixCrash());
    }

    private void checkAndRequestPermissions() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        boolean permissionsGranted = prefs.getBoolean(PREF_PERMISSIONS_GRANTED, false);

        if (!isStoragePermissionGranted()) {
            requestStoragePermissionDirect();
        } else if (!canRequestPackageInstalls()) {
            requestUnknownAppPermissionsDirect();
        } else {
            prefs.edit().putBoolean(PREF_PERMISSIONS_GRANTED, true).apply();
        }
    }

    private boolean isStoragePermissionGranted() {
        return Build.VERSION.SDK_INT < Build.VERSION_CODES.R || Environment.isExternalStorageManager();
    }

    private void requestStoragePermissionDirect() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            Intent intent = new Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION);
            intent.setData(Uri.fromParts("package", getPackageName(), null));
            startActivityForResult(intent, REQUEST_MANAGE_STORAGE_PERMISSION);
        } else {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, REQUEST_MANAGE_STORAGE_PERMISSION);
        }
    }

    private boolean canRequestPackageInstalls() {
        return Build.VERSION.SDK_INT < Build.VERSION_CODES.O || getPackageManager().canRequestPackageInstalls();
    }

    private void requestUnknownAppPermissionsDirect() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            Intent intent = new Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES, Uri.parse("package:" + getPackageName()));
            startActivityForResult(intent, REQUEST_MANAGE_UNKNOWN_APP_SOURCES);
        }
    }

    private void initDesign() {
        Prefs prefs = new Prefs(this);
        TextView textUsername = findViewById(R.id.username);
        textUsername.setText(prefs.getSt("USER", ""));

        btnSignIn = findViewById(R.id.login);
        btnSignIn.setOnClickListener(v -> {
            String userKey = textUsername.getText().toString().trim();
            if (!userKey.isEmpty()) {
                prefs.setSt("USER", userKey);
                USERKEY = userKey;
                login(userKey);
            } else {
                textUsername.setError("Please Enter Your License");
            }
        });

        ImageView paste = findViewById(R.id.paste_password);
        paste.setOnClickListener(view -> {
            ClipboardManager clipboardManager = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
            if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() > 0) {
                CharSequence pastedText = clipboardManager.getPrimaryClip().getItemAt(0).getText();
                if (pastedText != null && pastedText.length() > 5) {
                    textUsername.setText(pastedText.toString());
                } else {
                    Toast.makeText(this, "Invalid key in clipboard.", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "No text in clipboard.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showLoadingDialog(String errorMessage) {
        if (loadingDialog == null) {
            loadingDialog = new Dialog(this);
            loadingDialog.setContentView(R.layout.ios_loading); // Your custom loading layout
            loadingDialog.setCancelable(false);
            loadingDialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);

            errorTextView = loadingDialog.findViewById(R.id.errorText);
        }

        ProgressBar progressBar = loadingDialog.findViewById(R.id.progressBar);
        ImageView errorIcon = loadingDialog.findViewById(R.id.errorIcon);
        Button okButton = loadingDialog.findViewById(R.id.okButton);

        if (errorMessage != null && !errorMessage.isEmpty()) {
            progressBar.setVisibility(ProgressBar.GONE);
            errorIcon.setVisibility(ImageView.VISIBLE);
            errorTextView.setVisibility(TextView.VISIBLE);
            errorTextView.setText("ERROR: " + errorMessage);

            okButton.setVisibility(Button.VISIBLE);
            okButton.setOnClickListener(v -> dismissLoadingDialog());
        } else {
            progressBar.setVisibility(ProgressBar.VISIBLE);
            errorIcon.setVisibility(ImageView.GONE);
            errorTextView.setVisibility(TextView.GONE);
            okButton.setVisibility(Button.GONE);
        }

        loadingDialog.show();
    }

    private void dismissLoadingDialog() {
        if (loadingDialog != null && loadingDialog.isShowing()) {
            loadingDialog.dismiss();
        }
    }

    private void login(String userKey) {
        showLoadingDialog(null);

        Handler loginHandler = new Handler(msg -> {
            dismissLoadingDialog();
            if (msg.what == 0) { // Login successful
                Intent intent = new Intent(getApplicationContext(), MainActivity.class);
                startActivity(intent);
                Toast.makeText(this, "Login Success", Toast.LENGTH_SHORT).show();
                finish();

            } else if (msg.what == 1) { // Login failed
                String errorMessage = (String) msg.obj;
                showLoadingDialog(errorMessage);
            }
            return true;
        });

        new Thread(() -> {
            String result = Check(this, userKey);
            if ("OK".equals(result)) {
                loginHandler.sendEmptyMessage(0);
            } else {
                Message msg = Message.obtain();
                msg.what = 1;
                msg.obj = result;
                loginHandler.sendMessage(msg);
            }
        }).start();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_MANAGE_STORAGE_PERMISSION) {
            if (isStoragePermissionGranted()) {
                checkAndRequestPermissions();
            } else {
                checkAndRequestPermissions();
            }
        } else if (requestCode == REQUEST_MANAGE_UNKNOWN_APP_SOURCES) {
            if (canRequestPackageInstalls()) {
                Process.killProcess(Process.myPid());
            }
        }
    }
}