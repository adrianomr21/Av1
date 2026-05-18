package br.feevale.ameacasambientais;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class AmeacaAdapter extends ArrayAdapter<Ameaca> {

    public AmeacaAdapter(@NonNull Context context, @NonNull List<Ameaca> objects) {
        super(context, 0, objects);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.list_item_ameaca, parent, false);
        }

        Ameaca ameaca = getItem(position);

        TextView textView = (TextView) convertView.findViewById(android.R.id.text1);
        if (ameaca != null) {
            textView.setText(ameaca.toString());
        }

        return convertView;
    }
}
