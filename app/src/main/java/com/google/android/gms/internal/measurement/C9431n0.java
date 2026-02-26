package com.google.android.gms.internal.measurement;

import com.p125uc.webview.export.extension.UCCore;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.n0 */
/* loaded from: classes5.dex */
public final class C9431n0 extends AbstractC9613y {
    public C9431n0() {
        this.f29458a.add(zzbk.ASSIGN);
        this.f29458a.add(zzbk.CONST);
        this.f29458a.add(zzbk.CREATE_ARRAY);
        this.f29458a.add(zzbk.CREATE_OBJECT);
        this.f29458a.add(zzbk.EXPRESSION_LIST);
        this.f29458a.add(zzbk.GET);
        this.f29458a.add(zzbk.GET_INDEX);
        this.f29458a.add(zzbk.GET_PROPERTY);
        this.f29458a.add(zzbk.NULL);
        this.f29458a.add(zzbk.SET_PROPERTY);
        this.f29458a.add(zzbk.TYPEOF);
        this.f29458a.add(zzbk.UNDEFINED);
        this.f29458a.add(zzbk.VAR);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9613y
    /* renamed from: a */
    public final InterfaceC9498r mo34703a(String str, C9486q4 c9486q4, List list) {
        String str2;
        zzbk zzbkVar = zzbk.ADD;
        int iOrdinal = AbstractC9504r5.m35515e(str).ordinal();
        int i11 = 0;
        if (iOrdinal == 3) {
            AbstractC9504r5.m35511a(zzbk.ASSIGN.name(), 2, list);
            InterfaceC9498r interfaceC9498rM35420a = c9486q4.m35420a((InterfaceC9498r) list.get(0));
            if (!(interfaceC9498rM35420a instanceof C9565v)) {
                throw new IllegalArgumentException(String.format("Expected string for assign var. got %s", interfaceC9498rM35420a.getClass().getCanonicalName()));
            }
            if (!c9486q4.m35423d(interfaceC9498rM35420a.mo34914c())) {
                throw new IllegalArgumentException(String.format("Attempting to assign undefined value %s", interfaceC9498rM35420a.mo34914c()));
            }
            InterfaceC9498r interfaceC9498rM35420a2 = c9486q4.m35420a((InterfaceC9498r) list.get(1));
            c9486q4.m35424e(interfaceC9498rM35420a.mo34914c(), interfaceC9498rM35420a2);
            return interfaceC9498rM35420a2;
        }
        if (iOrdinal == 14) {
            AbstractC9504r5.m35512b(zzbk.CONST.name(), 2, list);
            if (list.size() % 2 != 0) {
                throw new IllegalArgumentException(String.format("CONST requires an even number of arguments, found %s", Integer.valueOf(list.size())));
            }
            for (int i12 = 0; i12 < list.size() - 1; i12 += 2) {
                InterfaceC9498r interfaceC9498rM35420a3 = c9486q4.m35420a((InterfaceC9498r) list.get(i12));
                if (!(interfaceC9498rM35420a3 instanceof C9565v)) {
                    throw new IllegalArgumentException(String.format("Expected string for const name. got %s", interfaceC9498rM35420a3.getClass().getCanonicalName()));
                }
                c9486q4.m35426g(interfaceC9498rM35420a3.mo34914c(), c9486q4.m35420a((InterfaceC9498r) list.get(i12 + 1)));
            }
            return InterfaceC9498r.f29284U;
        }
        if (iOrdinal == 24) {
            AbstractC9504r5.m35512b(zzbk.EXPRESSION_LIST.name(), 1, list);
            InterfaceC9498r interfaceC9498rM35420a4 = InterfaceC9498r.f29284U;
            while (i11 < list.size()) {
                interfaceC9498rM35420a4 = c9486q4.m35420a((InterfaceC9498r) list.get(i11));
                if (interfaceC9498rM35420a4 instanceof C9329h) {
                    throw new IllegalStateException("ControlValue cannot be in an expression list");
                }
                i11++;
            }
            return interfaceC9498rM35420a4;
        }
        if (iOrdinal == 33) {
            AbstractC9504r5.m35511a(zzbk.GET.name(), 1, list);
            InterfaceC9498r interfaceC9498rM35420a5 = c9486q4.m35420a((InterfaceC9498r) list.get(0));
            if (interfaceC9498rM35420a5 instanceof C9565v) {
                return c9486q4.m35427h(interfaceC9498rM35420a5.mo34914c());
            }
            throw new IllegalArgumentException(String.format("Expected string for get var. got %s", interfaceC9498rM35420a5.getClass().getCanonicalName()));
        }
        if (iOrdinal == 49) {
            AbstractC9504r5.m35511a(zzbk.NULL.name(), 0, list);
            return InterfaceC9498r.f29285a0;
        }
        if (iOrdinal == 58) {
            AbstractC9504r5.m35511a(zzbk.SET_PROPERTY.name(), 3, list);
            InterfaceC9498r interfaceC9498rM35420a6 = c9486q4.m35420a((InterfaceC9498r) list.get(0));
            InterfaceC9498r interfaceC9498rM35420a7 = c9486q4.m35420a((InterfaceC9498r) list.get(1));
            InterfaceC9498r interfaceC9498rM35420a8 = c9486q4.m35420a((InterfaceC9498r) list.get(2));
            if (interfaceC9498rM35420a6 == InterfaceC9498r.f29284U || interfaceC9498rM35420a6 == InterfaceC9498r.f29285a0) {
                throw new IllegalStateException(String.format("Can't set property %s of %s", interfaceC9498rM35420a7.mo34914c(), interfaceC9498rM35420a6.mo34914c()));
            }
            if ((interfaceC9498rM35420a6 instanceof C9295f) && (interfaceC9498rM35420a7 instanceof C9362j)) {
                ((C9295f) interfaceC9498rM35420a6).m34927u(interfaceC9498rM35420a7.mo34915d().intValue(), interfaceC9498rM35420a8);
                return interfaceC9498rM35420a8;
            }
            if (!(interfaceC9498rM35420a6 instanceof InterfaceC9430n)) {
                return interfaceC9498rM35420a8;
            }
            ((InterfaceC9430n) interfaceC9498rM35420a6).mo34918i(interfaceC9498rM35420a7.mo34914c(), interfaceC9498rM35420a8);
            return interfaceC9498rM35420a8;
        }
        if (iOrdinal == 17) {
            if (list.isEmpty()) {
                return new C9295f();
            }
            C9295f c9295f = new C9295f();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                InterfaceC9498r interfaceC9498rM35420a9 = c9486q4.m35420a((InterfaceC9498r) it.next());
                if (interfaceC9498rM35420a9 instanceof C9329h) {
                    throw new IllegalStateException("Failed to evaluate array element");
                }
                c9295f.m34927u(i11, interfaceC9498rM35420a9);
                i11++;
            }
            return c9295f;
        }
        if (iOrdinal == 18) {
            if (list.isEmpty()) {
                return new C9447o();
            }
            if (list.size() % 2 != 0) {
                throw new IllegalArgumentException(String.format("CREATE_OBJECT requires an even number of arguments, found %s", Integer.valueOf(list.size())));
            }
            C9447o c9447o = new C9447o();
            while (i11 < list.size() - 1) {
                InterfaceC9498r interfaceC9498rM35420a10 = c9486q4.m35420a((InterfaceC9498r) list.get(i11));
                InterfaceC9498r interfaceC9498rM35420a11 = c9486q4.m35420a((InterfaceC9498r) list.get(i11 + 1));
                if ((interfaceC9498rM35420a10 instanceof C9329h) || (interfaceC9498rM35420a11 instanceof C9329h)) {
                    throw new IllegalStateException("Failed to evaluate map entry");
                }
                c9447o.mo34918i(interfaceC9498rM35420a10.mo34914c(), interfaceC9498rM35420a11);
                i11 += 2;
            }
            return c9447o;
        }
        if (iOrdinal == 35 || iOrdinal == 36) {
            AbstractC9504r5.m35511a(zzbk.GET_PROPERTY.name(), 2, list);
            InterfaceC9498r interfaceC9498rM35420a12 = c9486q4.m35420a((InterfaceC9498r) list.get(0));
            InterfaceC9498r interfaceC9498rM35420a13 = c9486q4.m35420a((InterfaceC9498r) list.get(1));
            if ((interfaceC9498rM35420a12 instanceof C9295f) && AbstractC9504r5.m35514d(interfaceC9498rM35420a13)) {
                return ((C9295f) interfaceC9498rM35420a12).m34926t(interfaceC9498rM35420a13.mo34915d().intValue());
            }
            if (interfaceC9498rM35420a12 instanceof InterfaceC9430n) {
                return ((InterfaceC9430n) interfaceC9498rM35420a12).mo34913b(interfaceC9498rM35420a13.mo34914c());
            }
            if (interfaceC9498rM35420a12 instanceof C9565v) {
                if ("length".equals(interfaceC9498rM35420a13.mo34914c())) {
                    return new C9362j(Double.valueOf(interfaceC9498rM35420a12.mo34914c().length()));
                }
                if (AbstractC9504r5.m35514d(interfaceC9498rM35420a13) && interfaceC9498rM35420a13.mo34915d().doubleValue() < interfaceC9498rM35420a12.mo34914c().length()) {
                    return new C9565v(String.valueOf(interfaceC9498rM35420a12.mo34914c().charAt(interfaceC9498rM35420a13.mo34915d().intValue())));
                }
            }
            return InterfaceC9498r.f29284U;
        }
        switch (iOrdinal) {
            case 62:
                AbstractC9504r5.m35511a(zzbk.TYPEOF.name(), 1, list);
                InterfaceC9498r interfaceC9498rM35420a14 = c9486q4.m35420a((InterfaceC9498r) list.get(0));
                if (interfaceC9498rM35420a14 instanceof C9581w) {
                    str2 = "undefined";
                } else if (interfaceC9498rM35420a14 instanceof C9312g) {
                    str2 = "boolean";
                } else if (interfaceC9498rM35420a14 instanceof C9362j) {
                    str2 = "number";
                } else if (interfaceC9498rM35420a14 instanceof C9565v) {
                    str2 = "string";
                } else if (interfaceC9498rM35420a14 instanceof C9481q) {
                    str2 = "function";
                } else {
                    if ((interfaceC9498rM35420a14 instanceof C9515s) || (interfaceC9498rM35420a14 instanceof C9329h)) {
                        throw new IllegalArgumentException(String.format("Unsupported value type %s in typeof", interfaceC9498rM35420a14));
                    }
                    str2 = "object";
                }
                return new C9565v(str2);
            case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
                AbstractC9504r5.m35511a(zzbk.UNDEFINED.name(), 0, list);
                return InterfaceC9498r.f29284U;
            case 64:
                AbstractC9504r5.m35512b(zzbk.VAR.name(), 1, list);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    InterfaceC9498r interfaceC9498rM35420a15 = c9486q4.m35420a((InterfaceC9498r) it2.next());
                    if (!(interfaceC9498rM35420a15 instanceof C9565v)) {
                        throw new IllegalArgumentException(String.format("Expected string for var name. got %s", interfaceC9498rM35420a15.getClass().getCanonicalName()));
                    }
                    c9486q4.m35425f(interfaceC9498rM35420a15.mo34914c(), InterfaceC9498r.f29284U);
                }
                return InterfaceC9498r.f29284U;
            default:
                return super.m36169b(str);
        }
    }
}
