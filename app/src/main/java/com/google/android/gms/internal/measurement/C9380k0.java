package com.google.android.gms.internal.measurement;

import io.appmetrica.analytics.impl.C16177c9;
import java.util.Iterator;
import java.util.List;
import p764y.C23082f;

/* renamed from: com.google.android.gms.internal.measurement.k0 */
/* loaded from: classes5.dex */
public final class C9380k0 extends AbstractC9613y {
    public C9380k0() {
        this.f29458a.add(zzbk.FOR_IN);
        this.f29458a.add(zzbk.FOR_IN_CONST);
        this.f29458a.add(zzbk.FOR_IN_LET);
        this.f29458a.add(zzbk.FOR_LET);
        this.f29458a.add(zzbk.FOR_OF);
        this.f29458a.add(zzbk.FOR_OF_CONST);
        this.f29458a.add(zzbk.FOR_OF_LET);
        this.f29458a.add(zzbk.WHILE);
    }

    /* renamed from: c */
    public static InterfaceC9498r m35074c(InterfaceC9347i0 interfaceC9347i0, InterfaceC9498r interfaceC9498r, InterfaceC9498r interfaceC9498r2) {
        return m35076e(interfaceC9347i0, interfaceC9498r.mo34917f(), interfaceC9498r2);
    }

    /* renamed from: d */
    public static InterfaceC9498r m35075d(InterfaceC9347i0 interfaceC9347i0, InterfaceC9498r interfaceC9498r, InterfaceC9498r interfaceC9498r2) {
        if (interfaceC9498r instanceof Iterable) {
            return m35076e(interfaceC9347i0, ((Iterable) interfaceC9498r).iterator(), interfaceC9498r2);
        }
        throw new IllegalArgumentException("Non-iterable type in for...of loop.");
    }

