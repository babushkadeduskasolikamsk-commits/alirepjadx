package p791yr;

import android.content.SharedPreferences;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: yr.a */
/* loaded from: classes4.dex */
public final class C23256a {

    /* renamed from: a */
    public static final C23256a f69256a = new C23256a();

    /* renamed from: b */
    public static final SharedPreferences f69257b;

    static {
        SharedPreferences sharedPreferences = AbstractC8160a.m30717b().getSharedPreferences("api_aliexpress_ru_prefs", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        f69257b = sharedPreferences;
    }

    /* renamed from: a */
    public final boolean m73620a() {
        return f69257b.getBoolean("dev_api_aliexpress_ru_enabled", false);
    }
}
