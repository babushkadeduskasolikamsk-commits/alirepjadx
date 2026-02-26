package p697w4;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.impl.WorkDatabase;
import kotlin.jvm.internal.Intrinsics;
import p050c4.InterfaceC3594d;
import p667v4.C22370d;

/* renamed from: w4.i */
/* loaded from: classes.dex */
public abstract class AbstractC22655i {
    /* renamed from: c */
    public static final void m72188c(Context context, InterfaceC3594d sqLiteDatabase) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.id", 0);
        if (sharedPreferences.contains("next_job_scheduler_id") || sharedPreferences.contains("next_job_scheduler_id")) {
            int i11 = sharedPreferences.getInt("next_job_scheduler_id", 0);
            int i12 = sharedPreferences.getInt("next_alarm_manager_id", 0);
            sqLiteDatabase.mo12966v();
            try {
                sqLiteDatabase.mo12955Z("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_job_scheduler_id", Integer.valueOf(i11)});
                sqLiteDatabase.mo12955Z("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_alarm_manager_id", Integer.valueOf(i12)});
                sharedPreferences.edit().clear().apply();
                sqLiteDatabase.mo12954Y();
            } finally {
                sqLiteDatabase.mo12962k0();
            }
        }
    }

    /* renamed from: d */
    public static final int m72189d(WorkDatabase workDatabase, String str) {
        Long lMo71306b = workDatabase.mo13799g0().mo71306b(str);
        int iLongValue = lMo71306b != null ? (int) lMo71306b.longValue() : 0;
        m72190e(workDatabase, str, iLongValue != Integer.MAX_VALUE ? iLongValue + 1 : 0);
        return iLongValue;
    }

    /* renamed from: e */
    public static final void m72190e(WorkDatabase workDatabase, String str, int i11) {
        workDatabase.mo13799g0().mo71305a(new C22370d(str, Long.valueOf(i11)));
    }
}
