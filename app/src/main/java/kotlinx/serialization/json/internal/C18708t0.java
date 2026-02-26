package kotlinx.serialization.json.internal;

import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: kotlinx.serialization.json.internal.t0 */
/* loaded from: classes6.dex */
public final class C18708t0 extends C18704r0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18708t0(String source) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // kotlinx.serialization.json.internal.AbstractC18669a
    /* renamed from: F */
    public byte mo59997F() {
        String strMo59994C = mo59994C();
        int iMo60001J = mo60001J();
        if (iMo60001J >= strMo59994C.length() || iMo60001J == -1) {
            return (byte) 10;
        }
        this.f54184a = iMo60001J;
        return AbstractC18671b.m60044a(strMo59994C.charAt(iMo60001J));
    }

    @Override // kotlinx.serialization.json.internal.C18704r0, kotlinx.serialization.json.internal.AbstractC18669a
    /* renamed from: J */
    public int mo60001J() {
        int i11;
        int iIndexOf$default = this.f54184a;
        if (iIndexOf$default == -1) {
            return iIndexOf$default;
        }
        String strMo59994C = mo59994C();
        while (iIndexOf$default < strMo59994C.length()) {
            char cCharAt = strMo59994C.charAt(iIndexOf$default);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                if (cCharAt != '/' || (i11 = iIndexOf$default + 1) >= strMo59994C.length()) {
                    break;
                }
                char cCharAt2 = strMo59994C.charAt(i11);
                if (cCharAt2 == '*') {
                    int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) strMo59994C, "*/", iIndexOf$default + 2, false, 4, (Object) null);
                    if (iIndexOf$default2 == -1) {
                        this.f54184a = strMo59994C.length();
                        AbstractC18669a.m59990x(this, "Expected end of the block comment: \"*/\", but had EOF instead", 0, null, 6, null);
                        throw new KotlinNothingValueException();
                    }
                    iIndexOf$default = iIndexOf$default2 + 2;
                } else {
                    if (cCharAt2 != '/') {
                        break;
                    }
                    iIndexOf$default = StringsKt.indexOf$default((CharSequence) strMo59994C, '\n', iIndexOf$default + 2, false, 4, (Object) null);
                    iIndexOf$default = iIndexOf$default == -1 ? strMo59994C.length() : iIndexOf$default + 1;
                }
            }
        }
        this.f54184a = iIndexOf$default;
        return iIndexOf$default;
    }

    @Override // kotlinx.serialization.json.internal.C18704r0, kotlinx.serialization.json.internal.AbstractC18669a
    /* renamed from: e */
    public boolean mo60012e() {
        int iMo60001J = mo60001J();
        if (iMo60001J >= mo59994C().length() || iMo60001J == -1) {
            return false;
        }
        return m59995D(mo59994C().charAt(iMo60001J));
    }

    @Override // kotlinx.serialization.json.internal.C18704r0, kotlinx.serialization.json.internal.AbstractC18669a
    /* renamed from: j */
    public byte mo60017j() {
        String strMo59994C = mo59994C();
        int iMo60001J = mo60001J();
        if (iMo60001J >= strMo59994C.length() || iMo60001J == -1) {
            return (byte) 10;
        }
        this.f54184a = iMo60001J + 1;
        return AbstractC18671b.m60044a(strMo59994C.charAt(iMo60001J));
    }

    @Override // kotlinx.serialization.json.internal.C18704r0, kotlinx.serialization.json.internal.AbstractC18669a
    /* renamed from: l */
    public void mo60019l(char c11) {
        String strMo59994C = mo59994C();
        int iMo60001J = mo60001J();
        if (iMo60001J >= strMo59994C.length() || iMo60001J == -1) {
            this.f54184a = -1;
            m60006P(c11);
        }
        char cCharAt = strMo59994C.charAt(iMo60001J);
        this.f54184a = iMo60001J + 1;
        if (cCharAt == c11) {
            return;
        }
        m60006P(c11);
    }
}
