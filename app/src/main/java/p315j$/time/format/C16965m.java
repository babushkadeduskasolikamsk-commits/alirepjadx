package p315j$.time.format;

/* renamed from: j$.time.format.m */
/* loaded from: classes2.dex */
public final class C16965m extends C16966n {
    @Override // p315j$.time.format.C16966n
    /* renamed from: d */
    public final C16966n mo56185d(String str, String str2, C16966n c16966n) {
        return new C16965m(str, str2, c16966n);
    }

    @Override // p315j$.time.format.C16966n
    /* renamed from: b */
    public final boolean mo56184b(char c11, char c12) {
        return C16974v.m56192b(c11, c12);
    }

    @Override // p315j$.time.format.C16966n
    /* renamed from: e */
    public final boolean mo56186e(CharSequence charSequence, int i11, int i12) {
        int length = this.f49551a.length();
        if (length > i12 - i11) {
            return false;
        }
        int i13 = 0;
        while (true) {
            int i14 = length - 1;
            if (length <= 0) {
                return true;
            }
            int i15 = i13 + 1;
            int i16 = i11 + 1;
            if (!C16974v.m56192b(this.f49551a.charAt(i13), charSequence.charAt(i11))) {
                return false;
            }
            i11 = i16;
            length = i14;
            i13 = i15;
        }
    }
}
