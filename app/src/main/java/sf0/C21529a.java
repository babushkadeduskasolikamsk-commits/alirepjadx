package sf0;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ru.mail.libverify.p582o0.AbstractC21229m;

/* renamed from: sf0.a */
/* loaded from: classes6.dex */
public final class C21529a {

    /* renamed from: a */
    public final Integer f63790a;

    /* renamed from: b */
    public final Integer f63791b;

    /* renamed from: c */
    public final C21530b f63792c;

    /* renamed from: d */
    public final List f63793d;

    /* renamed from: e */
    public String f63794e;

    public C21529a(Integer num, Integer num2, C21530b c21530b, List list) {
        this.f63790a = num;
        this.f63791b = num2;
        this.f63792c = c21530b;
        this.f63793d = list;
    }

    /* renamed from: a */
    public final C21530b m69080a() {
        return this.f63792c;
    }

    /* renamed from: b */
    public final String m69081b() {
        String str;
        C21530b c21530b = this.f63792c;
        if (c21530b == null || (str = c21530b.f63796b) == null || StringsKt.isBlank(str)) {
            return null;
        }
        return AbstractC21229m.m68292v(AbstractC21229m.m68292v(c21530b.f63796b));
    }

    /* renamed from: c */
    public final String m69082c() {
        String str;
        C21530b c21530b = this.f63792c;
        if (c21530b == null || (str = c21530b.f63795a) == null || StringsKt.isBlank(str)) {
            return null;
        }
        return AbstractC21229m.m68292v(AbstractC21229m.m68292v(c21530b.f63795a));
    }

    /* renamed from: d */
    public final String m69083d() {
        String str;
        C21530b c21530b = this.f63792c;
        if (c21530b == null || (str = c21530b.f63796b) == null || StringsKt.isBlank(str)) {
            return null;
        }
        return AbstractC21229m.m68292v(c21530b.f63796b);
    }

    /* renamed from: e */
    public final String m69084e() {
        String str;
        C21530b c21530b = this.f63792c;
        if (c21530b == null || (str = c21530b.f63795a) == null || StringsKt.isBlank(str)) {
            return null;
        }
        return AbstractC21229m.m68292v(c21530b.f63795a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21529a)) {
            return false;
        }
        C21529a c21529a = (C21529a) obj;
        return Intrinsics.areEqual(this.f63790a, c21529a.f63790a) && Intrinsics.areEqual(this.f63791b, c21529a.f63791b) && Intrinsics.areEqual(this.f63792c, c21529a.f63792c) && Intrinsics.areEqual(this.f63793d, c21529a.f63793d);
    }

    /* renamed from: f */
    public final String m69085f() {
        C21530b c21530b = this.f63792c;
        if (c21530b == null || c21530b.m69098b() == null || c21530b.m69099c() == null) {
            return null;
        }
        return c21530b.m69098b() + '-' + c21530b.m69099c();
    }

    /* renamed from: g */
    public final Boolean m69086g() {
        C21530b c21530b = this.f63792c;
        if (c21530b != null) {
            return Boolean.valueOf(c21530b.f63801g);
        }
        return null;
    }

    /* renamed from: h */
    public final Boolean m69087h() {
        C21530b c21530b = this.f63792c;
        if (c21530b != null) {
            return Boolean.valueOf(c21530b.f63802h);
        }
        return null;
    }

    public final int hashCode() {
        Integer num = this.f63790a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.f63791b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        C21530b c21530b = this.f63792c;
        return this.f63793d.hashCode() + ((iHashCode2 + (c21530b != null ? c21530b.hashCode() : 0)) * 31);
    }

    /* renamed from: i */
    public final Integer m69088i() {
        return this.f63791b;
    }

    /* renamed from: j */
    public final String m69089j() {
        C21530b c21530b = this.f63792c;
        if (c21530b != null) {
            return c21530b.f63797c;
        }
        return null;
    }

    /* renamed from: k */
    public final List m69090k() {
        return this.f63793d;
    }

    /* renamed from: l */
    public final String m69091l() {
        C21530b c21530b = this.f63792c;
        if (c21530b == null || c21530b.m69103g() == null || c21530b.m69104h() == null) {
            return null;
        }
        return c21530b.m69103g() + '-' + c21530b.m69104h();
    }

    /* renamed from: m */
    public final String m69092m() {
        if (this.f63794e == null) {
            C21530b c21530b = this.f63792c;
            this.f63794e = c21530b != null ? c21530b.f63799e : null;
        }
        return this.f63794e;
    }

    /* renamed from: n */
    public final Integer m69093n() {
        return this.f63790a;
    }

    /* renamed from: o */
    public final boolean m69094o() {
        C21530b c21530b;
        if (!m69095p() || (c21530b = this.f63792c) == null) {
            return false;
        }
        return c21530b.f63800f;
    }

    /* renamed from: p */
    public final boolean m69095p() {
        C21530b c21530b = this.f63792c;
        String str = c21530b != null ? c21530b.f63799e : null;
        return (str == null || StringsKt.isBlank(str) || Intrinsics.areEqual(str, "no_permission")) ? false : true;
    }

    /* renamed from: q */
    public final void m69096q() {
        this.f63794e = "no_permission";
    }

    public final String toString() {
        return "";
    }
}
