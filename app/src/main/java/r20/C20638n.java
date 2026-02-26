package r20;

/* renamed from: r20.n */
/* loaded from: classes5.dex */
public final class C20638n extends AbstractRunnableC20634j {

    /* renamed from: b */
    public final /* synthetic */ C20644t f60762b;

    public C20638n(C20644t c20644t) {
        this.f60762b = c20644t;
    }

    @Override // r20.AbstractRunnableC20634j
    /* renamed from: a */
    public final void mo40428a() {
        C20644t c20644t = this.f60762b;
        if (c20644t.f60780m != null) {
            c20644t.f60769b.m66025d("Unbind from service.", new Object[0]);
            C20644t c20644t2 = this.f60762b;
            c20644t2.f60768a.unbindService(c20644t2.f60779l);
            this.f60762b.f60774g = false;
            this.f60762b.f60780m = null;
            this.f60762b.f60779l = null;
        }
        this.f60762b.m66048t();
    }
}
