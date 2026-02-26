package f00;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import b00.InterfaceC3146e;
import b00.InterfaceC3178m;
import com.google.android.gms.common.Feature;
import d00.AbstractC13886e;
import d00.C13883d;
import d00.C13925r;
import y00.AbstractC23091d;

/* renamed from: f00.e */
/* loaded from: classes5.dex */
public final class C14338e extends AbstractC13886e {

    /* renamed from: K */
    public final C13925r f42444K;

    public C14338e(Context context, Looper looper, C13883d c13883d, C13925r c13925r, InterfaceC3146e interfaceC3146e, InterfaceC3178m interfaceC3178m) {
        super(context, looper, 270, c13883d, interfaceC3146e, interfaceC3178m);
        this.f42444K = c13925r;
    }

    @Override // d00.AbstractC13880c
    /* renamed from: E */
    public final Bundle mo34436E() {
        return this.f42444K.m49360b();
    }

    @Override // d00.AbstractC13880c
    /* renamed from: I */
    public final String mo34340I() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // d00.AbstractC13880c
    /* renamed from: J */
    public final String mo34341J() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // d00.AbstractC13880c
    /* renamed from: M */
    public final boolean mo34342M() {
        return true;
    }

    @Override // d00.AbstractC13880c, com.google.android.gms.common.api.C8907a.f
    /* renamed from: p */
    public final int mo34034p() {
        return 203400000;
    }

    @Override // d00.AbstractC13880c
    /* renamed from: w */
    public final /* synthetic */ IInterface mo34344w(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof C14334a ? (C14334a) iInterfaceQueryLocalInterface : new C14334a(iBinder);
    }

    @Override // d00.AbstractC13880c
    /* renamed from: z */
    public final Feature[] mo34345z() {
        return AbstractC23091d.f68469b;
    }
}
