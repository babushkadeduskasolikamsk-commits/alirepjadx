package kotlinx.datetime.format;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.internal.format.parser.InterfaceC18633c;
import oa0.C19615a;

/* renamed from: kotlinx.datetime.format.r */
/* loaded from: classes6.dex */
public final class C18597r implements InterfaceC18579g, InterfaceC18572c0, InterfaceC18633c {

    /* renamed from: a */
    public final C18596q f54022a;

    /* renamed from: b */
    public final C18598s f54023b;

    public C18597r(C18596q date, C18598s time) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(time, "time");
        this.f54022a = date;
        this.f54023b = time;
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: A */
    public void mo59654A(Integer num) {
        this.f54023b.mo59654A(num);
    }

    @Override // kotlinx.datetime.format.InterfaceC18579g
    /* renamed from: B */
    public void mo59731B(Integer num) {
        this.f54022a.mo59731B(num);
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: C */
    public Integer mo59655C() {
        return this.f54023b.mo59655C();
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: a */
    public void mo59656a(AmPmMarker amPmMarker) {
        this.f54023b.mo59656a(amPmMarker);
    }

    @Override // kotlinx.datetime.internal.format.parser.InterfaceC18633c
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C18597r copy() {
        return new C18597r(this.f54022a.copy(), this.f54023b.copy());
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: c */
    public Integer mo59657c() {
        return this.f54023b.mo59657c();
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: d */
    public Integer mo59658d() {
        return this.f54023b.mo59658d();
    }

    @Override // kotlinx.datetime.format.InterfaceC18579g
    /* renamed from: e */
    public Integer mo59732e() {
        return this.f54022a.mo59732e();
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: f */
    public void mo59659f(C19615a c19615a) {
        this.f54023b.mo59659f(c19615a);
    }

    /* renamed from: g */
    public final void m59800g(LocalDateTime dateTime) {
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        this.f54022a.m59797b(dateTime.m59499b());
        this.f54023b.m59803e(dateTime.m59506m());
    }

    /* renamed from: h */
    public final LocalDateTime m59801h() {
        return new LocalDateTime(this.f54022a.m59798c(), this.f54023b.m59804g());
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: i */
    public Integer mo59660i() {
        return this.f54023b.mo59660i();
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: k */
    public void mo59661k(Integer num) {
        this.f54023b.mo59661k(num);
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: n */
    public AmPmMarker mo59662n() {
        return this.f54023b.mo59662n();
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: o */
    public void mo59663o(Integer num) {
        this.f54023b.mo59663o(num);
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: p */
    public void mo59664p(Integer num) {
        this.f54023b.mo59664p(num);
    }

    @Override // kotlinx.datetime.format.InterfaceC18579g
    /* renamed from: q */
    public void mo59733q(Integer num) {
        this.f54022a.mo59733q(num);
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: s */
    public Integer mo59665s() {
        return this.f54023b.mo59665s();
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: t */
    public void mo59666t(Integer num) {
        this.f54023b.mo59666t(num);
    }

    @Override // kotlinx.datetime.format.InterfaceC18579g
    /* renamed from: u */
    public Integer mo59734u() {
        return this.f54022a.mo59734u();
    }

    @Override // kotlinx.datetime.format.InterfaceC18579g
    /* renamed from: v */
    public void mo59735v(Integer num) {
        this.f54022a.mo59735v(num);
    }

    @Override // kotlinx.datetime.format.InterfaceC18572c0
    /* renamed from: w */
    public C19615a mo59667w() {
        return this.f54023b.mo59667w();
    }

    @Override // kotlinx.datetime.format.InterfaceC18579g
    /* renamed from: x */
    public void mo59736x(Integer num) {
        this.f54022a.mo59736x(num);
    }

    @Override // kotlinx.datetime.format.InterfaceC18579g
    /* renamed from: y */
    public Integer mo59737y() {
        return this.f54022a.mo59737y();
    }

    @Override // kotlinx.datetime.format.InterfaceC18579g
    /* renamed from: z */
    public Integer mo59738z() {
        return this.f54022a.mo59738z();
    }

    public /* synthetic */ C18597r(C18596q c18596q, C18598s c18598s, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new C18596q(null, null, null, null, 15, null) : c18596q, (i11 & 2) != 0 ? new C18598s(null, null, null, null, null, null, 63, null) : c18598s);
    }
}
