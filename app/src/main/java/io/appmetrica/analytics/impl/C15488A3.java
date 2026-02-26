package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.A3 */
/* loaded from: classes6.dex */
public class C15488A3 implements InterfaceC15513B3 {

    /* renamed from: a */
    public final int f45863a;

    public C15488A3(int i11) {
        this.f45863a = i11;
    }

    /* renamed from: a */
    public static InterfaceC15513B3 m53621a(InterfaceC15513B3... interfaceC15513B3Arr) {
        return new C15488A3(m53622b(interfaceC15513B3Arr));
    }

    /* renamed from: b */
    public static int m53622b(InterfaceC15513B3... interfaceC15513B3Arr) {
        int bytesTruncated = 0;
        for (InterfaceC15513B3 interfaceC15513B3 : interfaceC15513B3Arr) {
            if (interfaceC15513B3 != null) {
                bytesTruncated = interfaceC15513B3.getBytesTruncated() + bytesTruncated;
            }
        }
        return bytesTruncated;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15513B3
    public final int getBytesTruncated() {
        return this.f45863a;
    }

    public String toString() {
        return "BytesTruncatedInfo{bytesTruncated=" + this.f45863a + '}';
    }
}
