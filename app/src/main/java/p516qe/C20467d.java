package p516qe;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.view.WindowManager;
import androidx.core.content.ContextCompat;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8182a;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p460og.C19661b;
import p546r7.AbstractC20679a;
import pe.C20165b;
import pg.InterfaceC20182a;

/* renamed from: qe.d */
/* loaded from: classes.dex */
public final class C20467d {

    /* renamed from: a */
    public static final C20467d f60189a = new C20467d();

    /* renamed from: b */
    public static final Lazy f60190b = LazyKt.lazy(new Function0() { // from class: qe.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C20467d.m65454i();
        }
    });

    /* renamed from: c */
    public static final Lazy f60191c = LazyKt.lazy(new Function0() { // from class: qe.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C20467d.m65453c();
        }
    });

    /* renamed from: c */
    public static final String m65453c() {
        return AbstractC8182a.m30839r(AbstractC8160a.m30717b());
    }

    /* renamed from: i */
    public static final InterfaceC20182a m65454i() {
        return C19661b.f57648a.m62785d();
    }

    /* renamed from: d */
    public final String m65455d() {
        return (String) f60191c.getValue();
    }

    /* renamed from: e */
    public final C20165b m65456e() {
        Point pointM65458g = m65458g();
        String strMo64656b = m65459h().mo64656b();
        String strSubstringBefore$default = strMo64656b != null ? StringsKt.substringBefore$default(strMo64656b, '.', (String) null, 2, (Object) null) : null;
        String strM66169c = AbstractC20679a.m66169c(AbstractC8160a.m30717b());
        Intrinsics.checkNotNullExpressionValue(strM66169c, "getWdmDeviceId(...)");
        String str = TrackUtil.advertId;
        String strM65455d = m65455d();
        Intrinsics.checkNotNullExpressionValue(strM65455d, "<get-appVersion>(...)");
        int i11 = pointM65458g.x;
        int i12 = pointM65458g.y;
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        String BRAND = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
        String strM65457f = m65457f();
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        int i13 = Build.VERSION.SDK_INT;
        String strM65449a = C20464a.f60187a.m65449a();
        if (strM65449a == null) {
            strM65449a = "";
        }
        return new C20165b("aliexpress.ru", strSubstringBefore$default, strM66169c, str, "bx", ConstantDeviceInfo.APP_PLATFORM, strM65455d, i11, i12, MODEL, BRAND, strM65457f, RELEASE, i13, false, strM65449a);
    }

    /* renamed from: f */
    public final String m65457f() {
        try {
            Object systemService = AbstractC8160a.m30717b().getSystemService("phone");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
            String networkOperatorName = ((TelephonyManager) systemService).getNetworkOperatorName();
            Intrinsics.checkNotNull(networkOperatorName);
            return networkOperatorName;
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: g */
    public final Point m65458g() {
        Context contextM30717b = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b, "getContext(...)");
        Object objM6908l = ContextCompat.m6908l(contextM30717b, WindowManager.class);
        Intrinsics.checkNotNull(objM6908l);
        WindowManager windowManager = (WindowManager) objM6908l;
        if (Build.VERSION.SDK_INT >= 30) {
            Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
            return new Point(bounds.width(), bounds.height());
        }
        Point point = new Point();
        windowManager.getDefaultDisplay().getSize(point);
        return point;
    }

    /* renamed from: h */
    public final InterfaceC20182a m65459h() {
        return (InterfaceC20182a) f60190b.getValue();
    }
}
