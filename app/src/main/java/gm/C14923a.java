package gm;

import android.app.Activity;
import com.aliexpress.aer.notifications.onboarding.ResultFlow;
import kotlin.jvm.internal.Intrinsics;
import li.InterfaceC18927a;
import p785yl.InterfaceC23241a;

/* renamed from: gm.a */
/* loaded from: classes4.dex */
public final class C14923a implements InterfaceC23241a {

    /* renamed from: a */
    public final InterfaceC18927a f44090a;

    public C14923a(InterfaceC18927a activityNavigationHost) {
        Intrinsics.checkNotNullParameter(activityNavigationHost, "activityNavigationHost");
        this.f44090a = activityNavigationHost;
    }

    @Override // p785yl.InterfaceC23241a
    /* renamed from: a */
    public void mo52289a(boolean z11) {
        Activity activityMo19378P1 = this.f44090a.mo19378P1();
        ResultFlow.f22438a.m27193b(z11);
        activityMo19378P1.finish();
    }
}
