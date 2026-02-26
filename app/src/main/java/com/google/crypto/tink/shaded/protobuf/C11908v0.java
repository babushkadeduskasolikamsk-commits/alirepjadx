package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.v0 */
/* loaded from: classes.dex */
public final class C11908v0 implements InterfaceC11880h0 {

    /* renamed from: a */
    public final InterfaceC11884j0 f36010a;

    /* renamed from: b */
    public final String f36011b;

    /* renamed from: c */
    public final Object[] f36012c;

    /* renamed from: d */
    public final int f36013d;

    public C11908v0(InterfaceC11884j0 interfaceC11884j0, String str, Object[] objArr) {
        this.f36010a = interfaceC11884j0;
        this.f36011b = str;
        this.f36012c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f36013d = cCharAt;
            return;
        }
        int i11 = cCharAt & 8191;
        int i12 = 13;
        int i13 = 1;
        while (true) {
            int i14 = i13 + 1;
            char cCharAt2 = str.charAt(i13);
            if (cCharAt2 < 55296) {
                this.f36013d = i11 | (cCharAt2 << i12);
                return;
            } else {
                i11 |= (cCharAt2 & 8191) << i12;
                i12 += 13;
                i13 = i14;
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11880h0
    /* renamed from: a */
    public boolean mo42546a() {
        return (this.f36013d & 2) == 2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11880h0
    /* renamed from: b */
    public InterfaceC11884j0 mo42547b() {
        return this.f36010a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11880h0
    /* renamed from: c */
    public ProtoSyntax mo42548c() {
        return (this.f36013d & 1) == 1 ? ProtoSyntax.PROTO2 : ProtoSyntax.PROTO3;
    }

    /* renamed from: d */
    public Object[] m42830d() {
        return this.f36012c;
    }

    /* renamed from: e */
    public String m42831e() {
        return this.f36011b;
    }
}
