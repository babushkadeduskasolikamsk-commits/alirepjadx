package d00;

import android.os.Bundle;
import b00.InterfaceC3146e;
import d00.AbstractC13880c;

/* renamed from: d00.z */
/* loaded from: classes.dex */
public final class C13941z implements AbstractC13880c.a {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC3146e f41368a;

    public C13941z(InterfaceC3146e interfaceC3146e) {
        this.f41368a = interfaceC3146e;
    }

    @Override // d00.AbstractC13880c.a
    public final void onConnected(Bundle bundle) {
        this.f41368a.onConnected(bundle);
    }

    @Override // d00.AbstractC13880c.a
    public final void onConnectionSuspended(int i11) {
        this.f41368a.onConnectionSuspended(i11);
    }
}
