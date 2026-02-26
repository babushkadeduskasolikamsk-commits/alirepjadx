package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.Bundle;
import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.i3 */
/* loaded from: classes5.dex */
public final class C9350i3 extends AbstractRunnableC9316g3 {

    /* renamed from: e */
    public final /* synthetic */ Bundle f29102e;

    /* renamed from: f */
    public final /* synthetic */ Activity f29103f;

    /* renamed from: g */
    public final /* synthetic */ C9485q3 f29104g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9350i3(C9485q3 c9485q3, Bundle bundle, Activity activity) {
        super(c9485q3.f29272a, true);
        this.f29102e = bundle;
        this.f29103f = activity;
        Objects.requireNonNull(c9485q3);
        this.f29104g = c9485q3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC9316g3
    /* renamed from: a */
    public final void mo34741a() {
        Bundle bundle;
        Bundle bundle2 = this.f29102e;
        if (bundle2 != null) {
            bundle = new Bundle();
            if (bundle2.containsKey("com.google.app_measurement.screen_service")) {
                Object obj = bundle2.get("com.google.app_measurement.screen_service");
                if (obj instanceof Bundle) {
                    bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                }
            }
        } else {
            bundle = null;
        }
        InterfaceC9551u1 interfaceC9551u1 = (InterfaceC9551u1) AbstractC13910m.m49335l(this.f29104g.f29272a.m35495k());
        Activity activity = this.f29103f;
        interfaceC9551u1.onActivityCreatedByScionActivityInfo(zzdf.m36251i(activity), bundle, this.f29060b);
    }
}
