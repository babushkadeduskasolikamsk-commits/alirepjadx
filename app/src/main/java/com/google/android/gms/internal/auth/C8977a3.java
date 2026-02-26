package com.google.android.gms.internal.auth;

/* renamed from: com.google.android.gms.internal.auth.a3 */
/* loaded from: classes5.dex */
public final class C8977a3 implements InterfaceC9047m2 {

    /* renamed from: a */
    public final InterfaceC9062p2 f28591a;

    /* renamed from: b */
    public final String f28592b = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a";

    /* renamed from: c */
    public final Object[] f28593c;

    /* renamed from: d */
    public final int f28594d;

    public C8977a3(InterfaceC9062p2 interfaceC9062p2, String str, Object[] objArr) {
        this.f28591a = interfaceC9062p2;
        this.f28593c = objArr;
        char cCharAt = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(0);
        if (cCharAt < 55296) {
            this.f28594d = cCharAt;
            return;
        }
        int i11 = cCharAt & 8191;
        int i12 = 13;
        int i13 = 1;
        while (true) {
            int i14 = i13 + 1;
            char cCharAt2 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i13);
            if (cCharAt2 < 55296) {
                this.f28594d = (cCharAt2 << i12) | i11;
                return;
            } else {
                i11 |= (cCharAt2 & 8191) << i12;
                i12 += 13;
                i13 = i14;
            }
        }
    }

    /* renamed from: a */
    public final String m34368a() {
        return this.f28592b;
    }

    /* renamed from: b */
    public final Object[] m34369b() {
        return this.f28593c;
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC9047m2
    /* renamed from: c */
    public final int mo34370c() {
        return (this.f28594d & 1) == 1 ? 1 : 2;
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC9047m2
    public final InterfaceC9062p2 zza() {
        return this.f28591a;
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC9047m2
    public final boolean zzb() {
        return (this.f28594d & 2) == 2;
    }
}
