package b00;

import com.google.android.gms.common.ConnectionResult;
import d00.AbstractC13880c;
import p315j$.util.Objects;

/* renamed from: b00.g0 */
/* loaded from: classes5.dex */
public final class C3155g0 extends AbstractC3211u0 {

    /* renamed from: b */
    public final /* synthetic */ AbstractC13880c.c f11431b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3155g0(C3159h0 c3159h0, InterfaceC3207t0 interfaceC3207t0, AbstractC13880c.c cVar) {
        super(interfaceC3207t0);
        this.f11431b = cVar;
        Objects.requireNonNull(c3159h0);
    }

    @Override // b00.AbstractC3211u0
    /* renamed from: a */
    public final void mo14584a() {
        this.f11431b.mo14664a(new ConnectionResult(16, null));
    }
}
