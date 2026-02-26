package com.google.android.gms.internal.auth;

/* renamed from: com.google.android.gms.internal.auth.e2 */
/* loaded from: classes5.dex */
public final class C9000e2 extends AbstractC9012g2 {
    public /* synthetic */ C9000e2(AbstractC8994d2 abstractC8994d2) {
        super(null);
    }

    @Override // com.google.android.gms.internal.auth.AbstractC9012g2
    /* renamed from: a */
    public final void mo34398a(Object obj, long j11) {
        ((InterfaceC9096w1) AbstractC9068q3.m34499f(obj, j11)).zzb();
    }

    @Override // com.google.android.gms.internal.auth.AbstractC9012g2
    /* renamed from: b */
    public final void mo34399b(Object obj, Object obj2, long j11) {
        InterfaceC9096w1 interfaceC9096w1Mo34589n = (InterfaceC9096w1) AbstractC9068q3.m34499f(obj, j11);
        InterfaceC9096w1 interfaceC9096w1 = (InterfaceC9096w1) AbstractC9068q3.m34499f(obj2, j11);
        int size = interfaceC9096w1Mo34589n.size();
        int size2 = interfaceC9096w1.size();
        if (size > 0 && size2 > 0) {
            if (!interfaceC9096w1Mo34589n.mo34588c()) {
                interfaceC9096w1Mo34589n = interfaceC9096w1Mo34589n.mo34589n(size2 + size);
            }
            interfaceC9096w1Mo34589n.addAll(interfaceC9096w1);
        }
        if (size > 0) {
            interfaceC9096w1 = interfaceC9096w1Mo34589n;
        }
        AbstractC9068q3.m34509p(obj, j11, interfaceC9096w1);
    }
}
