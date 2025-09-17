package com.mtmis.vehicleverification.islamabad.activities;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.google.android.material.textfield.TextInputEditText;
import com.mtmis.vehicleverification.islamabad.addUtils.AdsHandling;

import com.mtmis.vehicleverification.islamabad.R;

public class SmartCardDetailActivity extends AppCompatActivity {
    ImageView btnBack;
    TextView txtToolbar,tvStatus;
    ProgressBar progressBar;
    TextInputEditText txtRegCode, txtRegNo,txtAppNo;
    Button btnSubmit;
    String message = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activity_smart_card_detail);
        ActionBar mActionBar = getSupportActionBar();
        if (mActionBar != null)
            mActionBar.hide();
        setNativeTemplateAdd();
        message = getIntent().getStringExtra("message");

        btnBack = (ImageView) findViewById(R.id.btnBack);
        txtToolbar = (TextView) findViewById(R.id.txtToolbar);
        txtToolbar.setText("Smart Card");
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });


        tvStatus = (TextView) findViewById(R.id.tv_status);

        tvStatus.setText(Html.fromHtml(message));





    }






    private void setNativeTemplateAdd() {

        FrameLayout template = findViewById(R.id.adView);
        AdsHandling.getInstance().loadcustomnative(this, template);


    }




}