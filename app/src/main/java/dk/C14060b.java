package dk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.aliexpress.service.app.AbstractC8160a;
import com.google.gson.Gson;

/* renamed from: dk.b */
/* loaded from: classes.dex */
public class C14060b {

    /* renamed from: a */
    public SharedPreferences f41596a;

    /* renamed from: b */
    public Context f41597b;

    /* renamed from: c */
    public String f41598c;

    public C14060b() {
        m49725g();
    }

    /* renamed from: a */
    public boolean m49719a(String str, boolean z11) {
        return this.f41596a.getBoolean(str, z11);
    }

    /* renamed from: b */
    public String m49720b() {
        return "com.alibaba.aliexpresshd";
    }

    /* renamed from: c */
    public int m49721c(String str, int i11) {
        return this.f41596a.getInt(str, i11);
    }

    /* renamed from: d */
    public Object m49722d(String str, Class cls) {
        String strM49724f = m49724f(str, null);
        if (strM49724f != null && !strM49724f.isEmpty()) {
            try {
                return new Gson().m44585n(strM49724f, cls);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* renamed from: e */
    public long m49723e(String str, long j11) {
        return this.f41596a.getLong(str, j11);
    }

    /* renamed from: f */
    public String m49724f(String str, String str2) {
        return this.f41596a.getString(str, str2);
    }

    /* renamed from: g */
    public final void m49725g() {
        try {
            Context contextM30717b = this.f41597b;
            if (contextM30717b == null) {
                contextM30717b = AbstractC8160a.m30717b();
            }
            this.f41597b = contextM30717b;
            if (TextUtils.isEmpty(this.f41598c)) {
                this.f41598c = m49720b();
            }
            this.f41596a = this.f41597b.getSharedPreferences(this.f41598c, 0);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: h */
    public void m49726h(String str, boolean z11) {
        this.f41596a.edit().putBoolean(str, z11).apply();
    }

    /* renamed from: i */
    public void m49727i(String str, Object obj) {
        if (obj == null) {
            m49730l(str);
        }
        m49729k(str, new Gson().m44593w(obj));
    }

    /* renamed from: j */
    public void m49728j(String str, long j11) {
        this.f41596a.edit().putLong(str, j11).apply();
    }

    /* renamed from: k */
    public void m49729k(String str, String str2) {
        this.f41596a.edit().putString(str, str2).apply();
    }

    /* renamed from: l */
    public void m49730l(String str) {
        this.f41596a.edit().remove(str).apply();
    }

    /* renamed from: m */
    public void m49731m(Context context) {
        if (context == null || context == this.f41597b) {
            return;
        }
        synchronized (this) {
            this.f41597b = context;
            m49725g();
        }
    }

    public C14060b(Context context) {
        this.f41597b = context;
        m49725g();
    }
}
