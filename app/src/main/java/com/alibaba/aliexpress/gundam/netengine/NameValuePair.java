package com.alibaba.aliexpress.gundam.netengine;

import java.io.Serializable;

/* loaded from: classes3.dex */
public class NameValuePair implements Serializable {
    private String name;
    private String value;

    public NameValuePair() {
        this(null, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (getClass().equals(obj.getClass())) {
            NameValuePair nameValuePair = (NameValuePair) obj;
            String str = this.name;
            if (str != null ? str.equals(nameValuePair.name) : nameValuePair.name == null) {
                String str2 = this.value;
                String str3 = nameValuePair.value;
                if (str2 != null ? str2.equals(str3) : str3 == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public String getName() {
        return this.name;
    }

    public String getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode = getClass().hashCode();
        String str = this.name;
        int iHashCode2 = iHashCode ^ (str == null ? 0 : str.hashCode());
        String str2 = this.value;
        return iHashCode2 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setValue(String str) {
        this.value = str;
    }

    public String toString() {
        return "name=" + this.name + ", value=" + this.value;
    }

    public NameValuePair(String str, String str2) {
        this.name = str;
        this.value = str2;
    }
}
