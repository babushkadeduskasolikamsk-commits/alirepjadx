package kotlinx.datetime.format;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.LocalTime;
import kotlinx.datetime.format.InterfaceC18572c0;
import kotlinx.datetime.internal.format.parser.InterfaceC18633c;
import oa0.C19615a;

/* renamed from: kotlinx.datetime.format.s */
/* loaded from: classes6.dex */
public final class C18598s implements InterfaceC18572c0, InterfaceC18633c {

    /* renamed from: a */
    public Integer f54024a;

    /* renamed from: b */
    public Integer f54025b;

    /* renamed from: c */
    public AmPmMarker f54026c;

    /* renamed from: d */
    public Integer f54027d;

    /* renamed from: e */
    public Integer f54028e;

    /* renamed from: f */
    public Integer f54029f;

    public C18598s(Integer num, Integer num2, AmPmMarker amPmMarker, Integer num3, Integer num4, Integer num5) {
        this.f54024a = num;
        this.f54025b = num2;
        this.f54026c = amPmMarker;
        this.f54027d = num3;
        this.f54028e = num4;
        this.f54029f = num5;
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: A */
    public void mo59654A(Integer num) {
        this.f54024a = num;
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: C */
    public Integer mo59655C() {
        return this.f54024a;
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: a */
    public void mo59656a(AmPmMarker amPmMarker) {
        this.f54026c = amPmMarker;
    }

    @Override // kotlinx.datetime.internal.format.parser.InterfaceC18633c
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C18598s copy() {
        return new C18598s(mo59655C(), mo59658d(), mo59662n(), mo59665s(), mo59660i(), mo59657c());
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: c */
    public Integer mo59657c() {
        return this.f54029f;
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: d */
    public Integer mo59658d() {
        return this.f54025b;
    }

    /* renamed from: e */
    public final void m59803e(LocalTime localTime) {
        Intrinsics.checkNotNullParameter(localTime, "localTime");
        mo59654A(Integer.valueOf(localTime.m59514b()));
        mo59663o(Integer.valueOf(((localTime.m59514b() + 11) % 12) + 1));
        mo59656a(localTime.m59514b() >= 12 ? AmPmMarker.f53857PM : AmPmMarker.f53856AM);
        mo59666t(Integer.valueOf(localTime.m59515c()));
        mo59661k(Integer.valueOf(localTime.m59517i()));
        mo59664p(Integer.valueOf(localTime.m59516e()));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C18598s)) {
            return false;
        }
        C18598s c18598s = (C18598s) obj;
        return Intrinsics.areEqual(mo59655C(), c18598s.mo59655C()) && Intrinsics.areEqual(mo59658d(), c18598s.mo59658d()) && mo59662n() == c18598s.mo59662n() && Intrinsics.areEqual(mo59665s(), c18598s.mo59665s()) && Intrinsics.areEqual(mo59660i(), c18598s.mo59660i()) && Intrinsics.areEqual(mo59657c(), c18598s.mo59657c());
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: f */
    public void mo59659f(C19615a c19615a) {
        InterfaceC18572c0.a.m59669b(this, c19615a);
    }

    /* renamed from: g */
    public final LocalTime m59804g() {
        int iIntValue;
        int iIntValue2;
        Integer numMo59655C = mo59655C();
        if (numMo59655C != null) {
            iIntValue = numMo59655C.intValue();
            Integer numMo59658d = mo59658d();
            if (numMo59658d != null && ((iIntValue + 11) % 12) + 1 != (iIntValue2 = numMo59658d.intValue())) {
                throw new IllegalArgumentException(("Inconsistent hour and hour-of-am-pm: hour is " + iIntValue + ", but hour-of-am-pm is " + iIntValue2).toString());
            }
            AmPmMarker amPmMarkerMo59662n = mo59662n();
            if (amPmMarkerMo59662n != null) {
                if ((amPmMarkerMo59662n == AmPmMarker.f53857PM) != (iIntValue >= 12)) {
                    throw new IllegalArgumentException(("Inconsistent hour and the AM/PM marker: hour is " + iIntValue + ", but the AM/PM marker is " + amPmMarkerMo59662n).toString());
                }
            }
        } else {
            Integer numMo59658d2 = mo59658d();
            Integer numValueOf = null;
            if (numMo59658d2 != null) {
                int iIntValue3 = numMo59658d2.intValue();
                AmPmMarker amPmMarkerMo59662n2 = mo59662n();
                if (amPmMarkerMo59662n2 != null) {
                    if (iIntValue3 == 12) {
                        iIntValue3 = 0;
                    }
                    numValueOf = Integer.valueOf(iIntValue3 + (amPmMarkerMo59662n2 != AmPmMarker.f53857PM ? 0 : 12));
                }
            }
            if (numValueOf == null) {
                throw new DateTimeFormatException("Incomplete time: missing hour");
            }
            iIntValue = numValueOf.intValue();
        }
        int iIntValue4 = ((Number) LocalDateFormatKt.m59588d(mo59665s(), "minute")).intValue();
        Integer numMo59660i = mo59660i();
        int iIntValue5 = numMo59660i != null ? numMo59660i.intValue() : 0;
        Integer numMo59657c = mo59657c();
        return new LocalTime(iIntValue, iIntValue4, iIntValue5, numMo59657c != null ? numMo59657c.intValue() : 0);
    }

    public int hashCode() {
        Integer numMo59655C = mo59655C();
        int iIntValue = (numMo59655C != null ? numMo59655C.intValue() : 0) * 31;
        Integer numMo59658d = mo59658d();
        int iIntValue2 = iIntValue + ((numMo59658d != null ? numMo59658d.intValue() : 0) * 31);
        AmPmMarker amPmMarkerMo59662n = mo59662n();
        int iHashCode = iIntValue2 + ((amPmMarkerMo59662n != null ? amPmMarkerMo59662n.hashCode() : 0) * 31);
        Integer numMo59665s = mo59665s();
        int iIntValue3 = iHashCode + ((numMo59665s != null ? numMo59665s.intValue() : 0) * 31);
        Integer numMo59660i = mo59660i();
        int iIntValue4 = iIntValue3 + ((numMo59660i != null ? numMo59660i.intValue() : 0) * 31);
        Integer numMo59657c = mo59657c();
        return iIntValue4 + (numMo59657c != null ? numMo59657c.intValue() : 0);
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: i */
    public Integer mo59660i() {
        return this.f54028e;
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: k */
    public void mo59661k(Integer num) {
        this.f54028e = num;
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: n */
    public AmPmMarker mo59662n() {
        return this.f54026c;
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: o */
    public void mo59663o(Integer num) {
        this.f54025b = num;
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: p */
    public void mo59664p(Integer num) {
        this.f54029f = num;
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: s */
    public Integer mo59665s() {
        return this.f54027d;
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: t */
    public void mo59666t(Integer num) {
        this.f54027d = num;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toString() {
        /*
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Integer r1 = r4.mo59655C()
            java.lang.String r2 = "??"
            if (r1 != 0) goto Le
            r1 = r2
        Le:
            r0.append(r1)
            r1 = 58
            r0.append(r1)
            java.lang.Integer r3 = r4.mo59665s()
            if (r3 != 0) goto L1d
            r3 = r2
        L1d:
            r0.append(r3)
            r0.append(r1)
            java.lang.Integer r1 = r4.mo59660i()
            if (r1 != 0) goto L2a
            goto L2b
        L2a:
            r2 = r1
        L2b:
            r0.append(r2)
            r1 = 46
            r0.append(r1)
            java.lang.Integer r1 = r4.mo59657c()
            if (r1 == 0) goto L4f
            int r1 = r1.intValue()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            int r2 = r1.length()
            int r2 = 9 - r2
            r3 = 48
            java.lang.String r1 = kotlin.text.StringsKt.padStart(r1, r2, r3)
            if (r1 != 0) goto L51
        L4f:
            java.lang.String r1 = "???"
        L51:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.datetime.format.C18598s.toString():java.lang.String");
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: w */
    public C19615a mo59667w() {
        return InterfaceC18572c0.a.m59668a(this);
    }

    public /* synthetic */ C18598s(Integer num, Integer num2, AmPmMarker amPmMarker, Integer num3, Integer num4, Integer num5, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : num2, (i11 & 4) != 0 ? null : amPmMarker, (i11 & 8) != 0 ? null : num3, (i11 & 16) != 0 ? null : num4, (i11 & 32) != 0 ? null : num5);
    }
}
