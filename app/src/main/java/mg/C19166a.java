package mg;

import android.content.SharedPreferences;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: mg.a */
/* loaded from: classes.dex */
public final class C19166a {

    /* renamed from: a */
    public static final C19166a f55890a = new C19166a();

    /* renamed from: b */
    public static final SharedPreferences f55891b;

    static {
        SharedPreferences sharedPreferences = AbstractC8160a.m30717b().getSharedPreferences("autotest_id_prefs", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        f55891b = sharedPreferences;
    }

    /* renamed from: a */
    public static final boolean m61459a() {
        return f55891b.getBoolean("autotest_id_pref_key", false);
    }
}
