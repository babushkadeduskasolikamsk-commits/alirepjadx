package km;

import android.app.Activity;
import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;
import li.InterfaceC18927a;
import p785yl.InterfaceC23241a;

/* renamed from: km.a */
/* loaded from: classes4.dex */
public final class C17800a implements InterfaceC23241a {

    /* renamed from: a */
    public final InterfaceC18927a f53121a;

    public C17800a(InterfaceC18927a activityNavigationHost) {
        Intrinsics.checkNotNullParameter(activityNavigationHost, "activityNavigationHost");
        this.f53121a = activityNavigationHost;
    }

    @Override // p785yl.InterfaceC23241a
    /* renamed from: a */
    public void mo52289a(boolean z11) {
        Activity activityMo19378P1 = this.f53121a.mo19378P1();
        activityMo19378P1.setResult(-1, new Intent().putExtra("isPermissionsShowed", z11));
        activityMo19378P1.finish();
    }
}
