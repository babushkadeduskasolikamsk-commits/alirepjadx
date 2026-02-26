package com.google.protobuf;

/* renamed from: com.google.protobuf.x0 */
/* loaded from: classes.dex */
public final class C12584x0 implements InterfaceC12556j0 {

    /* renamed from: a */
    public final InterfaceC12560l0 f37734a;

    /* renamed from: b */
    public final String f37735b;

    /* renamed from: c */
    public final Object[] f37736c;

    /* renamed from: d */
    public final int f37737d;

    public C12584x0(InterfaceC12560l0 interfaceC12560l0, String str, Object[] objArr) {
        this.f37734a = interfaceC12560l0;
        this.f37735b = str;
        this.f37736c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f37737d = cCharAt;
            return;
        }
        int i11 = cCharAt & 8191;
        int i12 = 13;
        int i13 = 1;
        while (true) {
            int i14 = i13 + 1;
            char cCharAt2 = str.charAt(i13);
            if (cCharAt2 < 55296) {
                this.f37737d = i11 | (cCharAt2 << i12);
                return;
            } else {
                i11 |= (cCharAt2 & 8191) << i12;
                i12 += 13;
                i13 = i14;
            }
        }
    }

    @Override // com.google.protobuf.InterfaceC12556j0
    /* renamed from: a */
    public boolean mo45569a() {
        return (this.f37737d & 2) == 2;
    }

    @Override // com.google.protobuf.InterfaceC12556j0
    /* renamed from: b */
    public InterfaceC12560l0 mo45570b() {
        return this.f37734a;
    }

    @Override // com.google.protobuf.InterfaceC12556j0
    /* renamed from: c */
    public ProtoSyntax mo45571c() {
        int i11 = this.f37737d;
        return (i11 & 1) != 0 ? ProtoSyntax.PROTO2 : (i11 & 4) == 4 ? ProtoSyntax.EDITIONS : ProtoSyntax.PROTO3;
    }

    /* renamed from: d */
    public Object[] m45727d() {
        return this.f37736c;
    }

    /* renamed from: e */
    public String m45728e() {
        return this.f37735b;
    }
}
