package com.alibaba.global.locale.time;

import java.io.Serializable;

/* loaded from: classes4.dex */
public class TimeZone implements Serializable {

    /* renamed from: SH */
    public static final TimeZone f16220SH = new TimeZone("Asia/ShangHai");
    private String code;

    public TimeZone(String str) {
        this.code = str;
    }

    public String getCode() {
        return this.code;
    }
}
