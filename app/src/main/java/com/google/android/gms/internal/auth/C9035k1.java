package com.google.android.gms.internal.auth;

/* renamed from: com.google.android.gms.internal.auth.k1 */
/* loaded from: classes5.dex */
public final class C9035k1 extends AbstractC9046m1 {

    /* renamed from: b */
    public final byte[] f28652b;

    /* renamed from: c */
    public int f28653c;

    /* renamed from: d */
    public int f28654d;

    /* renamed from: e */
    public int f28655e;

    public /* synthetic */ C9035k1(byte[] bArr, int i11, int i12, boolean z11, AbstractC9029j1 abstractC9029j1) {
        super(null);
        this.f28655e = Integer.MAX_VALUE;
        this.f28652b = bArr;
        this.f28653c = 0;
    }

    /* renamed from: c */
    public final int m34438c(int i11) {
        int i12 = this.f28655e;
        this.f28655e = 0;
        int i13 = this.f28653c + this.f28654d;
        this.f28653c = i13;
        if (i13 <= 0) {
            this.f28654d = 0;
            return i12;
        }
        this.f28654d = i13;
        this.f28653c = 0;
        return i12;
    }
}
