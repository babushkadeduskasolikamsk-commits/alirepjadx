package v20;

/* renamed from: v20.s */
/* loaded from: classes5.dex */
public final class C22353s extends AbstractRunnableC22349o {

    /* renamed from: b */
    public final /* synthetic */ C22359y f66393b;

    public C22353s(C22359y c22359y) {
        this.f66393b = c22359y;
    }

    @Override // v20.AbstractRunnableC22349o
    /* renamed from: b */
    public final void mo64321b() {
        C22359y c22359y = this.f66393b;
        if (c22359y.f66411m != null) {
            c22359y.f66400b.m71255d("Unbind from service.", new Object[0]);
            C22359y c22359y2 = this.f66393b;
            c22359y2.f66399a.unbindService(c22359y2.f66410l);
            this.f66393b.f66405g = false;
            this.f66393b.f66411m = null;
            this.f66393b.f66410l = null;
        }
        this.f66393b.m71277t();
    }
}
