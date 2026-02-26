package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.y0 */
/* loaded from: classes3.dex */
public final class C1938y0 implements InterfaceC1910k0 {

    /* renamed from: a */
    public final InterfaceC1914m0 f6904a;

    /* renamed from: b */
    public final String f6905b;

    /* renamed from: c */
    public final Object[] f6906c;

    /* renamed from: d */
    public final int f6907d;

    public C1938y0(InterfaceC1914m0 interfaceC1914m0, String str, Object[] objArr) {
        this.f6904a = interfaceC1914m0;
        this.f6905b = str;
        this.f6906c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f6907d = cCharAt;
            return;
        }
        int i11 = cCharAt & 8191;
        int i12 = 13;
        int i13 = 1;
        while (true) {
            int i14 = i13 + 1;
            char cCharAt2 = str.charAt(i13);
            if (cCharAt2 < 55296) {
                this.f6907d = i11 | (cCharAt2 << i12);
                return;
            } else {
                i11 |= (cCharAt2 & 8191) << i12;
                i12 += 13;
                i13 = i14;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1910k0
    /* renamed from: a */
    public boolean mo8943a() {
        return (this.f6907d & 2) == 2;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1910k0
    /* renamed from: b */
    public InterfaceC1914m0 mo8944b() {
        return this.f6904a;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1910k0
    /* renamed from: c */
    public ProtoSyntax mo8945c() {
        int i11 = this.f6907d;
        return (i11 & 1) != 0 ? ProtoSyntax.PROTO2 : (i11 & 4) == 4 ? ProtoSyntax.EDITIONS : ProtoSyntax.PROTO3;
    }

    /* renamed from: d */
    public Object[] m9099d() {
        return this.f6906c;
    }

    /* renamed from: e */
    public String m9100e() {
        return this.f6905b;
    }
}
