package p551rc;

import android.content.SharedPreferences;
import mc.C19089b;

/* renamed from: rc.n */
/* loaded from: classes4.dex */
public abstract class AbstractC20738n {
    /* renamed from: a */
    public static String m66412a() {
        SharedPreferences sharedPreferences = C19089b.m61191i().m61193b().getSharedPreferences("ut_setting", 4);
        if (sharedPreferences != null) {
            return sharedPreferences.getString("channel", null);
        }
        return null;
    }
}
