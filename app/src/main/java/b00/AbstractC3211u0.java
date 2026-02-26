package b00;

/* renamed from: b00.u0 */
/* loaded from: classes5.dex */
public abstract class AbstractC3211u0 {

    /* renamed from: a */
    public final InterfaceC3207t0 f11572a;

    public AbstractC3211u0(InterfaceC3207t0 interfaceC3207t0) {
        this.f11572a = interfaceC3207t0;
    }

    /* renamed from: a */
    public abstract void mo14584a();

    /* renamed from: b */
    public final void m14844b(C3219w0 c3219w0) {
        c3219w0.m14874m().lock();
        try {
            if (c3219w0.m14875n() == this.f11572a) {
                mo14584a();
            }
        } finally {
            c3219w0.m14874m().unlock();
        }
    }
}
