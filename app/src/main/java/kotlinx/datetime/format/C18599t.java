package kotlinx.datetime.format;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.UtcOffset;
import kotlinx.datetime.UtcOffsetJvmKt;
import kotlinx.datetime.internal.format.parser.InterfaceC18633c;

/* renamed from: kotlinx.datetime.format.t */
/* loaded from: classes6.dex */
public final class C18599t implements InterfaceC18582h0, InterfaceC18633c {

    /* renamed from: a */
    public Boolean f54030a;

    /* renamed from: b */
    public Integer f54031b;

    /* renamed from: c */
    public Integer f54032c;

    /* renamed from: d */
    public Integer f54033d;

    public C18599t(Boolean bool, Integer num, Integer num2, Integer num3) {
        this.f54030a = bool;
        this.f54031b = num;
        this.f54032c = num2;
        this.f54033d = num3;
    }

    @Override // kotlinx.datetime.internal.format.parser.InterfaceC18633c
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C18599t copy() {
        return new C18599t(isNegative(), mo59745b(), mo59746g(), mo59751r());
    }

    @Override // kotlinx.datetime.format.InterfaceC18582h0
    /* renamed from: b */
    public Integer mo59745b() {
        return this.f54031b;
    }

    /* renamed from: c */
    public final void m59806c(UtcOffset offset) {
        Intrinsics.checkNotNullParameter(offset, "offset");
        mo59747h(Boolean.valueOf(offset.m59533a() < 0));
        int iAbs = Math.abs(offset.m59533a());
        mo59749l(Integer.valueOf(iAbs / 3600));
        mo59748j(Integer.valueOf((iAbs / 60) % 60));
        mo59750m(Integer.valueOf(iAbs % 60));
    }

    /* renamed from: d */
    public final UtcOffset m59807d() {
        int i11 = Intrinsics.areEqual(isNegative(), Boolean.TRUE) ? -1 : 1;
        Integer numMo59745b = mo59745b();
        Integer numValueOf = numMo59745b != null ? Integer.valueOf(numMo59745b.intValue() * i11) : null;
        Integer numMo59746g = mo59746g();
        Integer numValueOf2 = numMo59746g != null ? Integer.valueOf(numMo59746g.intValue() * i11) : null;
        Integer numMo59751r = mo59751r();
        return UtcOffsetJvmKt.m59540a(numValueOf, numValueOf2, numMo59751r != null ? Integer.valueOf(numMo59751r.intValue() * i11) : null);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C18599t)) {
            return false;
        }
        C18599t c18599t = (C18599t) obj;
        return Intrinsics.areEqual(isNegative(), c18599t.isNegative()) && Intrinsics.areEqual(mo59745b(), c18599t.mo59745b()) && Intrinsics.areEqual(mo59746g(), c18599t.mo59746g()) && Intrinsics.areEqual(mo59751r(), c18599t.mo59751r());
    }

    @Override // kotlinx.datetime.format.InterfaceC18582h0
    /* renamed from: g */
    public Integer mo59746g() {
        return this.f54032c;
    }

    @Override // kotlinx.datetime.format.InterfaceC18582h0
    /* renamed from: h */
    public void mo59747h(Boolean bool) {
        this.f54030a = bool;
    }

    public int hashCode() {
        Boolean boolIsNegative = isNegative();
        int iHashCode = boolIsNegative != null ? boolIsNegative.hashCode() : 0;
        Integer numMo59745b = mo59745b();
        int iHashCode2 = iHashCode + (numMo59745b != null ? numMo59745b.hashCode() : 0);
        Integer numMo59746g = mo59746g();
        int iHashCode3 = iHashCode2 + (numMo59746g != null ? numMo59746g.hashCode() : 0);
        Integer numMo59751r = mo59751r();
        return iHashCode3 + (numMo59751r != null ? numMo59751r.hashCode() : 0);
    }

    @Override // kotlinx.datetime.format.InterfaceC18582h0
    public Boolean isNegative() {
        return this.f54030a;
    }

    @Override // kotlinx.datetime.format.InterfaceC18582h0
    /* renamed from: j */
    public void mo59748j(Integer num) {
        this.f54032c = num;
    }

    @Override // kotlinx.datetime.format.InterfaceC18582h0
    /* renamed from: l */
    public void mo59749l(Integer num) {
        this.f54031b = num;
    }

    @Override // kotlinx.datetime.format.InterfaceC18582h0
    /* renamed from: m */
    public void mo59750m(Integer num) {
        this.f54033d = num;
    }

    @Override // kotlinx.datetime.format.InterfaceC18582h0
    /* renamed from: r */
    public Integer mo59751r() {
        return this.f54033d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        Boolean boolIsNegative = isNegative();
        sb2.append(boolIsNegative != null ? boolIsNegative.booleanValue() ? "-" : "+" : " ");
        Object objMo59745b = mo59745b();
        if (objMo59745b == null) {
            objMo59745b = "??";
        }
        sb2.append(objMo59745b);
        sb2.append(':');
        Object objMo59746g = mo59746g();
        if (objMo59746g == null) {
            objMo59746g = "??";
        }
        sb2.append(objMo59746g);
        sb2.append(':');
        Integer numMo59751r = mo59751r();
        sb2.append(numMo59751r != null ? numMo59751r : "??");
        return sb2.toString();
    }

    public /* synthetic */ C18599t(Boolean bool, Integer num, Integer num2, Integer num3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : bool, (i11 & 2) != 0 ? null : num, (i11 & 4) != 0 ? null : num2, (i11 & 8) != 0 ? null : num3);
    }
}
