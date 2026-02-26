package com.aliexpress.sky.user.util;

/* loaded from: classes4.dex */
public enum Command {
    LOGIN("LOGIN"),
    REGISTER("REGISTER");

    private String mText;

    Command(String str) {
        this.mText = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.mText;
    }
}
