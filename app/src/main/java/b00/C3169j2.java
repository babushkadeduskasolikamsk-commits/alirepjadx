package b00;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC8910d;
import p315j$.util.Objects;

/* renamed from: b00.j2 */
/* loaded from: classes5.dex */
public final class C3169j2 implements AbstractC8910d.c {

    /* renamed from: a */
    public final int f11454a;

    /* renamed from: g */
    public final AbstractC8910d f11455g;

    /* renamed from: h */
    public final AbstractC8910d.c f11456h;

    /* renamed from: i */
    public final /* synthetic */ C3173k2 f11457i;

    public C3169j2(C3173k2 c3173k2, int i11, AbstractC8910d abstractC8910d, AbstractC8910d.c cVar) {
        Objects.requireNonNull(c3173k2);
        this.f11457i = c3173k2;
        this.f11454a = i11;
        this.f11455g = abstractC8910d;
        this.f11456h = cVar;
    }

    @Override // b00.InterfaceC3178m
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        "beginFailureResolution for ".concat(String.valueOf(connectionResult));
        this.f11457i.m14811q(connectionResult, this.f11454a);
    }
}
