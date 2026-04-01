package com.ifantastici2.webmarket.data.model.impl.proxy;

import com.ifantastici2.webmarket.data.model.impl.OrdinanteImpl;
import com.ifantastici2.webmarket.framework.data.DataItemProxy;
import com.ifantastici2.webmarket.framework.data.DataLayer;

public class OrdinanteProxy extends OrdinanteImpl implements DataItemProxy {
    protected boolean modified;
    protected DataLayer dataLayer;

    public OrdinanteProxy(DataLayer d) {
        super();
        this.dataLayer = d;
        this.modified = false;
    }

    @Override
    public void setKey(Integer key) {
        super.setKey(key);
        this.modified = true;
    }

    @Override
    public void setEmail(String email) {
        super.setEmail(email);
        this.modified = true;
    }

    @Override
    public void setUsername(String username) {
        super.setUsername(username);
        this.modified = true;
    }

    @Override
    public void setPassword(String password) {
        super.setPassword(password);
        this.modified = true;
    }

    @Override
    public boolean isModified() {
        return modified;
    }

    @Override
    public void setModified(boolean dirty) {
        this.modified = dirty;
    }
}