package b00;

import com.google.android.gms.common.ConnectionResult;
import p315j$.util.Objects;

/* renamed from: b00.f0 */
/* loaded from: classes5.dex */
public final class C3151f0 extends AbstractC3211u0 {

    /* renamed from: b */
    public final /* synthetic */ ConnectionResult f11426b;

    /* renamed from: c */
    public final /* synthetic */ C3159h0 f11427c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3151f0(C3159h0 c3159h0, InterfaceC3207t0 interfaceC3207t0, ConnectionResult connectionResult) {
        super(interfaceC3207t0);
        this.f11426b = connectionResult;
        Objects.requireNonNull(c3159h0);
        this.f11427c = c3159h0;
    }

    @Override // b00.AbstractC3211u0
    /* renamed from: a */
    public final void mo14584a() {
        this.f11427c.f11443c.m14795x(this.f11426b);
    }
}
