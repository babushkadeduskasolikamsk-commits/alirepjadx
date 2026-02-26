package com.google.protobuf;

import com.google.protobuf.AbstractC12579v;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: com.google.protobuf.a1 */
/* loaded from: classes.dex */
public abstract class AbstractC12530a1 {

    /* renamed from: a */
    public static final Class f37534a = m45212A();

    /* renamed from: b */
    public static final AbstractC12542e1 f37535b = m45213B();

    /* renamed from: c */
    public static final AbstractC12542e1 f37536c = new C12548g1();

    /* renamed from: A */
    public static Class m45212A() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: B */
    public static AbstractC12542e1 m45213B() {
        try {
            Class clsM45214C = m45214C();
            if (clsM45214C == null) {
                return null;
            }
            return (AbstractC12542e1) clsM45214C.getConstructor(null).newInstance(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: C */
    public static Class m45214C() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: D */
    public static void m45215D(AbstractC12565o abstractC12565o, Object obj, Object obj2) {
        C12571r c12571rMo45585b = abstractC12565o.mo45585b(obj2);
        if (c12571rMo45585b.m45683j()) {
            return;
        }
        abstractC12565o.mo45586c(obj).m45687p(c12571rMo45585b);
    }

    /* renamed from: E */
    public static void m45216E(InterfaceC12547g0 interfaceC12547g0, Object obj, Object obj2, long j11) {
        AbstractC12554i1.m45510W(obj, j11, interfaceC12547g0.mo45407a(AbstractC12554i1.m45494G(obj, j11), AbstractC12554i1.m45494G(obj2, j11)));
    }

    /* renamed from: F */
    public static void m45217F(AbstractC12542e1 abstractC12542e1, Object obj, Object obj2) {
        abstractC12542e1.mo45372j(obj, abstractC12542e1.mo45370h(abstractC12542e1.mo45366d(obj), abstractC12542e1.mo45366d(obj2)));
    }

    /* renamed from: G */
    public static void m45218G(Class cls) {
        Class cls2;
        if (!GeneratedMessageLite.class.isAssignableFrom(cls) && (cls2 = f37534a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
    }

    /* renamed from: H */
    public static boolean m45219H(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: I */
    public static Object m45220I(Object obj, int i11, int i12, Object obj2, AbstractC12542e1 abstractC12542e1) {
        if (obj2 == null) {
            obj2 = abstractC12542e1.mo45365c(obj);
        }
        abstractC12542e1.mo45364b(obj2, i11, i12);
        return obj2;
    }

    /* renamed from: J */
    public static AbstractC12542e1 m45221J() {
        return f37535b;
    }

    /* renamed from: K */
    public static AbstractC12542e1 m45222K() {
        return f37536c;
    }

    /* renamed from: L */
    public static void m45223L(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo45153A(i11, list, z11);
    }

    /* renamed from: M */
    public static void m45224M(int i11, List list, Writer writer) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo45161I(i11, list);
    }

    /* renamed from: N */
    public static void m45225N(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo45159G(i11, list, z11);
    }

    /* renamed from: O */
    public static void m45226O(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo45181n(i11, list, z11);
    }

    /* renamed from: P */
    public static void m45227P(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo45177j(i11, list, z11);
    }

    /* renamed from: Q */
    public static void m45228Q(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo45192y(i11, list, z11);
    }

    /* renamed from: R */
    public static void m45229R(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo45168a(i11, list, z11);
    }

    /* renamed from: S */
    public static void m45230S(int i11, List list, Writer writer, InterfaceC12586y0 interfaceC12586y0) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo45165M(i11, list, interfaceC12586y0);
    }

    /* renamed from: T */
    public static void m45231T(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo45174g(i11, list, z11);
    }

    /* renamed from: U */
    public static void m45232U(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo45158F(i11, list, z11);
    }

    /* renamed from: V */
    public static void m45233V(int i11, List list, Writer writer, InterfaceC12586y0 interfaceC12586y0) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo45162J(i11, list, interfaceC12586y0);
    }

    /* renamed from: W */
    public static void m45234W(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo45193z(i11, list, z11);
    }

    /* renamed from: X */
    public static void m45235X(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo45184q(i11, list, z11);
    }

    /* renamed from: Y */
    public static void m45236Y(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo45156D(i11, list, z11);
    }

    /* renamed from: Z */
    public static void m45237Z(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo45179l(i11, list, z11);
    }

    /* renamed from: a */
    public static int m45238a(int i11, List list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z11 ? CodedOutputStream.m44946P(i11) + CodedOutputStream.m44931A(size) : size * CodedOutputStream.m44956e(i11, true);
    }

    /* renamed from: a0 */
    public static void m45239a0(int i11, List list, Writer writer) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo45171d(i11, list);
    }

    /* renamed from: b */
    public static int m45240b(List list) {
        return list.size();
    }

    /* renamed from: b0 */
    public static void m45241b0(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo45178k(i11, list, z11);
    }

    /* renamed from: c */
    public static int m45242c(int i11, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM44946P = size * CodedOutputStream.m44946P(i11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM44946P += CodedOutputStream.m44960i((ByteString) list.get(i12));
        }
        return iM44946P;
    }

    /* renamed from: c0 */
    public static void m45243c0(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo45185r(i11, list, z11);
    }

    /* renamed from: d */
    public static int m45244d(int i11, List list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM45245e = m45245e(list);
        return z11 ? CodedOutputStream.m44946P(i11) + CodedOutputStream.m44931A(iM45245e) : iM45245e + (size * CodedOutputStream.m44946P(i11));
    }

    /* renamed from: e */
    public static int m45245e(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C12577u)) {
            int iM44964m = 0;
            while (i11 < size) {
                iM44964m += CodedOutputStream.m44964m(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return iM44964m;
        }
        C12577u c12577u = (C12577u) list;
        int iM44964m2 = 0;
        while (i11 < size) {
            iM44964m2 += CodedOutputStream.m44964m(c12577u.getInt(i11));
            i11++;
        }
        return iM44964m2;
    }

    /* renamed from: f */
    public static int m45246f(int i11, List list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z11 ? CodedOutputStream.m44946P(i11) + CodedOutputStream.m44931A(size * 4) : size * CodedOutputStream.m44965n(i11, 0);
    }

    /* renamed from: g */
    public static int m45247g(List list) {
        return list.size() * 4;
    }

    /* renamed from: h */
    public static int m45248h(int i11, List list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z11 ? CodedOutputStream.m44946P(i11) + CodedOutputStream.m44931A(size * 8) : size * CodedOutputStream.m44967p(i11, 0L);
    }

    /* renamed from: i */
    public static int m45249i(List list) {
        return list.size() * 8;
    }

    /* renamed from: j */
    public static int m45250j(int i11, List list, InterfaceC12586y0 interfaceC12586y0) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM44971t = 0;
        for (int i12 = 0; i12 < size; i12++) {
            iM44971t += CodedOutputStream.m44971t(i11, (InterfaceC12560l0) list.get(i12), interfaceC12586y0);
        }
        return iM44971t;
    }

    /* renamed from: k */
    public static int m45251k(int i11, List list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM45252l = m45252l(list);
        return z11 ? CodedOutputStream.m44946P(i11) + CodedOutputStream.m44931A(iM45252l) : iM45252l + (size * CodedOutputStream.m44946P(i11));
    }

    /* renamed from: l */
    public static int m45252l(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C12577u)) {
            int iM44975x = 0;
            while (i11 < size) {
                iM44975x += CodedOutputStream.m44975x(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return iM44975x;
        }
        C12577u c12577u = (C12577u) list;
        int iM44975x2 = 0;
        while (i11 < size) {
            iM44975x2 += CodedOutputStream.m44975x(c12577u.getInt(i11));
            i11++;
        }
        return iM44975x2;
    }

    /* renamed from: m */
    public static int m45253m(int i11, List list, boolean z11) {
        if (list.size() == 0) {
            return 0;
        }
        int iM45254n = m45254n(list);
        return z11 ? CodedOutputStream.m44946P(i11) + CodedOutputStream.m44931A(iM45254n) : iM45254n + (list.size() * CodedOutputStream.m44946P(i11));
    }

    /* renamed from: n */
    public static int m45254n(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof AbstractC12538d0)) {
            int iM44977z = 0;
            while (i11 < size) {
                iM44977z += CodedOutputStream.m44977z(((Long) list.get(i11)).longValue());
                i11++;
            }
            return iM44977z;
        }
        AbstractC12538d0 abstractC12538d0 = (AbstractC12538d0) list;
        int iM44977z2 = 0;
        while (i11 < size) {
            iM44977z2 += CodedOutputStream.m44977z(abstractC12538d0.m45309f(i11));
            i11++;
        }
        return iM44977z2;
    }

    /* renamed from: o */
    public static int m45255o(int i11, Object obj, InterfaceC12586y0 interfaceC12586y0) {
        return CodedOutputStream.m44932B(i11, (InterfaceC12560l0) obj, interfaceC12586y0);
    }

    /* renamed from: p */
    public static int m45256p(int i11, List list, InterfaceC12586y0 interfaceC12586y0) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM44946P = CodedOutputStream.m44946P(i11) * size;
        for (int i12 = 0; i12 < size; i12++) {
            iM44946P += CodedOutputStream.m44934D((InterfaceC12560l0) list.get(i12), interfaceC12586y0);
        }
        return iM44946P;
    }

    /* renamed from: q */
    public static int m45257q(int i11, List list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM45258r = m45258r(list);
        return z11 ? CodedOutputStream.m44946P(i11) + CodedOutputStream.m44931A(iM45258r) : iM45258r + (size * CodedOutputStream.m44946P(i11));
    }

    /* renamed from: r */
    public static int m45258r(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C12577u)) {
            int iM44941K = 0;
            while (i11 < size) {
                iM44941K += CodedOutputStream.m44941K(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return iM44941K;
        }
        C12577u c12577u = (C12577u) list;
        int iM44941K2 = 0;
        while (i11 < size) {
            iM44941K2 += CodedOutputStream.m44941K(c12577u.getInt(i11));
            i11++;
        }
        return iM44941K2;
    }

    /* renamed from: s */
    public static int m45259s(int i11, List list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM45260t = m45260t(list);
        return z11 ? CodedOutputStream.m44946P(i11) + CodedOutputStream.m44931A(iM45260t) : iM45260t + (size * CodedOutputStream.m44946P(i11));
    }

    /* renamed from: t */
    public static int m45260t(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof AbstractC12538d0)) {
            int iM44943M = 0;
            while (i11 < size) {
                iM44943M += CodedOutputStream.m44943M(((Long) list.get(i11)).longValue());
                i11++;
            }
            return iM44943M;
        }
        AbstractC12538d0 abstractC12538d0 = (AbstractC12538d0) list;
        int iM44943M2 = 0;
        while (i11 < size) {
            iM44943M2 += CodedOutputStream.m44943M(abstractC12538d0.m45309f(i11));
            i11++;
        }
        return iM44943M2;
    }

    /* renamed from: u */
    public static int m45261u(int i11, List list) {
        int size = list.size();
        int i12 = 0;
        if (size == 0) {
            return 0;
        }
        int iM44946P = CodedOutputStream.m44946P(i11) * size;
        if (!(list instanceof InterfaceC12532b0)) {
            while (i12 < size) {
                Object obj = list.get(i12);
                iM44946P += obj instanceof ByteString ? CodedOutputStream.m44960i((ByteString) obj) : CodedOutputStream.m44945O((String) obj);
                i12++;
            }
            return iM44946P;
        }
        InterfaceC12532b0 interfaceC12532b0 = (InterfaceC12532b0) list;
        while (i12 < size) {
            Object objMo45210m = interfaceC12532b0.mo45210m(i12);
            iM44946P += objMo45210m instanceof ByteString ? CodedOutputStream.m44960i((ByteString) objMo45210m) : CodedOutputStream.m44945O((String) objMo45210m);
            i12++;
        }
        return iM44946P;
    }

    /* renamed from: v */
    public static int m45262v(int i11, List list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM45263w = m45263w(list);
        return z11 ? CodedOutputStream.m44946P(i11) + CodedOutputStream.m44931A(iM45263w) : iM45263w + (size * CodedOutputStream.m44946P(i11));
    }

    /* renamed from: w */
    public static int m45263w(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C12577u)) {
            int iM44948R = 0;
            while (i11 < size) {
                iM44948R += CodedOutputStream.m44948R(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return iM44948R;
        }
        C12577u c12577u = (C12577u) list;
        int iM44948R2 = 0;
        while (i11 < size) {
            iM44948R2 += CodedOutputStream.m44948R(c12577u.getInt(i11));
            i11++;
        }
        return iM44948R2;
    }

    /* renamed from: x */
    public static int m45264x(int i11, List list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM45265y = m45265y(list);
        return z11 ? CodedOutputStream.m44946P(i11) + CodedOutputStream.m44931A(iM45265y) : iM45265y + (size * CodedOutputStream.m44946P(i11));
    }

    /* renamed from: y */
    public static int m45265y(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof AbstractC12538d0)) {
            int iM44950T = 0;
            while (i11 < size) {
                iM44950T += CodedOutputStream.m44950T(((Long) list.get(i11)).longValue());
                i11++;
            }
            return iM44950T;
        }
        AbstractC12538d0 abstractC12538d0 = (AbstractC12538d0) list;
        int iM44950T2 = 0;
        while (i11 < size) {
            iM44950T2 += CodedOutputStream.m44950T(abstractC12538d0.m45309f(i11));
            i11++;
        }
        return iM44950T2;
    }

    /* renamed from: z */
    public static Object m45266z(Object obj, int i11, List list, AbstractC12579v.c cVar, Object obj2, AbstractC12542e1 abstractC12542e1) {
        if (cVar == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!cVar.mo40530a(iIntValue)) {
                    obj2 = m45220I(obj, i11, iIntValue, obj2, abstractC12542e1);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            Integer num = (Integer) list.get(i13);
            int iIntValue2 = num.intValue();
            if (cVar.mo40530a(iIntValue2)) {
                if (i13 != i12) {
                    list.set(i12, num);
                }
                i12++;
            } else {
                obj2 = m45220I(obj, i11, iIntValue2, obj2, abstractC12542e1);
            }
        }
        if (i12 != size) {
            list.subList(i12, size).clear();
        }
        return obj2;
    }
}
