package com.google.android.gms.internal.auth;

/* renamed from: com.google.android.gms.internal.auth.w0 */
/* loaded from: classes5.dex */
public abstract class AbstractC9095w0 implements InterfaceC9057o2 {
    @Override // com.google.android.gms.internal.auth.InterfaceC9057o2
    /* renamed from: Q0 */
    public final /* bridge */ /* synthetic */ InterfaceC9057o2 mo34471Q0(InterfaceC9062p2 interfaceC9062p2) {
        if (mo34493a().getClass().isInstance(interfaceC9062p2)) {
            return mo34566c((AbstractC9100x0) interfaceC9062p2);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }

    /* renamed from: c */
    public abstract AbstractC9095w0 mo34566c(AbstractC9100x0 abstractC9100x0);
}
