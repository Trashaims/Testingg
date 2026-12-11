package com.riyaz.xero.activity;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.icu.text.SimpleDateFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;/*
import com.riyaz.xero.floating.FloatAim;
import com.riyaz.xero.floating.FloatLogo;
import com.riyaz.xero.floating.Overlay;*/
import com.riyaz.xero.libhelper.DownloadZip;
//import com.riyaz.xero.utils.CrashHandler;
import com.Jagdish.tastytoast.TastyToast;
import com.riyaz.xero.BoxApplication;
import com.riyaz.xero.libhelper.ApkEnv;
import com.riyaz.xero.libhelper.FileCopyTask;
import com.riyaz.xero.utils.Constants;
import com.riyaz.xero.utils.FLog;
import java.io.InputStream;
import java.util.Date;
import org.json.JSONArray;
import org.json.JSONObject;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.entity.pm.InstallResult;
import static com.riyaz.xero.Config.GAME_LIST_PKG;
import static com.riyaz.xero.Config.USER_ID;
import com.riyaz.xero.R;
import org.lsposed.lsparanoid.Obfuscate;

@Obfuscate
public class MainActivity extends Activity {

    private static final int USER_ID = 0;
    public static MainActivity instance;
    private BlackBoxCore blackBoxCore;
    private InstallResult installResult;
    private SharedPreferences sharedPreferences;
    public static native String TimeExpired();
    public static native String FixCrash();
    public String CURRENT_PACKAGE;
    private TextView install_gg, installIndia, installKorea, installGlobal, btnStartGame;
    private RadioGroup gameSelection;
    private RadioButton radioGlobal, radioIndia, radioKorea, tvHideEsp;
    
    public static int gameType;
    private boolean isGameLaunched = false;
    private String selectedGamePkg = "";
    
    public static MainActivity get() {
        return instance;
    }
    
    public static void goMain(Context context) {
        Intent i = new Intent(context, MainActivity.class);
        i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
        context.startActivity(i);
    }
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
       // Thread.setDefaultUncaughtExceptionHandler(new CrashHandler(this));
        instance = this;
        blackBoxCore = BlackBoxCore.get();
        blackBoxCore.doCreate();
        doInitSettingView();
        countDownStart();
      //  GameJsonMods();
        sharedPreferences = getSharedPreferences(getPackageName(), Activity.MODE_PRIVATE);
        new DownloadZip(MainActivity.get()).startDownload(FixCrash());
        // Find Views
        installIndia = findViewById(R.id.installIndia);
        installKorea = findViewById(R.id.installKorea);
        installGlobal = findViewById(R.id.installGlobal);
        btnStartGame = findViewById(R.id.btn_start_game);
        gameSelection = findViewById(R.id.radio_group_games);

        // Update Install Button State
        updateButtonState(0, installIndia);
        updateButtonState(1, installGlobal);
        updateButtonState(2, installKorea);
        
        installIndia.setOnClickListener(view -> handleInstallUninstall(0, installIndia));
        installGlobal.setOnClickListener(view -> handleInstallUninstall(1, installGlobal));
        installKorea.setOnClickListener(view -> handleInstallUninstall(2, installKorea));

        btnStartGame.setOnClickListener(v -> {
			if (selectedGamePkg.isEmpty()) {
				BoxApplication.get().showToastWithImage(Constants.SELECT_GAME, TastyToast.INFO);
				return;
			}

			if (!ApkEnv.getInstance().isInstalled(selectedGamePkg)) {
				BoxApplication.get().showToastWithImage(Constants.GAME_NOT_INSTALL, TastyToast.ERROR);
				return;
			}

			// Ab tryAddLoader use karein
            ApkEnv.getInstance().LaunchApplication(selectedGamePkg);
            //startPatcher();
           
		});
        
