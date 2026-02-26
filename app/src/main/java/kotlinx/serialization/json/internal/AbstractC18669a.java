package kotlinx.serialization.json.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: kotlinx.serialization.json.internal.a */
/* loaded from: classes3.dex */
public abstract class AbstractC18669a {

    /* renamed from: a */
    public int f54184a;

    /* renamed from: c */
    public String f54186c;

    /* renamed from: b */
    public final C18672b0 f54185b = new C18672b0();

    /* renamed from: d */
    public StringBuilder f54187d = new StringBuilder();

    /* renamed from: O */
    public static /* synthetic */ boolean m59988O(AbstractC18669a abstractC18669a, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryConsumeNull");
        }
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        return abstractC18669a.m60005N(z11);
    }

    /* renamed from: n */
    public static final double m59989n(long j11, boolean z11) {
        if (!z11) {
            return Math.pow(10.0d, -j11);
        }
        if (z11) {
            return Math.pow(10.0d, j11);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: x */
    public static /* synthetic */ Void m59990x(AbstractC18669a abstractC18669a, String str, int i11, String str2, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fail");
        }
        if ((i12 & 2) != 0) {
            i11 = abstractC18669a.f54184a;
        }
        if ((i12 & 4) != 0) {
            str2 = "";
        }
        return abstractC18669a.m60029w(str, i11, str2);
    }

    /* renamed from: z */
    public static /* synthetic */ Void m59991z(AbstractC18669a abstractC18669a, byte b11, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fail");
        }
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        return abstractC18669a.m60030y(b11, z11);
    }

    /* renamed from: A */
    public final void m59992A(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        m60029w("Encountered an unknown key '" + key + '\'', StringsKt.lastIndexOf$default((CharSequence) m60002K(0, this.f54184a), key, 0, false, 6, (Object) null), "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
        throw new KotlinNothingValueException();
    }

    /* renamed from: B */
    public final int m59993B(CharSequence charSequence, int i11) {
        char cCharAt = charSequence.charAt(i11);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        m59990x(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    /* renamed from: C */
    public abstract CharSequence mo59994C();

    /* renamed from: D */
    public final boolean m59995D(char c11) {
        return (c11 == ',' || c11 == ':' || c11 == ']' || c11 == '}') ? false : true;
    }

    /* renamed from: E */
    public abstract String mo59996E(String str, boolean z11);

    /* renamed from: F */
    public byte mo59997F() {
        CharSequence charSequenceMo59994C = mo59994C();
        int i11 = this.f54184a;
        while (true) {
            int iMo59999H = mo59999H(i11);
            if (iMo59999H == -1) {
                this.f54184a = iMo59999H;
                return (byte) 10;
            }
            char cCharAt = charSequenceMo59994C.charAt(iMo59999H);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != ' ') {
                this.f54184a = iMo59999H;
                return AbstractC18671b.m60044a(cCharAt);
            }
            i11 = iMo59999H + 1;
        }
    }

    /* renamed from: G */
    public final String m59998G(boolean z11) {
        String strM60021o;
        byte bMo59997F = mo59997F();
        if (z11) {
            if (bMo59997F != 1 && bMo59997F != 0) {
                return null;
            }
            strM60021o = m60023q();
        } else {
            if (bMo59997F != 1) {
                return null;
            }
            strM60021o = m60021o();
        }
        this.f54186c = strM60021o;
        return strM60021o;
    }

    /* renamed from: H */
    public abstract int mo59999H(int i11);

    /* renamed from: I */
    public final void m60000I(boolean z11) {
        ArrayList arrayList = new ArrayList();
        byte bMo59997F = mo59997F();
        if (bMo59997F != 8 && bMo59997F != 6) {
            m60023q();
            return;
        }
        while (true) {
            byte bMo59997F2 = mo59997F();
            if (bMo59997F2 != 1) {
                if (bMo59997F2 == 8 || bMo59997F2 == 6) {
                    arrayList.add(Byte.valueOf(bMo59997F2));
                } else if (bMo59997F2 == 9) {
                    if (((Number) CollectionsKt.last((List) arrayList)).byteValue() != 8) {
                        throw AbstractC18717y.m60254f(this.f54184a, "found ] instead of } at path: " + this.f54185b, mo59994C());
                    }
                    CollectionsKt.removeLast(arrayList);
                } else if (bMo59997F2 == 7) {
                    if (((Number) CollectionsKt.last((List) arrayList)).byteValue() != 6) {
                        throw AbstractC18717y.m60254f(this.f54184a, "found } instead of ] at path: " + this.f54185b, mo59994C());
                    }
                    CollectionsKt.removeLast(arrayList);
                } else if (bMo59997F2 == 10) {
                    m59990x(this, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
                mo60017j();
                if (arrayList.size() == 0) {
                    return;
                }
            } else if (z11) {
                m60023q();
            } else {
                mo60016i();
            }
        }
    }

    /* renamed from: J */
    public abstract int mo60001J();

    /* renamed from: K */
    public String m60002K(int i11, int i12) {
        return mo59994C().subSequence(i11, i12).toString();
    }

    /* renamed from: L */
    public final String m60003L() {
        String str = this.f54186c;
        Intrinsics.checkNotNull(str);
        this.f54186c = null;
        return str;
    }

    /* renamed from: M */
    public final boolean m60004M() {
        int iMo60001J = mo60001J();
        CharSequence charSequenceMo59994C = mo59994C();
        if (iMo60001J >= charSequenceMo59994C.length() || iMo60001J == -1 || charSequenceMo59994C.charAt(iMo60001J) != ',') {
            return false;
        }
        this.f54184a++;
        return true;
    }

    /* renamed from: N */
    public final boolean m60005N(boolean z11) {
        int iMo59999H = mo59999H(mo60001J());
        int length = mo59994C().length() - iMo59999H;
        if (length < 4 || iMo59999H == -1) {
            return false;
        }
        for (int i11 = 0; i11 < 4; i11++) {
            if ("null".charAt(i11) != mo59994C().charAt(iMo59999H + i11)) {
                return false;
            }
        }
        if (length > 4 && AbstractC18671b.m60044a(mo59994C().charAt(iMo59999H + 4)) == 0) {
            return false;
        }
        if (!z11) {
            return true;
        }
        this.f54184a = iMo59999H + 4;
        return true;
    }

    /* renamed from: P */
    public final void m60006P(char c11) {
        int i11 = this.f54184a;
        if (i11 > 0 && c11 == '\"') {
            try {
                this.f54184a = i11 - 1;
                String strM60023q = m60023q();
                this.f54184a = i11;
                if (Intrinsics.areEqual(strM60023q, "null")) {
                    m60029w("Expected string literal but 'null' literal was found", this.f54184a - 1, "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw new KotlinNothingValueException();
                }
            } catch (Throwable th2) {
                this.f54184a = i11;
                throw th2;
            }
        }
        m59991z(this, AbstractC18671b.m60044a(c11), false, 2, null);
        throw new KotlinNothingValueException();
    }

    /* renamed from: Q */
    public final boolean m60007Q() {
        return mo59994C().charAt(this.f54184a - 1) != '\"';
    }

    /* renamed from: a */
    public final int m60008a(int i11) {
        int iMo59999H = mo59999H(i11);
        if (iMo59999H == -1) {
            m59990x(this, "Expected escape sequence to continue, got EOF", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        int i12 = iMo59999H + 1;
        char cCharAt = mo59994C().charAt(iMo59999H);
        if (cCharAt == 'u') {
            return m60010c(mo59994C(), i12);
        }
        char cM60045b = AbstractC18671b.m60045b(cCharAt);
        if (cM60045b != 0) {
            this.f54187d.append(cM60045b);
            return i12;
        }
        m59990x(this, "Invalid escaped char '" + cCharAt + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    /* renamed from: b */
    public final int m60009b(int i11, int i12) {
        m60011d(i11, i12);
        return m60008a(i12 + 1);
    }

    /* renamed from: c */
    public final int m60010c(CharSequence charSequence, int i11) {
        int i12 = i11 + 4;
        if (i12 < charSequence.length()) {
            this.f54187d.append((char) ((m59993B(charSequence, i11) << 12) + (m59993B(charSequence, i11 + 1) << 8) + (m59993B(charSequence, i11 + 2) << 4) + m59993B(charSequence, i11 + 3)));
            return i12;
        }
        this.f54184a = i11;
        m60027u();
        if (this.f54184a + 4 < charSequence.length()) {
            return m60010c(charSequence, this.f54184a);
        }
        m59990x(this, "Unexpected EOF during unicode escape", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    /* renamed from: d */
    public void m60011d(int i11, int i12) {
        this.f54187d.append(mo59994C(), i11, i12);
    }

    /* renamed from: e */
    public abstract boolean mo60012e();

    /* renamed from: f */
    public final boolean m60013f(int i11) {
        int iMo59999H = mo59999H(i11);
        if (iMo59999H >= mo59994C().length() || iMo59999H == -1) {
            m59990x(this, "EOF", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        int i12 = iMo59999H + 1;
        int iCharAt = mo59994C().charAt(iMo59999H) | ' ';
        if (iCharAt == 102) {
            m60015h("alse", i12);
            return false;
        }
        if (iCharAt == 116) {
            m60015h("rue", i12);
            return true;
        }
        m59990x(this, "Expected valid boolean literal prefix, but had '" + m60023q() + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    /* renamed from: g */
    public final boolean m60014g() {
        boolean z11;
        int iMo60001J = mo60001J();
        if (iMo60001J == mo59994C().length()) {
            m59990x(this, "EOF", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        if (mo59994C().charAt(iMo60001J) == '\"') {
            iMo60001J++;
            z11 = true;
        } else {
            z11 = false;
        }
        boolean zM60013f = m60013f(iMo60001J);
        if (!z11) {
            return zM60013f;
        }
        if (this.f54184a == mo59994C().length()) {
            m59990x(this, "EOF", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        if (mo59994C().charAt(this.f54184a) == '\"') {
            this.f54184a++;
            return zM60013f;
        }
        m59990x(this, "Expected closing quotation mark", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    /* renamed from: h */
    public final void m60015h(String str, int i11) {
        if (mo59994C().length() - i11 < str.length()) {
            m59990x(this, "Unexpected end of boolean literal", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        int length = str.length();
        for (int i12 = 0; i12 < length; i12++) {
            if (str.charAt(i12) != (mo59994C().charAt(i11 + i12) | ' ')) {
                m59990x(this, "Expected valid boolean literal prefix, but had '" + m60023q() + '\'', 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
        }
        this.f54184a = i11 + str.length();
    }

    /* renamed from: i */
    public abstract String mo60016i();

    /* renamed from: j */
    public abstract byte mo60017j();

    /* renamed from: k */
    public final byte m60018k(byte b11) {
        byte bMo60017j = mo60017j();
        if (bMo60017j == b11) {
            return bMo60017j;
        }
        m59991z(this, b11, false, 2, null);
        throw new KotlinNothingValueException();
    }

    /* renamed from: l */
    public abstract void mo60019l(char c11);

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01f4, code lost:
    
        m59990x(r18, "Expected numeric literal", 0, null, 6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0204, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x011c, code lost:
    
        m59990x(r18, "Unexpected symbol '" + r15 + "' in numeric literal", 0, null, 6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0140, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0141, code lost:
    
        if (r2 == r1) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0143, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0145, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0146, code lost:
    
        if (r1 == r2) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0148, code lost:
    
        if (r9 == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x014c, code lost:
    
        if (r1 == (r2 - 1)) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x014e, code lost:
    
        if (r0 == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0150, code lost:
    
        if (r4 == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x015a, code lost:
    
        if (mo59994C().charAt(r2) != '\"') goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x015c, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0161, code lost:
    
        m59990x(r18, "Expected closing quotation mark", 0, null, 6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0171, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0172, code lost:
    
        m59990x(r18, "EOF", 0, null, 6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0182, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0183, code lost:
    
        r18.f54184a = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0185, code lost:
    
        if (r8 == false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0187, code lost:
    
        r1 = r10 * m59989n(r12, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0192, code lost:
    
        if (r1 > 9.223372036854776E18d) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0198, code lost:
    
        if (r1 < (-9.223372036854776E18d)) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01a0, code lost:
    
        if (java.lang.Math.floor(r1) != r1) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01a2, code lost:
    
        r10 = (long) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01a4, code lost:
    
        m59990x(r18, "Can't convert " + r1 + " to Long", 0, null, 6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01c6, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01c7, code lost:
    
        m59990x(r18, "Numeric value overflow", 0, null, 6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01d7, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01d8, code lost:
    
        if (r9 == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01da, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01df, code lost:
    
        if (r10 == Long.MIN_VALUE) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01e2, code lost:
    
        return -r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01e3, code lost:
    
        m59990x(r18, "Numeric value overflow", 0, null, 6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01f3, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long m60020m() {
        /*
            Method dump skipped, instructions count: 534
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.json.internal.AbstractC18669a.m60020m():long");
    }

    /* renamed from: o */
    public final String m60021o() {
        return this.f54186c != null ? m60003L() : mo60016i();
    }

    /* renamed from: p */
    public final String m60022p(CharSequence source, int i11, int i12) {
        Intrinsics.checkNotNullParameter(source, "source");
        char cCharAt = source.charAt(i12);
        boolean z11 = false;
        while (cCharAt != '\"') {
            if (cCharAt == '\\') {
                int iMo59999H = mo59999H(m60009b(i11, i12));
                if (iMo59999H == -1) {
                    m59990x(this, "Unexpected EOF", iMo59999H, null, 4, null);
                    throw new KotlinNothingValueException();
                }
                i11 = iMo59999H;
            } else {
                i12++;
                if (i12 >= source.length()) {
                    m60011d(i11, i12);
                    int iMo59999H2 = mo59999H(i12);
                    if (iMo59999H2 == -1) {
                        m59990x(this, "Unexpected EOF", iMo59999H2, null, 4, null);
                        throw new KotlinNothingValueException();
                    }
                    i11 = iMo59999H2;
                } else {
                    continue;
                    cCharAt = source.charAt(i12);
                }
            }
            i12 = i11;
            z11 = true;
            cCharAt = source.charAt(i12);
        }
        String strM60002K = !z11 ? m60002K(i11, i12) : m60025s(i11, i12);
        this.f54184a = i12 + 1;
        return strM60002K;
    }

    /* renamed from: q */
    public final String m60023q() {
        if (this.f54186c != null) {
            return m60003L();
        }
        int iMo60001J = mo60001J();
        if (iMo60001J >= mo59994C().length() || iMo60001J == -1) {
            m59990x(this, "EOF", iMo60001J, null, 4, null);
            throw new KotlinNothingValueException();
        }
        byte bM60044a = AbstractC18671b.m60044a(mo59994C().charAt(iMo60001J));
        if (bM60044a == 1) {
            return m60021o();
        }
        if (bM60044a != 0) {
            m59990x(this, "Expected beginning of the string, but got " + mo59994C().charAt(iMo60001J), 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        boolean z11 = false;
        while (AbstractC18671b.m60044a(mo59994C().charAt(iMo60001J)) == 0) {
            iMo60001J++;
            if (iMo60001J >= mo59994C().length()) {
                m60011d(this.f54184a, iMo60001J);
                int iMo59999H = mo59999H(iMo60001J);
                if (iMo59999H == -1) {
                    this.f54184a = iMo60001J;
                    return m60025s(0, 0);
                }
                iMo60001J = iMo59999H;
                z11 = true;
            }
        }
        String strM60002K = !z11 ? m60002K(this.f54184a, iMo60001J) : m60025s(this.f54184a, iMo60001J);
        this.f54184a = iMo60001J;
        return strM60002K;
    }

    /* renamed from: r */
    public final String m60024r() {
        String strM60023q = m60023q();
        if (!Intrinsics.areEqual(strM60023q, "null") || !m60007Q()) {
            return strM60023q;
        }
        m59990x(this, "Unexpected 'null' value instead of string literal", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    /* renamed from: s */
    public final String m60025s(int i11, int i12) {
        m60011d(i11, i12);
        String string = this.f54187d.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.f54187d.setLength(0);
        return string;
    }

    /* renamed from: t */
    public final void m60026t() {
        this.f54186c = null;
    }

    public String toString() {
        return "JsonReader(source='" + ((Object) mo59994C()) + "', currentPosition=" + this.f54184a + ')';
    }

    /* renamed from: u */
    public void m60027u() {
    }

    /* renamed from: v */
    public final void m60028v() {
        if (mo60017j() == 10) {
            return;
        }
        m59990x(this, "Expected EOF after parsing, but had " + mo59994C().charAt(this.f54184a - 1) + " instead", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    /* renamed from: w */
    public final Void m60029w(String message, int i11, String hint) {
        String str;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(hint, "hint");
        if (hint.length() == 0) {
            str = "";
        } else {
            str = '\n' + hint;
        }
        throw AbstractC18717y.m60254f(i11, message + " at path: " + this.f54185b.m60047a() + str, mo59994C());
    }

    /* renamed from: y */
    public final Void m60030y(byte b11, boolean z11) {
        String strM60046c = AbstractC18671b.m60046c(b11);
        int i11 = z11 ? this.f54184a - 1 : this.f54184a;
        m59990x(this, "Expected " + strM60046c + ", but had '" + ((this.f54184a == mo59994C().length() || i11 < 0) ? "EOF" : String.valueOf(mo59994C().charAt(i11))) + "' instead", i11, null, 4, null);
        throw new KotlinNothingValueException();
    }
}
