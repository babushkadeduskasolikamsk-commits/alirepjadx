package com.aliexpress.module.traffic;

import android.app.Activity;
import com.aliexpress.module.traffic.service.interf.ITrafficManager;

/* renamed from: com.aliexpress.module.traffic.p */
/* loaded from: classes.dex */
public class C8120p implements ITrafficManager {

    /* renamed from: b */
    public static volatile C8120p f25002b = null;

    /* renamed from: c */
    public static volatile boolean f25003c = false;

    /* renamed from: a */
    public C8121q f25004a = new C8121q();

    /* renamed from: a */
    public static C8120p m30558a() {
        if (f25002b == null) {
            synchronized (C8120p.class) {
                try {
                    if (f25002b == null) {
                        f25002b = new C8120p();
                    }
                } finally {
                }
            }
        }
        return f25002b;
    }

    /* renamed from: b */
    public void m30559b() {
        if (f25003c) {
            return;
        }
        synchronized (this) {
            try {
                if (!f25003c) {
                    f25003c = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.aliexpress.module.traffic.service.interf.ITrafficManager
    public String getActivityReferrer(Activity activity) {
        return this.f25004a.getActivityReferrer(activity);
    }
}
