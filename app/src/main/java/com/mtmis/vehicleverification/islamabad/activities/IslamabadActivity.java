package com.mtmis.vehicleverification.islamabad.activities;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;


import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;
import com.google.gson.JsonElement;
import com.mtmis.vehicleverification.islamabad.NetworkApi.ApiMainNetwork;
import com.mtmis.vehicleverification.islamabad.models.VehiclePunjabModel;
import com.mtmis.vehicleverification.islamabad.utils.GlobalClass;
import com.mtmis.vehicleverification.islamabad.R;
import com.mtmis.vehicleverification.islamabad.addUtils.AdsHandling;

import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;

public class IslamabadActivity extends AppCompatActivity {
    ImageView btnBack;
    TextView txtToolbar;
    ProgressBar progressBar;
    TextInputEditText txtRegCode, txtRegNo;
    Button btnSubmit;
    String reg_Area, reg_Code, reg_No;
    String reg_Date = "";
    String linktoCall = "";
    TextView txtDate;
    final Calendar myCalendar = Calendar.getInstance();
    private AdView mAdView;
    InterstitialAd interstitialAd;
    public static ArrayList<VehiclePunjabModel> punjabModels = new ArrayList<VehiclePunjabModel>();
    public static ArrayList<VehiclePunjabModel> punjabBasicModels = new ArrayList<VehiclePunjabModel>();
    public static String engineNumbers;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activity_islamabad);
        ActionBar mActionBar = getSupportActionBar();
        if (mActionBar != null)
            mActionBar.hide();
        setNativeTemplateAdd();
        btnBack = (ImageView) findViewById(R.id.btnBack);
        txtToolbar = (TextView) findViewById(R.id.txtToolbar);
        txtToolbar.setText("ISLAMABAD");
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        DatePickerDialog.OnDateSetListener date = new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int month, int day) {
                myCalendar.set(Calendar.YEAR, year);
                myCalendar.set(Calendar.MONTH, month);
                myCalendar.set(Calendar.DAY_OF_MONTH, day);
                updateLabel();
            }
        };


        progressBar = (ProgressBar) findViewById(R.id.progress_bar);
        txtRegCode = (TextInputEditText) findViewById(R.id.txtIsbReg_Code);
        txtRegNo = (TextInputEditText) findViewById(R.id.txtIsbReg_No);


        btnSubmit = (Button) findViewById(R.id.btnSubmit);
        txtDate = (TextView) findViewById(R.id.txtDate);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (checkEditTextReg_code() == true && checkEditTextReg_no() == true) {
                    submitFunc();
                    hideKeybaord(v);
                } else {
                    Toast.makeText(getApplicationContext(), "Wrong Values", Toast.LENGTH_SHORT).show();
                }
            }
        });
        txtDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //showDialog(DATE_DIALOG_ID);
                new DatePickerDialog(IslamabadActivity.this, date, myCalendar.get(Calendar.YEAR), myCalendar.get(Calendar.MONTH), myCalendar.get(Calendar.DAY_OF_MONTH)).show();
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




    private void submitFunc() {
        reg_Area = "islamabad";
        GlobalClass.provinceClicked = "islamabad";
        String registrationNumber = txtRegCode.getText().toString() + "-" + txtRegNo.getText().toString();
        GlobalClass.finalSearchNum = registrationNumber;
        progressBar.setVisibility(View.VISIBLE);
        (ApiMainNetwork.getClient().getIslamabadDetail(registrationNumber,reg_Date)).enqueue(new Callback<JsonElement>() {

            @Override
            public void onResponse(Call<JsonElement> call, retrofit2.Response<JsonElement> response) {
                try {
                    if (response.isSuccessful()) {
                        JSONObject jsonObject = new JSONObject(response.body().toString());
                        int status = jsonObject.optInt("status");
                        String msg = jsonObject.optString("msg");
                        if (status == 200) {
                            progressBar.setVisibility(View.GONE);
                            JSONObject data = jsonObject.optJSONObject("data");
                            if (data != null) {

                                String ownerName = data.optString("OWNER NAME :");


                                String registrationNumber = data.optString("REGISTRATION NO :");
                                String registrationDate = data.optString("REGISTRATION DATE :");
                                String chassisNo = data.optString("CHASSIS NO :");
                                String bodyType = data.optString("BODYTYPE :");
                                String makeName = data.optString("MAKER-MAKE :");
                                String model = data.optString("YEAR OF MANUFACTURE :");
                                String engineNumber = data.optString("ENGINE NO :");
                                String color = data.optString("COLOR :");
                                String engineSize = data.optString("ENGINE SIZE :");
                                String purchaseDate = data.optString("PURCHASE DATE :");
                                String purchaseType = data.optString("PURCHASE TYPE :");
                                String tokenTaxPaidupto = data.optString("TAX PAID UPTO :");
                                String certificationStatus = data.optString("CERTIFICATE STATUS :");
                                String applicationCurrentStatus = data.optString("VEHICLE STATUS :");
                                String amount = data.optString("VEHICLE VALUE :");
                                String hpa = data.optString("HPA :");
                                engineNumbers=registrationNumber;
                                punjabModels = new ArrayList<>();
                                punjabBasicModels = new ArrayList<>();

                                punjabBasicModels.add(new VehiclePunjabModel("Owner Name:", ownerName));
                                punjabBasicModels.add(new VehiclePunjabModel("Token Tax Paid upto:", tokenTaxPaidupto));

//
//                                punjabBasicModels.add(new PunjabModel("Father Name:", fatherName));
//                                punjabBasicModels.add(new PunjabModel("Owner City:", ownerCity));

                                punjabModels.add(new VehiclePunjabModel("Registration Number:", registrationNumber));
                                punjabModels.add(new VehiclePunjabModel("Registration Date:", registrationDate));
                                punjabModels.add(new VehiclePunjabModel("Make Name:", makeName));
                                punjabModels.add(new VehiclePunjabModel("Year of Manufacture:", model));
                                punjabModels.add(new VehiclePunjabModel("Engine Number:", engineNumber));
                                punjabModels.add(new VehiclePunjabModel("Engine Size:", engineSize));
                                punjabModels.add(new VehiclePunjabModel("Chassis Number:", chassisNo));
                                punjabModels.add(new VehiclePunjabModel("Body Type:", bodyType));
                                punjabModels.add(new VehiclePunjabModel("Color:", color));
                                punjabModels.add(new VehiclePunjabModel("Last Payment Date:", purchaseDate));
                                punjabModels.add(new VehiclePunjabModel("Vehicle Value:", amount));
                                if (!hpa.isEmpty()){
                                    punjabModels.add(new VehiclePunjabModel("HPA:", hpa));

                                }
                                punjabModels.add(new VehiclePunjabModel("Certificate Status:",certificationStatus ));
                                punjabModels.add(new VehiclePunjabModel("Purchase Type:", purchaseType));
                                punjabModels.add(new VehiclePunjabModel("Application Current Status:", applicationCurrentStatus));



                                startActivity(new Intent(getApplicationContext(), PunjabResultActivity.class));
                                AdsHandling.getInstance().ShowInterstitialAds(IslamabadActivity.this);


                            }
                            else {
                                progressBar.setVisibility(View.GONE);

                                setSnackBar("The registration number does not exist in Excise Database");


                            }
                        }
                        else {
                            progressBar.setVisibility(View.GONE);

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



    private void updateLabel() {
        String myFormat = "dd-MM-yyyy";
        SimpleDateFormat dateFormat = new SimpleDateFormat(myFormat, Locale.US);
        txtDate.setText(dateFormat.format(myCalendar.getTime()));
        reg_Date = (dateFormat.format(myCalendar.getTime()));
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