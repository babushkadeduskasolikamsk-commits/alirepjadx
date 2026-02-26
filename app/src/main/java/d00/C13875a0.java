package d00;

import b00.InterfaceC3178m;
import com.google.android.gms.common.ConnectionResult;
import d00.AbstractC13880c;

/* renamed from: d00.a0 */
/* loaded from: classes.dex */
public final class C13875a0 implements AbstractC13880c.b {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC3178m f41228a;

    public C13875a0(InterfaceC3178m interfaceC3178m) {
        this.f41228a = interfaceC3178m;
    }

    @Override // d00.AbstractC13880c.b
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        this.f41228a.onConnectionFailed(connectionResult);
    }
}
