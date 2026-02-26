package com.google.protobuf;

import android.support.v4.media.AbstractC0272a;
import com.google.protobuf.AbstractC12540e;
import com.google.protobuf.AbstractC12579v;
import com.google.protobuf.ByteString;
import com.google.protobuf.C12544f0;
import com.google.protobuf.WireFormat;
import com.google.protobuf.Writer;
import com.p125uc.webview.export.extension.UCCore;
import io.appmetrica.analytics.impl.C16177c9;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p764y.C23082f;
import sun.misc.Unsafe;

/* renamed from: com.google.protobuf.o0 */
/* loaded from: classes.dex */
public final class C12566o0 implements InterfaceC12586y0 {

    /* renamed from: r */
    public static final int[] f37675r = new int[0];

    /* renamed from: s */
    public static final Unsafe f37676s = AbstractC12554i1.m45495H();

    /* renamed from: a */
    public final int[] f37677a;

    /* renamed from: b */
    public final Object[] f37678b;

    /* renamed from: c */
    public final int f37679c;

    /* renamed from: d */
    public final int f37680d;

    /* renamed from: e */
    public final InterfaceC12560l0 f37681e;

    /* renamed from: f */
    public final boolean f37682f;

    /* renamed from: g */
    public final boolean f37683g;

    /* renamed from: h */
    public final ProtoSyntax f37684h;

    /* renamed from: i */
    public final boolean f37685i;

    /* renamed from: j */
    public final int[] f37686j;

    /* renamed from: k */
    public final int f37687k;

    /* renamed from: l */
    public final int f37688l;

    /* renamed from: m */
    public final InterfaceC12570q0 f37689m;

    /* renamed from: n */
    public final AbstractC12535c0 f37690n;

    /* renamed from: o */
    public final AbstractC12542e1 f37691o;

    /* renamed from: p */
    public final AbstractC12565o f37692p;

    /* renamed from: q */
    public final InterfaceC12547g0 f37693q;

