package com.twitter.sdk.android.core;

import okhttp3.C19729s;

/* renamed from: com.twitter.sdk.android.core.v */
/* loaded from: classes5.dex */
public class C13057v {

    /* renamed from: a */
    public int f38721a;

    /* renamed from: b */
    public int f38722b;

    /* renamed from: c */
    public long f38723c;

    public C13057v(C19729s c19729s) {
        if (c19729s == null) {
            throw new IllegalArgumentException("headers must not be null");
        }
        for (int i11 = 0; i11 < c19729s.size(); i11++) {
            if ("x-rate-limit-limit".equals(c19729s.m63264f(i11))) {
                this.f38721a = Integer.valueOf(c19729s.m63268p(i11)).intValue();
            } else if ("x-rate-limit-remaining".equals(c19729s.m63264f(i11))) {
                this.f38722b = Integer.valueOf(c19729s.m63268p(i11)).intValue();
            } else if ("x-rate-limit-reset".equals(c19729s.m63264f(i11))) {
                this.f38723c = Long.valueOf(c19729s.m63268p(i11)).longValue();
            }
        }
    }
}
