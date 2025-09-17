package com.mtmis.vehicleverification.islamabad.activities;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.mtmis.vehicleverification.islamabad.R;

import java.util.Objects;

public class WebViewActivity extends AppCompatActivity {
    ImageView btnBack;
    TextView txtToolbar;
    ProgressBar progressBar;
    String url, key;
    WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activity_web_view);
        ActionBar mActionBar = getSupportActionBar();
        if (mActionBar != null)
            mActionBar.hide();
        key = getIntent().getStringExtra("key");
        url = getIntent().getStringExtra("url");
        progressBar = findViewById(R.id.progress_bar);
        btnBack = (ImageView) findViewById(R.id.btnBack);
        txtToolbar = (TextView) findViewById(R.id.txtToolbar);
        if (Objects.equals(key, getString(R.string.gpo_courier_tracking))) {
            txtToolbar.setText(getString(R.string.gpo_courier_tracking));

        } else if (Objects.equals(key, getString(R.string.application_tracking))) {
            txtToolbar.setText(getString(R.string.application_tracking));

        } else if (Objects.equals(key, getString(R.string.e_chalan))) {
            txtToolbar.setText(getString(R.string.e_chalan));

        }else if (Objects.equals(key, getString(R.string.vehicle_reg_tax_calculator))) {
            txtToolbar.setText(getString(R.string.vehicle_reg_tax_calculator));

        }else if (Objects.equals(key, getString(R.string.e_smart_card))) {
            txtToolbar.setText(getString(R.string.e_smart_card));

        }else if (Objects.equals(key, getString(R.string.vehicle_verification))) {
            txtToolbar.setText(getString(R.string.vehicle_verification));

        }else if (Objects.equals(key, getString(R.string.vehicle_verification_from_cnic))) {
            txtToolbar.setText(getString(R.string.vehicle_verification_from_cnic));

        }else if (Objects.equals(key, getString(R.string.motor_vehicle_taxes))) {
            txtToolbar.setText(getString(R.string.motor_vehicle_taxes));

        }else if (Objects.equals(key, getString(R.string.quick_pay))) {
            txtToolbar.setText(getString(R.string.quick_pay));

        }else if (Objects.equals(key, getString(R.string.vehicle_detail))) {
            txtToolbar.setText(getString(R.string.vehicle_detail));

        }else if (Objects.equals(key, getString(R.string.smart_card_status))) {
            txtToolbar.setText(getString(R.string.smart_card_status));

        }else if (Objects.equals(key, getString(R.string.biometric_verification))) {
            txtToolbar.setText(getString(R.string.biometric_verification));

        }else if (Objects.equals(key, getString(R.string.punjab))) {
            txtToolbar.setText(getString(R.string.punjab));

        } else {
            txtToolbar.setText(getString(R.string.e_smart_card));

        }
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        webView = findViewById(R.id.web);

        setWebView();

    }

    private void setWebView() {
        progressBar.setVisibility(View.VISIBLE);

        webView.getSettings().setDomStorageEnabled(true);
        webView.getSettings().setSaveFormData(true);
        webView.getSettings().setAllowContentAccess(true);
        webView.getSettings().setAllowFileAccess(true);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setLoadsImagesAutomatically(true);
        webView.setScrollBarStyle(View.SCROLLBARS_INSIDE_OVERLAY);
        webView.getSettings().setAllowFileAccessFromFileURLs(true);
        webView.getSettings().setAllowUniversalAccessFromFileURLs(true);
        webView.getSettings().setSupportZoom(true);
        webView.getSettings().setBuiltInZoomControls(true);
        webView.getSettings().setDisplayZoomControls(true);
        webView.setClickable(true);
        webView.loadUrl(url);
        webView.setWebViewClient(new MyBrowser());
        webView.setWebChromeClient(new WebChromeClient());

    }

        private class MyBrowser extends WebViewClient {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                view.loadUrl(url);
                return true;
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                progressBar.setVisibility(View.GONE);
            }

            @Override
            public void onPageCommitVisible(WebView view, String url) {
                super.onPageCommitVisible(view, url);
                progressBar.setVisibility(View.GONE);

            }
        }
    }