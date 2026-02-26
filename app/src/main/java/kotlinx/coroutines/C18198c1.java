package kotlinx.coroutines;

/* renamed from: kotlinx.coroutines.c1 */
/* loaded from: classes3.dex */
public final class C18198c1 implements InterfaceC18439l {

    /* renamed from: a */
    public final InterfaceC18193b1 f53316a;

    public C18198c1(InterfaceC18193b1 interfaceC18193b1) {
        this.f53316a = interfaceC18193b1;
    }

    @Override // kotlinx.coroutines.InterfaceC18439l
    /* renamed from: c */
    public void mo58328c(Throwable th2) {
        this.f53316a.mo8036a();
    }

    public String toString() {
        return "DisposeOnCancel[" + this.f53316a + ']';
    }
}
