package com.aliexpress.module.launcher;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import com.aliexpress.aer.core.localization.tools.AndroidResourcesUtils;
import com.aliexpress.aer.core.utils.restart.C5299a;
import com.aliexpress.service.app.BaseApplication;
import com.aliexpress.service.utils.AbstractC8192k;
import dk.C14059a;

/* loaded from: classes.dex */
public abstract class BaseInitApplication extends BaseApplication {

    /* renamed from: j */
    public static String f24623j = "launch";

    /* renamed from: g */
    public boolean f24624g = false;

    /* renamed from: h */
    public boolean f24625h = false;

    /* renamed from: i */
    public long f24626i;

    public BaseInitApplication() {
        this.f24626i = -1L;
        this.f24626i = SystemClock.uptimeMillis();
    }

    /* renamed from: D */
    public final void m30062D() {
        if (getResources() == null) {
            Process.killProcess(Process.myPid());
        }
    }

    /* renamed from: E */
    public void mo29093E() {
    }

    /* renamed from: F */
    public void mo29094F() {
    }

    /* renamed from: G */
    public abstract void mo29095G();

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(AndroidResourcesUtils.m20332c(context));
        C14059a.m49704b().m49718o(this);
        mo29093E();
        this.f24625h = AbstractC8192k.m30876c(this);
    }

    @Override // com.aliexpress.service.app.BaseApplication, com.aliexpress.service.app.BaseCompatApplication, ru.aliexpress.buyer.core.app.CoreApplication, android.app.Application
    public final void onCreate() {
        if (C5299a.f18353a.m21573a(this)) {
            super.onCreate();
            return;
        }
        if (this.f24625h) {
            super.onCreate();
            mo29095G();
            return;
        }
        super.onCreate();
        m30062D();
        this.f24624g = AbstractC8192k.m30874a(this);
        mo29095G();
        if (this.f24624g) {
            mo29094F();
        }
    }
}
