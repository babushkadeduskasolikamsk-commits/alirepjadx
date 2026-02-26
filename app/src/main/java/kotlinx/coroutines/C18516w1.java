package kotlinx.coroutines;

/* renamed from: kotlinx.coroutines.w1 */
/* loaded from: classes3.dex */
public class C18516w1 extends JobSupport implements InterfaceC18526z {

    /* renamed from: c */
    public final boolean f53787c;

    public C18516w1(InterfaceC18512v1 interfaceC18512v1) {
        super(true);
        m58280t0(interfaceC18512v1);
        this.f53787c = m59408a1();
    }

    /* renamed from: a1 */
    public final boolean m59408a1() {
        JobSupport jobSupportM59431u;
        InterfaceC18502t interfaceC18502tM58275n0 = m58275n0();
        C18506u c18506u = interfaceC18502tM58275n0 instanceof C18506u ? (C18506u) interfaceC18502tM58275n0 : null;
        if (c18506u != null && (jobSupportM59431u = c18506u.m59431u()) != null) {
            while (!jobSupportM59431u.mo58270j0()) {
                InterfaceC18502t interfaceC18502tM58275n02 = jobSupportM59431u.m58275n0();
                C18506u c18506u2 = interfaceC18502tM58275n02 instanceof C18506u ? (C18506u) interfaceC18502tM58275n02 : null;
                if (c18506u2 == null || (jobSupportM59431u = c18506u2.m59431u()) == null) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // kotlinx.coroutines.JobSupport
    /* renamed from: j0 */
    public boolean mo58270j0() {
        return this.f53787c;
    }

    @Override // kotlinx.coroutines.JobSupport
    /* renamed from: k0 */
    public boolean mo58271k0() {
        return true;
    }
}
