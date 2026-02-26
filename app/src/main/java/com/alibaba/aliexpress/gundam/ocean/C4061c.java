package com.alibaba.aliexpress.gundam.ocean;

import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* renamed from: com.alibaba.aliexpress.gundam.ocean.c */
/* loaded from: classes3.dex */
public class C4061c implements Comparable {

    /* renamed from: a */
    public String f13848a;

    /* renamed from: b */
    public String f13849b;

    /* renamed from: c */
    public int f13850c;

    /* renamed from: d */
    public boolean f13851d;

    public C4061c(String str, String str2, int i11, String str3) {
        this.f13851d = false;
        this.f13848a = str;
        this.f13849b = str2;
        this.f13850c = i11;
        if ("accs".equals(str3)) {
            this.f13851d = true;
        } else {
            this.f13851d = false;
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C4061c c4061c) {
        return c4061c.f13850c - this.f13850c;
    }

    public String toString() {
        return this.f13848a + StringUtils.PROCESS_POSTFIX_DELIMITER + this.f13851d;
    }
}
