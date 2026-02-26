package p551rc;

import android.content.SharedPreferences;
import mc.C19089b;

/* renamed from: rc.g */
/* loaded from: classes4.dex */
public final class C20731g {

    /* renamed from: a */
    public static C20731g f61308a;

    /* renamed from: a */
    public static synchronized C20731g m66380a() {
        try {
            if (f61308a == null) {
                f61308a = new C20731g();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f61308a;
    }

    /* renamed from: b */
    public long m66381b(String str, long j11) {
        try {
            return m66382c().getLong(str, j11);
        } catch (Exception e11) {
            AbstractC20728d.m66356n("Preferences", e11.getMessage(), e11);
            return j11;
        }
    }

    /* renamed from: c */
    public final SharedPreferences m66382c() {
        return C19089b.m61191i().m61193b().getSharedPreferences("ut-ab", 0);
    }

    /* renamed from: d */
    public String m66383d(String str, String str2) {
        try {
            return m66382c().getString(str, str2);
        } catch (Exception e11) {
            AbstractC20728d.m66356n("Preferences", e11.getMessage(), e11);
            return str2;
        }
    }

    /* renamed from: e */
    public void m66384e(String str, long j11) {
        try {
            m66382c().edit().putLong(str, j11).commit();
        } catch (Exception e11) {
            AbstractC20728d.m66356n("Preferences", e11.getMessage(), e11);
        }
    }

    /* renamed from: f */
    public void m66385f(String str, String str2) {
        try {
            m66382c().edit().putString(str, str2).commit();
        } catch (Exception e11) {
            AbstractC20728d.m66356n("Preferences", e11.getMessage(), e11);
        }
    }

    /* renamed from: g */
    public void m66386g(String str, String str2) {
        try {
            m66382c().edit().putString(str, str2).apply();
        } catch (Exception e11) {
            AbstractC20728d.m66356n("Preferences", e11.getMessage(), e11);
        }
    }
}
