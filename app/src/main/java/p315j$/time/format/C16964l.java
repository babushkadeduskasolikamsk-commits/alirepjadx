package p315j$.time.format;

import p315j$.time.DateTimeException;

/* renamed from: j$.time.format.l */
/* loaded from: classes2.dex */
public final class C16964l implements InterfaceC16957e {

    /* renamed from: a */
    public final InterfaceC16957e f49548a;

    /* renamed from: b */
    public final int f49549b;

    /* renamed from: c */
    public final char f49550c;

    @Override // p315j$.time.format.InterfaceC16957e
    /* renamed from: i */
    public final int mo56171i(C16974v c16974v, CharSequence charSequence, int i11) {
        boolean z11 = c16974v.f49581c;
        if (i11 > charSequence.length()) {
            throw new IndexOutOfBoundsException();
        }
        if (i11 == charSequence.length()) {
            return ~i11;
        }
        int length = this.f49549b + i11;
        if (length > charSequence.length()) {
            if (z11) {
                return ~i11;
            }
            length = charSequence.length();
        }
        int i12 = i11;
        while (i12 < length && c16974v.m56193a(charSequence.charAt(i12), this.f49550c)) {
            i12++;
        }
        int iMo56171i = this.f49548a.mo56171i(c16974v, charSequence.subSequence(0, length), i12);
        return (iMo56171i == length || !z11) ? iMo56171i : ~(i11 + i12);
    }

    public C16964l(InterfaceC16957e interfaceC16957e, int i11, char c11) {
        this.f49548a = interfaceC16957e;
        this.f49549b = i11;
        this.f49550c = c11;
    }

    @Override // p315j$.time.format.InterfaceC16957e
    /* renamed from: h */
    public final boolean mo56170h(C16976x c16976x, StringBuilder sb2) {
        int length = sb2.length();
        if (!this.f49548a.mo56170h(c16976x, sb2)) {
            return false;
        }
        int length2 = sb2.length() - length;
        int i11 = this.f49549b;
        if (length2 <= i11) {
            for (int i12 = 0; i12 < i11 - length2; i12++) {
                sb2.insert(length, this.f49550c);
            }
            return true;
        }
        throw new DateTimeException("Cannot print as output of " + length2 + " characters exceeds pad width of " + i11);
    }

    public final String toString() {
        String str;
        char c11 = this.f49550c;
        if (c11 == ' ') {
            str = ")";
        } else {
            str = ",'" + c11 + "')";
        }
        return "Pad(" + this.f49548a + "," + this.f49549b + str;
    }
}
