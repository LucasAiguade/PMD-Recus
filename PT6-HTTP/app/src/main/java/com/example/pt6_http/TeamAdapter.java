package com.example.pt6_http;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TeamAdapter extends RecyclerView.Adapter<TeamAdapter.TeamViewHolder> {

    private List<Team> teams;
    private String league;
    private Context context;

    public TeamAdapter(Context context, List<Team> teams, String league) {
        this.context = context;
        this.teams = teams;
        this.league = league;
    }

    @NonNull
    @Override
    public TeamViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_team, parent, false);
        return new TeamViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull TeamViewHolder holder, int position) {
        Team t = teams.get(position);
        holder.txtTeamName.setText(t.getTeam_name());
        holder.txtTeamAbbr.setText(t.getTeam_abbreviation());
    }

    @Override
    public int getItemCount() {
        return teams.size();
    }

    class TeamViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        TextView txtTeamName, txtTeamAbbr;

        public TeamViewHolder(@NonNull View itemView) {
            super(itemView);
            txtTeamName = itemView.findViewById(R.id.txtTeamName);
            txtTeamAbbr = itemView.findViewById(R.id.txtTeamAbbr);
            itemView.setOnClickListener(this);
        }

        @Override
        public void onClick(View v) {
            Team t = teams.get(getAdapterPosition());
            Intent i = new Intent(context, DetallEquipActivity.class);
            i.putExtra("league", league);
            i.putExtra("abbr", t.getTeam_abbreviation().toLowerCase());
            context.startActivity(i);
        }
    }
}
