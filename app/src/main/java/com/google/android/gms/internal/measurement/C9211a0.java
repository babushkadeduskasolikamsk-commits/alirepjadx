package com.google.android.gms.internal.measurement;

import io.appmetrica.analytics.impl.C16177c9;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.a0 */
/* loaded from: classes5.dex */
public final class C9211a0 extends AbstractC9613y {
    public C9211a0() {
        this.f29458a.add(zzbk.EQUALS);
        this.f29458a.add(zzbk.GREATER_THAN);
        this.f29458a.add(zzbk.GREATER_THAN_EQUALS);
        this.f29458a.add(zzbk.IDENTITY_EQUALS);
        this.f29458a.add(zzbk.IDENTITY_NOT_EQUALS);
        this.f29458a.add(zzbk.LESS_THAN);
        this.f29458a.add(zzbk.LESS_THAN_EQUALS);
        this.f29458a.add(zzbk.NOT_EQUALS);
    }

    /* renamed from: c */
    public static boolean m34700c(InterfaceC9498r interfaceC9498r, InterfaceC9498r interfaceC9498r2) {
        if (interfaceC9498r instanceof InterfaceC9430n) {
            interfaceC9498r = new C9565v(interfaceC9498r.mo34914c());
        }
        if (interfaceC9498r2 instanceof InterfaceC9430n) {
            interfaceC9498r2 = new C9565v(interfaceC9498r2.mo34914c());
        }
        if ((interfaceC9498r instanceof C9565v) && (interfaceC9498r2 instanceof C9565v)) {
            return interfaceC9498r.mo34914c().compareTo(interfaceC9498r2.mo34914c()) < 0;
        }
        double dDoubleValue = interfaceC9498r.mo34915d().doubleValue();
        double dDoubleValue2 = interfaceC9498r2.mo34915d().doubleValue();
        return (Double.isNaN(dDoubleValue) || Double.isNaN(dDoubleValue2) || (dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || ((dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || Double.compare(dDoubleValue, dDoubleValue2) >= 0)) ? false : true;
    }

    /* renamed from: d */
    public static boolean m34701d(InterfaceC9498r interfaceC9498r, InterfaceC9498r interfaceC9498r2) {
        if (interfaceC9498r.getClass().equals(interfaceC9498r2.getClass())) {
            if ((interfaceC9498r instanceof C9581w) || (interfaceC9498r instanceof C9464p)) {
                return true;
            }
            return interfaceC9498r instanceof C9362j ? (Double.isNaN(interfaceC9498r.mo34915d().doubleValue()) || Double.isNaN(interfaceC9498r2.mo34915d().doubleValue()) || interfaceC9498r.mo34915d().doubleValue() != interfaceC9498r2.mo34915d().doubleValue()) ? false : true : interfaceC9498r instanceof C9565v ? interfaceC9498r.mo34914c().equals(interfaceC9498r2.mo34914c()) : interfaceC9498r instanceof C9312g ? interfaceC9498r.mo34916e().equals(interfaceC9498r2.mo34916e()) : interfaceC9498r == interfaceC9498r2;
        }
        if (((interfaceC9498r instanceof C9581w) || (interfaceC9498r instanceof C9464p)) && ((interfaceC9498r2 instanceof C9581w) || (interfaceC9498r2 instanceof C9464p))) {
            return true;
        }
        boolean z11 = interfaceC9498r instanceof C9362j;
        if (z11 && (interfaceC9498r2 instanceof C9565v)) {
            return m34701d(interfaceC9498r, new C9362j(interfaceC9498r2.mo34915d()));
        }
        boolean z12 = interfaceC9498r instanceof C9565v;
        if (z12 && (interfaceC9498r2 instanceof C9362j)) {
            return m34701d(new C9362j(interfaceC9498r.mo34915d()), interfaceC9498r2);
        }
        if (interfaceC9498r instanceof C9312g) {
            return m34701d(new C9362j(interfaceC9498r.mo34915d()), interfaceC9498r2);
        }
        if (interfaceC9498r2 instanceof C9312g) {
            return m34701d(interfaceC9498r, new C9362j(interfaceC9498r2.mo34915d()));
        }
        if ((z12 || z11) && (interfaceC9498r2 instanceof InterfaceC9430n)) {
            return m34701d(interfaceC9498r, new C9565v(interfaceC9498r2.mo34914c()));
        }
        if ((interfaceC9498r instanceof InterfaceC9430n) && ((interfaceC9498r2 instanceof C9565v) || (interfaceC9498r2 instanceof C9362j))) {
            return m34701d(new C9565v(interfaceC9498r.mo34914c()), interfaceC9498r2);
        }
        return false;
    }

    /* renamed from: e */
    public static boolean m34702e(InterfaceC9498r interfaceC9498r, InterfaceC9498r interfaceC9498r2) {
        if (interfaceC9498r instanceof InterfaceC9430n) {
            interfaceC9498r = new C9565v(interfaceC9498r.mo34914c());
        }
        if (interfaceC9498r2 instanceof InterfaceC9430n) {
            interfaceC9498r2 = new C9565v(interfaceC9498r2.mo34914c());
        }
        return (((interfaceC9498r instanceof C9565v) && (interfaceC9498r2 instanceof C9565v)) || !(Double.isNaN(interfaceC9498r.mo34915d().doubleValue()) || Double.isNaN(interfaceC9498r2.mo34915d().doubleValue()))) && !m34700c(interfaceC9498r2, interfaceC9498r);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9613y
    /* renamed from: a */
    public final InterfaceC9498r mo34703a(String str, C9486q4 c9486q4, List list) {
        boolean zM34701d;
        boolean zM34701d2;
        AbstractC9504r5.m35511a(AbstractC9504r5.m35515e(str).name(), 2, list);
        InterfaceC9498r interfaceC9498rM35420a = c9486q4.m35420a((InterfaceC9498r) list.get(0));
        InterfaceC9498r interfaceC9498rM35420a2 = c9486q4.m35420a((InterfaceC9498r) list.get(1));
        int iOrdinal = AbstractC9504r5.m35515e(str).ordinal();
        if (iOrdinal != 23) {
            if (iOrdinal == 48) {
                zM34701d2 = m34701d(interfaceC9498rM35420a, interfaceC9498rM35420a2);
            } else if (iOrdinal == 42) {
                zM34701d = m34700c(interfaceC9498rM35420a, interfaceC9498rM35420a2);
            } else if (iOrdinal != 43) {
                switch (iOrdinal) {
                    case 37:
                        zM34701d = m34700c(interfaceC9498rM35420a2, interfaceC9498rM35420a);
                        break;
                    case C16177c9.f47436M /* 38 */:
                        zM34701d = m34702e(interfaceC9498rM35420a2, interfaceC9498rM35420a);
                        break;
                    case 39:
                        zM34701d = AbstractC9504r5.m35516f(interfaceC9498rM35420a, interfaceC9498rM35420a2);
                        break;
                    case 40:
                        zM34701d2 = AbstractC9504r5.m35516f(interfaceC9498rM35420a, interfaceC9498rM35420a2);
                        break;
                    default:
                        return super.m36169b(str);
                }
            } else {
                zM34701d = m34702e(interfaceC9498rM35420a, interfaceC9498rM35420a2);
            }
            zM34701d = !zM34701d2;
        } else {
            zM34701d = m34701d(interfaceC9498rM35420a, interfaceC9498rM35420a2);
        }
        return zM34701d ? InterfaceC9498r.f29289f0 : InterfaceC9498r.f29290g0;
    }
}
