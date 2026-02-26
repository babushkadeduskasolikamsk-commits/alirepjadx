package p315j$.time.format;

import java.util.Iterator;
import java.util.Map;
import p315j$.time.chrono.C16934q;
import p315j$.time.chrono.InterfaceC16927j;
import p315j$.time.chrono.InterfaceC16928k;
import p315j$.time.temporal.AbstractC17008p;
import p315j$.time.temporal.ChronoField;
import p315j$.time.temporal.TemporalField;

/* renamed from: j$.time.format.r */
/* loaded from: classes2.dex */
public final class C16970r implements InterfaceC16957e {

    /* renamed from: a */
    public final TemporalField f49564a;

    /* renamed from: b */
    public final EnumC16951E f49565b;

    /* renamed from: c */
    public final C16947A f49566c;

    /* renamed from: d */
    public volatile C16962j f49567d;

    public C16970r(TemporalField temporalField, EnumC16951E enumC16951E, C16947A c16947a) {
        this.f49564a = temporalField;
        this.f49565b = enumC16951E;
        this.f49566c = c16947a;
    }

    @Override // p315j$.time.format.InterfaceC16957e
    /* renamed from: h */
    public final boolean mo56170h(C16976x c16976x, StringBuilder sb2) {
        String strMo56141d;
        Long lM56199a = c16976x.m56199a(this.f49564a);
        DateTimeFormatter dateTimeFormatter = c16976x.f49589b;
        if (lM56199a == null) {
            return false;
        }
        InterfaceC16927j interfaceC16927j = (InterfaceC16927j) c16976x.f49588a.mo55984D(AbstractC17008p.f49646b);
        if (interfaceC16927j == null || interfaceC16927j == C16934q.f49465c) {
            strMo56141d = this.f49566c.mo56141d(this.f49564a, lM56199a.longValue(), this.f49565b, dateTimeFormatter.f49503b);
        } else {
            strMo56141d = this.f49566c.mo56140c(interfaceC16927j, this.f49564a, lM56199a.longValue(), this.f49565b, dateTimeFormatter.f49503b);
        }
        if (strMo56141d != null) {
            sb2.append(strMo56141d);
            return true;
        }
        if (this.f49567d == null) {
            this.f49567d = new C16962j(this.f49564a, 1, 19, EnumC16950D.NORMAL);
        }
        return this.f49567d.mo56170h(c16976x, sb2);
    }

    @Override // p315j$.time.format.InterfaceC16957e
    /* renamed from: i */
    public final int mo56171i(C16974v c16974v, CharSequence charSequence, int i11) {
        Iterator itMo56143f;
        C16947A c16947a = this.f49566c;
        TemporalField temporalField = this.f49564a;
        int length = charSequence.length();
        if (i11 >= 0 && i11 <= length) {
            boolean z11 = c16974v.f49581c;
            DateTimeFormatter dateTimeFormatter = c16974v.f49579a;
            EnumC16951E enumC16951E = z11 ? this.f49565b : null;
            InterfaceC16927j interfaceC16927j = c16974v.m56194c().f49492c;
            if (interfaceC16927j == null && (interfaceC16927j = c16974v.f49579a.f49506e) == null) {
                interfaceC16927j = C16934q.f49465c;
            }
            InterfaceC16927j interfaceC16927j2 = interfaceC16927j;
            if (interfaceC16927j2 == null || interfaceC16927j2 == C16934q.f49465c) {
                itMo56143f = c16947a.mo56143f(temporalField, enumC16951E, dateTimeFormatter.f49503b);
            } else {
                itMo56143f = c16947a.mo56142e(interfaceC16927j2, temporalField, enumC16951E, dateTimeFormatter.f49503b);
            }
            Iterator it = itMo56143f;
            if (it != null) {
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    String str = (String) entry.getKey();
                    if (c16974v.m56198g(str, 0, charSequence, i11, str.length())) {
                        return c16974v.m56197f(this.f49564a, ((Long) entry.getValue()).longValue(), i11, str.length() + i11);
                    }
                }
                if (temporalField == ChronoField.ERA && !c16974v.f49581c) {
                    Iterator it2 = interfaceC16927j2.mo56089r().iterator();
                    while (it2.hasNext()) {
                        String string = ((InterfaceC16928k) it2.next()).toString();
                        if (c16974v.m56198g(string, 0, charSequence, i11, string.length())) {
                            return c16974v.m56197f(this.f49564a, r7.getValue(), i11, string.length() + i11);
                        }
                    }
                }
                if (c16974v.f49581c) {
                    return ~i11;
                }
            }
            if (this.f49567d == null) {
                this.f49567d = new C16962j(this.f49564a, 1, 19, EnumC16950D.NORMAL);
            }
            return this.f49567d.mo56171i(c16974v, charSequence, i11);
        }
        throw new IndexOutOfBoundsException();
    }

    public final String toString() {
        EnumC16951E enumC16951E = EnumC16951E.FULL;
        TemporalField temporalField = this.f49564a;
        EnumC16951E enumC16951E2 = this.f49565b;
        if (enumC16951E2 == enumC16951E) {
            return "Text(" + temporalField + ")";
        }
        return "Text(" + temporalField + "," + enumC16951E2 + ")";
    }
}
