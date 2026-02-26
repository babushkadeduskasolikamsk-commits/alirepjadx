package kotlinx.datetime.format;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.AbstractC18537d;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.LocalDate;
import kotlinx.datetime.internal.format.parser.InterfaceC18633c;

/* renamed from: kotlinx.datetime.format.q */
/* loaded from: classes6.dex */
public final class C18596q implements InterfaceC18579g, InterfaceC18633c {

    /* renamed from: a */
    public Integer f54018a;

    /* renamed from: b */
    public Integer f54019b;

    /* renamed from: c */
    public Integer f54020c;

    /* renamed from: d */
    public Integer f54021d;

    public C18596q(Integer num, Integer num2, Integer num3, Integer num4) {
        this.f54018a = num;
        this.f54019b = num2;
        this.f54020c = num3;
        this.f54021d = num4;
    }

    @Override // kotlinx.datetime.format.InterfaceC18579g
    /* renamed from: B */
    public void mo59731B(Integer num) {
        this.f54021d = num;
    }

    @Override // kotlinx.datetime.internal.format.parser.InterfaceC18633c
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C18596q copy() {
        return new C18596q(mo59734u(), mo59738z(), mo59737y(), mo59732e());
    }

    /* renamed from: b */
    public final void m59797b(LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        mo59736x(Integer.valueOf(date.m59491j()));
        mo59733q(Integer.valueOf(date.m59489e()));
        mo59735v(Integer.valueOf(date.m59487b()));
        mo59731B(Integer.valueOf(AbstractC18537d.m59556b(date.m59488c())));
    }

    /* renamed from: c */
    public final LocalDate m59798c() {
        int iIntValue;
        LocalDate localDate = new LocalDate(((Number) LocalDateFormatKt.m59588d(mo59734u(), "year")).intValue(), ((Number) LocalDateFormatKt.m59588d(mo59738z(), "monthNumber")).intValue(), ((Number) LocalDateFormatKt.m59588d(mo59737y(), "dayOfMonth")).intValue());
        Integer numMo59732e = mo59732e();
        if (numMo59732e == null || (iIntValue = numMo59732e.intValue()) == AbstractC18537d.m59556b(localDate.m59488c())) {
            return localDate;
        }
        throw new DateTimeFormatException("Can not create a LocalDate from the given input: the day of week is " + AbstractC18537d.m59555a(iIntValue) + " but the date is " + localDate + ", which is a " + localDate.m59488c());
    }

    @Override // kotlinx.datetime.format.InterfaceC18579g
    /* renamed from: e */
    public Integer mo59732e() {
        return this.f54021d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C18596q)) {
            return false;
        }
        C18596q c18596q = (C18596q) obj;
        return Intrinsics.areEqual(mo59734u(), c18596q.mo59734u()) && Intrinsics.areEqual(mo59738z(), c18596q.mo59738z()) && Intrinsics.areEqual(mo59737y(), c18596q.mo59737y()) && Intrinsics.areEqual(mo59732e(), c18596q.mo59732e());
    }

    public int hashCode() {
        Integer numMo59734u = mo59734u();
        int iHashCode = (numMo59734u != null ? numMo59734u.hashCode() : 0) * 31;
        Integer numMo59738z = mo59738z();
        int iHashCode2 = iHashCode + ((numMo59738z != null ? numMo59738z.hashCode() : 0) * 31);
        Integer numMo59737y = mo59737y();
        int iHashCode3 = iHashCode2 + ((numMo59737y != null ? numMo59737y.hashCode() : 0) * 31);
        Integer numMo59732e = mo59732e();
        return iHashCode3 + ((numMo59732e != null ? numMo59732e.hashCode() : 0) * 31);
    }

    @Override // kotlinx.datetime.format.InterfaceC18579g
    /* renamed from: q */
    public void mo59733q(Integer num) {
        this.f54019b = num;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        Object objMo59734u = mo59734u();
        if (objMo59734u == null) {
            objMo59734u = "??";
        }
        sb2.append(objMo59734u);
        sb2.append('-');
        Object objMo59738z = mo59738z();
        if (objMo59738z == null) {
            objMo59738z = "??";
        }
        sb2.append(objMo59738z);
        sb2.append('-');
        Object objMo59737y = mo59737y();
        if (objMo59737y == null) {
            objMo59737y = "??";
        }
        sb2.append(objMo59737y);
        sb2.append(" (day of week is ");
        Integer numMo59732e = mo59732e();
        sb2.append(numMo59732e != null ? numMo59732e : "??");
        sb2.append(')');
        return sb2.toString();
    }

    @Override // kotlinx.datetime.format.InterfaceC18579g
    /* renamed from: u */
    public Integer mo59734u() {
        return this.f54018a;
    }

    @Override // kotlinx.datetime.format.InterfaceC18579g
    /* renamed from: v */
    public void mo59735v(Integer num) {
        this.f54020c = num;
    }

    @Override // kotlinx.datetime.format.InterfaceC18579g
    /* renamed from: x */
    public void mo59736x(Integer num) {
        this.f54018a = num;
    }

    @Override // kotlinx.datetime.format.InterfaceC18579g
    /* renamed from: y */
    public Integer mo59737y() {
        return this.f54020c;
    }

    @Override // kotlinx.datetime.format.InterfaceC18579g
    /* renamed from: z */
    public Integer mo59738z() {
        return this.f54019b;
    }

    public /* synthetic */ C18596q(Integer num, Integer num2, Integer num3, Integer num4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : num2, (i11 & 4) != 0 ? null : num3, (i11 & 8) != 0 ? null : num4);
    }
}
