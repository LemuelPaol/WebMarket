package com.ifantastici2.webmarket.data.model.impl;

import com.ifantastici2.webmarket.data.model.Tecnico;
import com.ifantastici2.webmarket.framework.data.DataItemImpl;

public class TecnicoImpl extends DataItemImpl<Integer> implements Tecnico {
    private String email;
    private String username;
    private String password;

    public TecnicoImpl() {
        super();
        email = "";
        username = "";
        password = "";
    }

    @Override
    public String getEmail() {
        return email;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public void setUsername(String username) {
        this.username = username;
    }

    @Override
    public void setPassword(String password) {
        this.password = password;
    }
}