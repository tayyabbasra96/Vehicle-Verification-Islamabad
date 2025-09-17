package com.mtmis.vehicleverification.islamabad.activities;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.ActionBar;
import androidx.constraintlayout.widget.ConstraintLayout;

import com.google.android.gms.ads.MobileAds;
import com.mtmis.vehicleverification.islamabad.R;
import com.mtmis.vehicleverification.islamabad.addUtils.AdsHandling;

public class MainActivity extends AppCompatActivity {
    ImageView btnBack;
    TextView txtToolbar;
    ConstraintLayout btnShare, btnRate;
    ImageView btnSettings;
    ConstraintLayout btnBiometricVerification,btnIslamabad,btnSmartCardStatus;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activity_main);
        AdsHandling.getInstance().initAds(this);

        ActionBar mActionBar = getSupportActionBar();
        if (mActionBar != null)
            mActionBar.hide();
        MobileAds.initialize(this);
        setNativeTemplateAdd();

        // loadAd();
        btnBack = (ImageView) findViewById(R.id.btnBack);
        btnBiometricVerification =  findViewById(R.id.btnTracking);
        btnIslamabad =  findViewById(R.id.btnPunjab);
        btnSmartCardStatus=  findViewById(R.id.btnSmartCard);
        btnSettings = (ImageView) findViewById(R.id.btnSettingsMenu);
        // txtDisclaimer=(TextView) findViewById(R.id.txtDisclaimer);

        btnSettings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDialog(MainActivity.this);
            }
        });
        txtToolbar = (TextView) findViewById(R.id.txtToolbar);
        txtToolbar.setText(getResources().getString(R.string.app_name));
        btnBack.setVisibility(View.GONE);
        setListener();


    }


    private void setNativeTemplateAdd() {

        FrameLayout template = findViewById(R.id.adView);
        AdsHandling.getInstance().loadcustomnative(this, template);

    }

    private void setListener() {
        btnIslamabad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
//                startActivity(new Intent(getApplicationContext(), WebViewActivity.class)
//                        .putExtra("key",getString(R.string.vehicle_detail)).putExtra("url","http://58.65.189.226:8080/ovd/API_FOR_VEH_REG_DATA/VEHDATA.PHP"));
//
                startActivity(new Intent(getApplicationContext(), IslamabadActivity.class));
                AdsHandling.getInstance().ShowInterstitialAds(MainActivity.this);

            }
        });
        btnSmartCardStatus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getApplicationContext(), SmartCardActivity.class));
                AdsHandling.getInstance().ShowInterstitialAds(MainActivity.this);

            }
        });
        btnBiometricVerification.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getApplicationContext(), WebViewActivity.class)
                        .putExtra("key",getString(R.string.biometric_verification)).putExtra("url","https://esahulat.nadra.gov.pk/esahulatportal/"));
                AdsHandling.getInstance().ShowInterstitialAds(MainActivity.this);

            }
        });


        btnShare = (ConstraintLayout) findViewById(R.id.btnShare);
        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    Intent i = new Intent(Intent.ACTION_SEND);
                    i.setType("text/plain");
                    i.putExtra(Intent.EXTRA_SUBJECT, "Vehicles Verification Pakistan App");
                    String sAux = "Here is the platform where you will get all information about Vehicles by adding the Vehicles Registration Number. \nJoin the link to install the app\n";
                    sAux = sAux + "https://play.google.com/store/apps/details?id=" + getPackageName();
                    i.putExtra(Intent.EXTRA_TEXT, sAux);
                    startActivity(Intent.createChooser(i, "choose one"));
                } catch (Exception e) {
                }
            }
        });

        btnRate = (ConstraintLayout) findViewById(R.id.btnRate);
        btnRate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    startActivity(new Intent("android.intent.action.VIEW",
                            Uri.parse("market://details?id=" + getPackageName())));
                } catch (ActivityNotFoundException e) {
                    startActivity(new Intent("android.intent.action.VIEW",
                            Uri.parse("https://play.google.com/store/apps/details?id=" + getPackageName())));
                }
            }
        });
    }

    public void updateDialog() {
        new AlertDialog.Builder(this, R.style.AlertDialogCustom)
                .setTitle("Update available!")
                .setMessage("Do you want update your app?")
                .setCancelable(true)
                .setInverseBackgroundForced(false)
                .setPositiveButton("Update", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        try {
                            startActivity(new Intent("android.intent.action.VIEW",
                                    Uri.parse("market://details?id=" + getPackageName())));
                        } catch (ActivityNotFoundException e) {
                            startActivity(new Intent("android.intent.action.VIEW",
                                    Uri.parse("https://play.google.com/store/apps/details?id=" +
                                            getPackageName())));
                        }
                    }
                })

                .setNeutralButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                })
                .show();
    }

    @Override
    public void onBackPressed() {

        try {
            showBackDialog(MainActivity.this);
        } catch (Exception e) {
        }
    }


    public void dialog_Disclaimer() {
        new AlertDialog.Builder(this)
                .setTitle("Disclaimer")
                .setIcon(R.mipmap.icon)
                .setMessage(getResources().getString(R.string.disclaimerText))
                .setCancelable(true)
                .setPositiveButton("Ok", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        dialog.dismiss();
                    }
                })
                .show();
    }

    public void showDialog(Activity activity) {
        final Dialog dialog = new Dialog(activity);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(true);
        dialog.setContentView(R.layout.dialog_settings);
        LinearLayout btnDisclaimer = (LinearLayout) dialog.findViewById(R.id.btnDialogDisclaimer);
        LinearLayout btnShare = (LinearLayout) dialog.findViewById(R.id.btnDialogShare);
        LinearLayout btnRate = (LinearLayout) dialog.findViewById(R.id.btnDialogRate);

        btnDisclaimer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
                dialog_Disclaimer();
            }
        });
        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    Intent i = new Intent(Intent.ACTION_SEND);
                    i.setType("text/plain");
                    i.putExtra(Intent.EXTRA_SUBJECT, "Vehicles Verification Pakistan App");
                    String sAux = "Here is the platform where you will get all information about Vehicles by adding the Vehicles Registration Number. \nJoin the link to install the app\n";
                    sAux = sAux + "https://play.google.com/store/apps/details?id=" + getPackageName();
                    i.putExtra(Intent.EXTRA_TEXT, sAux);
                    startActivity(Intent.createChooser(i, "choose one"));
                } catch (Exception e) {
                }
            }
        });
        btnRate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    startActivity(new Intent("android.intent.action.VIEW",
                            Uri.parse("market://details?id=" + getPackageName())));
                } catch (ActivityNotFoundException e) {
                    startActivity(new Intent("android.intent.action.VIEW",
                            Uri.parse("https://play.google.com/store/apps/details?id=" + getPackageName())));
                }
            }
        });

        dialog.show();

    }


    public void showBackDialog(Activity activity) {
        final Dialog dialog = new Dialog(activity);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(true);
        dialog.setContentView(R.layout.dialog_back);
        TextView btnRate = (TextView) dialog.findViewById(R.id.dialog_rateus);
        TextView btnyes = (TextView) dialog.findViewById(R.id.dialog_yes);
        TextView btnNo = (TextView) dialog.findViewById(R.id.dialog_no);
        btnyes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
                finish();
            }
        });
        btnNo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
        btnRate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    startActivity(new Intent("android.intent.action.VIEW",
                            Uri.parse("market://details?id=" + getPackageName())));
                } catch (ActivityNotFoundException e) {
                    startActivity(new Intent("android.intent.action.VIEW",
                            Uri.parse("https://play.google.com/store/apps/details?id=" + getPackageName())));
                }
            }
        });

        dialog.show();

    }


}
