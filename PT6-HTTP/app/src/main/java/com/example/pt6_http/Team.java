package com.example.pt6_http;

public class Team {
    private int team_id;
    private String team_name;
    private String team_abbreviation;

    public Team(int team_id, String team_name, String team_abbreviation) {
        this.team_id = team_id;
        this.team_name = team_name;
        this.team_abbreviation = team_abbreviation;
    }

    public int getTeam_id() { return team_id; }
    public String getTeam_name() { return team_name; }
    public String getTeam_abbreviation() { return team_abbreviation; }
}
