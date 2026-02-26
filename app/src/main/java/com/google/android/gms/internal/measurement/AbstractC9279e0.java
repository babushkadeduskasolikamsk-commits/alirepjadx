package com.google.android.gms.internal.measurement;

import com.adjust.sdk.Constants;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.e0 */
/* loaded from: classes5.dex */
public abstract class AbstractC9279e0 {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static InterfaceC9498r m34874a(String str, C9295f c9295f, C9486q4 c9486q4, List list) {
        double dM34924r;
        Double dValueOf = Double.valueOf(-1.0d);
        String strMo34914c = ",";
        double dM34924r2 = 0.0d;
        AbstractC9379k abstractC9379k = null;
        int i11 = 0;
        switch (str.hashCode()) {
            case -1776922004:
                if (str.equals("toString")) {
                    AbstractC9504r5.m35511a("toString", 0, list);
                    return new C9565v(c9295f.m34932z(","));
                }
                throw new IllegalArgumentException("Command not supported");
            case -1354795244:
                if (str.equals("concat")) {
                    C9295f c9295f2 = (C9295f) c9295f.mo34919k();
                    if (!list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            InterfaceC9498r interfaceC9498rM35420a = c9486q4.m35420a((InterfaceC9498r) it.next());
                            if (interfaceC9498rM35420a instanceof C9329h) {
                                throw new IllegalStateException("Failed evaluation of arguments");
                            }
                            int iM34924r = c9295f2.m34924r();
                            if (interfaceC9498rM35420a instanceof C9295f) {
                                C9295f c9295f3 = (C9295f) interfaceC9498rM35420a;
                                Iterator itM34923q = c9295f3.m34923q();
                                while (itM34923q.hasNext()) {
                                    Integer num = (Integer) itM34923q.next();
                                    c9295f2.m34927u(num.intValue() + iM34924r, c9295f3.m34926t(num.intValue()));
                                }
                            } else {
                                c9295f2.m34927u(iM34924r, interfaceC9498rM35420a);
                            }
                        }
                    }
                    return c9295f2;
                }
                throw new IllegalArgumentException("Command not supported");
            case -1274492040:
                if (str.equals("filter")) {
                    AbstractC9504r5.m35511a("filter", 1, list);
                    InterfaceC9498r interfaceC9498rM35420a2 = c9486q4.m35420a((InterfaceC9498r) list.get(0));
                    if (!(interfaceC9498rM35420a2 instanceof C9481q)) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (c9295f.m34925s() == 0) {
                        return new C9295f();
                    }
                    C9295f c9295f4 = (C9295f) c9295f.mo34919k();
                    C9295f c9295fM34876c = m34876c(c9295f, c9486q4, (C9481q) interfaceC9498rM35420a2, null, Boolean.TRUE);
                    C9295f c9295f5 = new C9295f();
                    Iterator itM34923q2 = c9295fM34876c.m34923q();
                    while (itM34923q2.hasNext()) {
                        c9295f5.m34927u(c9295f5.m34924r(), c9295f4.m34926t(((Integer) itM34923q2.next()).intValue()));
                    }
                    return c9295f5;
                }
                throw new IllegalArgumentException("Command not supported");
            case -934873754:
                if (str.equals("reduce")) {
                    return m34875b(c9295f, c9486q4, list, true);
                }
                throw new IllegalArgumentException("Command not supported");
            case -895859076:
                if (str.equals("splice")) {
                    if (list.isEmpty()) {
                        return new C9295f();
                    }
                    int iM35519i = (int) AbstractC9504r5.m35519i(c9486q4.m35420a((InterfaceC9498r) list.get(0)).mo34915d().doubleValue());
                    if (iM35519i < 0) {
                        iM35519i = Math.max(0, iM35519i + c9295f.m34924r());
                    } else if (iM35519i > c9295f.m34924r()) {
                        iM35519i = c9295f.m34924r();
                    }
                    int iM34924r2 = c9295f.m34924r();
                    C9295f c9295f6 = new C9295f();
                    if (list.size() > 1) {
                        int iMax = Math.max(0, (int) AbstractC9504r5.m35519i(c9486q4.m35420a((InterfaceC9498r) list.get(1)).mo34915d().doubleValue()));
                        if (iMax > 0) {
                            for (int i12 = iM35519i; i12 < Math.min(iM34924r2, iM35519i + iMax); i12++) {
                                c9295f6.m34927u(c9295f6.m34924r(), c9295f.m34926t(iM35519i));
                                c9295f.m34931y(iM35519i);
                            }
                        }
                        if (list.size() > 2) {
                            for (int i13 = 2; i13 < list.size(); i13++) {
                                InterfaceC9498r interfaceC9498rM35420a3 = c9486q4.m35420a((InterfaceC9498r) list.get(i13));
                                if (interfaceC9498rM35420a3 instanceof C9329h) {
                                    throw new IllegalArgumentException("Failed to parse elements to add");
                                }
                                c9295f.m34930x((iM35519i + i13) - 2, interfaceC9498rM35420a3);
                            }
                        }
                    } else {
                        while (iM35519i < iM34924r2) {
                            c9295f6.m34927u(c9295f6.m34924r(), c9295f.m34926t(iM35519i));
                            c9295f.m34927u(iM35519i, null);
                            iM35519i++;
                        }
                    }
                    return c9295f6;
                }
                throw new IllegalArgumentException("Command not supported");
            case -678635926:
                if (str.equals("forEach")) {
                    AbstractC9504r5.m35511a("forEach", 1, list);
                    InterfaceC9498r interfaceC9498rM35420a4 = c9486q4.m35420a((InterfaceC9498r) list.get(0));
                    if (!(interfaceC9498rM35420a4 instanceof C9481q)) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (c9295f.m34925s() == 0) {
                        return InterfaceC9498r.f29284U;
                    }
                    m34876c(c9295f, c9486q4, (C9481q) interfaceC9498rM35420a4, null, null);
                    return InterfaceC9498r.f29284U;
                }
                throw new IllegalArgumentException("Command not supported");
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    AbstractC9504r5.m35513c("lastIndexOf", 2, list);
                    InterfaceC9498r interfaceC9498rM35420a5 = InterfaceC9498r.f29284U;
                    if (!list.isEmpty()) {
                        interfaceC9498rM35420a5 = c9486q4.m35420a((InterfaceC9498r) list.get(0));
                    }
                    int iM34924r3 = c9295f.m34924r() - 1;
                    if (list.size() > 1) {
                        InterfaceC9498r interfaceC9498rM35420a6 = c9486q4.m35420a((InterfaceC9498r) list.get(1));
                        dM34924r = Double.isNaN(interfaceC9498rM35420a6.mo34915d().doubleValue()) ? c9295f.m34924r() - 1 : AbstractC9504r5.m35519i(interfaceC9498rM35420a6.mo34915d().doubleValue());
                        if (dM34924r < 0.0d) {
                            dM34924r += c9295f.m34924r();
                        }
                    } else {
                        dM34924r = iM34924r3;
                    }
                    if (dM34924r < 0.0d) {
                        return new C9362j(dValueOf);
                    }
                    for (int iMin = (int) Math.min(c9295f.m34924r(), dM34924r); iMin >= 0; iMin--) {
                        if (c9295f.m34928v(iMin) && AbstractC9504r5.m35516f(c9295f.m34926t(iMin), interfaceC9498rM35420a5)) {
                            return new C9362j(Double.valueOf(iMin));
                        }
                    }
                    return new C9362j(dValueOf);
                }
                throw new IllegalArgumentException("Command not supported");
            case -277637751:
                if (str.equals("unshift")) {
                    if (!list.isEmpty()) {
                        C9295f c9295f7 = new C9295f();
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            InterfaceC9498r interfaceC9498rM35420a7 = c9486q4.m35420a((InterfaceC9498r) it2.next());
                            if (interfaceC9498rM35420a7 instanceof C9329h) {
                                throw new IllegalStateException("Argument evaluation failed");
                            }
                            c9295f7.m34927u(c9295f7.m34924r(), interfaceC9498rM35420a7);
                        }
                        int iM34924r4 = c9295f7.m34924r();
                        Iterator itM34923q3 = c9295f.m34923q();
                        while (itM34923q3.hasNext()) {
                            Integer num2 = (Integer) itM34923q3.next();
                            c9295f7.m34927u(num2.intValue() + iM34924r4, c9295f.m34926t(num2.intValue()));
                        }
                        c9295f.m34929w();
                        Iterator itM34923q4 = c9295f7.m34923q();
                        while (itM34923q4.hasNext()) {
                            Integer num3 = (Integer) itM34923q4.next();
                            c9295f.m34927u(num3.intValue(), c9295f7.m34926t(num3.intValue()));
                        }
                    }
                    return new C9362j(Double.valueOf(c9295f.m34924r()));
                }
                throw new IllegalArgumentException("Command not supported");
            case 107868:
                if (str.equals("map")) {
                    AbstractC9504r5.m35511a("map", 1, list);
                    InterfaceC9498r interfaceC9498rM35420a8 = c9486q4.m35420a((InterfaceC9498r) list.get(0));
                    if (interfaceC9498rM35420a8 instanceof C9481q) {
                        return c9295f.m34924r() == 0 ? new C9295f() : m34876c(c9295f, c9486q4, (C9481q) interfaceC9498rM35420a8, null, null);
                    }
                    throw new IllegalArgumentException("Callback should be a method");
                }
                throw new IllegalArgumentException("Command not supported");
            case 111185:
                if (str.equals("pop")) {
                    AbstractC9504r5.m35511a("pop", 0, list);
                    int iM34924r5 = c9295f.m34924r();
                    if (iM34924r5 == 0) {
                        return InterfaceC9498r.f29284U;
                    }
                    int i14 = iM34924r5 - 1;
                    InterfaceC9498r interfaceC9498rM34926t = c9295f.m34926t(i14);
                    c9295f.m34931y(i14);
                    return interfaceC9498rM34926t;
                }
                throw new IllegalArgumentException("Command not supported");
            case 3267882:
                if (str.equals("join")) {
                    AbstractC9504r5.m35513c("join", 1, list);
                    if (c9295f.m34924r() == 0) {
                        return InterfaceC9498r.f29291h0;
                    }
                    if (!list.isEmpty()) {
                        InterfaceC9498r interfaceC9498rM35420a9 = c9486q4.m35420a((InterfaceC9498r) list.get(0));
                        strMo34914c = ((interfaceC9498rM35420a9 instanceof C9464p) || (interfaceC9498rM35420a9 instanceof C9581w)) ? "" : interfaceC9498rM35420a9.mo34914c();
                    }
                    return new C9565v(c9295f.m34932z(strMo34914c));
                }
                throw new IllegalArgumentException("Command not supported");
            case 3452698:
                if (str.equals(Constants.PUSH)) {
                    if (!list.isEmpty()) {
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            c9295f.m34927u(c9295f.m34924r(), c9486q4.m35420a((InterfaceC9498r) it3.next()));
                        }
                    }
                    return new C9362j(Double.valueOf(c9295f.m34924r()));
                }
                throw new IllegalArgumentException("Command not supported");
            case 3536116:
                if (str.equals("some")) {
                    AbstractC9504r5.m35511a("some", 1, list);
                    InterfaceC9498r interfaceC9498rM35420a10 = c9486q4.m35420a((InterfaceC9498r) list.get(0));
                    if (!(interfaceC9498rM35420a10 instanceof AbstractC9379k)) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (c9295f.m34924r() == 0) {
                        return InterfaceC9498r.f29290g0;
                    }
                    AbstractC9379k abstractC9379k2 = (AbstractC9379k) interfaceC9498rM35420a10;
                    Iterator itM34923q5 = c9295f.m34923q();
                    while (itM34923q5.hasNext()) {
                        int iIntValue = ((Integer) itM34923q5.next()).intValue();
                        if (c9295f.m34928v(iIntValue) && abstractC9379k2.mo34726a(c9486q4, Arrays.asList(c9295f.m34926t(iIntValue), new C9362j(Double.valueOf(iIntValue)), c9295f)).mo34916e().booleanValue()) {
                            return InterfaceC9498r.f29289f0;
                        }
                    }
                    return InterfaceC9498r.f29290g0;
                }
                throw new IllegalArgumentException("Command not supported");
            case 3536286:
                if (str.equals("sort")) {
                    AbstractC9504r5.m35513c("sort", 1, list);
                    if (c9295f.m34924r() >= 2) {
                        List listM34922p = c9295f.m34922p();
                        if (!list.isEmpty()) {
                            InterfaceC9498r interfaceC9498rM35420a11 = c9486q4.m35420a((InterfaceC9498r) list.get(0));
                            if (!(interfaceC9498rM35420a11 instanceof AbstractC9379k)) {
                                throw new IllegalArgumentException("Comparator should be a method");
                            }
                            abstractC9379k = (AbstractC9379k) interfaceC9498rM35420a11;
                        }
                        Collections.sort(listM34922p, new C9245c0(abstractC9379k, c9486q4));
                        c9295f.m34929w();
                        Iterator it4 = listM34922p.iterator();
                        while (it4.hasNext()) {
                            c9295f.m34927u(i11, (InterfaceC9498r) it4.next());
                            i11++;
                        }
                    }
                    return c9295f;
                }
                throw new IllegalArgumentException("Command not supported");
            case 96891675:
                if (str.equals("every")) {
                    AbstractC9504r5.m35511a("every", 1, list);
                    InterfaceC9498r interfaceC9498rM35420a12 = c9486q4.m35420a((InterfaceC9498r) list.get(0));
                    if (!(interfaceC9498rM35420a12 instanceof C9481q)) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (c9295f.m34924r() != 0 && m34876c(c9295f, c9486q4, (C9481q) interfaceC9498rM35420a12, Boolean.FALSE, Boolean.TRUE).m34924r() != c9295f.m34924r()) {
                        return InterfaceC9498r.f29290g0;
                    }
                    return InterfaceC9498r.f29289f0;
                }
                throw new IllegalArgumentException("Command not supported");
            case 109407362:
                if (str.equals("shift")) {
                    AbstractC9504r5.m35511a("shift", 0, list);
                    if (c9295f.m34924r() == 0) {
                        return InterfaceC9498r.f29284U;
                    }
                    InterfaceC9498r interfaceC9498rM34926t2 = c9295f.m34926t(0);
                    c9295f.m34931y(0);
                    return interfaceC9498rM34926t2;
                }
                throw new IllegalArgumentException("Command not supported");
            case 109526418:
                if (str.equals("slice")) {
                    AbstractC9504r5.m35513c("slice", 2, list);
                    if (list.isEmpty()) {
                        return c9295f.mo34919k();
                    }
                    double dM34924r3 = c9295f.m34924r();
                    double dM35519i = AbstractC9504r5.m35519i(c9486q4.m35420a((InterfaceC9498r) list.get(0)).mo34915d().doubleValue());
                    double dMax = dM35519i < 0.0d ? Math.max(dM35519i + dM34924r3, 0.0d) : Math.min(dM35519i, dM34924r3);
                    if (list.size() == 2) {
                        double dM35519i2 = AbstractC9504r5.m35519i(c9486q4.m35420a((InterfaceC9498r) list.get(1)).mo34915d().doubleValue());
                        dM34924r3 = dM35519i2 < 0.0d ? Math.max(dM34924r3 + dM35519i2, 0.0d) : Math.min(dM34924r3, dM35519i2);
                    }
                    C9295f c9295f8 = new C9295f();
                    for (int i15 = (int) dMax; i15 < dM34924r3; i15++) {
                        c9295f8.m34927u(c9295f8.m34924r(), c9295f.m34926t(i15));
                    }
                    return c9295f8;
                }
                throw new IllegalArgumentException("Command not supported");
            case 965561430:
                if (str.equals("reduceRight")) {
                    return m34875b(c9295f, c9486q4, list, false);
                }
                throw new IllegalArgumentException("Command not supported");
            case 1099846370:
                if (str.equals("reverse")) {
                    AbstractC9504r5.m35511a("reverse", 0, list);
                    int iM34924r6 = c9295f.m34924r();
                    if (iM34924r6 != 0) {
                        while (i11 < iM34924r6 / 2) {
                            if (c9295f.m34928v(i11)) {
                                InterfaceC9498r interfaceC9498rM34926t3 = c9295f.m34926t(i11);
                                c9295f.m34927u(i11, null);
                                int i16 = (iM34924r6 - 1) - i11;
                                if (c9295f.m34928v(i16)) {
                                    c9295f.m34927u(i11, c9295f.m34926t(i16));
                                }
                                c9295f.m34927u(i16, interfaceC9498rM34926t3);
                            }
                            i11++;
                        }
                    }
                    return c9295f;
                }
                throw new IllegalArgumentException("Command not supported");
            case 1943291465:
                if (str.equals("indexOf")) {
                    AbstractC9504r5.m35513c("indexOf", 2, list);
                    InterfaceC9498r interfaceC9498rM35420a13 = InterfaceC9498r.f29284U;
                    if (!list.isEmpty()) {
                        interfaceC9498rM35420a13 = c9486q4.m35420a((InterfaceC9498r) list.get(0));
                    }
                    if (list.size() > 1) {
                        double dM35519i3 = AbstractC9504r5.m35519i(c9486q4.m35420a((InterfaceC9498r) list.get(1)).mo34915d().doubleValue());
                        if (dM35519i3 >= c9295f.m34924r()) {
                            return new C9362j(dValueOf);
                        }
                        dM34924r2 = dM35519i3 < 0.0d ? c9295f.m34924r() + dM35519i3 : dM35519i3;
                    }
                    Iterator itM34923q6 = c9295f.m34923q();
                    while (itM34923q6.hasNext()) {
                        int iIntValue2 = ((Integer) itM34923q6.next()).intValue();
                        double d11 = iIntValue2;
                        if (d11 >= dM34924r2 && AbstractC9504r5.m35516f(c9295f.m34926t(iIntValue2), interfaceC9498rM35420a13)) {
                            return new C9362j(Double.valueOf(d11));
                        }
                    }
                    return new C9362j(dValueOf);
                }
                throw new IllegalArgumentException("Command not supported");
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    /* renamed from: b */
    public static InterfaceC9498r m34875b(C9295f c9295f, C9486q4 c9486q4, List list, boolean z11) {
        InterfaceC9498r interfaceC9498rMo34726a;
        AbstractC9504r5.m35512b("reduce", 1, list);
        AbstractC9504r5.m35513c("reduce", 2, list);
        InterfaceC9498r interfaceC9498rM35420a = c9486q4.m35420a((InterfaceC9498r) list.get(0));
        if (!(interfaceC9498rM35420a instanceof AbstractC9379k)) {
            throw new IllegalArgumentException("Callback should be a method");
        }
        if (list.size() == 2) {
            interfaceC9498rMo34726a = c9486q4.m35420a((InterfaceC9498r) list.get(1));
            if (interfaceC9498rMo34726a instanceof C9329h) {
                throw new IllegalArgumentException("Failed to parse initial value");
            }
        } else {
            if (c9295f.m34924r() == 0) {
                throw new IllegalStateException("Empty array with no initial value error");
            }
            interfaceC9498rMo34726a = null;
        }
        AbstractC9379k abstractC9379k = (AbstractC9379k) interfaceC9498rM35420a;
        int iM34924r = c9295f.m34924r();
        int i11 = z11 ? 0 : iM34924r - 1;
        int i12 = z11 ? iM34924r - 1 : 0;
        int i13 = true == z11 ? 1 : -1;
        if (interfaceC9498rMo34726a == null) {
            interfaceC9498rMo34726a = c9295f.m34926t(i11);
            i11 += i13;
        }
        while ((i12 - i11) * i13 >= 0) {
            if (c9295f.m34928v(i11)) {
                interfaceC9498rMo34726a = abstractC9379k.mo34726a(c9486q4, Arrays.asList(interfaceC9498rMo34726a, c9295f.m34926t(i11), new C9362j(Double.valueOf(i11)), c9295f));
                if (interfaceC9498rMo34726a instanceof C9329h) {
                    throw new IllegalStateException("Reduce operation failed");
                }
                i11 += i13;
            } else {
                i11 += i13;
            }
        }
        return interfaceC9498rMo34726a;
    }

    /* renamed from: c */
    public static C9295f m34876c(C9295f c9295f, C9486q4 c9486q4, AbstractC9379k abstractC9379k, Boolean bool, Boolean bool2) {
        C9295f c9295f2 = new C9295f();
        Iterator itM34923q = c9295f.m34923q();
        while (itM34923q.hasNext()) {
            int iIntValue = ((Integer) itM34923q.next()).intValue();
            if (c9295f.m34928v(iIntValue)) {
                InterfaceC9498r interfaceC9498rMo34726a = abstractC9379k.mo34726a(c9486q4, Arrays.asList(c9295f.m34926t(iIntValue), new C9362j(Double.valueOf(iIntValue)), c9295f));
                if (interfaceC9498rMo34726a.mo34916e().equals(bool)) {
                    break;
                }
                if (bool2 == null || interfaceC9498rMo34726a.mo34916e().equals(bool2)) {
                    c9295f2.m34927u(iIntValue, interfaceC9498rMo34726a);
                }
            }
        }
        return c9295f2;
    }
}
