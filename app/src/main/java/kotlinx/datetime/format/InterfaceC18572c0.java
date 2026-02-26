package kotlinx.datetime.format;

import oa0.C19615a;

/* renamed from: kotlinx.datetime.format.c0 */
/* loaded from: classes6.dex */
public interface InterfaceC18572c0 {

    /* renamed from: kotlinx.datetime.format.c0$a */
    public static final class a {
        /* renamed from: a */
        public static C19615a m59668a(InterfaceC18572c0 interfaceC18572c0) {
            Integer numMo59657c = interfaceC18572c0.mo59657c();
            if (numMo59657c != null) {
                return new C19615a(numMo59657c.intValue(), 9);
            }
            return null;
        }

        /* renamed from: b */
        public static void m59669b(InterfaceC18572c0 interfaceC18572c0, C19615a c19615a) {
            interfaceC18572c0.mo59664p(c19615a != null ? Integer.valueOf(c19615a.m62635b(9)) : null);
        }
    }

    /* renamed from: A */
    void mo59654A(Integer num);

    /* renamed from: C */
    Integer mo59655C();

    /* renamed from: a */
    void mo59656a(AmPmMarker amPmMarker);

    /* renamed from: c */
    Integer mo59657c();

    /* renamed from: d */
    Integer mo59658d();

    /* renamed from: f */
    void mo59659f(C19615a c19615a);

    /* renamed from: i */
    Integer mo59660i();

    /* renamed from: k */
    void mo59661k(Integer num);

    /* renamed from: n */
    AmPmMarker mo59662n();

    /* renamed from: o */
    void mo59663o(Integer num);

    /* renamed from: p */
    void mo59664p(Integer num);

    /* renamed from: s */
    Integer mo59665s();

    /* renamed from: t */
    void mo59666t(Integer num);

    /* renamed from: w */
    C19615a mo59667w();
}
