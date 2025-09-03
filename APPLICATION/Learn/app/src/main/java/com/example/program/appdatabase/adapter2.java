package com.example.program.appdatabase;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.program.R;
import com.example.program.common.Web;

import java.util.List;

public class adapter2 extends RecyclerView.Adapter<adapter2.Holder> {

    List<Model2> link;
    Context context;

    public adapter2(List<Model2> link, Context context) {
        this.link = link;
        this.context = context;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context).inflate(R.layout.link, parent, false);
        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, @SuppressLint("RecyclerView") int position) {

        holder.title.setText(link.get(position).getTitle());

        holder.btnvdo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent i = new Intent(context, Web.class);

                i.putExtra("link", link.get(position).getLink());

                i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(i);

            }
        });

    }

    @Override
    public int getItemCount() {
        return link.size();
    }

    public class Holder extends RecyclerView.ViewHolder {

        TextView title;
        Button btnvdo;

        public Holder(@NonNull View itemView) {
            super(itemView);

            title = itemView.findViewById(R.id.title);
            btnvdo = itemView.findViewById(R.id.btnvdo);

        }
    }
}
