package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.AbstractC11909w;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: com.google.crypto.tink.shaded.protobuf.z0 */
/* loaded from: classes.dex */
public abstract class AbstractC11916z0 {

    /* renamed from: a */
    public static final Class f36032a = m42850A();

    /* renamed from: b */
    public static final AbstractC11866c1 f36033b = m42851B(false);

    /* renamed from: c */
    public static final AbstractC11866c1 f36034c = m42851B(true);

    /* renamed from: d */
    public static final AbstractC11866c1 f36035d = new C11872e1();

    /* renamed from: A */
    public static Class m42850A() {
        try {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: B */
    public static AbstractC11866c1 m42851B(boolean z11) {
        try {
            Class clsM42852C = m42852C();
            if (clsM42852C == null) {
                return null;
            }
            return (AbstractC11866c1) clsM42852C.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z11));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: C */
    public static Class m42852C() {
        try {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: D */
    public static void m42853D(AbstractC11895p abstractC11895p, Object obj, Object obj2) {
        AbstractC11901s abstractC11901sMo42795c = abstractC11895p.mo42795c(obj2);
        if (abstractC11901sMo42795c.m42812d()) {
            return;
        }
        abstractC11895p.mo42796d(obj).m42816h(abstractC11901sMo42795c);
    }

    /* renamed from: E */
    public static void m42854E(InterfaceC11871e0 interfaceC11871e0, Object obj, Object obj2, long j11) {
        AbstractC11878g1.m42494W(obj, j11, interfaceC11871e0.mo42425a(AbstractC11878g1.m42478G(obj, j11), AbstractC11878g1.m42478G(obj2, j11)));
    }

    /* renamed from: F */
    public static void m42855F(AbstractC11866c1 abstractC11866c1, Object obj, Object obj2) {
        abstractC11866c1.mo42360p(obj, abstractC11866c1.mo42355k(abstractC11866c1.mo42351g(obj), abstractC11866c1.mo42351g(obj2)));
    }

    /* renamed from: G */
    public static AbstractC11866c1 m42856G() {
        return f36033b;
    }

    /* renamed from: H */
    public static AbstractC11866c1 m42857H() {
        return f36034c;
    }

    /* renamed from: I */
    public static void m42858I(Class cls) {
        Class cls2;
        if (!GeneratedMessageLite.class.isAssignableFrom(cls) && (cls2 = f36032a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
    }

    /* renamed from: J */
    public static boolean m42859J(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: K */
    public static Object m42860K(int i11, int i12, Object obj, AbstractC11866c1 abstractC11866c1) {
        if (obj == null) {
            obj = abstractC11866c1.mo42358n();
        }
        abstractC11866c1.mo42349e(obj, i11, i12);
        return obj;
    }

    /* renamed from: L */
    public static AbstractC11866c1 m42861L() {
        return f36035d;
    }

    /* renamed from: M */
    public static void m42862M(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo42270A(i11, list, z11);
    }

    /* renamed from: N */
    public static void m42863N(int i11, List list, Writer writer) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo42278I(i11, list);
    }

    /* renamed from: O */
    public static void m42864O(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo42276G(i11, list, z11);
    }

    /* renamed from: P */
    public static void m42865P(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo42298n(i11, list, z11);
    }

    /* renamed from: Q */
    public static void m42866Q(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo42294j(i11, list, z11);
    }

    /* renamed from: R */
    public static void m42867R(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo42309y(i11, list, z11);
    }

    /* renamed from: S */
    public static void m42868S(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo42285a(i11, list, z11);
    }

    /* renamed from: T */
    public static void m42869T(int i11, List list, Writer writer, InterfaceC11912x0 interfaceC11912x0) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo42284O(i11, list, interfaceC11912x0);
    }

    /* renamed from: U */
    public static void m42870U(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo42291g(i11, list, z11);
    }

    /* renamed from: V */
    public static void m42871V(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo42275F(i11, list, z11);
    }

    /* renamed from: W */
    public static void m42872W(int i11, List list, Writer writer, InterfaceC11912x0 interfaceC11912x0) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo42281L(i11, list, interfaceC11912x0);
    }

    /* renamed from: X */
    public static void m42873X(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo42310z(i11, list, z11);
    }

    /* renamed from: Y */
    public static void m42874Y(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo42301q(i11, list, z11);
    }

    /* renamed from: Z */
    public static void m42875Z(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo42273D(i11, list, z11);
    }

    /* renamed from: a */
    public static int m42876a(int i11, List list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z11 ? CodedOutputStream.m42071M(i11) + CodedOutputStream.m42101y(size) : size * CodedOutputStream.m42081e(i11, true);
    }

    /* renamed from: a0 */
    public static void m42877a0(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo42296l(i11, list, z11);
    }

    /* renamed from: b */
    public static int m42878b(List list) {
        return list.size();
    }

    /* renamed from: b0 */
    public static void m42879b0(int i11, List list, Writer writer) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo42288d(i11, list);
    }

    /* renamed from: c */
    public static int m42880c(int i11, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM42071M = size * CodedOutputStream.m42071M(i11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM42071M += CodedOutputStream.m42084h((ByteString) list.get(i12));
        }
        return iM42071M;
    }

    /* renamed from: c0 */
    public static void m42881c0(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo42295k(i11, list, z11);
    }

    /* renamed from: d */
    public static int m42882d(int i11, List list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM42884e = m42884e(list);
        return z11 ? CodedOutputStream.m42071M(i11) + CodedOutputStream.m42101y(iM42884e) : iM42884e + (size * CodedOutputStream.m42071M(i11));
    }

    /* renamed from: d0 */
    public static void m42883d0(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo42302r(i11, list, z11);
    }

    /* renamed from: e */
    public static int m42884e(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof AbstractC11907v)) {
            int iM42088l = 0;
            while (i11 < size) {
                iM42088l += CodedOutputStream.m42088l(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return iM42088l;
        }
        AbstractC11907v abstractC11907v = (AbstractC11907v) list;
        int iM42088l2 = 0;
        while (i11 < size) {
            iM42088l2 += CodedOutputStream.m42088l(abstractC11907v.getInt(i11));
            i11++;
        }
        return iM42088l2;
    }

    /* renamed from: f */
    public static int m42885f(int i11, List list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z11 ? CodedOutputStream.m42071M(i11) + CodedOutputStream.m42101y(size * 4) : size * CodedOutputStream.m42089m(i11, 0);
    }

    /* renamed from: g */
    public static int m42886g(List list) {
        return list.size() * 4;
    }

    /* renamed from: h */
    public static int m42887h(int i11, List list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z11 ? CodedOutputStream.m42071M(i11) + CodedOutputStream.m42101y(size * 8) : size * CodedOutputStream.m42091o(i11, 0L);
    }

    /* renamed from: i */
    public static int m42888i(List list) {
        return list.size() * 8;
    }

    /* renamed from: j */
    public static int m42889j(int i11, List list, InterfaceC11912x0 interfaceC11912x0) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM42095s = 0;
        for (int i12 = 0; i12 < size; i12++) {
            iM42095s += CodedOutputStream.m42095s(i11, (InterfaceC11884j0) list.get(i12), interfaceC11912x0);
        }
        return iM42095s;
    }

    /* renamed from: k */
    public static int m42890k(int i11, List list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM42891l = m42891l(list);
        return z11 ? CodedOutputStream.m42071M(i11) + CodedOutputStream.m42101y(iM42891l) : iM42891l + (size * CodedOutputStream.m42071M(i11));
    }

    /* renamed from: l */
    public static int m42891l(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof AbstractC11907v)) {
            int iM42098v = 0;
            while (i11 < size) {
                iM42098v += CodedOutputStream.m42098v(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return iM42098v;
        }
        AbstractC11907v abstractC11907v = (AbstractC11907v) list;
        int iM42098v2 = 0;
        while (i11 < size) {
            iM42098v2 += CodedOutputStream.m42098v(abstractC11907v.getInt(i11));
            i11++;
        }
        return iM42098v2;
    }

    /* renamed from: m */
    public static int m42892m(int i11, List list, boolean z11) {
        if (list.size() == 0) {
            return 0;
        }
        int iM42893n = m42893n(list);
        return z11 ? CodedOutputStream.m42071M(i11) + CodedOutputStream.m42101y(iM42893n) : iM42893n + (list.size() * CodedOutputStream.m42071M(i11));
    }

    /* renamed from: n */
    public static int m42893n(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof AbstractC11862b0)) {
            int iM42100x = 0;
            while (i11 < size) {
                iM42100x += CodedOutputStream.m42100x(((Long) list.get(i11)).longValue());
                i11++;
            }
            return iM42100x;
        }
        AbstractC11862b0 abstractC11862b0 = (AbstractC11862b0) list;
        int iM42100x2 = 0;
        while (i11 < size) {
            iM42100x2 += CodedOutputStream.m42100x(abstractC11862b0.m42330f(i11));
            i11++;
        }
        return iM42100x2;
    }

