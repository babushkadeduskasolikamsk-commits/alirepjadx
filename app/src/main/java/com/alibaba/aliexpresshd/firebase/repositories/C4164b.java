package com.alibaba.aliexpresshd.firebase.repositories;

import android.content.Context;
import android.os.Build;
import androidx.core.app.C1538l;
import androidx.core.app.C1540n;
import androidx.core.app.NotificationManagerCompat;
import com.alibaba.aliexpress.gundam.ocean.AbstractC4064f;
import com.alibaba.aliexpresshd.firebase.dto.FirebaseMobileData;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.aliexpress.aer.core.localization.tools.C4886a;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.framework.manager.shipTo.C7940a;
import com.aliexpress.framework.manager.shipTo.City;
import com.aliexpress.framework.manager.shipTo.Region;
import com.google.firebase.messaging.CommonNotificationBuilder;
import kotlin.jvm.internal.Intrinsics;
import kr.AbstractC18763c;
import p546r7.AbstractC20679a;
import p607sp.AbstractC21585b;

/* renamed from: com.alibaba.aliexpresshd.firebase.repositories.b */
/* loaded from: classes.dex */
public final class C4164b implements InterfaceC4163a {

    /* renamed from: a */
    public final Context f14218a;

    public C4164b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14218a = context.getApplicationContext();
    }

    @Override // com.alibaba.aliexpresshd.firebase.repositories.InterfaceC4163a
    /* renamed from: a */
    public FirebaseMobileData mo17530a(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        String strM66169c = AbstractC20679a.m66169c(this.f14218a);
        String str = Build.VERSION.RELEASE;
        C7940a c7940a = C7940a.f24493a;
        String isoCode = c7940a.mo29931b().getCountry().getIsoCode();
        Region region = c7940a.mo29931b().getRegion();
        String code = region != null ? region.getCode() : null;
        City city = c7940a.mo29931b().getCity();
        String code2 = city != null ? city.getCode() : null;
        String strM60381e = AbstractC18763c.m60381e();
        String strM20334a = C4886a.m20334a();
        String strM69236b = AbstractC21585b.b.m69236b();
        long jCurrentTimeMillis = System.currentTimeMillis();
        LoginInfo loginInfoM26851j = C7039f.f22165a.m26851j();
        Long lValueOf = loginInfoM26851j != null ? Long.valueOf(loginInfoM26851j.memberSeq) : null;
        String str2 = loginInfoM26851j != null ? loginInfoM26851j.loginId : null;
        Intrinsics.checkNotNull(strM66169c);
        Intrinsics.checkNotNull(str);
        Intrinsics.checkNotNull(strM60381e);
        Intrinsics.checkNotNull(strM69236b);
        return new FirebaseMobileData(strM66169c, token, token, "Android", str, isoCode, code, code2, strM60381e, strM20334a, lValueOf, str2, strM69236b, jCurrentTimeMillis, m17531b(), AbstractC4064f.m17068k(this.f14218a));
    }

    /* renamed from: b */
    public final boolean m17531b() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        String strM6779a;
        NotificationManagerCompat notificationManagerCompatM6702b = NotificationManagerCompat.m6702b(this.f14218a);
        Intrinsics.checkNotNullExpressionValue(notificationManagerCompatM6702b, "from(...)");
        boolean zM6703a = notificationManagerCompatM6702b.m6703a();
        C1538l c1538lM6705d = notificationManagerCompatM6702b.m6705d(CommonNotificationBuilder.FCM_FALLBACK_NOTIFICATION_CHANNEL);
        boolean z11 = c1538lM6705d != null && c1538lM6705d.m6780b() == 0;
        C1540n c1540nM6707f = (c1538lM6705d == null || (strM6779a = c1538lM6705d.m6779a()) == null) ? null : notificationManagerCompatM6702b.m6707f(strM6779a);
        return (!zM6703a || z11 || (c1540nM6707f != null && c1540nM6707f.m6801b())) ? false : true;
    }
}
