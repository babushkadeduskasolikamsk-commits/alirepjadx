package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.b0 */
/* loaded from: classes5.dex */
public final class C9228b0 extends AbstractC9613y {
    public C9228b0() {
        this.f29458a.add(zzbk.APPLY);
        this.f29458a.add(zzbk.BLOCK);
        this.f29458a.add(zzbk.BREAK);
        this.f29458a.add(zzbk.CASE);
        this.f29458a.add(zzbk.DEFAULT);
        this.f29458a.add(zzbk.CONTINUE);
        this.f29458a.add(zzbk.DEFINE_FUNCTION);
        this.f29458a.add(zzbk.FN);
        this.f29458a.add(zzbk.IF);
        this.f29458a.add(zzbk.QUOTE);
        this.f29458a.add(zzbk.RETURN);
        this.f29458a.add(zzbk.SWITCH);
        this.f29458a.add(zzbk.TERNARY);
    }

    /* renamed from: c */
    public static InterfaceC9498r m34738c(C9486q4 c9486q4, List list) {
        AbstractC9504r5.m35512b(zzbk.FN.name(), 2, list);
        InterfaceC9498r interfaceC9498rM35420a = c9486q4.m35420a((InterfaceC9498r) list.get(0));
        InterfaceC9498r interfaceC9498rM35420a2 = c9486q4.m35420a((InterfaceC9498r) list.get(1));
        if (!(interfaceC9498rM35420a2 instanceof C9295f)) {
            throw new IllegalArgumentException(String.format("FN requires an ArrayValue of parameter names found %s", interfaceC9498rM35420a2.getClass().getCanonicalName()));
        }
        List listM34922p = ((C9295f) interfaceC9498rM35420a2).m34922p();
        List arrayList = new ArrayList();
        if (list.size() > 2) {
            arrayList = list.subList(2, list.size());
        }
        return new C9481q(interfaceC9498rM35420a.mo34914c(), listM34922p, arrayList, c9486q4);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9613y
    /* renamed from: a */
    public final InterfaceC9498r mo34703a(String str, C9486q4 c9486q4, List list) {
        zzbk zzbkVar = zzbk.ADD;
        int iOrdinal = AbstractC9504r5.m35515e(str).ordinal();
        if (iOrdinal == 2) {
            AbstractC9504r5.m35511a(zzbk.APPLY.name(), 3, list);
            InterfaceC9498r interfaceC9498rM35420a = c9486q4.m35420a((InterfaceC9498r) list.get(0));
            String strMo34914c = c9486q4.m35420a((InterfaceC9498r) list.get(1)).mo34914c();
            InterfaceC9498r interfaceC9498rM35420a2 = c9486q4.m35420a((InterfaceC9498r) list.get(2));
            if (!(interfaceC9498rM35420a2 instanceof C9295f)) {
                throw new IllegalArgumentException(String.format("Function arguments for Apply are not a list found %s", interfaceC9498rM35420a2.getClass().getCanonicalName()));
            }
            if (strMo34914c.isEmpty()) {
                throw new IllegalArgumentException("Function name for apply is undefined");
            }
            return interfaceC9498rM35420a.mo34920l(strMo34914c, c9486q4, ((C9295f) interfaceC9498rM35420a2).m34922p());
        }
        if (iOrdinal == 15) {
            AbstractC9504r5.m35511a(zzbk.BREAK.name(), 0, list);
            return InterfaceC9498r.f29286b0;
        }
        if (iOrdinal == 25) {
            return m34738c(c9486q4, list);
        }
        if (iOrdinal == 41) {
            AbstractC9504r5.m35512b(zzbk.IF.name(), 2, list);
            InterfaceC9498r interfaceC9498rM35420a3 = c9486q4.m35420a((InterfaceC9498r) list.get(0));
            InterfaceC9498r interfaceC9498rM35420a4 = c9486q4.m35420a((InterfaceC9498r) list.get(1));
            InterfaceC9498r interfaceC9498rM35420a5 = list.size() > 2 ? c9486q4.m35420a((InterfaceC9498r) list.get(2)) : null;
            InterfaceC9498r interfaceC9498r = InterfaceC9498r.f29284U;
            InterfaceC9498r interfaceC9498rM35421b = interfaceC9498rM35420a3.mo34916e().booleanValue() ? c9486q4.m35421b((C9295f) interfaceC9498rM35420a4) : interfaceC9498rM35420a5 != null ? c9486q4.m35421b((C9295f) interfaceC9498rM35420a5) : interfaceC9498r;
            return true != (interfaceC9498rM35421b instanceof C9329h) ? interfaceC9498r : interfaceC9498rM35421b;
        }
        if (iOrdinal == 54) {
            return new C9295f(list);
        }
        if (iOrdinal == 57) {
            if (list.isEmpty()) {
                return InterfaceC9498r.f29288e0;
            }
            AbstractC9504r5.m35511a(zzbk.RETURN.name(), 1, list);
            return new C9329h("return", c9486q4.m35420a((InterfaceC9498r) list.get(0)));
        }
        if (iOrdinal != 19) {
            if (iOrdinal == 20) {
                AbstractC9504r5.m35512b(zzbk.DEFINE_FUNCTION.name(), 2, list);
                C9481q c9481q = (C9481q) m34738c(c9486q4, list);
                if (c9481q.m35073g() == null) {
                    c9486q4.m35424e("", c9481q);
                    return c9481q;
                }
                c9486q4.m35424e(c9481q.m35073g(), c9481q);
                return c9481q;
            }
            if (iOrdinal == 60) {
                AbstractC9504r5.m35511a(zzbk.SWITCH.name(), 3, list);
                InterfaceC9498r interfaceC9498rM35420a6 = c9486q4.m35420a((InterfaceC9498r) list.get(0));
                InterfaceC9498r interfaceC9498rM35420a7 = c9486q4.m35420a((InterfaceC9498r) list.get(1));
                InterfaceC9498r interfaceC9498rM35420a8 = c9486q4.m35420a((InterfaceC9498r) list.get(2));
                if (!(interfaceC9498rM35420a7 instanceof C9295f)) {
                    throw new IllegalArgumentException("Malformed SWITCH statement, cases are not a list");
                }
                if (!(interfaceC9498rM35420a8 instanceof C9295f)) {
                    throw new IllegalArgumentException("Malformed SWITCH statement, case statements are not a list");
                }
                C9295f c9295f = (C9295f) interfaceC9498rM35420a7;
                C9295f c9295f2 = (C9295f) interfaceC9498rM35420a8;
                boolean z11 = false;
                for (int i11 = 0; i11 < c9295f.m34924r(); i11++) {
                    if (z11 || interfaceC9498rM35420a6.equals(c9486q4.m35420a(c9295f.m34926t(i11)))) {
                        InterfaceC9498r interfaceC9498rM35420a9 = c9486q4.m35420a(c9295f2.m34926t(i11));
                        if (interfaceC9498rM35420a9 instanceof C9329h) {
                            return ((C9329h) interfaceC9498rM35420a9).m34971b().equals("break") ? InterfaceC9498r.f29284U : interfaceC9498rM35420a9;
                        }
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                }
                if (c9295f.m34924r() + 1 == c9295f2.m34924r()) {
                    InterfaceC9498r interfaceC9498rM35420a10 = c9486q4.m35420a(c9295f2.m34926t(c9295f.m34924r()));
                    if (interfaceC9498rM35420a10 instanceof C9329h) {
                        String strM34971b = ((C9329h) interfaceC9498rM35420a10).m34971b();
                        if (strM34971b.equals("return") || strM34971b.equals("continue")) {
                            return interfaceC9498rM35420a10;
                        }
                    }
                }
                return InterfaceC9498r.f29284U;
            }
            if (iOrdinal == 61) {
                AbstractC9504r5.m35511a(zzbk.TERNARY.name(), 3, list);
                return c9486q4.m35420a((InterfaceC9498r) list.get(0)).mo34916e().booleanValue() ? c9486q4.m35420a((InterfaceC9498r) list.get(1)) : c9486q4.m35420a((InterfaceC9498r) list.get(2));
            }
            switch (iOrdinal) {
                case 11:
                    return c9486q4.m35422c().m35421b(new C9295f(list));
                case 12:
                    AbstractC9504r5.m35511a(zzbk.BREAK.name(), 0, list);
                    return InterfaceC9498r.f29287d0;
                case 13:
                    break;
                default:
                    return super.m36169b(str);
            }
        }
        if (list.isEmpty()) {
            return InterfaceC9498r.f29284U;
        }
        InterfaceC9498r interfaceC9498rM35420a11 = c9486q4.m35420a((InterfaceC9498r) list.get(0));
        return interfaceC9498rM35420a11 instanceof C9295f ? c9486q4.m35421b((C9295f) interfaceC9498rM35420a11) : InterfaceC9498r.f29284U;
    }
}
