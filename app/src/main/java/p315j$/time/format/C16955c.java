package p315j$.time.format;

/* renamed from: j$.time.format.c */
/* loaded from: classes2.dex */
public final class C16955c implements InterfaceC16957e {

    /* renamed from: a */
    public final char f49528a;

    public C16955c(char c11) {
        this.f49528a = c11;
    }

    @Override // p315j$.time.format.InterfaceC16957e
    /* renamed from: h */
    public final boolean mo56170h(C16976x c16976x, StringBuilder sb2) {
        sb2.append(this.f49528a);
        return true;
    }

    @Override // p315j$.time.format.InterfaceC16957e
    /* renamed from: i */
    public final int mo56171i(C16974v c16974v, CharSequence charSequence, int i11) {
        if (i11 == charSequence.length()) {
            return ~i11;
        }
        char cCharAt = charSequence.charAt(i11);
        char c11 = this.f49528a;
        return (cCharAt == c11 || (!c16974v.f49580b && (Character.toUpperCase(cCharAt) == Character.toUpperCase(c11) || Character.toLowerCase(cCharAt) == Character.toLowerCase(c11)))) ? i11 + 1 : ~i11;
    }

    public final String toString() {
        char c11 = this.f49528a;
        if (c11 == '\'') {
            return "''";
        }
        return "'" + c11 + "'";
    }
}
