package com.mtmis.vehicleverification.islamabad.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.mtmis.vehicleverification.islamabad.R;
import com.mtmis.vehicleverification.islamabad.models.VehiclePunjabModel;

import java.util.ArrayList;

public class VehiclePunjabListAdapter extends BaseAdapter {
    ArrayList<VehiclePunjabModel> punjabModels;
    Context context;
    private static LayoutInflater inflater=null;
    public VehiclePunjabListAdapter(Context mainActivity, ArrayList<VehiclePunjabModel> punjabModel){
        context=mainActivity;
        punjabModels=punjabModel;
        inflater = (LayoutInflater)context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
    }
    @Override
    public int getCount() {
        return punjabModels.size();
    }

    @Override
    public Object getItem(int position) {
        // TODO Auto-generated method stub
        return position;
    }

    @Override
    public long getItemId(int position) {
        // TODO Auto-generated method stub
        return position;
    }

    public class Holder
    {
        TextView txtEntry, txtValue;
    }
    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {
        // TODO Auto-generated method stub
        VehiclePunjabListAdapter.Holder holder=new VehiclePunjabListAdapter.Holder();
        View rowView;
        rowView = inflater.inflate(R.layout.list_items_showresults, null);
        holder.txtEntry=(TextView) rowView.findViewById(R.id.txtEntryList);
        holder.txtValue=(TextView) rowView.findViewById(R.id.txtValueList);
        holder.txtEntry.setText(punjabModels.get(position).getName());
        holder.txtValue.setText(punjabModels.get(position).getValue());
        return rowView;
    }
}