package com.mtmis.vehicleverification.islamabad.activities;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.pdf.PdfDocument;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.mtmis.vehicleverification.islamabad.Adapter.VehiclePdfAdapter;
import com.mtmis.vehicleverification.islamabad.Adapter.VehiclePunjabListAdapter;
import com.mtmis.vehicleverification.islamabad.models.VehiclePunjabModel;
import com.mtmis.vehicleverification.islamabad.utils.GlobalClass;
import com.mtmis.vehicleverification.islamabad.BuildConfig;
import com.mtmis.vehicleverification.islamabad.R;
import com.mtmis.vehicleverification.islamabad.addUtils.AdsHandling;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;

public class PunjabResultActivity extends AppCompatActivity {
    ImageView btnBack;
    TextView txtToolbar;
    TextView txtOwner;
    ListView listView;
    ListView listViewOther;
    FloatingActionButton fab;
    View view;
    PdfDocument pdfDocument;
    ArrayList<VehiclePunjabModel> punjabModelsBasic = new ArrayList<>();
    ArrayList<VehiclePunjabModel> punjabModelsOther = new ArrayList<>();
    FrameLayout FrameLayout;
    String engineNumber;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        this.requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activity_punjab_result);
        ActionBar mActionBar = getSupportActionBar();
        if (mActionBar != null)
            mActionBar.hide();
        FrameLayout = findViewById(R.id.fl_adplaceholder);
        AdsHandling.getInstance().LoadNative(this, FrameLayout);
        btnBack = (ImageView) findViewById(R.id.btnBack);
        txtToolbar = (TextView) findViewById(R.id.txtToolbar);
        listView = (ListView) findViewById(R.id.recyclerView);
        listViewOther = (ListView) findViewById(R.id.recyclerViewOther);
        txtOwner = (TextView) findViewById(R.id.text);
        fab = (FloatingActionButton) findViewById(R.id.fab);
        txtToolbar.setText(GlobalClass.finalSearchNum);
        txtOwner.setText("Verification results for " + "" + GlobalClass.finalSearchNum + "," + GlobalClass.provinceClicked);

        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveAndSharePdF();
//                String shareBody = getshareText() + "\n ";
//                try {
//                    Intent i = new Intent(Intent.ACTION_SEND);
//                    i.setType("text/plain");
//                    i.putExtra(Intent.EXTRA_SUBJECT, "Pakistan Vehicles Detail");
//                    String sAux = shareBody + "\n";
//                    sAux = sAux + "https://play.google.com/store/apps/details?id=" + getPackageName();
//                    i.putExtra(Intent.EXTRA_TEXT, sAux);
//                    startActivity(Intent.createChooser(i, "choose one"));
//                } catch (Exception e) {
//                }

            }
        });
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        showData();
        createPdFDocument();
    }

    private void saveAndSharePdF() {
        File filePath = new File(getApplicationContext().getExternalFilesDir(null), "Vehicle "+System.currentTimeMillis()+".pdf");
        try {
            pdfDocument.writeTo(new FileOutputStream(filePath));
        } catch (IOException e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();

            throw new RuntimeException(e);
        }
       // pdfDocument.close();
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("application/pdf");
        Uri fileUri= FileProvider.getUriForFile(Objects.requireNonNull(getApplicationContext()),
                BuildConfig.APPLICATION_ID + ".provider", filePath);
        shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        shareIntent.putExtra(Intent.EXTRA_STREAM, fileUri);
        startActivity(Intent.createChooser(shareIntent, "Share it"));
    }

    private void createPdFDocument() {
        LayoutInflater inflater = LayoutInflater.from(this);
         view = inflater.inflate(R.layout.pdf_item_layout, null);
        RecyclerView recyclerView=view.findViewById(R.id.recyclerView);
        TextView engineText=view.findViewById(R.id.engine_text);
        RecyclerView recyclerViewOther=view.findViewById(R.id.recyclerViewTwo);
        engineText.setText(engineNumber);
        VehiclePdfAdapter customAdapterShowResults1 = new VehiclePdfAdapter(this, punjabModelsBasic);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 3));
        recyclerView.setAdapter(customAdapterShowResults1);

        VehiclePdfAdapter customAdapterShowOther = new VehiclePdfAdapter(this, punjabModelsOther);
        recyclerViewOther.setLayoutManager(new GridLayoutManager(this, 3));
        recyclerViewOther.setAdapter(customAdapterShowOther);


        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            this.getDisplay().getRealMetrics(displayMetrics);
            int densityDpi = displayMetrics.densityDpi;
        }
        else{

            this.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);

        }
        view.measure(
                View.MeasureSpec.makeMeasureSpec(
                        displayMetrics.widthPixels, View.MeasureSpec.EXACTLY
                ),
                View.MeasureSpec.makeMeasureSpec(
                        displayMetrics.heightPixels, View.MeasureSpec.EXACTLY)
        );

        view.layout(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
        Bitmap bitmap = Bitmap.createBitmap(view.getMeasuredWidth(), view.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas =new  Canvas(bitmap);
        view.draw(canvas);

         pdfDocument = new PdfDocument();
        PdfDocument.PageInfo pageInfo = new PdfDocument.PageInfo.Builder(displayMetrics.widthPixels, displayMetrics.heightPixels, 1).create();
        PdfDocument.Page page = pdfDocument.startPage(pageInfo);
        page.getCanvas().drawBitmap(bitmap, 0F, 0F, null);
        pdfDocument.finishPage(page);
    }



    private void showData() {
        punjabModelsBasic = IslamabadActivity.punjabBasicModels;
        punjabModelsOther = IslamabadActivity.punjabModels;
        engineNumber= IslamabadActivity.engineNumbers;
        VehiclePunjabListAdapter customAdapterShowResults1 = new VehiclePunjabListAdapter(this, punjabModelsBasic);
        listView.setAdapter(customAdapterShowResults1);

        VehiclePunjabListAdapter customAdapterShowOther = new VehiclePunjabListAdapter(this, punjabModelsOther);
        listViewOther.setAdapter(customAdapterShowOther);
        ListUtils.setDynamicHeight(listView);
        ListUtils.setDynamicHeight(listViewOther);
    }

    public String getshareText() {
        String shareText = "";
        for (int i = 0; i < punjabModelsBasic.size(); i++) {
            shareText = shareText + punjabModelsBasic.get(i).getName() + " : " + punjabModelsBasic.get(i).getValue() + "\n";
        }
        for (int i = 0; i < punjabModelsOther.size(); i++) {
            shareText = shareText + punjabModelsOther.get(i).getName() + " : " + punjabModelsOther.get(i).getValue() + "\n";
        }
        return shareText;
    }


    public static class ListUtils {
        public static void setDynamicHeight(ListView mListView) {
            ListAdapter mListAdapter = mListView.getAdapter();
            if (mListAdapter == null) {
                return;
            }
            int height = 0;
            int desiredWidth = View.MeasureSpec.makeMeasureSpec(mListView.getWidth(), View.MeasureSpec.UNSPECIFIED);
            for (int i = 0; i < mListAdapter.getCount(); i++) {
                View listItem = mListAdapter.getView(i, null, mListView);
                listItem.measure(desiredWidth, View.MeasureSpec.UNSPECIFIED);
                height += listItem.getMeasuredHeight();
            }
            ViewGroup.LayoutParams params = mListView.getLayoutParams();
            params.height = height + (mListView.getDividerHeight() * (mListAdapter.getCount() + 20));
            mListView.setLayoutParams(params);
            mListView.requestLayout();
        }
    }



    @Override
    protected void onDestroy() {

        super.onDestroy();
    }
}


