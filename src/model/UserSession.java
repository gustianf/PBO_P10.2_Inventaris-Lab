package model;

import java.time.LocalDateTime;

public class UserSession {
    private final String username;
    private final String namaLengkap;
    private final String role; // "Admin Lab" atau "Pengunjung"
    private final LocalDateTime waktuLogin;

    public UserSession(String u, String n, String r) {
        this.username = u;
        this.namaLengkap = n;
        this.role = r;
        this.waktuLogin = LocalDateTime.now();
    }

    public String getUsername()    { return username; }
    public String getNamaLengkap() { return namaLengkap; }
    public String getRole()        { return role; }
    public LocalDateTime getWaktuLogin() { return waktuLogin; }
}
