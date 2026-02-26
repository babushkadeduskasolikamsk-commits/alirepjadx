package kotlinx.serialization.json.internal;

import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;

/* renamed from: kotlinx.serialization.json.internal.r0 */
/* loaded from: classes3.dex */
public class C18704r0 extends AbstractC18669a {

    /* renamed from: e */
    public final String f54264e;

    public C18704r0(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f54264e = source;
    }

    @Override // kotlinx.serialization.json.internal.AbstractC18669a
    /* renamed from: E */
    public String mo59996E(String keyToMatch, boolean z11) {
        Intrinsics.checkNotNullParameter(keyToMatch, "keyToMatch");
        int i11 = this.f54184a;
        try {
            if (mo60017j() == 6 && Intrinsics.areEqual(m59998G(z11), keyToMatch)) {
                m60026t();
                if (mo60017j() == 5) {
                    return m59998G(z11);
                }
            }
            return null;
        } finally {
            this.f54184a = i11;
            m60026t();
        }
    }

    @Override // kotlinx.serialization.json.internal.AbstractC18669a
    /* renamed from: H */
    public int mo59999H(int i11) {
        if (i11 < mo59994C().length()) {
            return i11;
        }
        return -1;
    }

    @Override // kotlinx.serialization.json.internal.AbstractC18669a
    /* renamed from: J */
    public int mo60001J() {
        char cCharAt;
        int i11 = this.f54184a;
        if (i11 == -1) {
            return i11;
        }
        String strMo59994C = mo59994C();
        while (i11 < strMo59994C.length() && ((cCharAt = strMo59994C.charAt(i11)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
            i11++;
        }
        this.f54184a = i11;
        return i11;
    }

    @Override // kotlinx.serialization.json.internal.AbstractC18669a
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public String mo59994C() {
        return this.f54264e;
    }

    @Override // kotlinx.serialization.json.internal.AbstractC18669a
    /* renamed from: e */
    public boolean mo60012e() {
        int i11 = this.f54184a;
        if (i11 == -1) {
            return false;
        }
        String strMo59994C = mo59994C();
        while (i11 < strMo59994C.length()) {
            char cCharAt = strMo59994C.charAt(i11);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f54184a = i11;
                return m59995D(cCharAt);
            }
            i11++;
        }
        this.f54184a = i11;
        return false;
    }

    @Override // kotlinx.serialization.json.internal.AbstractC18669a
    /* renamed from: i */
    public String mo60016i() {
        mo60019l(Typography.quote);
        int i11 = this.f54184a;
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) mo59994C(), Typography.quote, i11, false, 4, (Object) null);
        if (iIndexOf$default == -1) {
            m60023q();
            m60030y((byte) 1, false);
            throw new KotlinNothingValueException();
        }
        for (int i12 = i11; i12 < iIndexOf$default; i12++) {
            if (mo59994C().charAt(i12) == '\\') {
                return m60022p(mo59994C(), this.f54184a, i12);
            }
        }
        this.f54184a = iIndexOf$default + 1;
        String strSubstring = mo59994C().substring(i11, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @Override // kotlinx.serialization.json.internal.AbstractC18669a
    /* renamed from: j */
    public byte mo60017j() {
        String strMo59994C = mo59994C();
        int i11 = this.f54184a;
        while (i11 != -1 && i11 < strMo59994C.length()) {
            int i12 = i11 + 1;
            char cCharAt = strMo59994C.charAt(i11);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f54184a = i12;
                return AbstractC18671b.m60044a(cCharAt);
            }
            i11 = i12;
        }
        this.f54184a = strMo59994C.length();
        return (byte) 10;
    }

    @Override // kotlinx.serialization.json.internal.AbstractC18669a
    /* renamed from: l */
    public void mo60019l(char c11) {
        if (this.f54184a == -1) {
            m60006P(c11);
        }
        String strMo59994C = mo59994C();
        int i11 = this.f54184a;
        while (i11 < strMo59994C.length()) {
            int i12 = i11 + 1;
            char cCharAt = strMo59994C.charAt(i11);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f54184a = i12;
                if (cCharAt == c11) {
                    return;
                } else {
                    m60006P(c11);
                }
            }
            i11 = i12;
        }
        this.f54184a = -1;
        m60006P(c11);
    }
}
