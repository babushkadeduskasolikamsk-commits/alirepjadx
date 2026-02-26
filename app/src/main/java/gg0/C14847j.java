package gg0;

import android.content.SharedPreferences;

/* renamed from: gg0.j */
/* loaded from: classes6.dex */
public final class C14847j {

    /* renamed from: a */
    public final SharedPreferences f43910a;

    /* renamed from: b */
    public final int f43911b;

    public C14847j(SharedPreferences sharedPreferences, int i11) {
        this.f43910a = sharedPreferences;
        this.f43911b = i11;
    }

    /* renamed from: a */
    public final int m52082a() {
        return this.f43910a.getInt("current_count", 0);
    }

    /* renamed from: b */
    public final int m52083b() {
        return this.f43910a.getInt("total_count", 0);
    }

    /* renamed from: c */
    public final void m52084c() {
        int i11 = this.f43910a.getInt("current_count", 0);
        int i12 = this.f43910a.getInt("total_count", 0);
        this.f43910a.edit().putInt("current_count", (this.f43911b == this.f43910a.getInt("last_version_code", -1) ? i11 : 0) + 1).putInt("total_count", i12 + 1).putInt("last_version_code", this.f43911b).apply();
    }
}
