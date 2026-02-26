package p340jr;

import com.aliexpress.service.eventcenter.EventCenter;
import hr.InterfaceC15195a;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: jr.b */
/* loaded from: classes.dex */
public final class C17534b {

    /* renamed from: a */
    public final InterfaceC15195a f50660a;

    public C17534b(InterfaceC15195a shipToManager) {
        Intrinsics.checkNotNullParameter(shipToManager, "shipToManager");
        this.f50660a = shipToManager;
    }

    /* renamed from: a */
    public final boolean m57281a(String str, String str2, String str3, String str4, String str5, Double d11, Double d12, String str6, String str7, String str8) {
        boolean zM57280a = AbstractC17533a.m57280a(this.f50660a, str, str2, str3, str4, str5, d11, d12, str6, str7, str8);
        if (zM57280a) {
            m57282b();
        }
        return zM57280a;
    }

    /* renamed from: b */
    public final void m57282b() {
        EventCenter.m30730c("SettingsEvent", 1002);
    }
}
