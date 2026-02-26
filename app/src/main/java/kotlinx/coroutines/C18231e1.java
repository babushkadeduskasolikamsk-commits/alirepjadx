package kotlinx.coroutines;

/* renamed from: kotlinx.coroutines.e1 */
/* loaded from: classes3.dex */
public final class C18231e1 implements InterfaceC18465r1 {

    /* renamed from: a */
    public final boolean f53387a;

    public C18231e1(boolean z11) {
        this.f53387a = z11;
    }

    @Override // kotlinx.coroutines.InterfaceC18465r1
    /* renamed from: b */
    public C18226d2 mo58295b() {
        return null;
    }

    @Override // kotlinx.coroutines.InterfaceC18465r1
    public boolean isActive() {
        return this.f53387a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Empty{");
        sb2.append(isActive() ? "Active" : "New");
        sb2.append('}');
        return sb2.toString();
    }
}
