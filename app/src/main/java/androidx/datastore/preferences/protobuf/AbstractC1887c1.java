package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC1933w;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: androidx.datastore.preferences.protobuf.c1 */
/* loaded from: classes3.dex */
public abstract class AbstractC1887c1 {

    /* renamed from: a */
    public static final Class f6705a = m8459A();

    /* renamed from: b */
    public static final AbstractC1899g1 f6706b = m8460B();

    /* renamed from: c */
    public static final AbstractC1899g1 f6707c = new C1905i1();

    /* renamed from: A */
    public static Class m8459A() {
        if (C1934w0.f6889d) {
            return null;
        }
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: B */
    public static AbstractC1899g1 m8460B() {
        try {
            Class clsM8461C = m8461C();
            if (clsM8461C == null) {
                return null;
            }
            return (AbstractC1899g1) clsM8461C.getConstructor(null).newInstance(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: C */
    public static Class m8461C() {
        if (C1934w0.f6889d) {
            return null;
        }
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: D */
    public static void m8462D(AbstractC1919p abstractC1919p, Object obj, Object obj2) {
        C1925s c1925sMo8961c = abstractC1919p.mo8961c(obj2);
        if (c1925sMo8961c.m9061j()) {
            return;
        }
        abstractC1919p.mo8962d(obj).m9065p(c1925sMo8961c);
    }

    /* renamed from: E */
    public static void m8463E(InterfaceC1901h0 interfaceC1901h0, Object obj, Object obj2, long j11) {
        AbstractC1908j1.m8856W(obj, j11, interfaceC1901h0.mo8637a(AbstractC1908j1.m8840G(obj, j11), AbstractC1908j1.m8840G(obj2, j11)));
    }

    /* renamed from: F */
    public static void m8464F(AbstractC1899g1 abstractC1899g1, Object obj, Object obj2) {
        abstractC1899g1.mo8632p(obj, abstractC1899g1.mo8627k(abstractC1899g1.mo8623g(obj), abstractC1899g1.mo8623g(obj2)));
    }

    /* renamed from: G */
    public static void m8465G(Class cls) {
        Class cls2;
        if (!GeneratedMessageLite.class.isAssignableFrom(cls) && !C1934w0.f6889d && (cls2 = f6705a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    /* renamed from: H */
    public static boolean m8466H(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: I */
    public static Object m8467I(Object obj, int i11, int i12, Object obj2, AbstractC1899g1 abstractC1899g1) {
        if (obj2 == null) {
            obj2 = abstractC1899g1.mo8622f(obj);
        }
        abstractC1899g1.mo8621e(obj2, i11, i12);
        return obj2;
    }

    /* renamed from: J */
    public static AbstractC1899g1 m8468J() {
        return f6706b;
    }

    /* renamed from: K */
    public static AbstractC1899g1 m8469K() {
        return f6707c;
    }

    /* renamed from: L */
    public static void m8470L(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo8388A(i11, list, z11);
    }

    /* renamed from: M */
    public static void m8471M(int i11, List list, Writer writer) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo8396I(i11, list);
    }

    /* renamed from: N */
    public static void m8472N(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo8394G(i11, list, z11);
    }

    /* renamed from: O */
    public static void m8473O(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo8416n(i11, list, z11);
    }

    /* renamed from: P */
    public static void m8474P(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo8412j(i11, list, z11);
    }

    /* renamed from: Q */
    public static void m8475Q(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo8427y(i11, list, z11);
    }

    /* renamed from: R */
    public static void m8476R(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo8403a(i11, list, z11);
    }

    /* renamed from: S */
    public static void m8477S(int i11, List list, Writer writer, InterfaceC1881a1 interfaceC1881a1) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo8397J(i11, list, interfaceC1881a1);
    }

    /* renamed from: T */
    public static void m8478T(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo8409g(i11, list, z11);
    }

    /* renamed from: U */
    public static void m8479U(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo8393F(i11, list, z11);
    }

    /* renamed from: V */
    public static void m8480V(int i11, List list, Writer writer, InterfaceC1881a1 interfaceC1881a1) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo8402O(i11, list, interfaceC1881a1);
    }

    /* renamed from: W */
    public static void m8481W(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo8428z(i11, list, z11);
    }

    /* renamed from: X */
    public static void m8482X(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo8419q(i11, list, z11);
    }

    /* renamed from: Y */
    public static void m8483Y(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo8391D(i11, list, z11);
    }

    /* renamed from: Z */
    public static void m8484Z(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo8414l(i11, list, z11);
    }

    /* renamed from: a */
    public static int m8485a(int i11, List list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z11 ? CodedOutputStream.m8165Q(i11) + CodedOutputStream.m8149A(size) : size * CodedOutputStream.m8176e(i11, true);
    }

    /* renamed from: a0 */
    public static void m8486a0(int i11, List list, Writer writer) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo8406d(i11, list);
    }

    /* renamed from: b */
    public static int m8487b(List list) {
        return list.size();
    }

    /* renamed from: b0 */
    public static void m8488b0(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo8413k(i11, list, z11);
    }

    /* renamed from: c */
    public static int m8489c(int i11, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM8165Q = size * CodedOutputStream.m8165Q(i11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM8165Q += CodedOutputStream.m8180i((ByteString) list.get(i12));
        }
        return iM8165Q;
    }

    /* renamed from: c0 */
    public static void m8490c0(int i11, List list, Writer writer, boolean z11) {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.mo8420r(i11, list, z11);
    }

    /* renamed from: d */
    public static int m8491d(int i11, List list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM8492e = m8492e(list);
        return z11 ? CodedOutputStream.m8165Q(i11) + CodedOutputStream.m8149A(iM8492e) : iM8492e + (size * CodedOutputStream.m8165Q(i11));
    }

    /* renamed from: e */
    public static int m8492e(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof AbstractC1931v)) {
            int iM8184m = 0;
            while (i11 < size) {
                iM8184m += CodedOutputStream.m8184m(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return iM8184m;
        }
        AbstractC1931v abstractC1931v = (AbstractC1931v) list;
        int iM8184m2 = 0;
        while (i11 < size) {
            iM8184m2 += CodedOutputStream.m8184m(abstractC1931v.getInt(i11));
            i11++;
        }
        return iM8184m2;
    }

    /* renamed from: f */
    public static int m8493f(int i11, List list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z11 ? CodedOutputStream.m8165Q(i11) + CodedOutputStream.m8149A(size * 4) : size * CodedOutputStream.m8185n(i11, 0);
    }

    /* renamed from: g */
    public static int m8494g(List list) {
        return list.size() * 4;
    }

    /* renamed from: h */
    public static int m8495h(int i11, List list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z11 ? CodedOutputStream.m8165Q(i11) + CodedOutputStream.m8149A(size * 8) : size * CodedOutputStream.m8187p(i11, 0L);
    }

    /* renamed from: i */
    public static int m8496i(List list) {
        return list.size() * 8;
    }

    /* renamed from: j */
    public static int m8497j(int i11, List list, InterfaceC1881a1 interfaceC1881a1) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM8191t = 0;
        for (int i12 = 0; i12 < size; i12++) {
            iM8191t += CodedOutputStream.m8191t(i11, (InterfaceC1914m0) list.get(i12), interfaceC1881a1);
        }
        return iM8191t;
    }

    /* renamed from: k */
    public static int m8498k(int i11, List list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM8499l = m8499l(list);
        return z11 ? CodedOutputStream.m8165Q(i11) + CodedOutputStream.m8149A(iM8499l) : iM8499l + (size * CodedOutputStream.m8165Q(i11));
    }

    /* renamed from: l */
    public static int m8499l(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof AbstractC1931v)) {
            int iM8195x = 0;
            while (i11 < size) {
                iM8195x += CodedOutputStream.m8195x(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return iM8195x;
        }
        AbstractC1931v abstractC1931v = (AbstractC1931v) list;
        int iM8195x2 = 0;
        while (i11 < size) {
            iM8195x2 += CodedOutputStream.m8195x(abstractC1931v.getInt(i11));
            i11++;
        }
        return iM8195x2;
    }

    /* renamed from: m */
    public static int m8500m(int i11, List list, boolean z11) {
        if (list.size() == 0) {
            return 0;
        }
        int iM8501n = m8501n(list);
        return z11 ? CodedOutputStream.m8165Q(i11) + CodedOutputStream.m8149A(iM8501n) : iM8501n + (list.size() * CodedOutputStream.m8165Q(i11));
    }

    /* renamed from: n */
    public static int m8501n(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof AbstractC1892e0)) {
            int iM8197z = 0;
            while (i11 < size) {
                iM8197z += CodedOutputStream.m8197z(((Long) list.get(i11)).longValue());
                i11++;
            }
            return iM8197z;
        }
        AbstractC1892e0 abstractC1892e0 = (AbstractC1892e0) list;
        int iM8197z2 = 0;
        while (i11 < size) {
            iM8197z2 += CodedOutputStream.m8197z(abstractC1892e0.m8590f(i11));
            i11++;
        }
        return iM8197z2;
    }

    /* renamed from: o */
    public static int m8502o(int i11, Object obj, InterfaceC1881a1 interfaceC1881a1) {
        return CodedOutputStream.m8150B(i11, (InterfaceC1914m0) obj, interfaceC1881a1);
    }

    /* renamed from: p */
    public static int m8503p(int i11, List list, InterfaceC1881a1 interfaceC1881a1) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM8165Q = CodedOutputStream.m8165Q(i11) * size;
        for (int i12 = 0; i12 < size; i12++) {
            iM8165Q += CodedOutputStream.m8152D((InterfaceC1914m0) list.get(i12), interfaceC1881a1);
        }
        return iM8165Q;
    }

    /* renamed from: q */
    public static int m8504q(int i11, List list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM8505r = m8505r(list);
        return z11 ? CodedOutputStream.m8165Q(i11) + CodedOutputStream.m8149A(iM8505r) : iM8505r + (size * CodedOutputStream.m8165Q(i11));
    }

    /* renamed from: r */
    public static int m8505r(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof AbstractC1931v)) {
            int iM8160L = 0;
            while (i11 < size) {
                iM8160L += CodedOutputStream.m8160L(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return iM8160L;
        }
        AbstractC1931v abstractC1931v = (AbstractC1931v) list;
        int iM8160L2 = 0;
        while (i11 < size) {
            iM8160L2 += CodedOutputStream.m8160L(abstractC1931v.getInt(i11));
            i11++;
        }
        return iM8160L2;
    }

    /* renamed from: s */
    public static int m8506s(int i11, List list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM8507t = m8507t(list);
        return z11 ? CodedOutputStream.m8165Q(i11) + CodedOutputStream.m8149A(iM8507t) : iM8507t + (size * CodedOutputStream.m8165Q(i11));
    }

    /* renamed from: t */
    public static int m8507t(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof AbstractC1892e0)) {
            int iM8162N = 0;
            while (i11 < size) {
                iM8162N += CodedOutputStream.m8162N(((Long) list.get(i11)).longValue());
                i11++;
            }
            return iM8162N;
        }
        AbstractC1892e0 abstractC1892e0 = (AbstractC1892e0) list;
        int iM8162N2 = 0;
        while (i11 < size) {
            iM8162N2 += CodedOutputStream.m8162N(abstractC1892e0.m8590f(i11));
            i11++;
        }
        return iM8162N2;
    }

    /* renamed from: u */
    public static int m8508u(int i11, List list) {
        int size = list.size();
        int i12 = 0;
        if (size == 0) {
            return 0;
        }
        int iM8165Q = CodedOutputStream.m8165Q(i11) * size;
        if (!(list instanceof InterfaceC1880a0)) {
            while (i12 < size) {
                Object obj = list.get(i12);
                iM8165Q += obj instanceof ByteString ? CodedOutputStream.m8180i((ByteString) obj) : CodedOutputStream.m8164P((String) obj);
                i12++;
            }
            return iM8165Q;
        }
        InterfaceC1880a0 interfaceC1880a0 = (InterfaceC1880a0) list;
        while (i12 < size) {
            Object objM8440m = interfaceC1880a0.m8440m(i12);
            iM8165Q += objM8440m instanceof ByteString ? CodedOutputStream.m8180i((ByteString) objM8440m) : CodedOutputStream.m8164P((String) objM8440m);
            i12++;
        }
        return iM8165Q;
    }

    /* renamed from: v */
    public static int m8509v(int i11, List list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM8510w = m8510w(list);
        return z11 ? CodedOutputStream.m8165Q(i11) + CodedOutputStream.m8149A(iM8510w) : iM8510w + (size * CodedOutputStream.m8165Q(i11));
    }

    /* renamed from: w */
    public static int m8510w(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof AbstractC1931v)) {
            int iM8167S = 0;
            while (i11 < size) {
                iM8167S += CodedOutputStream.m8167S(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return iM8167S;
        }
        AbstractC1931v abstractC1931v = (AbstractC1931v) list;
        int iM8167S2 = 0;
        while (i11 < size) {
            iM8167S2 += CodedOutputStream.m8167S(abstractC1931v.getInt(i11));
            i11++;
        }
        return iM8167S2;
    }

    /* renamed from: x */
    public static int m8511x(int i11, List list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM8512y = m8512y(list);
        return z11 ? CodedOutputStream.m8165Q(i11) + CodedOutputStream.m8149A(iM8512y) : iM8512y + (size * CodedOutputStream.m8165Q(i11));
    }

    /* renamed from: y */
    public static int m8512y(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof AbstractC1892e0)) {
            int iM8169U = 0;
            while (i11 < size) {
                iM8169U += CodedOutputStream.m8169U(((Long) list.get(i11)).longValue());
                i11++;
            }
            return iM8169U;
        }
        AbstractC1892e0 abstractC1892e0 = (AbstractC1892e0) list;
        int iM8169U2 = 0;
        while (i11 < size) {
            iM8169U2 += CodedOutputStream.m8169U(abstractC1892e0.m8590f(i11));
            i11++;
        }
        return iM8169U2;
    }

    /* renamed from: z */
    public static Object m8513z(Object obj, int i11, List list, AbstractC1933w.c cVar, Object obj2, AbstractC1899g1 abstractC1899g1) {
        if (cVar == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!cVar.mo8265a(iIntValue)) {
                    obj2 = m8467I(obj, i11, iIntValue, obj2, abstractC1899g1);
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
            if (cVar.mo8265a(iIntValue2)) {
                if (i13 != i12) {
                    list.set(i12, num);
                }
                i12++;
            } else {
                obj2 = m8467I(obj, i11, iIntValue2, obj2, abstractC1899g1);
            }
        }
        if (i12 != size) {
            list.subList(i12, size).clear();
        }
        return obj2;
    }
}
