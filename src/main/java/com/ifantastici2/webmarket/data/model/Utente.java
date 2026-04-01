package com.ifantastici2.webmarket.data.model;

import com.ifantastici2.webmarket.framework.data.DataItem;

public interface Utente extends DataItem<Integer> {
    String getEmail();
    String getUsername();
    String getPassword();

    void setEmail(String email);
    void setUsername(String username);
    void setPassword(String password);
}