    /* renamed from: o */
    public static int m42894o(int i11, Object obj, InterfaceC11912x0 interfaceC11912x0) {
        return CodedOutputStream.m42102z(i11, (InterfaceC11884j0) obj, interfaceC11912x0);
    }

    /* renamed from: p */
    public static int m42895p(int i11, List list, InterfaceC11912x0 interfaceC11912x0) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM42071M = CodedOutputStream.m42071M(i11) * size;
        for (int i12 = 0; i12 < size; i12++) {
            iM42071M += CodedOutputStream.m42059A((InterfaceC11884j0) list.get(i12), interfaceC11912x0);
        }
        return iM42071M;
    }

    /* renamed from: q */
    public static int m42896q(int i11, List list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM42897r = m42897r(list);
        return z11 ? CodedOutputStream.m42071M(i11) + CodedOutputStream.m42101y(iM42897r) : iM42897r + (size * CodedOutputStream.m42071M(i11));
    }

    /* renamed from: r */
    public static int m42897r(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof AbstractC11907v)) {
            int iM42066H = 0;
            while (i11 < size) {
                iM42066H += CodedOutputStream.m42066H(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return iM42066H;
        }
        AbstractC11907v abstractC11907v = (AbstractC11907v) list;
        int iM42066H2 = 0;
        while (i11 < size) {
            iM42066H2 += CodedOutputStream.m42066H(abstractC11907v.getInt(i11));
            i11++;
        }
        return iM42066H2;
    }

    /* renamed from: s */
    public static int m42898s(int i11, List list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM42899t = m42899t(list);
        return z11 ? CodedOutputStream.m42071M(i11) + CodedOutputStream.m42101y(iM42899t) : iM42899t + (size * CodedOutputStream.m42071M(i11));
    }

    /* renamed from: t */
    public static int m42899t(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof AbstractC11862b0)) {
            int iM42068J = 0;
            while (i11 < size) {
                iM42068J += CodedOutputStream.m42068J(((Long) list.get(i11)).longValue());
                i11++;
            }
            return iM42068J;
        }
        AbstractC11862b0 abstractC11862b0 = (AbstractC11862b0) list;
        int iM42068J2 = 0;
        while (i11 < size) {
            iM42068J2 += CodedOutputStream.m42068J(abstractC11862b0.m42330f(i11));
            i11++;
        }
        return iM42068J2;
    }

    /* renamed from: u */
    public static int m42900u(int i11, List list) {
        int size = list.size();
        int i12 = 0;
        if (size == 0) {
            return 0;
        }
        int iM42071M = CodedOutputStream.m42071M(i11) * size;
        if (!(list instanceof InterfaceC11915z)) {
            while (i12 < size) {
                Object obj = list.get(i12);
                iM42071M += obj instanceof ByteString ? CodedOutputStream.m42084h((ByteString) obj) : CodedOutputStream.m42070L((String) obj);
                i12++;
            }
            return iM42071M;
        }
        InterfaceC11915z interfaceC11915z = (InterfaceC11915z) list;
        while (i12 < size) {
            Object objMo42455m = interfaceC11915z.mo42455m(i12);
            iM42071M += objMo42455m instanceof ByteString ? CodedOutputStream.m42084h((ByteString) objMo42455m) : CodedOutputStream.m42070L((String) objMo42455m);
            i12++;
        }
        return iM42071M;
    }

    /* renamed from: v */
    public static int m42901v(int i11, List list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM42902w = m42902w(list);
        return z11 ? CodedOutputStream.m42071M(i11) + CodedOutputStream.m42101y(iM42902w) : iM42902w + (size * CodedOutputStream.m42071M(i11));
    }

    /* renamed from: w */
    public static int m42902w(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof AbstractC11907v)) {
            int iM42073O = 0;
            while (i11 < size) {
                iM42073O += CodedOutputStream.m42073O(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return iM42073O;
        }
        AbstractC11907v abstractC11907v = (AbstractC11907v) list;
        int iM42073O2 = 0;
        while (i11 < size) {
            iM42073O2 += CodedOutputStream.m42073O(abstractC11907v.getInt(i11));
            i11++;
        }
        return iM42073O2;
    }

    /* renamed from: x */
    public static int m42903x(int i11, List list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM42904y = m42904y(list);
        return z11 ? CodedOutputStream.m42071M(i11) + CodedOutputStream.m42101y(iM42904y) : iM42904y + (size * CodedOutputStream.m42071M(i11));
    }

    /* renamed from: y */
    public static int m42904y(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof AbstractC11862b0)) {
            int iM42075Q = 0;
            while (i11 < size) {
                iM42075Q += CodedOutputStream.m42075Q(((Long) list.get(i11)).longValue());
                i11++;
            }
            return iM42075Q;
        }
        AbstractC11862b0 abstractC11862b0 = (AbstractC11862b0) list;
        int iM42075Q2 = 0;
        while (i11 < size) {
            iM42075Q2 += CodedOutputStream.m42075Q(abstractC11862b0.m42330f(i11));
            i11++;
        }
        return iM42075Q2;
    }

    /* renamed from: z */
    public static Object m42905z(int i11, List list, AbstractC11909w.c cVar, Object obj, AbstractC11866c1 abstractC11866c1) {
        if (cVar == null) {
            return obj;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!cVar.mo41999a(iIntValue)) {
                    obj = m42860K(i11, iIntValue, obj, abstractC11866c1);
                    it.remove();
                }
            }
            return obj;
        }
        int size = list.size();
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            Integer num = (Integer) list.get(i13);
            int iIntValue2 = num.intValue();
            if (cVar.mo41999a(iIntValue2)) {
                if (i13 != i12) {
                    list.set(i12, num);
                }
                i12++;
            } else {
                obj = m42860K(i11, iIntValue2, obj, abstractC11866c1);
            }
        }
        if (i12 != size) {
            list.subList(i12, size).clear();
        }
        return obj;
    }
}
