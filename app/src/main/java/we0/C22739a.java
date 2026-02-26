package we0;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ru.aliexpress.mobile.performance.state.AppInstallState;
import ru.aliexpress.mobile.performance.state.DurationAppIdle;
import xe0.AbstractC22979a;

/* renamed from: we0.a */
/* loaded from: classes3.dex */
public final class C22739a {

    /* renamed from: c */
    public static final a f67582c = new a(null);

    /* renamed from: a */
    public final Context f67583a;

    /* renamed from: b */
    public final SharedPreferences f67584b;

    /* renamed from: we0.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C22739a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f67583a = context;
        this.f67584b = context.getSharedPreferences("performance_prefs", 0);
    }

    /* renamed from: a */
    public final AppInstallState m72357a() {
        String string = this.f67584b.getString("app_ver_code", null);
        return AppInstallState.INSTANCE.m67328a(this.f67583a, string != null ? StringsKt.toLongOrNull(string) : null);
    }

    /* renamed from: b */
    public final DurationAppIdle m72358b() {
        SharedPreferences sharedPreferences = this.f67584b;
        if (!sharedPreferences.contains("app_start_time")) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - sharedPreferences.getLong("app_start_time", 0L);
        if (jCurrentTimeMillis <= 0) {
            return null;
        }
        return DurationAppIdle.INSTANCE.m67329a((int) (jCurrentTimeMillis / 86400000));
    }

    /* renamed from: c */
    public final void m72359c() {
        this.f67584b.edit().putLong("app_start_time", System.currentTimeMillis()).apply();
    }

    /* renamed from: d */
    public final void m72360d() {
        this.f67584b.edit().putString("app_ver_code", String.valueOf(AbstractC22979a.m72834a(this.f67583a))).apply();
    }
}