    /* renamed from: e */
    public static InterfaceC9498r m35076e(InterfaceC9347i0 interfaceC9347i0, Iterator it, InterfaceC9498r interfaceC9498r) {
        if (it != null) {
            while (it.hasNext()) {
                InterfaceC9498r interfaceC9498rM35421b = interfaceC9347i0.mo34946a((InterfaceC9498r) it.next()).m35421b((C9295f) interfaceC9498r);
                if (interfaceC9498rM35421b instanceof C9329h) {
                    C9329h c9329h = (C9329h) interfaceC9498rM35421b;
                    if ("break".equals(c9329h.m34971b())) {
                        return InterfaceC9498r.f29284U;
                    }
                    if ("return".equals(c9329h.m34971b())) {
                        return c9329h;
                    }
                }
            }
        }
        return InterfaceC9498r.f29284U;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9613y
    /* renamed from: a */
    public final InterfaceC9498r mo34703a(String str, C9486q4 c9486q4, List list) {
        zzbk zzbkVar = zzbk.ADD;
        int iOrdinal = AbstractC9504r5.m35515e(str).ordinal();
        if (iOrdinal == 65) {
            AbstractC9504r5.m35511a(zzbk.WHILE.name(), 4, list);
            InterfaceC9498r interfaceC9498r = (InterfaceC9498r) list.get(0);
            InterfaceC9498r interfaceC9498r2 = (InterfaceC9498r) list.get(1);
            InterfaceC9498r interfaceC9498r3 = (InterfaceC9498r) list.get(2);
            InterfaceC9498r interfaceC9498rM35420a = c9486q4.m35420a((InterfaceC9498r) list.get(3));
            if (c9486q4.m35420a(interfaceC9498r3).mo34916e().booleanValue()) {
                InterfaceC9498r interfaceC9498rM35421b = c9486q4.m35421b((C9295f) interfaceC9498rM35420a);
                if (interfaceC9498rM35421b instanceof C9329h) {
                    C9329h c9329h = (C9329h) interfaceC9498rM35421b;
                    if ("break".equals(c9329h.m34971b())) {
                        return InterfaceC9498r.f29284U;
                    }
                    if ("return".equals(c9329h.m34971b())) {
                        return c9329h;
                    }
                }
            }
            while (c9486q4.m35420a(interfaceC9498r).mo34916e().booleanValue()) {
                InterfaceC9498r interfaceC9498rM35421b2 = c9486q4.m35421b((C9295f) interfaceC9498rM35420a);
                if (interfaceC9498rM35421b2 instanceof C9329h) {
                    C9329h c9329h2 = (C9329h) interfaceC9498rM35421b2;
                    if ("break".equals(c9329h2.m34971b())) {
                        return InterfaceC9498r.f29284U;
                    }
                    if ("return".equals(c9329h2.m34971b())) {
                        return c9329h2;
                    }
                }
                c9486q4.m35420a(interfaceC9498r2);
            }
            return InterfaceC9498r.f29284U;
        }
        switch (iOrdinal) {
            case 26:
                AbstractC9504r5.m35511a(zzbk.FOR_IN.name(), 3, list);
                if (!(list.get(0) instanceof C9565v)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN must be a string");
                }
                String strMo34914c = ((InterfaceC9498r) list.get(0)).mo34914c();
                return m35074c(new C9363j0(c9486q4, strMo34914c), c9486q4.m35420a((InterfaceC9498r) list.get(1)), c9486q4.m35420a((InterfaceC9498r) list.get(2)));
            case C16177c9.f47433J /* 27 */:
                AbstractC9504r5.m35511a(zzbk.FOR_IN_CONST.name(), 3, list);
                if (!(list.get(0) instanceof C9565v)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_CONST must be a string");
                }
                String strMo34914c2 = ((InterfaceC9498r) list.get(0)).mo34914c();
                return m35074c(new C9313g0(c9486q4, strMo34914c2), c9486q4.m35420a((InterfaceC9498r) list.get(1)), c9486q4.m35420a((InterfaceC9498r) list.get(2)));
            case 28:
                AbstractC9504r5.m35511a(zzbk.FOR_IN_LET.name(), 3, list);
                if (!(list.get(0) instanceof C9565v)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_LET must be a string");
                }
                String strMo34914c3 = ((InterfaceC9498r) list.get(0)).mo34914c();
                return m35074c(new C9330h0(c9486q4, strMo34914c3), c9486q4.m35420a((InterfaceC9498r) list.get(1)), c9486q4.m35420a((InterfaceC9498r) list.get(2)));
            case C16177c9.f47434K /* 29 */:
                AbstractC9504r5.m35511a(zzbk.FOR_LET.name(), 4, list);
                InterfaceC9498r interfaceC9498rM35420a2 = c9486q4.m35420a((InterfaceC9498r) list.get(0));
                if (!(interfaceC9498rM35420a2 instanceof C9295f)) {
                    throw new IllegalArgumentException("Initializer variables in FOR_LET must be an ArrayList");
                }
                C9295f c9295f = (C9295f) interfaceC9498rM35420a2;
                InterfaceC9498r interfaceC9498r4 = (InterfaceC9498r) list.get(1);
                InterfaceC9498r interfaceC9498r5 = (InterfaceC9498r) list.get(2);
                InterfaceC9498r interfaceC9498rM35420a3 = c9486q4.m35420a((InterfaceC9498r) list.get(3));
                C9486q4 c9486q4M35422c = c9486q4.m35422c();
                for (int i11 = 0; i11 < c9295f.m34924r(); i11++) {
                    String strMo34914c4 = c9295f.m34926t(i11).mo34914c();
                    c9486q4M35422c.m35424e(strMo34914c4, c9486q4.m35427h(strMo34914c4));
                }
                while (c9486q4.m35420a(interfaceC9498r4).mo34916e().booleanValue()) {
                    InterfaceC9498r interfaceC9498rM35421b3 = c9486q4.m35421b((C9295f) interfaceC9498rM35420a3);
                    if (interfaceC9498rM35421b3 instanceof C9329h) {
                        C9329h c9329h3 = (C9329h) interfaceC9498rM35421b3;
                        if ("break".equals(c9329h3.m34971b())) {
                            return InterfaceC9498r.f29284U;
                        }
                        if ("return".equals(c9329h3.m34971b())) {
                            return c9329h3;
                        }
                    }
                    C9486q4 c9486q4M35422c2 = c9486q4.m35422c();
                    for (int i12 = 0; i12 < c9295f.m34924r(); i12++) {
                        String strMo34914c5 = c9295f.m34926t(i12).mo34914c();
                        c9486q4M35422c2.m35424e(strMo34914c5, c9486q4M35422c.m35427h(strMo34914c5));
                    }
                    c9486q4M35422c2.m35420a(interfaceC9498r5);
                    c9486q4M35422c = c9486q4M35422c2;
                }
                return InterfaceC9498r.f29284U;
            case C23082f.HIGH_LIMITED_APP_NUM /* 30 */:
                AbstractC9504r5.m35511a(zzbk.FOR_OF.name(), 3, list);
                if (!(list.get(0) instanceof C9565v)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF must be a string");
                }
                String strMo34914c6 = ((InterfaceC9498r) list.get(0)).mo34914c();
                return m35075d(new C9363j0(c9486q4, strMo34914c6), c9486q4.m35420a((InterfaceC9498r) list.get(1)), c9486q4.m35420a((InterfaceC9498r) list.get(2)));
            case 31:
                AbstractC9504r5.m35511a(zzbk.FOR_OF_CONST.name(), 3, list);
                if (!(list.get(0) instanceof C9565v)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_CONST must be a string");
                }
                String strMo34914c7 = ((InterfaceC9498r) list.get(0)).mo34914c();
                return m35075d(new C9313g0(c9486q4, strMo34914c7), c9486q4.m35420a((InterfaceC9498r) list.get(1)), c9486q4.m35420a((InterfaceC9498r) list.get(2)));
            case 32:
                AbstractC9504r5.m35511a(zzbk.FOR_OF_LET.name(), 3, list);
                if (!(list.get(0) instanceof C9565v)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_LET must be a string");
                }
                String strMo34914c8 = ((InterfaceC9498r) list.get(0)).mo34914c();
                return m35075d(new C9330h0(c9486q4, strMo34914c8), c9486q4.m35420a((InterfaceC9498r) list.get(1)), c9486q4.m35420a((InterfaceC9498r) list.get(2)));
            default:
                return super.m36169b(str);
        }
    }
}
