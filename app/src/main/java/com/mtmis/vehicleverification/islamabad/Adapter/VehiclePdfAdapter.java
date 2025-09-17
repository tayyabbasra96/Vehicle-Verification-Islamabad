package com.mtmis.vehicleverification.islamabad.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.mtmis.vehicleverification.islamabad.R;
import com.mtmis.vehicleverification.islamabad.models.VehiclePunjabModel;

import java.util.ArrayList;

public class VehiclePdfAdapter extends RecyclerView.Adapter<VehiclePdfAdapter.DataHolder> {

    public  ArrayList<VehiclePunjabModel> infoList;
    Context context;

    public VehiclePdfAdapter(Context context1, ArrayList<VehiclePunjabModel> list) {
        this.context = context1;
        this.infoList = list;

    }


    @NonNull
    @Override
    public VehiclePdfAdapter.DataHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.custom_item_layout, null);
        return new VehiclePdfAdapter.DataHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VehiclePdfAdapter.DataHolder dataHolder, final int i) {
        final VehiclePunjabModel c = infoList.get(i);
        dataHolder.tittle.setText(c.getName());
        dataHolder.value.setText(c.getValue());
        dataHolder.layout.setPadding(0,20,0,0);

    }

    @Override
    public int getItemCount() {
        return infoList.size();
    }

    public class DataHolder extends RecyclerView.ViewHolder {

        TextView tittle, value;
        LinearLayout layout;

        public DataHolder(final View itemView) {
            super(itemView);

            tittle = (TextView) itemView.findViewById(R.id.tvTittle);
            value = (TextView) itemView.findViewById(R.id.tvValue);
            layout = (LinearLayout) itemView.findViewById(R.id.mainLayout);




        }
    }}
