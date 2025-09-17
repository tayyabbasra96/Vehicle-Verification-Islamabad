package com.mtmis.vehicleverification.islamabad.activities;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;
import com.google.gson.JsonElement;
import com.mtmis.vehicleverification.islamabad.NetworkApi.ApiMainNetwork;
import com.mtmis.vehicleverification.islamabad.addUtils.AdsHandling;
import com.mtmis.vehicleverification.islamabad.R;

import org.json.JSONException;
import org.json.JSONObject;

import retrofit2.Call;
import retrofit2.Callback;

public class SmartCardActivity extends AppCompatActivity {
    ImageView btnBack;
    TextView txtToolbar,tvStatus;
    ProgressBar progressBar;
    TextInputEditText txtRegCode, txtRegNo,txtAppNo;
    Button btnSubmit;
    String appNo = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activity_smart_card);
        ActionBar mActionBar = getSupportActionBar();
        if (mActionBar != null)
            mActionBar.hide();
        setNativeTemplateAdd();
        btnBack = (ImageView) findViewById(R.id.btnBack);
        txtToolbar = (TextView) findViewById(R.id.txtToolbar);
        txtToolbar.setText("Smart Card");
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });


        progressBar = (ProgressBar) findViewById(R.id.progress_bar);
        txtRegCode = (TextInputEditText) findViewById(R.id.txtIsbReg_Code);
        txtRegNo = (TextInputEditText) findViewById(R.id.txtIsbReg_No);
        tvStatus = (TextView) findViewById(R.id.tv_status);


        btnSubmit = (Button) findViewById(R.id.btnSubmit);
        txtAppNo = (TextInputEditText) findViewById(R.id.txtApp_id);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (checkEditTextReg_code() == true && checkEditTextReg_no() == true && checkEditTextApp_no() == true) {
                    submitFunc();
                    hideKeybaord(v);
                } else {
                    Toast.makeText(getApplicationContext(), "Wrong Values", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }


    public boolean checkEditTextReg_code() {
        if (txtRegCode.getText() != null) {
            if (txtRegCode.getText().toString().length() > 0) {
                return true;
            } else {
                Toast.makeText(this, "Wrong Registration Code", Toast.LENGTH_LONG).show();
                return false;
            }
        } else {
            Toast.makeText(this, "Wrong Registration Code", Toast.LENGTH_LONG).show();
            return false;
        }
    }

    public boolean checkEditTextReg_no() {
        if (txtRegNo.getText() != null) {
            if (txtRegNo.getText().toString().length() > 0) {
                return true;
            } else {
                Toast.makeText(this, "Wrong Registration Number", Toast.LENGTH_LONG).show();
                return false;
            }
        } else {
            Toast.makeText(this, "Wrong Registration Number", Toast.LENGTH_LONG).show();
            return false;
        }
    }

    public boolean checkEditTextApp_no() {
        if (txtAppNo.getText() != null) {
            if (txtAppNo.getText().toString().length() > 0) {
                return true;
            } else {
                Toast.makeText(this, "Wrong Application Id", Toast.LENGTH_LONG).show();
                return false;
            }
        } else {
            Toast.makeText(this, "Wrong Application Id", Toast.LENGTH_LONG).show();
            return false;
        }
    }



    private void submitFunc() {


        String registrationNumber = txtRegCode.getText().toString() + "-" + txtRegNo.getText().toString();
        appNo=txtAppNo.getText().toString();
        progressBar.setVisibility(View.VISIBLE);
        (ApiMainNetwork.getClient().getIslamabadSmartCard(registrationNumber,appNo)).enqueue(new Callback<JsonElement>() {

            @Override
            public void onResponse(Call<JsonElement> call, retrofit2.Response<JsonElement> response) {
                try {
                    if (response.isSuccessful()) {
                        JSONObject jsonObject = new JSONObject(response.body().toString());
                        int status = jsonObject.optInt("status");
                        String msg = jsonObject.optString("msg");
                        progressBar.setVisibility(View.GONE);

                        if (status == 200) {
                            progressBar.setVisibility(View.GONE);
                            String data = jsonObject.optString("data");
                            startActivity(new Intent(getApplicationContext(), SmartCardDetailActivity.class)
                                    .putExtra("message",data));
                            AdsHandling.getInstance().ShowInterstitialAds(SmartCardActivity.this);

                        }
                        else {
                            setSnackBar("Server is down or check you internet connection and try again");
                        }

                    }
                    else {
                        progressBar.setVisibility(View.GONE);

                        setSnackBar("Server is down or check you internet connection and try again");

                    }

                } catch (JSONException e) {
                    progressBar.setVisibility(View.GONE);

                    setSnackBar(e.getMessage());
                    e.printStackTrace();
                }


            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                setSnackBar("Server is down or check you internet connection and try again");
            }
        });
    }


    private void setNativeTemplateAdd() {

        FrameLayout template = findViewById(R.id.adView);
        AdsHandling.getInstance().loadcustomnative(this, template);


    }
    public void setSnackBar(String message) {
        View parentLayout = findViewById(android.R.id.content);
        final Snackbar snackbar = Snackbar.make(parentLayout, "", Snackbar.LENGTH_LONG);

        // inflate the custom_snackbar_view created previously
        View customSnackView = getLayoutInflater().inflate(R.layout.custom_snackbar_layout, null);

        // set the background of the default snackbar as transparent
        snackbar.getView().setBackgroundColor(Color.TRANSPARENT);

        // now change the layout of the snackbar
        Snackbar.SnackbarLayout snackbarLayout = (Snackbar.SnackbarLayout) snackbar.getView();

        // set padding of the all corners as 0
        snackbarLayout.setPadding(0, 0, 0, 0);

        // register the button from the custom_snackbar_view layout file
        TextView textView = customSnackView.findViewById(R.id.textSnack);
        textView.setText(message);
        TextView ok = customSnackView.findViewById(R.id.btnSubmit);

        // now handle the same button with onClickListener
        ok.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                snackbar.dismiss();
            }
        });

        // add the custom snack bar layout to snackbar layout
        snackbarLayout.addView(customSnackView, 0);

        snackbar.show();
    }

    private void hideKeybaord(View v) {
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
        inputMethodManager.hideSoftInputFromWindow(v.getApplicationWindowToken(), 0);
    }


}