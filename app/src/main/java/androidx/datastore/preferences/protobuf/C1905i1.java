package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.i1 */
/* loaded from: classes3.dex */
public class C1905i1 extends AbstractC1899g1 {
    @Override // androidx.datastore.preferences.protobuf.AbstractC1899g1
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public C1902h1 mo8623g(Object obj) {
        return ((GeneratedMessageLite) obj).unknownFields;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1899g1
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public int mo8624h(C1902h1 c1902h1) {
        return c1902h1.m8655d();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1899g1
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public int mo8625i(C1902h1 c1902h1) {
        return c1902h1.m8656e();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1899g1
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public C1902h1 mo8627k(C1902h1 c1902h1, C1902h1 c1902h12) {
        return C1902h1.m8645c().equals(c1902h12) ? c1902h1 : C1902h1.m8645c().equals(c1902h1) ? C1902h1.m8648j(c1902h1, c1902h12) : c1902h1.m8658i(c1902h12);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1899g1
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public C1902h1 mo8630n() {
        return C1902h1.m8649k();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1899g1
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public void mo8631o(Object obj, C1902h1 c1902h1) {
        mo8632p(obj, c1902h1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1899g1
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public void mo8632p(Object obj, C1902h1 c1902h1) {
        ((GeneratedMessageLite) obj).unknownFields = c1902h1;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1899g1
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public C1902h1 mo8634r(C1902h1 c1902h1) {
        c1902h1.m8657h();
        return c1902h1;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1899g1
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public void mo8635s(C1902h1 c1902h1, Writer writer) {
        c1902h1.m8661p(writer);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1899g1
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public void mo8636t(C1902h1 c1902h1, Writer writer) {
        c1902h1.m8662r(writer);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1899g1
    /* renamed from: j */
    public void mo8626j(Object obj) {
        mo8623g(obj).m8657h();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1899g1
    /* renamed from: q */
    public boolean mo8633q(InterfaceC1940z0 interfaceC1940z0) {
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1899g1
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public void mo8617a(C1902h1 c1902h1, int i11, int i12) {
        c1902h1.m8660n(WireFormat.m8387c(i11, 5), Integer.valueOf(i12));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1899g1
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo8618b(C1902h1 c1902h1, int i11, long j11) {
        c1902h1.m8660n(WireFormat.m8387c(i11, 1), Long.valueOf(j11));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1899g1
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo8619c(C1902h1 c1902h1, int i11, C1902h1 c1902h12) {
        c1902h1.m8660n(WireFormat.m8387c(i11, 3), c1902h12);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1899g1
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo8620d(C1902h1 c1902h1, int i11, ByteString byteString) {
        c1902h1.m8660n(WireFormat.m8387c(i11, 2), byteString);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1899g1
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo8621e(C1902h1 c1902h1, int i11, long j11) {
        c1902h1.m8660n(WireFormat.m8387c(i11, 0), Long.valueOf(j11));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1899g1
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public C1902h1 mo8622f(Object obj) {
        C1902h1 c1902h1Mo8623g = mo8623g(obj);
        if (c1902h1Mo8623g != C1902h1.m8645c()) {
            return c1902h1Mo8623g;
        }
        C1902h1 c1902h1M8649k = C1902h1.m8649k();
        mo8632p(obj, c1902h1M8649k);
        return c1902h1M8649k;
    }
}
