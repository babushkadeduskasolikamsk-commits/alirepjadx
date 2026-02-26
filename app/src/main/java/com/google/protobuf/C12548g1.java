package com.google.protobuf;

/* renamed from: com.google.protobuf.g1 */
/* loaded from: classes.dex */
public class C12548g1 extends AbstractC12542e1 {
    @Override // com.google.protobuf.AbstractC12542e1
    /* renamed from: g */
    public void mo45369g(Object obj) {
        mo45366d(obj).m45393h();
    }

    @Override // com.google.protobuf.AbstractC12542e1
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo45363a(C12545f1 c12545f1, int i11, ByteString byteString) {
        c12545f1.m45396n(WireFormat.m45152c(i11, 2), byteString);
    }

    @Override // com.google.protobuf.AbstractC12542e1
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public void mo45364b(C12545f1 c12545f1, int i11, long j11) {
        c12545f1.m45396n(WireFormat.m45152c(i11, 0), Long.valueOf(j11));
    }

    @Override // com.google.protobuf.AbstractC12542e1
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public C12545f1 mo45365c(Object obj) {
        C12545f1 c12545f1Mo45366d = mo45366d(obj);
        if (c12545f1Mo45366d != C12545f1.m45381c()) {
            return c12545f1Mo45366d;
        }
        C12545f1 c12545f1M45385k = C12545f1.m45385k();
        mo45372j(obj, c12545f1M45385k);
        return c12545f1M45385k;
    }

    @Override // com.google.protobuf.AbstractC12542e1
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public C12545f1 mo45366d(Object obj) {
        return ((GeneratedMessageLite) obj).unknownFields;
    }

    @Override // com.google.protobuf.AbstractC12542e1
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public int mo45367e(C12545f1 c12545f1) {
        return c12545f1.m45391d();
    }

    @Override // com.google.protobuf.AbstractC12542e1
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public int mo45368f(C12545f1 c12545f1) {
        return c12545f1.m45392e();
    }

    @Override // com.google.protobuf.AbstractC12542e1
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public C12545f1 mo45370h(C12545f1 c12545f1, C12545f1 c12545f12) {
        return C12545f1.m45381c().equals(c12545f12) ? c12545f1 : C12545f1.m45381c().equals(c12545f1) ? C12545f1.m45384j(c12545f1, c12545f12) : c12545f1.m45394i(c12545f12);
    }

    @Override // com.google.protobuf.AbstractC12542e1
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public void mo45371i(Object obj, C12545f1 c12545f1) {
        mo45372j(obj, c12545f1);
    }

    @Override // com.google.protobuf.AbstractC12542e1
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public void mo45372j(Object obj, C12545f1 c12545f1) {
        ((GeneratedMessageLite) obj).unknownFields = c12545f1;
    }

    @Override // com.google.protobuf.AbstractC12542e1
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo45373k(C12545f1 c12545f1, Writer writer) {
        c12545f1.m45397p(writer);
    }

    @Override // com.google.protobuf.AbstractC12542e1
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo45374l(C12545f1 c12545f1, Writer writer) {
        c12545f1.m45398r(writer);
    }
}
