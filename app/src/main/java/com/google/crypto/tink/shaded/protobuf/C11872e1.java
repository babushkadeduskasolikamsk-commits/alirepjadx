package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.e1 */
/* loaded from: classes.dex */
public class C11872e1 extends AbstractC11866c1 {
    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11866c1
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public C11869d1 mo42351g(Object obj) {
        return ((GeneratedMessageLite) obj).unknownFields;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11866c1
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public int mo42352h(C11869d1 c11869d1) {
        return c11869d1.m42380d();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11866c1
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public int mo42353i(C11869d1 c11869d1) {
        return c11869d1.m42381e();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11866c1
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public C11869d1 mo42355k(C11869d1 c11869d1, C11869d1 c11869d12) {
        return c11869d12.equals(C11869d1.m42370c()) ? c11869d1 : C11869d1.m42373i(c11869d1, c11869d12);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11866c1
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public C11869d1 mo42358n() {
        return C11869d1.m42374j();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11866c1
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public void mo42359o(Object obj, C11869d1 c11869d1) {
        mo42360p(obj, c11869d1);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11866c1
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public void mo42360p(Object obj, C11869d1 c11869d1) {
        ((GeneratedMessageLite) obj).unknownFields = c11869d1;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11866c1
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public C11869d1 mo42362r(C11869d1 c11869d1) {
        c11869d1.m42382h();
        return c11869d1;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11866c1
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public void mo42363s(C11869d1 c11869d1, Writer writer) {
        c11869d1.m42385o(writer);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11866c1
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public void mo42364t(C11869d1 c11869d1, Writer writer) {
        c11869d1.m42386q(writer);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11866c1
    /* renamed from: j */
    public void mo42354j(Object obj) {
        mo42351g(obj).m42382h();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11866c1
    /* renamed from: q */
    public boolean mo42361q(InterfaceC11910w0 interfaceC11910w0) {
        return false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11866c1
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public void mo42345a(C11869d1 c11869d1, int i11, int i12) {
        c11869d1.m42384m(WireFormat.m42269c(i11, 5), Integer.valueOf(i12));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11866c1
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo42346b(C11869d1 c11869d1, int i11, long j11) {
        c11869d1.m42384m(WireFormat.m42269c(i11, 1), Long.valueOf(j11));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11866c1
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo42347c(C11869d1 c11869d1, int i11, C11869d1 c11869d12) {
        c11869d1.m42384m(WireFormat.m42269c(i11, 3), c11869d12);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11866c1
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo42348d(C11869d1 c11869d1, int i11, ByteString byteString) {
        c11869d1.m42384m(WireFormat.m42269c(i11, 2), byteString);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11866c1
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo42349e(C11869d1 c11869d1, int i11, long j11) {
        c11869d1.m42384m(WireFormat.m42269c(i11, 0), Long.valueOf(j11));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11866c1
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public C11869d1 mo42350f(Object obj) {
        C11869d1 c11869d1Mo42351g = mo42351g(obj);
        if (c11869d1Mo42351g != C11869d1.m42370c()) {
            return c11869d1Mo42351g;
        }
        C11869d1 c11869d1M42374j = C11869d1.m42374j();
        mo42360p(obj, c11869d1M42374j);
        return c11869d1M42374j;
    }
}
