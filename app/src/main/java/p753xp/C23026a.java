package p753xp;

import com.aliexpress.service.eventcenter.EventCenter;
import kotlin.jvm.internal.Intrinsics;
import p682vp.InterfaceC22569c;

/* renamed from: xp.a */
/* loaded from: classes.dex */
public final class C23026a {

    /* renamed from: a */
    public final InterfaceC22569c f68344a;

    public C23026a(InterfaceC22569c currencyManager) {
        Intrinsics.checkNotNullParameter(currencyManager, "currencyManager");
        this.f68344a = currencyManager;
    }

    /* renamed from: a */
    public final boolean m72930a(String currencyCode) {
        Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
        if (Intrinsics.areEqual(currencyCode, this.f68344a.mo71947b())) {
            return false;
        }
        this.f68344a.mo71946a(currencyCode);
        m72931b();
        return true;
    }

    /* renamed from: b */
    public final void m72931b() {
        EventCenter.m30730c("APP_SETTING_CHANGE", 500);
    }
}