        gameSelection.setOnCheckedChangeListener((group, checkedId) -> {
               
            if (checkedId == R.id.radio_global) {
                selectedGamePkg = GAME_LIST_PKG[1];
                gameType = 1;
            } else if (checkedId == R.id.radio_india) {
                selectedGamePkg = GAME_LIST_PKG[0];
                gameType = 5;
            } else if (checkedId == R.id.radio_korea) {
                selectedGamePkg = GAME_LIST_PKG[2];
                gameType = 2;
            }
        });
    }
    
    public void do_Lib_And_Run(String packageName) {
        CURRENT_PACKAGE = packageName;
        Handler handler = new Handler(Looper.getMainLooper());
        handler.post(() -> {
            if (ApkEnv.getInstance().tryAddLoader(packageName)) {
                ApkEnv.getInstance().LaunchApplication(packageName);
            }
        });
    }
    
    public void doInitSettingView() {
		setAppClickListeners(R.id.installtwitter, "com.twitter.android");
		setAppClickListeners(R.id.installfacebook, "com.facebook.katana");
	//	setAppClickListeners(R.id.GameGuardian, "com.SXG.DEVELOPER");
	}

	public void setAppClickListeners(int viewId, String packageName) {
		View appView = findViewById(viewId);

		appView.setOnClickListener(v -> addAdditionalApp(false, packageName));

		appView.setOnLongClickListener(v -> {
			if (ApkEnv.getInstance().isInstalled(packageName)) {
				new AlertDialog.Builder(MainActivity.get())
					.setTitle("Uninstall App")
					.setMessage("Do you want to uninstall " + packageName + "?")
					.setPositiveButton("Yes", (dialog, which) -> {
                    ApkEnv.getInstance().unInstallApp(packageName);
                    BoxApplication.get().showToastWithImage(packageName + " Uninstalled", TastyToast.INFO);
                })
                .setNegativeButton("No", null).show();
			} else {
				BoxApplication.get().showToastWithImage("App not installed", TastyToast.WARNING);
			}
			return true; // indicates the event was handled
		});
	}
    
    private void handleInstallUninstall(final int gameIndex, final TextView installButton) {
		final String packageName = GAME_LIST_PKG[gameIndex];
		final FileCopyTask fileCopyTask = new FileCopyTask(MainActivity.get());

		boolean isInstalled = getInstallationStatus(packageName);

		if (isInstalled) {
			// Agar app installed hai to uninstall karenge
			ApkEnv.getInstance().unInstallApp(packageName);
			installButton.setText("INSTALL");
			saveInstallationStatus(packageName, false);
            BoxApplication.get().showToastWithImage(Constants.UNINSTALL_SUCCESS, TastyToast.SUCCESS);
		} else {
			// Agar installed nahi hai
			if (fileCopyTask.isObbCopied(packageName)) {
				// OBB copied hai, directly install kar do
				if (ApkEnv.getInstance().installByPackage(packageName)) {
					installButton.setText("UNINSTALL");
					saveInstallationStatus(packageName, true);
                    BoxApplication.get().showToastWithImage(Constants.INSTALL_SUCCESS, TastyToast.SUCCESS);
				} else {
                    BoxApplication.get().showToastWithImage(Constants.MSG_ERROR, TastyToast.WARNING);
				}
			} else {
				// Pehle OBB copy karega fir install karega
				FileCopyTask obbCopyTask = new FileCopyTask(MainActivity.get());
				obbCopyTask.copyObbFolderAsync(packageName, new FileCopyTask.CopyCallback() {
					@Override
					public void onCopyCompleted(boolean copySuccess) {
						if (copySuccess) {
							if (ApkEnv.getInstance().installByPackage(packageName)) {
								installButton.setText("UNINSTALL");
								saveInstallationStatus(packageName, true);
                                BoxApplication.get().showToastWithImage(Constants.INSTALL_SUCCESS, TastyToast.SUCCESS);
							} else {
                                BoxApplication.get().showToastWithImage(Constants.MSG_ERROR, TastyToast.WARNING);
							}
						} else {
                            BoxApplication.get().showToastWithImage(Constants.COPY_FAILED, TastyToast.ERROR);
						}
					}
				});
			}
		}
	}
    
    public void addAdditionalApp(boolean system, String packageName) {
		Handler handler = new Handler(Looper.getMainLooper());

		handler.post(() -> {
			ProgressDialog dialog = new ProgressDialog(MainActivity.get());
			dialog.setCancelable(false);

			if (ApkEnv.getInstance().isInstalled(packageName)) {
				dialog.setMessage(Constants.MSG_LAUNCHING);
				dialog.show();

				new Handler().postDelayed(() -> {
					dialog.dismiss();
					BoxApplication.get().showToastWithImage(packageName + " Launching...", TastyToast.SUCCESS);
					ApkEnv.getInstance().LaunchApplication(packageName);
				}, 2000);
			} else {
				dialog.setMessage(Constants.MSG_INSTALLING);
				dialog.show();

				new Handler().postDelayed(() -> {
					try {
						if (ApkEnv.getInstance().installByPackage(packageName)) {
							dialog.dismiss();
							BoxApplication.get().showToastWithImage(packageName + " Launching...", TastyToast.SUCCESS);
							ApkEnv.getInstance().LaunchApplication(packageName);
						} else {
							dialog.dismiss();
							BoxApplication.get().showToastWithImage("Package not found or installation failed", TastyToast.ERROR);
						}
					} catch (Exception err) {
						dialog.dismiss();
						FLog.error(err.getMessage());
						BoxApplication.get().showToastWithImage(Constants.MSG_ERROR, TastyToast.DEFAULT);
					}
				}, 2000);
			}
		});
	}
    
    private void saveInstallationStatus(String packageName, boolean installed) {
		SharedPreferences preferences = MainActivity.get().getSharedPreferences("install_status", Context.MODE_PRIVATE);
		preferences.edit().putBoolean(packageName, installed).apply();
	}

	private boolean getInstallationStatus(String packageName) {
		SharedPreferences preferences = MainActivity.get().getSharedPreferences("install_status", Context.MODE_PRIVATE);
		return preferences.getBoolean(packageName, false);
	}

    
    private void updateButtonState(int gameIndex, TextView installButton) {
		String packageName = GAME_LIST_PKG[gameIndex];
		boolean installed = getInstallationStatus(packageName);
		if(installed) {
			installButton.setText("UNINSTALL");
		} else {
			installButton.setText("INSTALL");
		}
	}
    
    private void countDownStart() {
		Handler handler = new Handler();
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                try {
                    handler.postDelayed(this, 1000);
                    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    Date expiryDate = dateFormat.parse(TimeExpired());
                    long now = System.currentTimeMillis();
                    long distance = expiryDate.getTime() - now;
                    long days = distance / (24 * 60 * 60 * 1000);
                    long hours = distance / (60 * 60 * 1000) % 24;
                    long minutes = distance / (60 * 1000) % 60;
                    long seconds = distance / 1000 % 60;
                    if (distance < 0) {
                    } else {
                        TextView Hari = findViewById(R.id.tv_d);
                        TextView Jam = findViewById(R.id.tv_h);
                        TextView Menit = findViewById(R.id.tv_m);
                        TextView Detik = findViewById(R.id.tv_s);
                        if (days > 0) {
                            Hari.setText(String.format("%02d", days));
                        }
                        if (hours > 0) {
                            Jam.setText(String.format("%02d", hours));
                        }
                        if (minutes > 0) {
                            Menit.setText(String.format("%02d", minutes));
                        }
                        if (seconds > 0) {
                            Detik.setText(String.format("%02d", seconds));
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        };
        handler.postDelayed(runnable, 0);
    }
    /*
    private void GameJsonMods() {
		try {
			JSONArray games = new JSONObject(loadJSONFromAssets()).getJSONArray("games");
			((TextView)findViewById(R.id.GlobalName)).setText(games.getJSONObject(0).getString("name"));
			((TextView)findViewById(R.id.GlobalVersion)).setText("Version: " + games.getJSONObject(0).getString("version"));
			((TextView)findViewById(R.id.IndiaName)).setText(games.getJSONObject(1).getString("name"));
			((TextView)findViewById(R.id.IndiaVersion)).setText("Version: " + games.getJSONObject(1).getString("version"));
			((TextView)findViewById(R.id.KoreaName)).setText(games.getJSONObject(2).getString("name"));
			((TextView)findViewById(R.id.KoreaVersion)).setText("Version: " + games.getJSONObject(2).getString("version"));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
    
    private String loadJSONFromAssets() {
		try {
			InputStream is = getAssets().open("games.json");
			byte[] buffer = new byte[is.available()];
			is.read(buffer);
			is.close();
			return new String(buffer, "UTF-8");
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}*/
    
    private void CheckFloatViewPermission() {
        if (!Settings.canDrawOverlays(MainActivity.get())) {
            BoxApplication.get().showToastWithImage(Constants.MSG_FLOATING, TastyToast.INFO);
            startActivityForResult(new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:" + getPackageName())), 0);
        }
    }
/*
    private boolean isServiceRunning() {
        ActivityManager manager = (ActivityManager) getSystemService(Context.ACTIVITY_SERVICE);
        if (manager != null) {
            for (ActivityManager.RunningServiceInfo service : manager.getRunningServices(Integer.MAX_VALUE)) {
                if (FloatLogo.class.getName().equals(service.service.getClassName())) {
                    return true;
                }
            }
        }
        return false;
    }*/

   /* private void startPatcher() {
        if (!Settings.canDrawOverlays(MainActivity.get())) {
            Intent intent = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:" + getPackageName()));
            startActivityForResult(intent, 123);
        } else {
            startFloater();
        }
    }

    private void startFloater() {
        if (!isServiceRunning()) {
            startService(new Intent(MainActivity.get(), FloatLogo.class));
        } else {
            BoxApplication.get().showToastWithImage(Constants.MSG_RUNNING, TastyToast.WARNING);
        }
    }*/
    
    
    
    
    @Override
    protected void onResume() {
        countDownStart();
        super.onResume();
    }
    /*
    @Override
    public void onDestroy() {
        super.onDestroy();
        stopService(new Intent(MainActivity.get(), FloatLogo.class));
        stopService(new Intent(MainActivity.get(), Overlay.class));
        stopService(new Intent(MainActivity.get(), FloatAim.class));
    }*/
    
    
    
    
}
