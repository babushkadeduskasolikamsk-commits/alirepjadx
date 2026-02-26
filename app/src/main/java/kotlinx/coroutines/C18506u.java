package kotlinx.coroutines;

/* renamed from: kotlinx.coroutines.u */
/* loaded from: classes3.dex */
public final class C18506u extends AbstractC18524y1 implements InterfaceC18502t {

    /* renamed from: e */
    public final InterfaceC18510v f53778e;

    public C18506u(InterfaceC18510v interfaceC18510v) {
        this.f53778e = interfaceC18510v;
    }

    @Override // kotlinx.coroutines.InterfaceC18502t
    /* renamed from: c */
    public boolean mo58629c(Throwable th2) {
        return m59431u().mo58255Z(th2);
    }

    @Override // kotlinx.coroutines.InterfaceC18502t
    public InterfaceC18512v1 getParent() {
        return m59431u();
    }

    @Override // kotlinx.coroutines.AbstractC18524y1
    /* renamed from: v */
    public boolean mo58289v() {
        return true;
    }

    @Override // kotlinx.coroutines.AbstractC18524y1
    /* renamed from: w */
    public void mo58290w(Throwable th2) {
        this.f53778e.mo58273m(m59431u());
    }
}
