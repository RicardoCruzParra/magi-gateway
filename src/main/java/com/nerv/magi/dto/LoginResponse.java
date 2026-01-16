package com.nerv.magi.dto;

public class LoginResponse {

    private String token;
    private String clearance;
    private String pilotId;
    private Long expiresIn;

    public LoginResponse(String token, String clearance, String pilotId, Long expiresIn) {
        this.token = token;
        this.clearance = clearance;
        this.pilotId = pilotId;
        this.expiresIn = expiresIn;
    }

    public String getToken() { return token; }
    public String getClearance() { return clearance; }
    public String getPilotId() { return pilotId; }
    public Long getExpiresIn() { return expiresIn; }
}
