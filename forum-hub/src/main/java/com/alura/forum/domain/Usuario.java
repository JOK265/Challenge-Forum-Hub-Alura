package com.alura.forum.domain;


import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.Collection;
import java.util.List;


@Entity @Table(name="usuarios")
public class Usuario implements UserDetails {

  @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
  private Long id;

  @Column(nullable=false, unique=true, length=80)
  private String username;

  @Column(nullable=false)
  private String password;

  public Usuario() {
  }

  public Usuario(String username, String password) {
      this.username=username;
      this.password=password;
  }

  public Long getId(){
      return id;
  }

  @Override
  public String getUsername(){
      return username;
  }

  @Override
  public String getPassword(){
      return password;
  }

  public void setUsername(String u){
      this.username=u;
  }

  public void setPassword(String p){
      this.password=p;
  }

  @Override
  public Collection<? extends GrantedAuthority> getAuthorities() {
      return List.of();
  }

  @Override
  public boolean isAccountNonExpired() {
      return true;
  }

  @Override
  public boolean isAccountNonLocked() {
     return true;
  }

  @Override
  public boolean isCredentialsNonExpired() {
      return true;
  }

  @Override
  public boolean isEnabled() {
      return true;
  }

}
