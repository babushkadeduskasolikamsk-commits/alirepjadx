package com.aliexpress.aer.legacy.channel;

import android.content.Context;
import com.aliexpress.service.app.AbstractC8160a;

/* renamed from: com.aliexpress.aer.legacy.channel.c */
/* loaded from: classes.dex */
public class C5631c {

    /* renamed from: b */
    public static C5631c f19262b;

    /* renamed from: a */
    public Context f19263a;

    public C5631c(Context context) {
        this.f19263a = context.getApplicationContext();
    }

    /* renamed from: b */
    public static C5631c m22640b() {
        Context contextM30717b = AbstractC8160a.m30717b();
        if (contextM30717b != null) {
            return m22641c(contextM30717b);
        }
        throw new RuntimeException("you must invoke getInstance(Context context) first");
    }

    /* renamed from: c */
    public static C5631c m22641c(Context context) {
        if (context == null) {
            throw new NullPointerException("context can not be null");
        }
        if (f19262b == null) {
            synchronized (C5631c.class) {
                try {
                    if (f19262b == null) {
                        f19262b = new C5631c(context);
                    }
                } finally {
                }
            }
        }
        return f19262b;
    }

    /* renamed from: a */
    public Context m22642a() {
        return this.f19263a;
    }
}
