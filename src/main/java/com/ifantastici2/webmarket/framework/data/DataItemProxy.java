package com.ifantastici2.webmarket.framework.data;

public interface DataItemProxy {
    boolean isModified();

    void setModified(boolean dirty);
}