    /* renamed from: com.google.protobuf.o0$a */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f37694a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f37694a = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37694a[WireFormat.FieldType.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37694a[WireFormat.FieldType.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f37694a[WireFormat.FieldType.FIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f37694a[WireFormat.FieldType.SFIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f37694a[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f37694a[WireFormat.FieldType.SFIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f37694a[WireFormat.FieldType.FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f37694a[WireFormat.FieldType.ENUM.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f37694a[WireFormat.FieldType.INT32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f37694a[WireFormat.FieldType.UINT32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f37694a[WireFormat.FieldType.INT64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f37694a[WireFormat.FieldType.UINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f37694a[WireFormat.FieldType.MESSAGE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f37694a[WireFormat.FieldType.SINT32.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f37694a[WireFormat.FieldType.SINT64.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f37694a[WireFormat.FieldType.STRING.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public C12566o0(int[] iArr, Object[] objArr, int i11, int i12, InterfaceC12560l0 interfaceC12560l0, ProtoSyntax protoSyntax, boolean z11, int[] iArr2, int i13, int i14, InterfaceC12570q0 interfaceC12570q0, AbstractC12535c0 abstractC12535c0, AbstractC12542e1 abstractC12542e1, AbstractC12565o abstractC12565o, InterfaceC12547g0 interfaceC12547g0) {
        this.f37677a = iArr;
        this.f37678b = objArr;
        this.f37679c = i11;
        this.f37680d = i12;
        this.f37683g = interfaceC12560l0 instanceof GeneratedMessageLite;
        this.f37684h = protoSyntax;
        this.f37682f = abstractC12565o != null && abstractC12565o.mo45587d(interfaceC12560l0);
        this.f37685i = z11;
        this.f37686j = iArr2;
        this.f37687k = i13;
        this.f37688l = i14;
        this.f37689m = interfaceC12570q0;
        this.f37690n = abstractC12535c0;
        this.f37691o = abstractC12542e1;
        this.f37692p = abstractC12565o;
        this.f37681e = interfaceC12560l0;
        this.f37693q = interfaceC12547g0;
    }

    /* renamed from: C */
    public static boolean m45590C(Object obj, int i11, InterfaceC12586y0 interfaceC12586y0) {
        return interfaceC12586y0.mo45629c(AbstractC12554i1.m45494G(obj, m45598U(i11)));
    }

    /* renamed from: D */
    public static boolean m45591D(int i11) {
        return (i11 & Integer.MIN_VALUE) != 0;
    }

    /* renamed from: G */
    public static boolean m45592G(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof GeneratedMessageLite) {
            return ((GeneratedMessageLite) obj).m45045G();
        }
        return true;
    }

    /* renamed from: J */
    public static boolean m45593J(int i11) {
        return (i11 & 268435456) != 0;
    }

    /* renamed from: K */
    public static long m45594K(Object obj, long j11) {
        return AbstractC12554i1.m45492E(obj, j11);
    }

    /* renamed from: Q */
    public static C12566o0 m45595Q(Class cls, InterfaceC12556j0 interfaceC12556j0, InterfaceC12570q0 interfaceC12570q0, AbstractC12535c0 abstractC12535c0, AbstractC12542e1 abstractC12542e1, AbstractC12565o abstractC12565o, InterfaceC12547g0 interfaceC12547g0) {
        if (interfaceC12556j0 instanceof C12584x0) {
            return m45597S((C12584x0) interfaceC12556j0, interfaceC12570q0, abstractC12535c0, abstractC12542e1, abstractC12565o, interfaceC12547g0);
        }
        AbstractC0272a.m854a(interfaceC12556j0);
        return m45596R(null, interfaceC12570q0, abstractC12535c0, abstractC12542e1, abstractC12565o, interfaceC12547g0);
    }

    /* renamed from: R */
    public static C12566o0 m45596R(AbstractC12536c1 abstractC12536c1, InterfaceC12570q0 interfaceC12570q0, AbstractC12535c0 abstractC12535c0, AbstractC12542e1 abstractC12542e1, AbstractC12565o abstractC12565o, InterfaceC12547g0 interfaceC12547g0) {
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0374  */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.protobuf.C12566o0 m45597S(com.google.protobuf.C12584x0 r33, com.google.protobuf.InterfaceC12570q0 r34, com.google.protobuf.AbstractC12535c0 r35, com.google.protobuf.AbstractC12542e1 r36, com.google.protobuf.AbstractC12565o r37, com.google.protobuf.InterfaceC12547g0 r38) {
        /*
            Method dump skipped, instructions count: 1004
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C12566o0.m45597S(com.google.protobuf.x0, com.google.protobuf.q0, com.google.protobuf.c0, com.google.protobuf.e1, com.google.protobuf.o, com.google.protobuf.g0):com.google.protobuf.o0");
    }

    /* renamed from: U */
    public static long m45598U(int i11) {
        return i11 & 1048575;
    }

    /* renamed from: V */
    public static boolean m45599V(Object obj, long j11) {
        return ((Boolean) AbstractC12554i1.m45494G(obj, j11)).booleanValue();
    }

    /* renamed from: W */
    public static double m45600W(Object obj, long j11) {
        return ((Double) AbstractC12554i1.m45494G(obj, j11)).doubleValue();
    }

    /* renamed from: X */
    public static float m45601X(Object obj, long j11) {
        return ((Float) AbstractC12554i1.m45494G(obj, j11)).floatValue();
    }

    /* renamed from: Y */
    public static int m45602Y(Object obj, long j11) {
        return ((Integer) AbstractC12554i1.m45494G(obj, j11)).intValue();
    }

    /* renamed from: Z */
    public static long m45603Z(Object obj, long j11) {
        return ((Long) AbstractC12554i1.m45494G(obj, j11)).longValue();
    }

    /* renamed from: h0 */
    public static Field m45604h0(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    /* renamed from: k */
    public static boolean m45605k(Object obj, long j11) {
        return AbstractC12554i1.m45532t(obj, j11);
    }

    /* renamed from: l */
    public static void m45606l(Object obj) {
        if (m45592G(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    /* renamed from: n0 */
    public static int m45607n0(int i11) {
        return (i11 & 267386880) >>> 20;
    }

    /* renamed from: o */
    public static double m45608o(Object obj, long j11) {
        return AbstractC12554i1.m45488A(obj, j11);
    }

    /* renamed from: s */
    public static float m45609s(Object obj, long j11) {
        return AbstractC12554i1.m45489B(obj, j11);
    }

    /* renamed from: w */
    public static C12545f1 m45610w(Object obj) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        C12545f1 c12545f1 = generatedMessageLite.unknownFields;
        if (c12545f1 != C12545f1.m45381c()) {
            return c12545f1;
        }
        C12545f1 c12545f1M45385k = C12545f1.m45385k();
        generatedMessageLite.unknownFields = c12545f1M45385k;
        return c12545f1M45385k;
    }

    /* renamed from: y */
    public static int m45611y(Object obj, long j11) {
        return AbstractC12554i1.m45490C(obj, j11);
    }

    /* renamed from: z */
    public static boolean m45612z(int i11) {
        return (i11 & UCCore.VERIFY_POLICY_PAK_QUICK) != 0;
    }

    /* renamed from: A */
    public final boolean m45613A(Object obj, int i11) {
        boolean zEquals;
        int iM45638g0 = m45638g0(i11);
        long j11 = 1048575 & iM45638g0;
        if (j11 != 1048575) {
            return (AbstractC12554i1.m45490C(obj, j11) & (1 << (iM45638g0 >>> 20))) != 0;
        }
        int iM45649o0 = m45649o0(i11);
        long jM45598U = m45598U(iM45649o0);
        switch (m45607n0(iM45649o0)) {
            case 0:
                return Double.doubleToRawLongBits(AbstractC12554i1.m45488A(obj, jM45598U)) != 0;
            case 1:
                return Float.floatToRawIntBits(AbstractC12554i1.m45489B(obj, jM45598U)) != 0;
            case 2:
                return AbstractC12554i1.m45492E(obj, jM45598U) != 0;
            case 3:
                return AbstractC12554i1.m45492E(obj, jM45598U) != 0;
            case 4:
                return AbstractC12554i1.m45490C(obj, jM45598U) != 0;
            case 5:
                return AbstractC12554i1.m45492E(obj, jM45598U) != 0;
            case 6:
                return AbstractC12554i1.m45490C(obj, jM45598U) != 0;
            case 7:
                return AbstractC12554i1.m45532t(obj, jM45598U);
            case 8:
                Object objM45494G = AbstractC12554i1.m45494G(obj, jM45598U);
                if (objM45494G instanceof String) {
                    zEquals = ((String) objM45494G).isEmpty();
                    break;
                } else {
                    if (!(objM45494G instanceof ByteString)) {
                        throw new IllegalArgumentException();
                    }
                    zEquals = ByteString.EMPTY.equals(objM45494G);
                    break;
                }
            case 9:
                return AbstractC12554i1.m45494G(obj, jM45598U) != null;
            case 10:
                zEquals = ByteString.EMPTY.equals(AbstractC12554i1.m45494G(obj, jM45598U));
                break;
            case 11:
                return AbstractC12554i1.m45490C(obj, jM45598U) != 0;
            case 12:
                return AbstractC12554i1.m45490C(obj, jM45598U) != 0;
            case 13:
                return AbstractC12554i1.m45490C(obj, jM45598U) != 0;
            case 14:
                return AbstractC12554i1.m45492E(obj, jM45598U) != 0;
            case 15:
                return AbstractC12554i1.m45490C(obj, jM45598U) != 0;
            case 16:
                return AbstractC12554i1.m45492E(obj, jM45598U) != 0;
            case 17:
                return AbstractC12554i1.m45494G(obj, jM45598U) != null;
            default:
                throw new IllegalArgumentException();
        }
        return !zEquals;
    }

    /* renamed from: B */
    public final boolean m45614B(Object obj, int i11, int i12, int i13, int i14) {
        return i12 == 1048575 ? m45613A(obj, i11) : (i13 & i14) != 0;
    }

    /* renamed from: E */
    public final boolean m45615E(Object obj, int i11, int i12) {
        List list = (List) AbstractC12554i1.m45494G(obj, m45598U(i11));
        if (list.isEmpty()) {
            return true;
        }
        InterfaceC12586y0 interfaceC12586y0M45660v = m45660v(i12);
        for (int i13 = 0; i13 < list.size(); i13++) {
            if (!interfaceC12586y0M45660v.mo45629c(list.get(i13))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: F */
    public final boolean m45616F(Object obj, int i11, int i12) {
        Map mapMo45411e = this.f37693q.mo45411e(AbstractC12554i1.m45494G(obj, m45598U(i11)));
        if (mapMo45411e.isEmpty()) {
            return true;
        }
        if (this.f37693q.mo45408b(m45659u(i12)).f37582c.getJavaType() != WireFormat.JavaType.MESSAGE) {
            return true;
        }
        InterfaceC12586y0 interfaceC12586y0M45718c = null;
        for (Object obj2 : mapMo45411e.values()) {
            if (interfaceC12586y0M45718c == null) {
                interfaceC12586y0M45718c = C12580v0.m45716a().m45718c(obj2.getClass());
            }
            if (!interfaceC12586y0M45718c.mo45629c(obj2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: H */
    public final boolean m45617H(Object obj, Object obj2, int i11) {
        long jM45638g0 = m45638g0(i11) & 1048575;
        return AbstractC12554i1.m45490C(obj, jM45638g0) == AbstractC12554i1.m45490C(obj2, jM45638g0);
    }

    /* renamed from: I */
    public final boolean m45618I(Object obj, int i11, int i12) {
        return AbstractC12554i1.m45490C(obj, (long) (m45638g0(i12) & 1048575)) == i11;
    }

    /* renamed from: L */
    public final void m45619L(Object obj, Object obj2, int i11) {
        if (m45613A(obj2, i11)) {
            long jM45598U = m45598U(m45649o0(i11));
            Unsafe unsafe = f37676s;
            Object object = unsafe.getObject(obj2, jM45598U);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + m45624T(i11) + " is present but null: " + obj2);
            }
            InterfaceC12586y0 interfaceC12586y0M45660v = m45660v(i11);
            if (!m45613A(obj, i11)) {
                if (m45592G(object)) {
                    Object objMo45633e = interfaceC12586y0M45660v.mo45633e();
                    interfaceC12586y0M45660v.mo45625a(objMo45633e, object);
                    unsafe.putObject(obj, jM45598U, objMo45633e);
                } else {
                    unsafe.putObject(obj, jM45598U, object);
                }
                m45641i0(obj, i11);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM45598U);
            if (!m45592G(object2)) {
                Object objMo45633e2 = interfaceC12586y0M45660v.mo45633e();
                interfaceC12586y0M45660v.mo45625a(objMo45633e2, object2);
                unsafe.putObject(obj, jM45598U, objMo45633e2);
                object2 = objMo45633e2;
            }
            interfaceC12586y0M45660v.mo45625a(object2, object);
        }
    }

    /* renamed from: M */
    public final void m45620M(Object obj, Object obj2, int i11) {
        int iM45624T = m45624T(i11);
        if (m45618I(obj2, iM45624T, i11)) {
            long jM45598U = m45598U(m45649o0(i11));
            Unsafe unsafe = f37676s;
            Object object = unsafe.getObject(obj2, jM45598U);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + m45624T(i11) + " is present but null: " + obj2);
            }
            InterfaceC12586y0 interfaceC12586y0M45660v = m45660v(i11);
            if (!m45618I(obj, iM45624T, i11)) {
                if (m45592G(object)) {
                    Object objMo45633e = interfaceC12586y0M45660v.mo45633e();
                    interfaceC12586y0M45660v.mo45625a(objMo45633e, object);
                    unsafe.putObject(obj, jM45598U, objMo45633e);
                } else {
                    unsafe.putObject(obj, jM45598U, object);
                }
                m45643j0(obj, iM45624T, i11);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM45598U);
            if (!m45592G(object2)) {
                Object objMo45633e2 = interfaceC12586y0M45660v.mo45633e();
                interfaceC12586y0M45660v.mo45625a(objMo45633e2, object2);
                unsafe.putObject(obj, jM45598U, objMo45633e2);
                object2 = objMo45633e2;
            }
            interfaceC12586y0M45660v.mo45625a(object2, object);
        }
    }

    /* renamed from: N */
    public final void m45621N(Object obj, Object obj2, int i11) {
        int iM45649o0 = m45649o0(i11);
        long jM45598U = m45598U(iM45649o0);
        int iM45624T = m45624T(i11);
        switch (m45607n0(iM45649o0)) {
            case 0:
                if (m45613A(obj2, i11)) {
                    AbstractC12554i1.m45506S(obj, jM45598U, AbstractC12554i1.m45488A(obj2, jM45598U));
                    m45641i0(obj, i11);
                    break;
                }
                break;
            case 1:
                if (m45613A(obj2, i11)) {
                    AbstractC12554i1.m45507T(obj, jM45598U, AbstractC12554i1.m45489B(obj2, jM45598U));
                    m45641i0(obj, i11);
                    break;
                }
                break;
            case 2:
                if (m45613A(obj2, i11)) {
                    AbstractC12554i1.m45509V(obj, jM45598U, AbstractC12554i1.m45492E(obj2, jM45598U));
                    m45641i0(obj, i11);
                    break;
                }
                break;
            case 3:
                if (m45613A(obj2, i11)) {
                    AbstractC12554i1.m45509V(obj, jM45598U, AbstractC12554i1.m45492E(obj2, jM45598U));
                    m45641i0(obj, i11);
                    break;
                }
                break;
            case 4:
                if (m45613A(obj2, i11)) {
                    AbstractC12554i1.m45508U(obj, jM45598U, AbstractC12554i1.m45490C(obj2, jM45598U));
                    m45641i0(obj, i11);
                    break;
                }
                break;
            case 5:
                if (m45613A(obj2, i11)) {
                    AbstractC12554i1.m45509V(obj, jM45598U, AbstractC12554i1.m45492E(obj2, jM45598U));
                    m45641i0(obj, i11);
                    break;
                }
                break;
            case 6:
                if (m45613A(obj2, i11)) {
                    AbstractC12554i1.m45508U(obj, jM45598U, AbstractC12554i1.m45490C(obj2, jM45598U));
                    m45641i0(obj, i11);
                    break;
                }
                break;
            case 7:
                if (m45613A(obj2, i11)) {
                    AbstractC12554i1.m45500M(obj, jM45598U, AbstractC12554i1.m45532t(obj2, jM45598U));
                    m45641i0(obj, i11);
                    break;
                }
                break;
            case 8:
                if (m45613A(obj2, i11)) {
                    AbstractC12554i1.m45510W(obj, jM45598U, AbstractC12554i1.m45494G(obj2, jM45598U));
                    m45641i0(obj, i11);
                    break;
                }
                break;
            case 9:
                m45619L(obj, obj2, i11);
                break;
            case 10:
                if (m45613A(obj2, i11)) {
                    AbstractC12554i1.m45510W(obj, jM45598U, AbstractC12554i1.m45494G(obj2, jM45598U));
                    m45641i0(obj, i11);
                    break;
                }
                break;
            case 11:
                if (m45613A(obj2, i11)) {
                    AbstractC12554i1.m45508U(obj, jM45598U, AbstractC12554i1.m45490C(obj2, jM45598U));
                    m45641i0(obj, i11);
                    break;
                }
                break;
            case 12:
                if (m45613A(obj2, i11)) {
                    AbstractC12554i1.m45508U(obj, jM45598U, AbstractC12554i1.m45490C(obj2, jM45598U));
                    m45641i0(obj, i11);
                    break;
                }
                break;
            case 13:
                if (m45613A(obj2, i11)) {
                    AbstractC12554i1.m45508U(obj, jM45598U, AbstractC12554i1.m45490C(obj2, jM45598U));
                    m45641i0(obj, i11);
                    break;
                }
                break;
            case 14:
                if (m45613A(obj2, i11)) {
                    AbstractC12554i1.m45509V(obj, jM45598U, AbstractC12554i1.m45492E(obj2, jM45598U));
                    m45641i0(obj, i11);
                    break;
                }
                break;
            case 15:
                if (m45613A(obj2, i11)) {
                    AbstractC12554i1.m45508U(obj, jM45598U, AbstractC12554i1.m45490C(obj2, jM45598U));
                    m45641i0(obj, i11);
                    break;
                }
                break;
            case 16:
                if (m45613A(obj2, i11)) {
                    AbstractC12554i1.m45509V(obj, jM45598U, AbstractC12554i1.m45492E(obj2, jM45598U));
                    m45641i0(obj, i11);
                    break;
                }
                break;
            case 17:
                m45619L(obj, obj2, i11);
                break;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case C16177c9.f47433J /* 27 */:
            case 28:
            case C16177c9.f47434K /* 29 */:
            case C23082f.HIGH_LIMITED_APP_NUM /* 30 */:
            case 31:
            case 32:
            case 33:
            case 34:
            case C16177c9.f47435L /* 35 */:
            case 36:
            case 37:
            case C16177c9.f47436M /* 38 */:
            case 39:
            case 40:
            case 41:
            case C16177c9.f47438O /* 42 */:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                this.f37690n.mo45301d(obj, obj2, jM45598U);
                break;
            case C23082f.MEDIUM_LIMITED_APP_NUM /* 50 */:
                AbstractC12530a1.m45216E(this.f37693q, obj, obj2, jM45598U);
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                if (m45618I(obj2, iM45624T, i11)) {
                    AbstractC12554i1.m45510W(obj, jM45598U, AbstractC12554i1.m45494G(obj2, jM45598U));
                    m45643j0(obj, iM45624T, i11);
                    break;
                }
                break;
            case 60:
                m45620M(obj, obj2, i11);
                break;
            case 61:
            case 62:
            case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
            case 64:
            case 65:
            case 66:
            case 67:
                if (m45618I(obj2, iM45624T, i11)) {
                    AbstractC12554i1.m45510W(obj, jM45598U, AbstractC12554i1.m45494G(obj2, jM45598U));
                    m45643j0(obj, iM45624T, i11);
                    break;
                }
                break;
            case 68:
                m45620M(obj, obj2, i11);
                break;
        }
    }

    /* renamed from: O */
    public final Object m45622O(Object obj, int i11) {
        InterfaceC12586y0 interfaceC12586y0M45660v = m45660v(i11);
        long jM45598U = m45598U(m45649o0(i11));
        if (!m45613A(obj, i11)) {
            return interfaceC12586y0M45660v.mo45633e();
        }
        Object object = f37676s.getObject(obj, jM45598U);
        if (m45592G(object)) {
            return object;
        }
        Object objMo45633e = interfaceC12586y0M45660v.mo45633e();
        if (object != null) {
            interfaceC12586y0M45660v.mo45625a(objMo45633e, object);
        }
        return objMo45633e;
    }

    /* renamed from: P */
    public final Object m45623P(Object obj, int i11, int i12) {
        InterfaceC12586y0 interfaceC12586y0M45660v = m45660v(i12);
        if (!m45618I(obj, i11, i12)) {
            return interfaceC12586y0M45660v.mo45633e();
        }
        Object object = f37676s.getObject(obj, m45598U(m45649o0(i12)));
        if (m45592G(object)) {
            return object;
        }
        Object objMo45633e = interfaceC12586y0M45660v.mo45633e();
        if (object != null) {
            interfaceC12586y0M45660v.mo45625a(objMo45633e, object);
        }
        return objMo45633e;
    }

    /* renamed from: T */
    public final int m45624T(int i11) {
        return this.f37677a[i11];
    }

    @Override // com.google.protobuf.InterfaceC12586y0
    /* renamed from: a */
    public void mo45625a(Object obj, Object obj2) {
        m45606l(obj);
        obj2.getClass();
        for (int i11 = 0; i11 < this.f37677a.length; i11 += 3) {
            m45621N(obj, obj2, i11);
        }
        AbstractC12530a1.m45217F(this.f37691o, obj, obj2);
        if (this.f37682f) {
            AbstractC12530a1.m45215D(this.f37692p, obj, obj2);
        }
    }

    /* renamed from: a0 */
    public final int m45626a0(Object obj, byte[] bArr, int i11, int i12, int i13, long j11, AbstractC12540e.a aVar) {
        Unsafe unsafe = f37676s;
        Object objM45659u = m45659u(i13);
        Object object = unsafe.getObject(obj, j11);
        if (this.f37693q.mo45414h(object)) {
            Object objMo45410d = this.f37693q.mo45410d(objM45659u);
            this.f37693q.mo45407a(objMo45410d, object);
            unsafe.putObject(obj, j11, objMo45410d);
            object = objMo45410d;
        }
        return m45646m(bArr, i11, i12, this.f37693q.mo45408b(objM45659u), this.f37693q.mo45409c(object), aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006a  */
    @Override // com.google.protobuf.InterfaceC12586y0
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo45627b(java.lang.Object r8) {
        /*
            r7 = this;
            boolean r0 = m45592G(r8)
            if (r0 != 0) goto L8
            goto L8e
        L8:
            boolean r0 = r8 instanceof com.google.protobuf.GeneratedMessageLite
            if (r0 == 0) goto L18
            r0 = r8
            com.google.protobuf.GeneratedMessageLite r0 = (com.google.protobuf.GeneratedMessageLite) r0
            r0.m45056p()
            r0.m45055o()
            r0.m45047I()
        L18:
            int[] r0 = r7.f37677a
            int r0 = r0.length
            r1 = 0
        L1c:
            if (r1 >= r0) goto L80
            int r2 = r7.m45649o0(r1)
            long r3 = m45598U(r2)
            int r2 = m45607n0(r2)
            r5 = 9
            if (r2 == r5) goto L6a
            r5 = 60
            if (r2 == r5) goto L52
            r5 = 68
            if (r2 == r5) goto L52
            switch(r2) {
                case 17: goto L6a;
                case 18: goto L4c;
                case 19: goto L4c;
                case 20: goto L4c;
                case 21: goto L4c;
                case 22: goto L4c;
                case 23: goto L4c;
                case 24: goto L4c;
                case 25: goto L4c;
                case 26: goto L4c;
                case 27: goto L4c;
                case 28: goto L4c;
                case 29: goto L4c;
                case 30: goto L4c;
                case 31: goto L4c;
                case 32: goto L4c;
                case 33: goto L4c;
                case 34: goto L4c;
                case 35: goto L4c;
                case 36: goto L4c;
                case 37: goto L4c;
                case 38: goto L4c;
                case 39: goto L4c;
                case 40: goto L4c;
                case 41: goto L4c;
                case 42: goto L4c;
                case 43: goto L4c;
                case 44: goto L4c;
                case 45: goto L4c;
                case 46: goto L4c;
                case 47: goto L4c;
                case 48: goto L4c;
                case 49: goto L4c;
                case 50: goto L3a;
                default: goto L39;
            }
        L39:
            goto L7d
        L3a:
            sun.misc.Unsafe r2 = com.google.protobuf.C12566o0.f37676s
            java.lang.Object r5 = r2.getObject(r8, r3)
            if (r5 == 0) goto L7d
            com.google.protobuf.g0 r6 = r7.f37693q
            java.lang.Object r5 = r6.mo45412f(r5)
            r2.putObject(r8, r3, r5)
            goto L7d
        L4c:
            com.google.protobuf.c0 r2 = r7.f37690n
            r2.mo45300c(r8, r3)
            goto L7d
        L52:
            int r2 = r7.m45624T(r1)
            boolean r2 = r7.m45618I(r8, r2, r1)
            if (r2 == 0) goto L7d
            com.google.protobuf.y0 r2 = r7.m45660v(r1)
            sun.misc.Unsafe r5 = com.google.protobuf.C12566o0.f37676s
            java.lang.Object r3 = r5.getObject(r8, r3)
            r2.mo45627b(r3)
            goto L7d
        L6a:
            boolean r2 = r7.m45613A(r8, r1)
            if (r2 == 0) goto L7d
            com.google.protobuf.y0 r2 = r7.m45660v(r1)
            sun.misc.Unsafe r5 = com.google.protobuf.C12566o0.f37676s
            java.lang.Object r3 = r5.getObject(r8, r3)
            r2.mo45627b(r3)
        L7d:
            int r1 = r1 + 3
            goto L1c
        L80:
            com.google.protobuf.e1 r0 = r7.f37691o
            r0.mo45369g(r8)
            boolean r0 = r7.f37682f
            if (r0 == 0) goto L8e
            com.google.protobuf.o r0 = r7.f37692p
            r0.mo45588e(r8)
        L8e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C12566o0.mo45627b(java.lang.Object):void");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:27:0x009c. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0408 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0436  */
    /* renamed from: b0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m45628b0(java.lang.Object r27, byte[] r28, int r29, int r30, int r31, com.google.protobuf.AbstractC12540e.a r32) {
        /*
            Method dump skipped, instructions count: 1224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C12566o0.m45628b0(java.lang.Object, byte[], int, int, int, com.google.protobuf.e$a):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x007e  */
    @Override // com.google.protobuf.InterfaceC12586y0
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean mo45629c(java.lang.Object r15) {
        /*
            r14 = this;
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r1 = 0
            r2 = 0
            r3 = 1048575(0xfffff, float:1.469367E-39)
            r4 = 0
        L9:
            int r5 = r14.f37687k
            r6 = 1
            if (r2 >= r5) goto L9d
            int[] r5 = r14.f37686j
            r9 = r5[r2]
            int r5 = r14.m45624T(r9)
            int r13 = r14.m45649o0(r9)
            int[] r7 = r14.f37677a
            int r8 = r9 + 2
            r7 = r7[r8]
            r8 = r7 & r0
            int r7 = r7 >>> 20
            int r12 = r6 << r7
            if (r8 == r3) goto L34
            if (r8 == r0) goto L31
            sun.misc.Unsafe r3 = com.google.protobuf.C12566o0.f37676s
            long r6 = (long) r8
            int r4 = r3.getInt(r15, r6)
        L31:
            r11 = r4
            r10 = r8
            goto L36
        L34:
            r10 = r3
            r11 = r4
        L36:
            boolean r3 = m45593J(r13)
            r7 = r14
            r8 = r15
            if (r3 == 0) goto L45
            boolean r15 = r7.m45614B(r8, r9, r10, r11, r12)
            if (r15 != 0) goto L45
            return r1
        L45:
            int r15 = m45607n0(r13)
            r3 = 9
            if (r15 == r3) goto L85
            r3 = 17
            if (r15 == r3) goto L85
            r3 = 27
            if (r15 == r3) goto L7e
            r3 = 60
            if (r15 == r3) goto L6d
            r3 = 68
            if (r15 == r3) goto L6d
            r3 = 49
            if (r15 == r3) goto L7e
            r3 = 50
            if (r15 == r3) goto L66
            goto L96
        L66:
            boolean r15 = r14.m45616F(r8, r13, r9)
            if (r15 != 0) goto L96
            return r1
        L6d:
            boolean r15 = r14.m45618I(r8, r5, r9)
            if (r15 == 0) goto L96
            com.google.protobuf.y0 r15 = r14.m45660v(r9)
            boolean r15 = m45590C(r8, r13, r15)
            if (r15 != 0) goto L96
            return r1
        L7e:
            boolean r15 = r14.m45615E(r8, r13, r9)
            if (r15 != 0) goto L96
            return r1
        L85:
            boolean r15 = r7.m45614B(r8, r9, r10, r11, r12)
            if (r15 == 0) goto L96
            com.google.protobuf.y0 r15 = r14.m45660v(r9)
            boolean r15 = m45590C(r8, r13, r15)
            if (r15 != 0) goto L96
            return r1
        L96:
            int r2 = r2 + 1
            r15 = r8
            r3 = r10
            r4 = r11
            goto L9
        L9d:
            r7 = r14
            r8 = r15
            boolean r15 = r7.f37682f
            if (r15 == 0) goto Lb0
            com.google.protobuf.o r15 = r7.f37692p
            com.google.protobuf.r r15 = r15.mo45585b(r8)
            boolean r15 = r15.m45684k()
            if (r15 != 0) goto Lb0
            return r1
        Lb0:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C12566o0.mo45629c(java.lang.Object):boolean");
    }

    /* renamed from: c0 */
    public final int m45630c0(Object obj, byte[] bArr, int i11, int i12, int i13, int i14, int i15, int i16, int i17, long j11, int i18, AbstractC12540e.a aVar) throws InvalidProtocolBufferException {
        Unsafe unsafe = f37676s;
        long j12 = this.f37677a[i18 + 2] & 1048575;
        switch (i17) {
            case 51:
                if (i15 != 1) {
                    return i11;
                }
                unsafe.putObject(obj, j11, Double.valueOf(AbstractC12540e.m45334e(bArr, i11)));
                int i19 = i11 + 8;
                unsafe.putInt(obj, j12, i14);
                return i19;
            case 52:
                if (i15 != 5) {
                    return i11;
                }
                unsafe.putObject(obj, j11, Float.valueOf(AbstractC12540e.m45341l(bArr, i11)));
                int i21 = i11 + 4;
                unsafe.putInt(obj, j12, i14);
                return i21;
            case 53:
            case 54:
                if (i15 != 0) {
                    return i11;
                }
                int iM45325L = AbstractC12540e.m45325L(bArr, i11, aVar);
                unsafe.putObject(obj, j11, Long.valueOf(aVar.f37569b));
                unsafe.putInt(obj, j12, i14);
                return iM45325L;
            case 55:
            case 62:
                if (i15 != 0) {
                    return i11;
                }
                int iM45322I = AbstractC12540e.m45322I(bArr, i11, aVar);
                unsafe.putObject(obj, j11, Integer.valueOf(aVar.f37568a));
                unsafe.putInt(obj, j12, i14);
                return iM45322I;
            case 56:
            case 65:
                if (i15 != 1) {
                    return i11;
                }
                unsafe.putObject(obj, j11, Long.valueOf(AbstractC12540e.m45339j(bArr, i11)));
                int i22 = i11 + 8;
                unsafe.putInt(obj, j12, i14);
                return i22;
            case 57:
            case 64:
                if (i15 != 5) {
                    return i11;
                }
                unsafe.putObject(obj, j11, Integer.valueOf(AbstractC12540e.m45337h(bArr, i11)));
                int i23 = i11 + 4;
                unsafe.putInt(obj, j12, i14);
                return i23;
            case 58:
                if (i15 != 0) {
                    return i11;
                }
                int iM45325L2 = AbstractC12540e.m45325L(bArr, i11, aVar);
                unsafe.putObject(obj, j11, Boolean.valueOf(aVar.f37569b != 0));
                unsafe.putInt(obj, j12, i14);
                return iM45325L2;
            case 59:
                if (i15 != 2) {
                    return i11;
                }
                int iM45322I2 = AbstractC12540e.m45322I(bArr, i11, aVar);
                int i24 = aVar.f37568a;
                if (i24 == 0) {
                    unsafe.putObject(obj, j11, "");
                } else {
                    if ((i16 & UCCore.VERIFY_POLICY_PAK_QUICK) != 0 && !Utf8.m45108t(bArr, iM45322I2, iM45322I2 + i24)) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    unsafe.putObject(obj, j11, new String(bArr, iM45322I2, i24, AbstractC12579v.f37714b));
                    iM45322I2 += i24;
                }
                unsafe.putInt(obj, j12, i14);
                return iM45322I2;
            case 60:
                if (i15 != 2) {
                    return i11;
                }
                Object objM45623P = m45623P(obj, i14, i18);
                int iM45328O = AbstractC12540e.m45328O(objM45623P, m45660v(i18), bArr, i11, i12, aVar);
                m45647m0(obj, i14, i18, objM45623P);
                return iM45328O;
            case 61:
                if (i15 != 2) {
                    return i11;
                }
                int iM45332c = AbstractC12540e.m45332c(bArr, i11, aVar);
                unsafe.putObject(obj, j11, aVar.f37570c);
                unsafe.putInt(obj, j12, i14);
                return iM45332c;
            case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
                if (i15 != 0) {
                    return i11;
                }
                int iM45322I3 = AbstractC12540e.m45322I(bArr, i11, aVar);
                int i25 = aVar.f37568a;
                AbstractC12579v.c cVarM45657t = m45657t(i18);
                if (cVarM45657t != null && !cVarM45657t.mo40530a(i25)) {
                    m45610w(obj).m45396n(i13, Long.valueOf(i25));
                    return iM45322I3;
                }
                unsafe.putObject(obj, j11, Integer.valueOf(i25));
                unsafe.putInt(obj, j12, i14);
                return iM45322I3;
            case 66:
                if (i15 != 0) {
                    return i11;
                }
                int iM45322I4 = AbstractC12540e.m45322I(bArr, i11, aVar);
                unsafe.putObject(obj, j11, Integer.valueOf(AbstractC12552i.m45435a(aVar.f37568a)));
                unsafe.putInt(obj, j12, i14);
                return iM45322I4;
            case 67:
                if (i15 != 0) {
                    return i11;
                }
                int iM45325L3 = AbstractC12540e.m45325L(bArr, i11, aVar);
                unsafe.putObject(obj, j11, Long.valueOf(AbstractC12552i.m45436b(aVar.f37569b)));
                unsafe.putInt(obj, j12, i14);
                return iM45325L3;
            case 68:
                if (i15 == 3) {
                    Object objM45623P2 = m45623P(obj, i14, i18);
                    int iM45327N = AbstractC12540e.m45327N(objM45623P2, m45660v(i18), bArr, i11, i12, (i13 & (-8)) | 4, aVar);
                    m45647m0(obj, i14, i18, objM45623P2);
                    return iM45327N;
                }
                break;
        }
        return i11;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.protobuf.InterfaceC12586y0
    /* renamed from: d */
    public int mo45631d(Object obj) {
        int i11;
        int iM44961j;
        int iM44969r;
        int iM44976y;
        int iM45249i;
        int iM44946P;
        int iM44948R;
        C12566o0 c12566o0 = this;
        Object obj2 = obj;
        Unsafe unsafe = f37676s;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 1048575;
        int i15 = 0;
        int i16 = 0;
        while (i13 < c12566o0.f37677a.length) {
            int iM45649o0 = c12566o0.m45649o0(i13);
            int iM45607n0 = m45607n0(iM45649o0);
            int iM45624T = c12566o0.m45624T(i13);
            int i17 = c12566o0.f37677a[i13 + 2];
            int i18 = i17 & i12;
            if (iM45607n0 <= 17) {
                if (i18 != i14) {
                    i15 = i18 == i12 ? 0 : unsafe.getInt(obj2, i18);
                    i14 = i18;
                }
                i11 = 1 << (i17 >>> 20);
            } else {
                i11 = 0;
            }
            int i19 = i16;
            long jM45598U = m45598U(iM45649o0);
            if (iM45607n0 < FieldType.DOUBLE_LIST_PACKED.m45031id() || iM45607n0 > FieldType.SINT64_LIST_PACKED.m45031id()) {
                i18 = 0;
            }
            switch (iM45607n0) {
                case 0:
                    if (c12566o0.m45614B(obj2, i13, i14, i15, i11)) {
                        iM44961j = CodedOutputStream.m44961j(iM45624T, 0.0d);
                        i16 = i19 + iM44961j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 1:
                    if (c12566o0.m45614B(obj2, i13, i14, i15, i11)) {
                        iM44969r = CodedOutputStream.m44969r(iM45624T, 0.0f);
                        i16 = i19 + iM44969r;
                        c12566o0 = this;
                        obj2 = obj;
                        break;
                    }
                    c12566o0 = this;
                    obj2 = obj;
                    i16 = i19;
                    break;
                case 2:
                    if (c12566o0.m45614B(obj2, i13, i14, i15, i11)) {
                        iM44976y = CodedOutputStream.m44976y(iM45624T, unsafe.getLong(obj2, jM45598U));
                        i16 = i19 + iM44976y;
                        c12566o0 = this;
                        break;
                    }
                    c12566o0 = this;
                    i16 = i19;
                    break;
                case 3:
                    if (c12566o0.m45614B(obj2, i13, i14, i15, i11)) {
                        iM44976y = CodedOutputStream.m44949S(iM45624T, unsafe.getLong(obj2, jM45598U));
                        i16 = i19 + iM44976y;
                        c12566o0 = this;
                        break;
                    }
                    c12566o0 = this;
                    i16 = i19;
                    break;
                case 4:
                    if (c12566o0.m45614B(obj2, i13, i14, i15, i11)) {
                        iM44976y = CodedOutputStream.m44974w(iM45624T, unsafe.getInt(obj2, jM45598U));
                        i16 = i19 + iM44976y;
                        c12566o0 = this;
                        break;
                    }
                    c12566o0 = this;
                    i16 = i19;
                    break;
                case 5:
                    if (c12566o0.m45614B(obj2, i13, i14, i15, i11)) {
                        iM44969r = CodedOutputStream.m44967p(iM45624T, 0L);
                        i16 = i19 + iM44969r;
                        c12566o0 = this;
                        obj2 = obj;
                        break;
                    }
                    c12566o0 = this;
                    obj2 = obj;
                    i16 = i19;
                    break;
                case 6:
                    if (c12566o0.m45614B(obj2, i13, i14, i15, i11)) {
                        iM44969r = CodedOutputStream.m44965n(iM45624T, 0);
                        i16 = i19 + iM44969r;
                        c12566o0 = this;
                        obj2 = obj;
                        break;
                    }
                    c12566o0 = this;
                    obj2 = obj;
                    i16 = i19;
                    break;
                case 7:
                    if (c12566o0.m45614B(obj2, i13, i14, i15, i11)) {
                        iM44969r = CodedOutputStream.m44956e(iM45624T, true);
                        i16 = i19 + iM44969r;
                        c12566o0 = this;
                        obj2 = obj;
                        break;
                    }
                    c12566o0 = this;
                    obj2 = obj;
                    i16 = i19;
                    break;
                case 8:
                    if (c12566o0.m45614B(obj2, i13, i14, i15, i11)) {
                        Object object = unsafe.getObject(obj2, jM45598U);
                        iM44976y = object instanceof ByteString ? CodedOutputStream.m44959h(iM45624T, (ByteString) object) : CodedOutputStream.m44944N(iM45624T, (String) object);
                        i16 = i19 + iM44976y;
                        c12566o0 = this;
                        break;
                    }
                    c12566o0 = this;
                    i16 = i19;
                    break;
                case 9:
                    if (c12566o0.m45614B(obj2, i13, i14, i15, i11)) {
                        iM44961j = AbstractC12530a1.m45255o(iM45624T, unsafe.getObject(obj2, jM45598U), c12566o0.m45660v(i13));
                        i16 = i19 + iM44961j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 10:
                    if (c12566o0.m45614B(obj2, i13, i14, i15, i11)) {
                        iM44976y = CodedOutputStream.m44959h(iM45624T, (ByteString) unsafe.getObject(obj2, jM45598U));
                        i16 = i19 + iM44976y;
                        c12566o0 = this;
                        break;
                    }
                    c12566o0 = this;
                    i16 = i19;
                    break;
                case 11:
                    if (c12566o0.m45614B(obj2, i13, i14, i15, i11)) {
                        iM44976y = CodedOutputStream.m44947Q(iM45624T, unsafe.getInt(obj2, jM45598U));
                        i16 = i19 + iM44976y;
                        c12566o0 = this;
                        break;
                    }
                    c12566o0 = this;
                    i16 = i19;
                    break;
                case 12:
                    if (c12566o0.m45614B(obj2, i13, i14, i15, i11)) {
                        iM44976y = CodedOutputStream.m44963l(iM45624T, unsafe.getInt(obj2, jM45598U));
                        i16 = i19 + iM44976y;
                        c12566o0 = this;
                        break;
                    }
                    c12566o0 = this;
                    i16 = i19;
                    break;
                case 13:
                    if (c12566o0.m45614B(obj2, i13, i14, i15, i11)) {
                        iM44969r = CodedOutputStream.m44936F(iM45624T, 0);
                        i16 = i19 + iM44969r;
                        c12566o0 = this;
                        obj2 = obj;
                        break;
                    }
                    c12566o0 = this;
                    obj2 = obj;
                    i16 = i19;
                    break;
                case 14:
                    if (c12566o0.m45614B(obj2, i13, i14, i15, i11)) {
                        iM44969r = CodedOutputStream.m44938H(iM45624T, 0L);
                        i16 = i19 + iM44969r;
                        c12566o0 = this;
                        obj2 = obj;
                        break;
                    }
                    c12566o0 = this;
                    obj2 = obj;
                    i16 = i19;
                    break;
                case 15:
                    if (c12566o0.m45614B(obj2, i13, i14, i15, i11)) {
                        iM44976y = CodedOutputStream.m44940J(iM45624T, unsafe.getInt(obj2, jM45598U));
                        i16 = i19 + iM44976y;
                        c12566o0 = this;
                        break;
                    }
                    c12566o0 = this;
                    i16 = i19;
                    break;
                case 16:
                    if (c12566o0.m45614B(obj2, i13, i14, i15, i11)) {
                        iM44976y = CodedOutputStream.m44942L(iM45624T, unsafe.getLong(obj2, jM45598U));
                        i16 = i19 + iM44976y;
                        c12566o0 = this;
                        break;
                    }
                    c12566o0 = this;
                    i16 = i19;
                    break;
                case 17:
                    if (c12566o0.m45614B(obj2, i13, i14, i15, i11)) {
                        iM44961j = CodedOutputStream.m44971t(iM45624T, (InterfaceC12560l0) unsafe.getObject(obj2, jM45598U), c12566o0.m45660v(i13));
                        i16 = i19 + iM44961j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 18:
                    iM44961j = AbstractC12530a1.m45248h(iM45624T, (List) unsafe.getObject(obj2, jM45598U), false);
                    i16 = i19 + iM44961j;
                    break;
                case 19:
                    iM44961j = AbstractC12530a1.m45246f(iM45624T, (List) unsafe.getObject(obj2, jM45598U), false);
                    i16 = i19 + iM44961j;
                    break;
                case 20:
                    iM44961j = AbstractC12530a1.m45253m(iM45624T, (List) unsafe.getObject(obj2, jM45598U), false);
                    i16 = i19 + iM44961j;
                    break;
                case 21:
                    iM44961j = AbstractC12530a1.m45264x(iM45624T, (List) unsafe.getObject(obj2, jM45598U), false);
                    i16 = i19 + iM44961j;
                    break;
                case 22:
                    iM44961j = AbstractC12530a1.m45251k(iM45624T, (List) unsafe.getObject(obj2, jM45598U), false);
                    i16 = i19 + iM44961j;
                    break;
                case 23:
                    iM44961j = AbstractC12530a1.m45248h(iM45624T, (List) unsafe.getObject(obj2, jM45598U), false);
                    i16 = i19 + iM44961j;
                    break;
                case 24:
                    iM44961j = AbstractC12530a1.m45246f(iM45624T, (List) unsafe.getObject(obj2, jM45598U), false);
                    i16 = i19 + iM44961j;
                    break;
                case 25:
                    iM44961j = AbstractC12530a1.m45238a(iM45624T, (List) unsafe.getObject(obj2, jM45598U), false);
                    i16 = i19 + iM44961j;
                    break;
                case 26:
                    iM44961j = AbstractC12530a1.m45261u(iM45624T, (List) unsafe.getObject(obj2, jM45598U));
                    i16 = i19 + iM44961j;
                    break;
                case C16177c9.f47433J /* 27 */:
                    iM44961j = AbstractC12530a1.m45256p(iM45624T, (List) unsafe.getObject(obj2, jM45598U), c12566o0.m45660v(i13));
                    i16 = i19 + iM44961j;
                    break;
                case 28:
                    iM44961j = AbstractC12530a1.m45242c(iM45624T, (List) unsafe.getObject(obj2, jM45598U));
                    i16 = i19 + iM44961j;
                    break;
                case C16177c9.f47434K /* 29 */:
                    iM44961j = AbstractC12530a1.m45262v(iM45624T, (List) unsafe.getObject(obj2, jM45598U), false);
                    i16 = i19 + iM44961j;
                    break;
                case C23082f.HIGH_LIMITED_APP_NUM /* 30 */:
                    iM44961j = AbstractC12530a1.m45244d(iM45624T, (List) unsafe.getObject(obj2, jM45598U), false);
                    i16 = i19 + iM44961j;
                    break;
                case 31:
                    iM44961j = AbstractC12530a1.m45246f(iM45624T, (List) unsafe.getObject(obj2, jM45598U), false);
                    i16 = i19 + iM44961j;
                    break;
                case 32:
                    iM44961j = AbstractC12530a1.m45248h(iM45624T, (List) unsafe.getObject(obj2, jM45598U), false);
                    i16 = i19 + iM44961j;
                    break;
                case 33:
                    iM44961j = AbstractC12530a1.m45257q(iM45624T, (List) unsafe.getObject(obj2, jM45598U), false);
                    i16 = i19 + iM44961j;
                    break;
                case 34:
                    iM44961j = AbstractC12530a1.m45259s(iM45624T, (List) unsafe.getObject(obj2, jM45598U), false);
                    i16 = i19 + iM44961j;
                    break;
                case C16177c9.f47435L /* 35 */:
                    iM45249i = AbstractC12530a1.m45249i((List) unsafe.getObject(obj2, jM45598U));
                    if (iM45249i > 0) {
                        if (c12566o0.f37685i) {
                            unsafe.putInt(obj2, i18, iM45249i);
                        }
                        iM44946P = CodedOutputStream.m44946P(iM45624T);
                        iM44948R = CodedOutputStream.m44948R(iM45249i);
                        i16 = i19 + iM44946P + iM44948R + iM45249i;
                        break;
                    }
                    i16 = i19;
                    break;
                case 36:
                    iM45249i = AbstractC12530a1.m45247g((List) unsafe.getObject(obj2, jM45598U));
                    if (iM45249i > 0) {
                        if (c12566o0.f37685i) {
                            unsafe.putInt(obj2, i18, iM45249i);
                        }
                        iM44946P = CodedOutputStream.m44946P(iM45624T);
                        iM44948R = CodedOutputStream.m44948R(iM45249i);
                        i16 = i19 + iM44946P + iM44948R + iM45249i;
                        break;
                    }
                    i16 = i19;
                    break;
                case 37:
                    iM45249i = AbstractC12530a1.m45254n((List) unsafe.getObject(obj2, jM45598U));
                    if (iM45249i > 0) {
                        if (c12566o0.f37685i) {
                            unsafe.putInt(obj2, i18, iM45249i);
                        }
                        iM44946P = CodedOutputStream.m44946P(iM45624T);
                        iM44948R = CodedOutputStream.m44948R(iM45249i);
                        i16 = i19 + iM44946P + iM44948R + iM45249i;
                        break;
                    }
                    i16 = i19;
                    break;
                case C16177c9.f47436M /* 38 */:
                    iM45249i = AbstractC12530a1.m45265y((List) unsafe.getObject(obj2, jM45598U));
                    if (iM45249i > 0) {
                        if (c12566o0.f37685i) {
                            unsafe.putInt(obj2, i18, iM45249i);
                        }
                        iM44946P = CodedOutputStream.m44946P(iM45624T);
                        iM44948R = CodedOutputStream.m44948R(iM45249i);
                        i16 = i19 + iM44946P + iM44948R + iM45249i;
                        break;
                    }
                    i16 = i19;
                    break;
                case 39:
                    iM45249i = AbstractC12530a1.m45252l((List) unsafe.getObject(obj2, jM45598U));
                    if (iM45249i > 0) {
                        if (c12566o0.f37685i) {
                            unsafe.putInt(obj2, i18, iM45249i);
                        }
                        iM44946P = CodedOutputStream.m44946P(iM45624T);
                        iM44948R = CodedOutputStream.m44948R(iM45249i);
                        i16 = i19 + iM44946P + iM44948R + iM45249i;
                        break;
                    }
                    i16 = i19;
                    break;
                case 40:
                    iM45249i = AbstractC12530a1.m45249i((List) unsafe.getObject(obj2, jM45598U));
                    if (iM45249i > 0) {
                        if (c12566o0.f37685i) {
                            unsafe.putInt(obj2, i18, iM45249i);
                        }
                        iM44946P = CodedOutputStream.m44946P(iM45624T);
                        iM44948R = CodedOutputStream.m44948R(iM45249i);
                        i16 = i19 + iM44946P + iM44948R + iM45249i;
                        break;
                    }
                    i16 = i19;
                    break;
                case 41:
                    iM45249i = AbstractC12530a1.m45247g((List) unsafe.getObject(obj2, jM45598U));
                    if (iM45249i > 0) {
                        if (c12566o0.f37685i) {
                            unsafe.putInt(obj2, i18, iM45249i);
                        }
                        iM44946P = CodedOutputStream.m44946P(iM45624T);
                        iM44948R = CodedOutputStream.m44948R(iM45249i);
                        i16 = i19 + iM44946P + iM44948R + iM45249i;
                        break;
                    }
                    i16 = i19;
                    break;
                case C16177c9.f47438O /* 42 */:
                    iM45249i = AbstractC12530a1.m45240b((List) unsafe.getObject(obj2, jM45598U));
                    if (iM45249i > 0) {
                        if (c12566o0.f37685i) {
                            unsafe.putInt(obj2, i18, iM45249i);
                        }
                        iM44946P = CodedOutputStream.m44946P(iM45624T);
                        iM44948R = CodedOutputStream.m44948R(iM45249i);
                        i16 = i19 + iM44946P + iM44948R + iM45249i;
                        break;
                    }
                    i16 = i19;
                    break;
                case 43:
                    iM45249i = AbstractC12530a1.m45263w((List) unsafe.getObject(obj2, jM45598U));
                    if (iM45249i > 0) {
                        if (c12566o0.f37685i) {
                            unsafe.putInt(obj2, i18, iM45249i);
                        }
                        iM44946P = CodedOutputStream.m44946P(iM45624T);
                        iM44948R = CodedOutputStream.m44948R(iM45249i);
                        i16 = i19 + iM44946P + iM44948R + iM45249i;
                        break;
                    }
                    i16 = i19;
                    break;
                case 44:
                    iM45249i = AbstractC12530a1.m45245e((List) unsafe.getObject(obj2, jM45598U));
                    if (iM45249i > 0) {
                        if (c12566o0.f37685i) {
                            unsafe.putInt(obj2, i18, iM45249i);
                        }
                        iM44946P = CodedOutputStream.m44946P(iM45624T);
                        iM44948R = CodedOutputStream.m44948R(iM45249i);
                        i16 = i19 + iM44946P + iM44948R + iM45249i;
                        break;
                    }
                    i16 = i19;
                    break;
                case 45:
                    iM45249i = AbstractC12530a1.m45247g((List) unsafe.getObject(obj2, jM45598U));
                    if (iM45249i > 0) {
                        if (c12566o0.f37685i) {
                            unsafe.putInt(obj2, i18, iM45249i);
                        }
                        iM44946P = CodedOutputStream.m44946P(iM45624T);
                        iM44948R = CodedOutputStream.m44948R(iM45249i);
                        i16 = i19 + iM44946P + iM44948R + iM45249i;
                        break;
                    }
                    i16 = i19;
                    break;
                case 46:
                    iM45249i = AbstractC12530a1.m45249i((List) unsafe.getObject(obj2, jM45598U));
                    if (iM45249i > 0) {
                        if (c12566o0.f37685i) {
                            unsafe.putInt(obj2, i18, iM45249i);
                        }
                        iM44946P = CodedOutputStream.m44946P(iM45624T);
                        iM44948R = CodedOutputStream.m44948R(iM45249i);
                        i16 = i19 + iM44946P + iM44948R + iM45249i;
                        break;
                    }
                    i16 = i19;
                    break;
                case 47:
                    iM45249i = AbstractC12530a1.m45258r((List) unsafe.getObject(obj2, jM45598U));
                    if (iM45249i > 0) {
                        if (c12566o0.f37685i) {
                            unsafe.putInt(obj2, i18, iM45249i);
                        }
                        iM44946P = CodedOutputStream.m44946P(iM45624T);
                        iM44948R = CodedOutputStream.m44948R(iM45249i);
                        i16 = i19 + iM44946P + iM44948R + iM45249i;
                        break;
                    }
                    i16 = i19;
                    break;
                case 48:
                    iM45249i = AbstractC12530a1.m45260t((List) unsafe.getObject(obj2, jM45598U));
                    if (iM45249i > 0) {
                        if (c12566o0.f37685i) {
                            unsafe.putInt(obj2, i18, iM45249i);
                        }
                        iM44946P = CodedOutputStream.m44946P(iM45624T);
                        iM44948R = CodedOutputStream.m44948R(iM45249i);
                        i16 = i19 + iM44946P + iM44948R + iM45249i;
                        break;
                    }
                    i16 = i19;
                    break;
                case 49:
                    iM44961j = AbstractC12530a1.m45250j(iM45624T, (List) unsafe.getObject(obj2, jM45598U), c12566o0.m45660v(i13));
                    i16 = i19 + iM44961j;
                    break;
                case C23082f.MEDIUM_LIMITED_APP_NUM /* 50 */:
                    iM44961j = c12566o0.f37693q.mo45413g(iM45624T, unsafe.getObject(obj2, jM45598U), c12566o0.m45659u(i13));
                    i16 = i19 + iM44961j;
                    break;
                case 51:
                    if (c12566o0.m45618I(obj2, iM45624T, i13)) {
                        iM44961j = CodedOutputStream.m44961j(iM45624T, 0.0d);
                        i16 = i19 + iM44961j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 52:
                    if (c12566o0.m45618I(obj2, iM45624T, i13)) {
                        iM44961j = CodedOutputStream.m44969r(iM45624T, 0.0f);
                        i16 = i19 + iM44961j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 53:
                    if (c12566o0.m45618I(obj2, iM45624T, i13)) {
                        iM44961j = CodedOutputStream.m44976y(iM45624T, m45603Z(obj2, jM45598U));
                        i16 = i19 + iM44961j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 54:
                    if (c12566o0.m45618I(obj2, iM45624T, i13)) {
                        iM44961j = CodedOutputStream.m44949S(iM45624T, m45603Z(obj2, jM45598U));
                        i16 = i19 + iM44961j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 55:
                    if (c12566o0.m45618I(obj2, iM45624T, i13)) {
                        iM44961j = CodedOutputStream.m44974w(iM45624T, m45602Y(obj2, jM45598U));
                        i16 = i19 + iM44961j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 56:
                    if (c12566o0.m45618I(obj2, iM45624T, i13)) {
                        iM44961j = CodedOutputStream.m44967p(iM45624T, 0L);
                        i16 = i19 + iM44961j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 57:
                    if (c12566o0.m45618I(obj2, iM45624T, i13)) {
                        iM44961j = CodedOutputStream.m44965n(iM45624T, 0);
                        i16 = i19 + iM44961j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 58:
                    if (c12566o0.m45618I(obj2, iM45624T, i13)) {
                        iM44961j = CodedOutputStream.m44956e(iM45624T, true);
                        i16 = i19 + iM44961j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 59:
                    if (c12566o0.m45618I(obj2, iM45624T, i13)) {
                        Object object2 = unsafe.getObject(obj2, jM45598U);
                        iM44961j = object2 instanceof ByteString ? CodedOutputStream.m44959h(iM45624T, (ByteString) object2) : CodedOutputStream.m44944N(iM45624T, (String) object2);
                        i16 = i19 + iM44961j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 60:
                    if (c12566o0.m45618I(obj2, iM45624T, i13)) {
                        iM44961j = AbstractC12530a1.m45255o(iM45624T, unsafe.getObject(obj2, jM45598U), c12566o0.m45660v(i13));
                        i16 = i19 + iM44961j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 61:
                    if (c12566o0.m45618I(obj2, iM45624T, i13)) {
                        iM44961j = CodedOutputStream.m44959h(iM45624T, (ByteString) unsafe.getObject(obj2, jM45598U));
                        i16 = i19 + iM44961j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 62:
                    if (c12566o0.m45618I(obj2, iM45624T, i13)) {
                        iM44961j = CodedOutputStream.m44947Q(iM45624T, m45602Y(obj2, jM45598U));
                        i16 = i19 + iM44961j;
                        break;
                    }
                    i16 = i19;
                    break;
                case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
                    if (c12566o0.m45618I(obj2, iM45624T, i13)) {
                        iM44961j = CodedOutputStream.m44963l(iM45624T, m45602Y(obj2, jM45598U));
                        i16 = i19 + iM44961j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 64:
                    if (c12566o0.m45618I(obj2, iM45624T, i13)) {
                        iM44961j = CodedOutputStream.m44936F(iM45624T, 0);
                        i16 = i19 + iM44961j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 65:
                    if (c12566o0.m45618I(obj2, iM45624T, i13)) {
                        iM44961j = CodedOutputStream.m44938H(iM45624T, 0L);
                        i16 = i19 + iM44961j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 66:
                    if (c12566o0.m45618I(obj2, iM45624T, i13)) {
                        iM44961j = CodedOutputStream.m44940J(iM45624T, m45602Y(obj2, jM45598U));
                        i16 = i19 + iM44961j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 67:
                    if (c12566o0.m45618I(obj2, iM45624T, i13)) {
                        iM44961j = CodedOutputStream.m44942L(iM45624T, m45603Z(obj2, jM45598U));
                        i16 = i19 + iM44961j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 68:
                    if (c12566o0.m45618I(obj2, iM45624T, i13)) {
                        iM44961j = CodedOutputStream.m44971t(iM45624T, (InterfaceC12560l0) unsafe.getObject(obj2, jM45598U), c12566o0.m45660v(i13));
                        i16 = i19 + iM44961j;
                        break;
                    }
                    i16 = i19;
                    break;
                default:
                    i16 = i19;
                    break;
            }
            i13 += 3;
            i12 = 1048575;
        }
        int iM45661x = i16 + c12566o0.m45661x(c12566o0.f37691o, obj2);
        return c12566o0.f37682f ? iM45661x + c12566o0.f37692p.mo45585b(obj2).m45682h() : iM45661x;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: d0 */
    public final int m45632d0(Object obj, byte[] bArr, int i11, int i12, int i13, int i14, int i15, int i16, long j11, int i17, long j12, AbstractC12540e.a aVar) throws InvalidProtocolBufferException {
        int iM45323J;
        Unsafe unsafe = f37676s;
        AbstractC12579v.e eVarMo45204a = (AbstractC12579v.e) unsafe.getObject(obj, j12);
        if (!eVarMo45204a.mo45207j()) {
            int size = eVarMo45204a.size();
            eVarMo45204a = eVarMo45204a.mo45204a(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j12, eVarMo45204a);
        }
        AbstractC12579v.e eVar = eVarMo45204a;
        switch (i17) {
            case 18:
            case C16177c9.f47435L /* 35 */:
                if (i15 == 2) {
                    return AbstractC12540e.m45348s(bArr, i11, eVar, aVar);
                }
                if (i15 == 1) {
                    return AbstractC12540e.m45335f(i13, bArr, i11, i12, eVar, aVar);
                }
                return i11;
            case 19:
            case 36:
                if (i15 == 2) {
                    return AbstractC12540e.m45351v(bArr, i11, eVar, aVar);
                }
                if (i15 == 5) {
                    return AbstractC12540e.m45342m(i13, bArr, i11, i12, eVar, aVar);
                }
                return i11;
            case 20:
            case 21:
            case 37:
            case C16177c9.f47436M /* 38 */:
                if (i15 == 2) {
                    return AbstractC12540e.m45355z(bArr, i11, eVar, aVar);
                }
                if (i15 == 0) {
                    return AbstractC12540e.m45326M(i13, bArr, i11, i12, eVar, aVar);
                }
                return i11;
            case 22:
            case C16177c9.f47434K /* 29 */:
            case 39:
            case 43:
                if (i15 == 2) {
                    return AbstractC12540e.m45354y(bArr, i11, eVar, aVar);
                }
                if (i15 == 0) {
                    return AbstractC12540e.m45323J(i13, bArr, i11, i12, eVar, aVar);
                }
                return i11;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i15 == 2) {
                    return AbstractC12540e.m45350u(bArr, i11, eVar, aVar);
                }
                if (i15 == 1) {
                    return AbstractC12540e.m45340k(i13, bArr, i11, i12, eVar, aVar);
                }
                return i11;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i15 == 2) {
                    return AbstractC12540e.m45349t(bArr, i11, eVar, aVar);
                }
                if (i15 == 5) {
                    return AbstractC12540e.m45338i(i13, bArr, i11, i12, eVar, aVar);
                }
                return i11;
            case 25:
            case C16177c9.f47438O /* 42 */:
                if (i15 == 2) {
                    return AbstractC12540e.m45347r(bArr, i11, eVar, aVar);
                }
                if (i15 == 0) {
                    return AbstractC12540e.m45331b(i13, bArr, i11, i12, eVar, aVar);
                }
                return i11;
            case 26:
                if (i15 == 2) {
                    return (j11 & 536870912) == 0 ? AbstractC12540e.m45317D(i13, bArr, i11, i12, eVar, aVar) : AbstractC12540e.m45318E(i13, bArr, i11, i12, eVar, aVar);
                }
                return i11;
            case C16177c9.f47433J /* 27 */:
                if (i15 == 2) {
                    return AbstractC12540e.m45346q(m45660v(i16), i13, bArr, i11, i12, eVar, aVar);
                }
                return i11;
            case 28:
                if (i15 == 2) {
                    return AbstractC12540e.m45333d(i13, bArr, i11, i12, eVar, aVar);
                }
                return i11;
            case C23082f.HIGH_LIMITED_APP_NUM /* 30 */:
            case 44:
                if (i15 != 2) {
                    if (i15 == 0) {
                        iM45323J = AbstractC12540e.m45323J(i13, bArr, i11, i12, eVar, aVar);
                    }
                    return i11;
                }
                iM45323J = AbstractC12540e.m45354y(bArr, i11, eVar, aVar);
                AbstractC12530a1.m45266z(obj, i14, eVar, m45657t(i16), null, this.f37691o);
                return iM45323J;
            case 33:
            case 47:
                if (i15 == 2) {
                    return AbstractC12540e.m45352w(bArr, i11, eVar, aVar);
                }
                if (i15 == 0) {
                    return AbstractC12540e.m45314A(i13, bArr, i11, i12, eVar, aVar);
                }
                return i11;
            case 34:
            case 48:
                if (i15 == 2) {
                    return AbstractC12540e.m45353x(bArr, i11, eVar, aVar);
                }
                if (i15 == 0) {
                    return AbstractC12540e.m45315B(i13, bArr, i11, i12, eVar, aVar);
                }
                return i11;
            case 49:
                if (i15 == 3) {
                    return AbstractC12540e.m45344o(m45660v(i16), i13, bArr, i11, i12, eVar, aVar);
                }
                return i11;
            default:
                return i11;
        }
    }

    @Override // com.google.protobuf.InterfaceC12586y0
    /* renamed from: e */
    public Object mo45633e() {
        return this.f37689m.mo45668a(this.f37681e);
    }

    /* renamed from: e0 */
    public final int m45634e0(int i11) {
        if (i11 < this.f37679c || i11 > this.f37680d) {
            return -1;
        }
        return m45644k0(i11, 0);
    }

    @Override // com.google.protobuf.InterfaceC12586y0
    /* renamed from: f */
    public int mo45635f(Object obj) {
        int i11;
        int iM45712f;
        int length = this.f37677a.length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int iM45649o0 = m45649o0(i13);
            int iM45624T = m45624T(i13);
            long jM45598U = m45598U(iM45649o0);
            int iHashCode = 37;
            switch (m45607n0(iM45649o0)) {
                case 0:
                    i11 = i12 * 53;
                    iM45712f = AbstractC12579v.m45712f(Double.doubleToLongBits(AbstractC12554i1.m45488A(obj, jM45598U)));
                    i12 = i11 + iM45712f;
                    break;
                case 1:
                    i11 = i12 * 53;
                    iM45712f = Float.floatToIntBits(AbstractC12554i1.m45489B(obj, jM45598U));
                    i12 = i11 + iM45712f;
                    break;
                case 2:
                    i11 = i12 * 53;
                    iM45712f = AbstractC12579v.m45712f(AbstractC12554i1.m45492E(obj, jM45598U));
                    i12 = i11 + iM45712f;
                    break;
                case 3:
                    i11 = i12 * 53;
                    iM45712f = AbstractC12579v.m45712f(AbstractC12554i1.m45492E(obj, jM45598U));
                    i12 = i11 + iM45712f;
                    break;
                case 4:
                    i11 = i12 * 53;
                    iM45712f = AbstractC12554i1.m45490C(obj, jM45598U);
                    i12 = i11 + iM45712f;
                    break;
                case 5:
                    i11 = i12 * 53;
                    iM45712f = AbstractC12579v.m45712f(AbstractC12554i1.m45492E(obj, jM45598U));
                    i12 = i11 + iM45712f;
                    break;
                case 6:
                    i11 = i12 * 53;
                    iM45712f = AbstractC12554i1.m45490C(obj, jM45598U);
                    i12 = i11 + iM45712f;
                    break;
                case 7:
                    i11 = i12 * 53;
                    iM45712f = AbstractC12579v.m45709c(AbstractC12554i1.m45532t(obj, jM45598U));
                    i12 = i11 + iM45712f;
                    break;
                case 8:
                    i11 = i12 * 53;
                    iM45712f = ((String) AbstractC12554i1.m45494G(obj, jM45598U)).hashCode();
                    i12 = i11 + iM45712f;
                    break;
                case 9:
                    Object objM45494G = AbstractC12554i1.m45494G(obj, jM45598U);
                    if (objM45494G != null) {
                        iHashCode = objM45494G.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode;
                    break;
                case 10:
                    i11 = i12 * 53;
                    iM45712f = AbstractC12554i1.m45494G(obj, jM45598U).hashCode();
                    i12 = i11 + iM45712f;
                    break;
                case 11:
                    i11 = i12 * 53;
                    iM45712f = AbstractC12554i1.m45490C(obj, jM45598U);
                    i12 = i11 + iM45712f;
                    break;
                case 12:
                    i11 = i12 * 53;
                    iM45712f = AbstractC12554i1.m45490C(obj, jM45598U);
                    i12 = i11 + iM45712f;
                    break;
                case 13:
                    i11 = i12 * 53;
                    iM45712f = AbstractC12554i1.m45490C(obj, jM45598U);
                    i12 = i11 + iM45712f;
                    break;
                case 14:
                    i11 = i12 * 53;
                    iM45712f = AbstractC12579v.m45712f(AbstractC12554i1.m45492E(obj, jM45598U));
                    i12 = i11 + iM45712f;
                    break;
                case 15:
                    i11 = i12 * 53;
                    iM45712f = AbstractC12554i1.m45490C(obj, jM45598U);
                    i12 = i11 + iM45712f;
                    break;
                case 16:
                    i11 = i12 * 53;
                    iM45712f = AbstractC12579v.m45712f(AbstractC12554i1.m45492E(obj, jM45598U));
                    i12 = i11 + iM45712f;
                    break;
                case 17:
                    Object objM45494G2 = AbstractC12554i1.m45494G(obj, jM45598U);
                    if (objM45494G2 != null) {
                        iHashCode = objM45494G2.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case C16177c9.f47433J /* 27 */:
                case 28:
                case C16177c9.f47434K /* 29 */:
                case C23082f.HIGH_LIMITED_APP_NUM /* 30 */:
                case 31:
                case 32:
                case 33:
                case 34:
                case C16177c9.f47435L /* 35 */:
                case 36:
                case 37:
                case C16177c9.f47436M /* 38 */:
                case 39:
                case 40:
                case 41:
                case C16177c9.f47438O /* 42 */:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i11 = i12 * 53;
                    iM45712f = AbstractC12554i1.m45494G(obj, jM45598U).hashCode();
                    i12 = i11 + iM45712f;
                    break;
                case C23082f.MEDIUM_LIMITED_APP_NUM /* 50 */:
                    i11 = i12 * 53;
                    iM45712f = AbstractC12554i1.m45494G(obj, jM45598U).hashCode();
                    i12 = i11 + iM45712f;
                    break;
                case 51:
                    if (m45618I(obj, iM45624T, i13)) {
                        i11 = i12 * 53;
                        iM45712f = AbstractC12579v.m45712f(Double.doubleToLongBits(m45600W(obj, jM45598U)));
                        i12 = i11 + iM45712f;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (m45618I(obj, iM45624T, i13)) {
                        i11 = i12 * 53;
                        iM45712f = Float.floatToIntBits(m45601X(obj, jM45598U));
                        i12 = i11 + iM45712f;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (m45618I(obj, iM45624T, i13)) {
                        i11 = i12 * 53;
                        iM45712f = AbstractC12579v.m45712f(m45603Z(obj, jM45598U));
                        i12 = i11 + iM45712f;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (m45618I(obj, iM45624T, i13)) {
                        i11 = i12 * 53;
                        iM45712f = AbstractC12579v.m45712f(m45603Z(obj, jM45598U));
                        i12 = i11 + iM45712f;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (m45618I(obj, iM45624T, i13)) {
                        i11 = i12 * 53;
                        iM45712f = m45602Y(obj, jM45598U);
                        i12 = i11 + iM45712f;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (m45618I(obj, iM45624T, i13)) {
                        i11 = i12 * 53;
                        iM45712f = AbstractC12579v.m45712f(m45603Z(obj, jM45598U));
                        i12 = i11 + iM45712f;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (m45618I(obj, iM45624T, i13)) {
                        i11 = i12 * 53;
                        iM45712f = m45602Y(obj, jM45598U);
                        i12 = i11 + iM45712f;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (m45618I(obj, iM45624T, i13)) {
                        i11 = i12 * 53;
                        iM45712f = AbstractC12579v.m45709c(m45599V(obj, jM45598U));
                        i12 = i11 + iM45712f;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (m45618I(obj, iM45624T, i13)) {
                        i11 = i12 * 53;
                        iM45712f = ((String) AbstractC12554i1.m45494G(obj, jM45598U)).hashCode();
                        i12 = i11 + iM45712f;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (m45618I(obj, iM45624T, i13)) {
                        i11 = i12 * 53;
                        iM45712f = AbstractC12554i1.m45494G(obj, jM45598U).hashCode();
                        i12 = i11 + iM45712f;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (m45618I(obj, iM45624T, i13)) {
                        i11 = i12 * 53;
                        iM45712f = AbstractC12554i1.m45494G(obj, jM45598U).hashCode();
                        i12 = i11 + iM45712f;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (m45618I(obj, iM45624T, i13)) {
                        i11 = i12 * 53;
                        iM45712f = m45602Y(obj, jM45598U);
                        i12 = i11 + iM45712f;
                        break;
                    } else {
                        break;
                    }
                case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
                    if (m45618I(obj, iM45624T, i13)) {
                        i11 = i12 * 53;
                        iM45712f = m45602Y(obj, jM45598U);
                        i12 = i11 + iM45712f;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (m45618I(obj, iM45624T, i13)) {
                        i11 = i12 * 53;
                        iM45712f = m45602Y(obj, jM45598U);
                        i12 = i11 + iM45712f;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (m45618I(obj, iM45624T, i13)) {
                        i11 = i12 * 53;
                        iM45712f = AbstractC12579v.m45712f(m45603Z(obj, jM45598U));
                        i12 = i11 + iM45712f;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (m45618I(obj, iM45624T, i13)) {
                        i11 = i12 * 53;
                        iM45712f = m45602Y(obj, jM45598U);
                        i12 = i11 + iM45712f;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (m45618I(obj, iM45624T, i13)) {
                        i11 = i12 * 53;
                        iM45712f = AbstractC12579v.m45712f(m45603Z(obj, jM45598U));
                        i12 = i11 + iM45712f;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (m45618I(obj, iM45624T, i13)) {
                        i11 = i12 * 53;
                        iM45712f = AbstractC12554i1.m45494G(obj, jM45598U).hashCode();
                        i12 = i11 + iM45712f;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int iHashCode2 = (i12 * 53) + this.f37691o.mo45366d(obj).hashCode();
        return this.f37682f ? (iHashCode2 * 53) + this.f37692p.mo45585b(obj).hashCode() : iHashCode2;
    }

    /* renamed from: f0 */
    public final int m45636f0(int i11, int i12) {
        if (i11 < this.f37679c || i11 > this.f37680d) {
            return -1;
        }
        return m45644k0(i11, i12);
    }

    @Override // com.google.protobuf.InterfaceC12586y0
    /* renamed from: g */
    public boolean mo45637g(Object obj, Object obj2) {
        int length = this.f37677a.length;
        for (int i11 = 0; i11 < length; i11 += 3) {
            if (!m45650p(obj, obj2, i11)) {
                return false;
            }
        }
        if (!this.f37691o.mo45366d(obj).equals(this.f37691o.mo45366d(obj2))) {
            return false;
        }
        if (this.f37682f) {
            return this.f37692p.mo45585b(obj).equals(this.f37692p.mo45585b(obj2));
        }
        return true;
    }

    /* renamed from: g0 */
    public final int m45638g0(int i11) {
        return this.f37677a[i11 + 2];
    }

    @Override // com.google.protobuf.InterfaceC12586y0
    /* renamed from: h */
    public void mo45639h(Object obj, Writer writer) {
        if (writer.mo45187t() == Writer.FieldOrder.DESCENDING) {
            m45653q0(obj, writer);
        } else {
            m45651p0(obj, writer);
        }
    }

    @Override // com.google.protobuf.InterfaceC12586y0
    /* renamed from: i */
    public void mo45640i(Object obj, byte[] bArr, int i11, int i12, AbstractC12540e.a aVar) {
        m45628b0(obj, bArr, i11, i12, 0, aVar);
    }

    /* renamed from: i0 */
    public final void m45641i0(Object obj, int i11) {
        int iM45638g0 = m45638g0(i11);
        long j11 = 1048575 & iM45638g0;
        if (j11 == 1048575) {
            return;
        }
        AbstractC12554i1.m45508U(obj, j11, (1 << (iM45638g0 >>> 20)) | AbstractC12554i1.m45490C(obj, j11));
    }

    /* renamed from: j */
    public final boolean m45642j(Object obj, Object obj2, int i11) {
        return m45613A(obj, i11) == m45613A(obj2, i11);
    }

    /* renamed from: j0 */
    public final void m45643j0(Object obj, int i11, int i12) {
        AbstractC12554i1.m45508U(obj, m45638g0(i12) & 1048575, i11);
    }

    /* renamed from: k0 */
    public final int m45644k0(int i11, int i12) {
        int length = (this.f37677a.length / 3) - 1;
        while (i12 <= length) {
            int i13 = (length + i12) >>> 1;
            int i14 = i13 * 3;
            int iM45624T = m45624T(i14);
            if (i11 == iM45624T) {
                return i14;
            }
            if (i11 < iM45624T) {
                length = i13 - 1;
            } else {
                i12 = i13 + 1;
            }
        }
        return -1;
    }

    /* renamed from: l0 */
    public final void m45645l0(Object obj, int i11, Object obj2) {
        f37676s.putObject(obj, m45598U(m45649o0(i11)), obj2);
        m45641i0(obj, i11);
    }

    /* renamed from: m */
    public final int m45646m(byte[] bArr, int i11, int i12, C12544f0.a aVar, Map map, AbstractC12540e.a aVar2) throws InvalidProtocolBufferException {
        int iM45322I = AbstractC12540e.m45322I(bArr, i11, aVar2);
        int i13 = aVar2.f37568a;
        if (i13 < 0 || i13 > i12 - iM45322I) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i14 = iM45322I + i13;
        Object obj = aVar.f37581b;
        Object obj2 = aVar.f37583d;
        while (iM45322I < i14) {
            int iM45321H = iM45322I + 1;
            int i15 = bArr[iM45322I];
            if (i15 < 0) {
                iM45321H = AbstractC12540e.m45321H(i15, bArr, iM45321H, aVar2);
                i15 = aVar2.f37568a;
            }
            int i16 = iM45321H;
            int i17 = i15 >>> 3;
            int i18 = i15 & 7;
            if (i17 != 1) {
                if (i17 == 2 && i18 == aVar.f37582c.getWireType()) {
                    iM45322I = m45648n(bArr, i16, i12, aVar.f37582c, aVar.f37583d.getClass(), aVar2);
                    obj2 = aVar2.f37570c;
                } else {
                    iM45322I = AbstractC12540e.m45329P(i15, bArr, i16, i12, aVar2);
                }
            } else if (i18 == aVar.f37580a.getWireType()) {
                iM45322I = m45648n(bArr, i16, i12, aVar.f37580a, null, aVar2);
                obj = aVar2.f37570c;
            } else {
                iM45322I = AbstractC12540e.m45329P(i15, bArr, i16, i12, aVar2);
            }
        }
        if (iM45322I != i14) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        map.put(obj, obj2);
        return i14;
    }

    /* renamed from: m0 */
    public final void m45647m0(Object obj, int i11, int i12, Object obj2) {
        f37676s.putObject(obj, m45598U(m45649o0(i12)), obj2);
        m45643j0(obj, i11, i12);
    }

    /* renamed from: n */
    public final int m45648n(byte[] bArr, int i11, int i12, WireFormat.FieldType fieldType, Class cls, AbstractC12540e.a aVar) {
        switch (a.f37694a[fieldType.ordinal()]) {
            case 1:
                int iM45325L = AbstractC12540e.m45325L(bArr, i11, aVar);
                aVar.f37570c = Boolean.valueOf(aVar.f37569b != 0);
                return iM45325L;
            case 2:
                return AbstractC12540e.m45332c(bArr, i11, aVar);
            case 3:
                aVar.f37570c = Double.valueOf(AbstractC12540e.m45334e(bArr, i11));
                return i11 + 8;
            case 4:
            case 5:
                aVar.f37570c = Integer.valueOf(AbstractC12540e.m45337h(bArr, i11));
                return i11 + 4;
            case 6:
            case 7:
                aVar.f37570c = Long.valueOf(AbstractC12540e.m45339j(bArr, i11));
                return i11 + 8;
            case 8:
                aVar.f37570c = Float.valueOf(AbstractC12540e.m45341l(bArr, i11));
                return i11 + 4;
            case 9:
            case 10:
            case 11:
                int iM45322I = AbstractC12540e.m45322I(bArr, i11, aVar);
                aVar.f37570c = Integer.valueOf(aVar.f37568a);
                return iM45322I;
            case 12:
            case 13:
                int iM45325L2 = AbstractC12540e.m45325L(bArr, i11, aVar);
                aVar.f37570c = Long.valueOf(aVar.f37569b);
                return iM45325L2;
            case 14:
                return AbstractC12540e.m45345p(C12580v0.m45716a().m45718c(cls), bArr, i11, i12, aVar);
            case 15:
                int iM45322I2 = AbstractC12540e.m45322I(bArr, i11, aVar);
                aVar.f37570c = Integer.valueOf(AbstractC12552i.m45435a(aVar.f37568a));
                return iM45322I2;
            case 16:
                int iM45325L3 = AbstractC12540e.m45325L(bArr, i11, aVar);
                aVar.f37570c = Long.valueOf(AbstractC12552i.m45436b(aVar.f37569b));
                return iM45325L3;
            case 17:
                return AbstractC12540e.m45319F(bArr, i11, aVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    /* renamed from: o0 */
    public final int m45649o0(int i11) {
        return this.f37677a[i11 + 1];
    }

    /* renamed from: p */
    public final boolean m45650p(Object obj, Object obj2, int i11) {
        int iM45649o0 = m45649o0(i11);
        long jM45598U = m45598U(iM45649o0);
        switch (m45607n0(iM45649o0)) {
            case 0:
                if (!m45642j(obj, obj2, i11) || Double.doubleToLongBits(AbstractC12554i1.m45488A(obj, jM45598U)) != Double.doubleToLongBits(AbstractC12554i1.m45488A(obj2, jM45598U))) {
                }
                break;
            case 1:
                if (!m45642j(obj, obj2, i11) || Float.floatToIntBits(AbstractC12554i1.m45489B(obj, jM45598U)) != Float.floatToIntBits(AbstractC12554i1.m45489B(obj2, jM45598U))) {
                }
                break;
            case 2:
                if (!m45642j(obj, obj2, i11) || AbstractC12554i1.m45492E(obj, jM45598U) != AbstractC12554i1.m45492E(obj2, jM45598U)) {
                }
                break;
            case 3:
                if (!m45642j(obj, obj2, i11) || AbstractC12554i1.m45492E(obj, jM45598U) != AbstractC12554i1.m45492E(obj2, jM45598U)) {
                }
                break;
            case 4:
                if (!m45642j(obj, obj2, i11) || AbstractC12554i1.m45490C(obj, jM45598U) != AbstractC12554i1.m45490C(obj2, jM45598U)) {
                }
                break;
            case 5:
                if (!m45642j(obj, obj2, i11) || AbstractC12554i1.m45492E(obj, jM45598U) != AbstractC12554i1.m45492E(obj2, jM45598U)) {
                }
                break;
            case 6:
                if (!m45642j(obj, obj2, i11) || AbstractC12554i1.m45490C(obj, jM45598U) != AbstractC12554i1.m45490C(obj2, jM45598U)) {
                }
                break;
            case 7:
                if (!m45642j(obj, obj2, i11) || AbstractC12554i1.m45532t(obj, jM45598U) != AbstractC12554i1.m45532t(obj2, jM45598U)) {
                }
                break;
            case 8:
                if (!m45642j(obj, obj2, i11) || !AbstractC12530a1.m45219H(AbstractC12554i1.m45494G(obj, jM45598U), AbstractC12554i1.m45494G(obj2, jM45598U))) {
                }
                break;
            case 9:
                if (!m45642j(obj, obj2, i11) || !AbstractC12530a1.m45219H(AbstractC12554i1.m45494G(obj, jM45598U), AbstractC12554i1.m45494G(obj2, jM45598U))) {
                }
                break;
            case 10:
                if (!m45642j(obj, obj2, i11) || !AbstractC12530a1.m45219H(AbstractC12554i1.m45494G(obj, jM45598U), AbstractC12554i1.m45494G(obj2, jM45598U))) {
                }
                break;
            case 11:
                if (!m45642j(obj, obj2, i11) || AbstractC12554i1.m45490C(obj, jM45598U) != AbstractC12554i1.m45490C(obj2, jM45598U)) {
                }
                break;
            case 12:
                if (!m45642j(obj, obj2, i11) || AbstractC12554i1.m45490C(obj, jM45598U) != AbstractC12554i1.m45490C(obj2, jM45598U)) {
                }
                break;
            case 13:
                if (!m45642j(obj, obj2, i11) || AbstractC12554i1.m45490C(obj, jM45598U) != AbstractC12554i1.m45490C(obj2, jM45598U)) {
                }
                break;
            case 14:
                if (!m45642j(obj, obj2, i11) || AbstractC12554i1.m45492E(obj, jM45598U) != AbstractC12554i1.m45492E(obj2, jM45598U)) {
                }
                break;
            case 15:
                if (!m45642j(obj, obj2, i11) || AbstractC12554i1.m45490C(obj, jM45598U) != AbstractC12554i1.m45490C(obj2, jM45598U)) {
                }
                break;
            case 16:
                if (!m45642j(obj, obj2, i11) || AbstractC12554i1.m45492E(obj, jM45598U) != AbstractC12554i1.m45492E(obj2, jM45598U)) {
                }
                break;
            case 17:
                if (!m45642j(obj, obj2, i11) || !AbstractC12530a1.m45219H(AbstractC12554i1.m45494G(obj, jM45598U), AbstractC12554i1.m45494G(obj2, jM45598U))) {
                }
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
                if (!m45617H(obj, obj2, i11) || !AbstractC12530a1.m45219H(AbstractC12554i1.m45494G(obj, jM45598U), AbstractC12554i1.m45494G(obj2, jM45598U))) {
                }
                break;
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0022  */
    /* renamed from: p0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m45651p0(java.lang.Object r19, com.google.protobuf.Writer r20) {
        /*
            Method dump skipped, instructions count: 1416
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C12566o0.m45651p0(java.lang.Object, com.google.protobuf.Writer):void");
    }

    /* renamed from: q */
    public final Object m45652q(Object obj, int i11, Object obj2, AbstractC12542e1 abstractC12542e1, Object obj3) {
        AbstractC12579v.c cVarM45657t;
        int iM45624T = m45624T(i11);
        Object objM45494G = AbstractC12554i1.m45494G(obj, m45598U(m45649o0(i11)));
        return (objM45494G == null || (cVarM45657t = m45657t(i11)) == null) ? obj2 : m45654r(i11, iM45624T, this.f37693q.mo45409c(objM45494G), cVarM45657t, obj2, abstractC12542e1, obj3);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /* renamed from: q0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m45653q0(java.lang.Object r11, com.google.protobuf.Writer r12) {
        /*
            Method dump skipped, instructions count: 1586
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C12566o0.m45653q0(java.lang.Object, com.google.protobuf.Writer):void");
    }

    /* renamed from: r */
    public final Object m45654r(int i11, int i12, Map map, AbstractC12579v.c cVar, Object obj, AbstractC12542e1 abstractC12542e1, Object obj2) {
        C12544f0.a aVarMo45408b = this.f37693q.mo45408b(m45659u(i11));
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!cVar.mo40530a(((Integer) entry.getValue()).intValue())) {
                if (obj == null) {
                    obj = abstractC12542e1.mo45365c(obj2);
                }
                ByteString.C12482g c12482gNewCodedBuilder = ByteString.newCodedBuilder(C12544f0.m45376b(aVarMo45408b, entry.getKey(), entry.getValue()));
                try {
                    C12544f0.m45378e(c12482gNewCodedBuilder.m44928b(), aVarMo45408b, entry.getKey(), entry.getValue());
                    abstractC12542e1.mo45363a(obj, i12, c12482gNewCodedBuilder.m44927a());
                    it.remove();
                } catch (IOException e11) {
                    throw new RuntimeException(e11);
                }
            }
        }
        return obj;
    }

    /* renamed from: r0 */
    public final void m45655r0(Writer writer, int i11, Object obj, int i12) {
        if (obj != null) {
            writer.mo45167O(i11, this.f37693q.mo45408b(m45659u(i12)), this.f37693q.mo45411e(obj));
        }
    }

    /* renamed from: s0 */
    public final void m45656s0(int i11, Object obj, Writer writer) {
        if (obj instanceof String) {
            writer.mo45172e(i11, (String) obj);
        } else {
            writer.mo45164L(i11, (ByteString) obj);
        }
    }

    /* renamed from: t */
    public final AbstractC12579v.c m45657t(int i11) {
        return (AbstractC12579v.c) this.f37678b[((i11 / 3) * 2) + 1];
    }

    /* renamed from: t0 */
    public final void m45658t0(AbstractC12542e1 abstractC12542e1, Object obj, Writer writer) {
        abstractC12542e1.mo45374l(abstractC12542e1.mo45366d(obj), writer);
    }

    /* renamed from: u */
    public final Object m45659u(int i11) {
        return this.f37678b[(i11 / 3) * 2];
    }

    /* renamed from: v */
    public final InterfaceC12586y0 m45660v(int i11) {
        int i12 = (i11 / 3) * 2;
        InterfaceC12586y0 interfaceC12586y0 = (InterfaceC12586y0) this.f37678b[i12];
        if (interfaceC12586y0 != null) {
            return interfaceC12586y0;
        }
        InterfaceC12586y0 interfaceC12586y0M45718c = C12580v0.m45716a().m45718c((Class) this.f37678b[i12 + 1]);
        this.f37678b[i12] = interfaceC12586y0M45718c;
        return interfaceC12586y0M45718c;
    }

    /* renamed from: x */
    public final int m45661x(AbstractC12542e1 abstractC12542e1, Object obj) {
        return abstractC12542e1.mo45367e(abstractC12542e1.mo45366d(obj));
    }
}
