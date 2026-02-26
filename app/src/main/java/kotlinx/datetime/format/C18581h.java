package kotlinx.datetime.format;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.parser.InterfaceC18633c;
import oa0.C19615a;

/* renamed from: kotlinx.datetime.format.h */
/* loaded from: classes6.dex */
public final class C18581h implements InterfaceC18579g, InterfaceC18572c0, InterfaceC18582h0, InterfaceC18633c {

    /* renamed from: a */
    public final C18596q f53996a;

    /* renamed from: b */
    public final C18598s f53997b;

    /* renamed from: c */
    public final C18599t f53998c;

    /* renamed from: d */
    public String f53999d;

    public C18581h(C18596q date, C18598s time, C18599t offset, String str) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(offset, "offset");
        this.f53996a = date;
        this.f53997b = time;
        this.f53998c = offset;
        this.f53999d = str;
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: A */
    public void mo59654A(Integer num) {
        this.f53997b.mo59654A(num);
    }

    @Override // kotlinx.datetime.format.InterfaceC18579g
    /* renamed from: B */
    public void mo59731B(Integer num) {
        this.f53996a.mo59731B(num);
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: C */
    public Integer mo59655C() {
        return this.f53997b.mo59655C();
    }

    @Override // kotlinx.datetime.internal.format.parser.InterfaceC18633c
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public C18581h copy() {
        return new C18581h(this.f53996a.copy(), this.f53997b.copy(), this.f53998c.copy(), this.f53999d);
    }

    /* renamed from: E */
    public final C18596q m59740E() {
        return this.f53996a;
    }

    /* renamed from: F */
    public final C18599t m59741F() {
        return this.f53998c;
    }

    /* renamed from: G */
    public final C18598s m59742G() {
        return this.f53997b;
    }

    /* renamed from: H */
    public final String m59743H() {
        return this.f53999d;
    }

    /* renamed from: I */
    public final void m59744I(String str) {
        this.f53999d = str;
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: a */
    public void mo59656a(AmPmMarker amPmMarker) {
        this.f53997b.mo59656a(amPmMarker);
    }

    @Override // kotlinx.datetime.format.InterfaceC18582h0
    /* renamed from: b */
    public Integer mo59745b() {
        return this.f53998c.mo59745b();
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: c */
    public Integer mo59657c() {
        return this.f53997b.mo59657c();
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: d */
    public Integer mo59658d() {
        return this.f53997b.mo59658d();
    }

    @Override // kotlinx.datetime.format.InterfaceC18579g
    /* renamed from: e */
    public Integer mo59732e() {
        return this.f53996a.mo59732e();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C18581h)) {
            return false;
        }
        C18581h c18581h = (C18581h) obj;
        return Intrinsics.areEqual(c18581h.f53996a, this.f53996a) && Intrinsics.areEqual(c18581h.f53997b, this.f53997b) && Intrinsics.areEqual(c18581h.f53998c, this.f53998c) && Intrinsics.areEqual(c18581h.f53999d, this.f53999d);
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: f */
    public void mo59659f(C19615a c19615a) {
        this.f53997b.mo59659f(c19615a);
    }

    @Override // kotlinx.datetime.format.InterfaceC18582h0
    /* renamed from: g */
    public Integer mo59746g() {
        return this.f53998c.mo59746g();
    }

    @Override // kotlinx.datetime.format.InterfaceC18582h0
    /* renamed from: h */
    public void mo59747h(Boolean bool) {
        this.f53998c.mo59747h(bool);
    }

    public int hashCode() {
        int iHashCode = (this.f53996a.hashCode() ^ this.f53997b.hashCode()) ^ this.f53998c.hashCode();
        String str = this.f53999d;
        return iHashCode ^ (str != null ? str.hashCode() : 0);
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: i */
    public Integer mo59660i() {
        return this.f53997b.mo59660i();
    }

    @Override // kotlinx.datetime.format.InterfaceC18582h0
    public Boolean isNegative() {
        return this.f53998c.isNegative();
    }

    @Override // kotlinx.datetime.format.InterfaceC18582h0
    /* renamed from: j */
    public void mo59748j(Integer num) {
        this.f53998c.mo59748j(num);
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: k */
    public void mo59661k(Integer num) {
        this.f53997b.mo59661k(num);
    }

    @Override // kotlinx.datetime.format.InterfaceC18582h0
    /* renamed from: l */
    public void mo59749l(Integer num) {
        this.f53998c.mo59749l(num);
    }

    @Override // kotlinx.datetime.format.InterfaceC18582h0
    /* renamed from: m */
    public void mo59750m(Integer num) {
        this.f53998c.mo59750m(num);
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: n */
    public AmPmMarker mo59662n() {
        return this.f53997b.mo59662n();
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: o */
    public void mo59663o(Integer num) {
        this.f53997b.mo59663o(num);
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: p */
    public void mo59664p(Integer num) {
        this.f53997b.mo59664p(num);
    }

    @Override // kotlinx.datetime.format.InterfaceC18579g
    /* renamed from: q */
    public void mo59733q(Integer num) {
        this.f53996a.mo59733q(num);
    }

    @Override // kotlinx.datetime.format.InterfaceC18582h0
    /* renamed from: r */
    public Integer mo59751r() {
        return this.f53998c.mo59751r();
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: s */
    public Integer mo59665s() {
        return this.f53997b.mo59665s();
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: t */
    public void mo59666t(Integer num) {
        this.f53997b.mo59666t(num);
    }

    @Override // kotlinx.datetime.format.InterfaceC18579g
    /* renamed from: u */
    public Integer mo59734u() {
        return this.f53996a.mo59734u();
    }

    @Override // kotlinx.datetime.format.InterfaceC18579g
    /* renamed from: v */
    public void mo59735v(Integer num) {
        this.f53996a.mo59735v(num);
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: w */
    public C19615a mo59667w() {
        return this.f53997b.mo59667w();
    }

    @Override // kotlinx.datetime.format.InterfaceC18579g
    /* renamed from: x */
    public void mo59736x(Integer num) {
        this.f53996a.mo59736x(num);
    }

    @Override // kotlinx.datetime.format.InterfaceC18579g
    /* renamed from: y */
    public Integer mo59737y() {
        return this.f53996a.mo59737y();
    }

    @Override // kotlinx.datetime.format.InterfaceC18579g
    /* renamed from: z */
    public Integer mo59738z() {
        return this.f53996a.mo59738z();
    }

    public /* synthetic */ C18581h(C18596q c18596q, C18598s c18598s, C18599t c18599t, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new C18596q(null, null, null, null, 15, null) : c18596q, (i11 & 2) != 0 ? new C18598s(null, null, null, null, null, null, 63, null) : c18598s, (i11 & 4) != 0 ? new C18599t(null, null, null, null, 15, null) : c18599t, (i11 & 8) != 0 ? null : str);
    }
}
