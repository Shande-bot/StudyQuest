package model;
public abstract class Account {
    private Long id;
    private String nickname;
    private String password;
    private Role rol;

    public Account(){
    }

    public Account(Long id, String nickname, String password, Role rol) {
        this.id = id;
        this.nickname = nickname;
        this.password = password;
        this.rol = rol;
    }

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getNickname() { return nickname;}

    public void setNickname(String nickname) { this.nickname = nickname; }

    public String getPassword() { return password; }

    public void setPassword(String password) { this.password = password; }

    public Role getRol() { return rol; }

    public void setRol(Role rol) { this.rol = rol; }

    
}
