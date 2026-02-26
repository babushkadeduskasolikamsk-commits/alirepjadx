package com.aliexpress.aer.legacy.channel;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: com.aliexpress.aer.legacy.channel.g */
/* loaded from: classes.dex */
public class C5635g {

    /* renamed from: c */
    public static C5635g f19277c;

    /* renamed from: a */
    public SharedPreferences f19278a;

    /* renamed from: b */
    public Context f19279b;

    public C5635g(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f19279b = applicationContext;
        this.f19278a = applicationContext.getSharedPreferences("com.alibaba.aliexpresshd.csp", 0);
    }

    /* renamed from: b */
    public static C5635g m22663b() {
        return m22664c(C5631c.m22640b().m22642a());
    }

    /* renamed from: c */
    public static C5635g m22664c(Context context) {
        if (context == null) {
            throw new RuntimeException("context can not be null");
        }
        if (f19277c == null) {
            synchronized (C5635g.class) {
                try {
                    if (f19277c == null) {
                        f19277c = new C5635g(context);
                    }
                } finally {
                }
            }
        }
        return f19277c;
    }

    /* renamed from: a */
    public boolean m22665a(String str, boolean z11) {
        return this.f19278a.getBoolean(str, z11);
    }

    /* renamed from: d */
    public String m22666d(String str, String str2) {
        return this.f19278a.getString(str, str2);
    }

    /* renamed from: e */
    public void m22667e(String str, boolean z11) {
        this.f19278a.edit().putBoolean(str, z11).commit();
    }

    /* renamed from: f */
    public void m22668f(String str, String str2) {
        this.f19278a.edit().putString(str, str2).commit();
    }
}
