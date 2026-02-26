package p697w4;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.impl.WorkDatabase;
import p050c4.InterfaceC3594d;
import p667v4.C22370d;

/* renamed from: w4.n */
/* loaded from: classes.dex */
public class C22660n {

    /* renamed from: a */
    public final WorkDatabase f67354a;

    public C22660n(WorkDatabase workDatabase) {
        this.f67354a = workDatabase;
    }

    /* renamed from: c */
    public static void m72197c(Context context, InterfaceC3594d interfaceC3594d) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
        if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
            long j11 = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
            long j12 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
            interfaceC3594d.mo12966v();
            try {
                interfaceC3594d.mo12955Z("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"last_cancel_all_time_ms", Long.valueOf(j11)});
                interfaceC3594d.mo12955Z("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", Long.valueOf(j12)});
                sharedPreferences.edit().clear().apply();
                interfaceC3594d.mo12954Y();
            } finally {
                interfaceC3594d.mo12962k0();
            }
        }
    }

    /* renamed from: a */
    public long m72198a() {
        Long lMo71306b = this.f67354a.mo13799g0().mo71306b("last_force_stop_ms");
        if (lMo71306b != null) {
            return lMo71306b.longValue();
        }
        return 0L;
    }

    /* renamed from: b */
    public boolean m72199b() {
        Long lMo71306b = this.f67354a.mo13799g0().mo71306b("reschedule_needed");
        return lMo71306b != null && lMo71306b.longValue() == 1;
    }

    /* renamed from: d */
    public void m72200d(long j11) {
        this.f67354a.mo13799g0().mo71305a(new C22370d("last_force_stop_ms", Long.valueOf(j11)));
    }

    /* renamed from: e */
    public void m72201e(boolean z11) {
        this.f67354a.mo13799g0().mo71305a(new C22370d("reschedule_needed", z11));
    }
}
