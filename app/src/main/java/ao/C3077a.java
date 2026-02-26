package ao;

import android.content.Context;
import android.content.SharedPreferences;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ao.a */
/* loaded from: classes4.dex */
public final class C3077a {

    /* renamed from: b */
    public static final a f11224b = new a(null);

    /* renamed from: a */
    public final SharedPreferences f11225a;

    /* renamed from: ao.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C3077a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f11225a = context.getSharedPreferences("AerInAppBrowserDebugSettings", 0);
    }

    public /* synthetic */ C3077a(Context context, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? AbstractC8160a.m30717b() : context);
    }
}
