package androidx.datastore.preferences.protobuf;

import android.support.v4.media.AbstractC0272a;
import androidx.datastore.preferences.protobuf.AbstractC1891e;
import androidx.datastore.preferences.protobuf.AbstractC1933w;
import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.C1898g0;
import androidx.datastore.preferences.protobuf.WireFormat;
import androidx.datastore.preferences.protobuf.Writer;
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

/* renamed from: androidx.datastore.preferences.protobuf.p0 */
/* loaded from: classes3.dex */
public final class C1920p0 implements InterfaceC1881a1 {

    /* renamed from: r */
    public static final int[] f6847r = new int[0];

    /* renamed from: s */
    public static final Unsafe f6848s = AbstractC1908j1.m8841H();

    /* renamed from: a */
    public final int[] f6849a;

    /* renamed from: b */
    public final Object[] f6850b;

    /* renamed from: c */
    public final int f6851c;

    /* renamed from: d */
    public final int f6852d;

    /* renamed from: e */
    public final InterfaceC1914m0 f6853e;

    /* renamed from: f */
    public final boolean f6854f;

    /* renamed from: g */
    public final boolean f6855g;

    /* renamed from: h */
    public final ProtoSyntax f6856h;

    /* renamed from: i */
    public final boolean f6857i;

    /* renamed from: j */
    public final int[] f6858j;

    /* renamed from: k */
    public final int f6859k;

    /* renamed from: l */
    public final int f6860l;

    /* renamed from: m */
    public final InterfaceC1924r0 f6861m;

    /* renamed from: n */
    public final InterfaceC1883b0 f6862n;

    /* renamed from: o */
    public final AbstractC1899g1 f6863o;

    /* renamed from: p */
    public final AbstractC1919p f6864p;

    /* renamed from: q */
    public final InterfaceC1901h0 f6865q;

    /* renamed from: androidx.datastore.preferences.protobuf.p0$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f6866a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f6866a = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6866a[WireFormat.FieldType.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6866a[WireFormat.FieldType.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6866a[WireFormat.FieldType.FIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6866a[WireFormat.FieldType.SFIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6866a[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6866a[WireFormat.FieldType.SFIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6866a[WireFormat.FieldType.FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f6866a[WireFormat.FieldType.ENUM.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f6866a[WireFormat.FieldType.INT32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f6866a[WireFormat.FieldType.UINT32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f6866a[WireFormat.FieldType.INT64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f6866a[WireFormat.FieldType.UINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f6866a[WireFormat.FieldType.MESSAGE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f6866a[WireFormat.FieldType.SINT32.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f6866a[WireFormat.FieldType.SINT64.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f6866a[WireFormat.FieldType.STRING.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public C1920p0(int[] iArr, Object[] objArr, int i11, int i12, InterfaceC1914m0 interfaceC1914m0, ProtoSyntax protoSyntax, boolean z11, int[] iArr2, int i13, int i14, InterfaceC1924r0 interfaceC1924r0, InterfaceC1883b0 interfaceC1883b0, AbstractC1899g1 abstractC1899g1, AbstractC1919p abstractC1919p, InterfaceC1901h0 interfaceC1901h0) {
        this.f6849a = iArr;
        this.f6850b = objArr;
        this.f6851c = i11;
        this.f6852d = i12;
        this.f6855g = interfaceC1914m0 instanceof GeneratedMessageLite;
        this.f6856h = protoSyntax;
        this.f6854f = abstractC1919p != null && abstractC1919p.mo8963e(interfaceC1914m0);
        this.f6857i = z11;
        this.f6858j = iArr2;
        this.f6859k = i13;
        this.f6860l = i14;
        this.f6861m = interfaceC1924r0;
        this.f6862n = interfaceC1883b0;
        this.f6863o = abstractC1899g1;
        this.f6864p = abstractC1919p;
        this.f6853e = interfaceC1914m0;
        this.f6865q = interfaceC1901h0;
    }

    /* renamed from: A */
    public static boolean m8969A(int i11) {
        return (i11 & UCCore.VERIFY_POLICY_PAK_QUICK) != 0;
    }

    /* renamed from: D */
    public static boolean m8970D(Object obj, int i11, InterfaceC1881a1 interfaceC1881a1) {
        return interfaceC1881a1.mo8443c(AbstractC1908j1.m8840G(obj, m8978X(i11)));
    }

    /* renamed from: E */
    public static boolean m8971E(int i11) {
        return (i11 & Integer.MIN_VALUE) != 0;
    }

    /* renamed from: H */
    public static boolean m8972H(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof GeneratedMessageLite) {
            return ((GeneratedMessageLite) obj).m8278C();
        }
        return true;
    }

    /* renamed from: K */
    public static boolean m8973K(int i11) {
        return (i11 & 268435456) != 0;
    }

    /* renamed from: L */
    public static long m8974L(Object obj, long j11) {
        return AbstractC1908j1.m8838E(obj, j11);
    }

    /* renamed from: T */
    public static C1920p0 m8975T(Class cls, InterfaceC1910k0 interfaceC1910k0, InterfaceC1924r0 interfaceC1924r0, InterfaceC1883b0 interfaceC1883b0, AbstractC1899g1 abstractC1899g1, AbstractC1919p abstractC1919p, InterfaceC1901h0 interfaceC1901h0) {
        if (interfaceC1910k0 instanceof C1938y0) {
            return m8977V((C1938y0) interfaceC1910k0, interfaceC1924r0, interfaceC1883b0, abstractC1899g1, abstractC1919p, interfaceC1901h0);
        }
        AbstractC0272a.m854a(interfaceC1910k0);
        return m8976U(null, interfaceC1924r0, interfaceC1883b0, abstractC1899g1, abstractC1919p, interfaceC1901h0);
    }

    /* renamed from: U */
    public static C1920p0 m8976U(AbstractC1893e1 abstractC1893e1, InterfaceC1924r0 interfaceC1924r0, InterfaceC1883b0 interfaceC1883b0, AbstractC1899g1 abstractC1899g1, AbstractC1919p abstractC1919p, InterfaceC1901h0 interfaceC1901h0) {
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0374  */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.datastore.preferences.protobuf.C1920p0 m8977V(androidx.datastore.preferences.protobuf.C1938y0 r33, androidx.datastore.preferences.protobuf.InterfaceC1924r0 r34, androidx.datastore.preferences.protobuf.InterfaceC1883b0 r35, androidx.datastore.preferences.protobuf.AbstractC1899g1 r36, androidx.datastore.preferences.protobuf.AbstractC1919p r37, androidx.datastore.preferences.protobuf.InterfaceC1901h0 r38) {
        /*
            Method dump skipped, instructions count: 1004
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C1920p0.m8977V(androidx.datastore.preferences.protobuf.y0, androidx.datastore.preferences.protobuf.r0, androidx.datastore.preferences.protobuf.b0, androidx.datastore.preferences.protobuf.g1, androidx.datastore.preferences.protobuf.p, androidx.datastore.preferences.protobuf.h0):androidx.datastore.preferences.protobuf.p0");
    }

    /* renamed from: X */
    public static long m8978X(int i11) {
        return i11 & 1048575;
    }

    /* renamed from: Y */
    public static boolean m8979Y(Object obj, long j11) {
        return ((Boolean) AbstractC1908j1.m8840G(obj, j11)).booleanValue();
    }

    /* renamed from: Z */
    public static double m8980Z(Object obj, long j11) {
        return ((Double) AbstractC1908j1.m8840G(obj, j11)).doubleValue();
    }

    /* renamed from: a0 */
    public static float m8981a0(Object obj, long j11) {
        return ((Float) AbstractC1908j1.m8840G(obj, j11)).floatValue();
    }

    /* renamed from: b0 */
    public static int m8982b0(Object obj, long j11) {
        return ((Integer) AbstractC1908j1.m8840G(obj, j11)).intValue();
    }

    /* renamed from: c0 */
    public static long m8983c0(Object obj, long j11) {
        return ((Long) AbstractC1908j1.m8840G(obj, j11)).longValue();
    }

    /* renamed from: l */
    public static boolean m8984l(Object obj, long j11) {
        return AbstractC1908j1.m8878t(obj, j11);
    }

    /* renamed from: m */
    public static void m8985m(Object obj) {
        if (m8972H(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    /* renamed from: o0 */
    public static Field m8986o0(Class cls, String str) {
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

    /* renamed from: p */
    public static double m8987p(Object obj, long j11) {
        return AbstractC1908j1.m8834A(obj, j11);
    }

    /* renamed from: t */
    public static float m8988t(Object obj, long j11) {
        return AbstractC1908j1.m8835B(obj, j11);
    }

    /* renamed from: u0 */
    public static int m8989u0(int i11) {
        return (i11 & 267386880) >>> 20;
    }

    /* renamed from: x */
    public static C1902h1 m8990x(Object obj) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        C1902h1 c1902h1 = generatedMessageLite.unknownFields;
        if (c1902h1 != C1902h1.m8645c()) {
            return c1902h1;
        }
        C1902h1 c1902h1M8649k = C1902h1.m8649k();
        generatedMessageLite.unknownFields = c1902h1M8649k;
        return c1902h1M8649k;
    }

    /* renamed from: z */
    public static int m8991z(Object obj, long j11) {
        return AbstractC1908j1.m8836C(obj, j11);
    }

    /* renamed from: A0 */
    public final void m8992A0(AbstractC1899g1 abstractC1899g1, Object obj, Writer writer) {
        abstractC1899g1.mo8636t(abstractC1899g1.mo8623g(obj), writer);
    }

    /* renamed from: B */
    public final boolean m8993B(Object obj, int i11) {
        boolean zEquals;
        int iM9013j0 = m9013j0(i11);
        long j11 = 1048575 & iM9013j0;
        if (j11 != 1048575) {
            return (AbstractC1908j1.m8836C(obj, j11) & (1 << (iM9013j0 >>> 20))) != 0;
        }
        int iM9031v0 = m9031v0(i11);
        long jM8978X = m8978X(iM9031v0);
        switch (m8989u0(iM9031v0)) {
            case 0:
                return Double.doubleToRawLongBits(AbstractC1908j1.m8834A(obj, jM8978X)) != 0;
            case 1:
                return Float.floatToRawIntBits(AbstractC1908j1.m8835B(obj, jM8978X)) != 0;
            case 2:
                return AbstractC1908j1.m8838E(obj, jM8978X) != 0;
            case 3:
                return AbstractC1908j1.m8838E(obj, jM8978X) != 0;
            case 4:
                return AbstractC1908j1.m8836C(obj, jM8978X) != 0;
            case 5:
                return AbstractC1908j1.m8838E(obj, jM8978X) != 0;
            case 6:
                return AbstractC1908j1.m8836C(obj, jM8978X) != 0;
            case 7:
                return AbstractC1908j1.m8878t(obj, jM8978X);
            case 8:
                Object objM8840G = AbstractC1908j1.m8840G(obj, jM8978X);
                if (objM8840G instanceof String) {
                    zEquals = ((String) objM8840G).isEmpty();
                    break;
                } else {
                    if (!(objM8840G instanceof ByteString)) {
                        throw new IllegalArgumentException();
                    }
                    zEquals = ByteString.EMPTY.equals(objM8840G);
                    break;
                }
            case 9:
                return AbstractC1908j1.m8840G(obj, jM8978X) != null;
            case 10:
                zEquals = ByteString.EMPTY.equals(AbstractC1908j1.m8840G(obj, jM8978X));
                break;
            case 11:
                return AbstractC1908j1.m8836C(obj, jM8978X) != 0;
            case 12:
                return AbstractC1908j1.m8836C(obj, jM8978X) != 0;
            case 13:
                return AbstractC1908j1.m8836C(obj, jM8978X) != 0;
            case 14:
                return AbstractC1908j1.m8838E(obj, jM8978X) != 0;
            case 15:
                return AbstractC1908j1.m8836C(obj, jM8978X) != 0;
            case 16:
                return AbstractC1908j1.m8838E(obj, jM8978X) != 0;
            case 17:
                return AbstractC1908j1.m8840G(obj, jM8978X) != null;
            default:
                throw new IllegalArgumentException();
        }
        return !zEquals;
    }

    /* renamed from: C */
    public final boolean m8994C(Object obj, int i11, int i12, int i13, int i14) {
        return i12 == 1048575 ? m8993B(obj, i11) : (i13 & i14) != 0;
    }

    /* renamed from: F */
    public final boolean m8995F(Object obj, int i11, int i12) {
        List list = (List) AbstractC1908j1.m8840G(obj, m8978X(i11));
        if (list.isEmpty()) {
            return true;
        }
        InterfaceC1881a1 interfaceC1881a1M9032w = m9032w(i12);
        for (int i13 = 0; i13 < list.size(); i13++) {
            if (!interfaceC1881a1M9032w.mo8443c(list.get(i13))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: G */
    public final boolean m8996G(Object obj, int i11, int i12) {
        Map mapMo8641e = this.f6865q.mo8641e(AbstractC1908j1.m8840G(obj, m8978X(i11)));
        if (mapMo8641e.isEmpty()) {
            return true;
        }
        if (this.f6865q.mo8638b(m9030v(i12)).f6750c.getJavaType() != WireFormat.JavaType.MESSAGE) {
            return true;
        }
        InterfaceC1881a1 interfaceC1881a1M9086c = null;
        for (Object obj2 : mapMo8641e.values()) {
            if (interfaceC1881a1M9086c == null) {
                interfaceC1881a1M9086c = C1934w0.m9084a().m9086c(obj2.getClass());
            }
            if (!interfaceC1881a1M9086c.mo8443c(obj2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: I */
    public final boolean m8997I(Object obj, Object obj2, int i11) {
        long jM9013j0 = m9013j0(i11) & 1048575;
        return AbstractC1908j1.m8836C(obj, jM9013j0) == AbstractC1908j1.m8836C(obj2, jM9013j0);
    }

    /* renamed from: J */
    public final boolean m8998J(Object obj, int i11, int i12) {
        return AbstractC1908j1.m8836C(obj, (long) (m9013j0(i12) & 1048575)) == i11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:339:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a8, code lost:
    
        r0 = r10.f6859k;
        r4 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ad, code lost:
    
        if (r0 >= r10.f6860l) goto L337;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00af, code lost:
    
        r4 = r10.m9024r(r2, r10.f6858j[r0], r4, r5, r20);
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00c0, code lost:
    
        if (r4 == null) goto L339;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00c2, code lost:
    
        r5.mo8631o(r2, r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:241:0x06f7 A[Catch: all -> 0x0718, TRY_LEAVE, TryCatch #26 {all -> 0x0718, blocks: (B:239:0x06f1, B:241:0x06f7, B:252:0x071c, B:253:0x0721), top: B:295:0x06f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x071a  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0752 A[LOOP:4: B:266:0x074e->B:268:0x0752, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0765  */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m8999M(androidx.datastore.preferences.protobuf.AbstractC1899g1 r18, androidx.datastore.preferences.protobuf.AbstractC1919p r19, java.lang.Object r20, androidx.datastore.preferences.protobuf.InterfaceC1940z0 r21, androidx.datastore.preferences.protobuf.C1917o r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2040
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C1920p0.m8999M(androidx.datastore.preferences.protobuf.g1, androidx.datastore.preferences.protobuf.p, java.lang.Object, androidx.datastore.preferences.protobuf.z0, androidx.datastore.preferences.protobuf.o):void");
    }

    /* renamed from: N */
    public final void m9000N(Object obj, int i11, Object obj2, C1917o c1917o, InterfaceC1940z0 interfaceC1940z0) {
        long jM8978X = m8978X(m9031v0(i11));
        Object objM8840G = AbstractC1908j1.m8840G(obj, jM8978X);
        if (objM8840G == null) {
            objM8840G = this.f6865q.mo8640d(obj2);
            AbstractC1908j1.m8856W(obj, jM8978X, objM8840G);
        } else if (this.f6865q.mo8644h(objM8840G)) {
            Object objMo8640d = this.f6865q.mo8640d(obj2);
            this.f6865q.mo8637a(objMo8640d, objM8840G);
            AbstractC1908j1.m8856W(obj, jM8978X, objMo8640d);
            objM8840G = objMo8640d;
        }
        interfaceC1940z0.mo8791L(this.f6865q.mo8639c(objM8840G), this.f6865q.mo8638b(obj2), c1917o);
    }

    /* renamed from: O */
    public final void m9001O(Object obj, Object obj2, int i11) {
        if (m8993B(obj2, i11)) {
            long jM8978X = m8978X(m9031v0(i11));
            Unsafe unsafe = f6848s;
            Object object = unsafe.getObject(obj2, jM8978X);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + m9006W(i11) + " is present but null: " + obj2);
            }
            InterfaceC1881a1 interfaceC1881a1M9032w = m9032w(i11);
            if (!m8993B(obj, i11)) {
                if (m8972H(object)) {
                    Object objMo8445e = interfaceC1881a1M9032w.mo8445e();
                    interfaceC1881a1M9032w.mo8441a(objMo8445e, object);
                    unsafe.putObject(obj, jM8978X, objMo8445e);
                } else {
                    unsafe.putObject(obj, jM8978X, object);
                }
                m9021p0(obj, i11);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM8978X);
            if (!m8972H(object2)) {
                Object objMo8445e2 = interfaceC1881a1M9032w.mo8445e();
                interfaceC1881a1M9032w.mo8441a(objMo8445e2, object2);
                unsafe.putObject(obj, jM8978X, objMo8445e2);
                object2 = objMo8445e2;
            }
            interfaceC1881a1M9032w.mo8441a(object2, object);
        }
    }

    /* renamed from: P */
    public final void m9002P(Object obj, Object obj2, int i11) {
        int iM9006W = m9006W(i11);
        if (m8998J(obj2, iM9006W, i11)) {
            long jM8978X = m8978X(m9031v0(i11));
            Unsafe unsafe = f6848s;
            Object object = unsafe.getObject(obj2, jM8978X);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + m9006W(i11) + " is present but null: " + obj2);
            }
            InterfaceC1881a1 interfaceC1881a1M9032w = m9032w(i11);
            if (!m8998J(obj, iM9006W, i11)) {
                if (m8972H(object)) {
                    Object objMo8445e = interfaceC1881a1M9032w.mo8445e();
                    interfaceC1881a1M9032w.mo8441a(objMo8445e, object);
                    unsafe.putObject(obj, jM8978X, objMo8445e);
                } else {
                    unsafe.putObject(obj, jM8978X, object);
                }
                m9023q0(obj, iM9006W, i11);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM8978X);
            if (!m8972H(object2)) {
                Object objMo8445e2 = interfaceC1881a1M9032w.mo8445e();
                interfaceC1881a1M9032w.mo8441a(objMo8445e2, object2);
                unsafe.putObject(obj, jM8978X, objMo8445e2);
                object2 = objMo8445e2;
            }
            interfaceC1881a1M9032w.mo8441a(object2, object);
        }
    }

    /* renamed from: Q */
    public final void m9003Q(Object obj, Object obj2, int i11) {
        int iM9031v0 = m9031v0(i11);
        long jM8978X = m8978X(iM9031v0);
        int iM9006W = m9006W(i11);
        switch (m8989u0(iM9031v0)) {
            case 0:
                if (m8993B(obj2, i11)) {
                    AbstractC1908j1.m8852S(obj, jM8978X, AbstractC1908j1.m8834A(obj2, jM8978X));
                    m9021p0(obj, i11);
                    break;
                }
                break;
            case 1:
                if (m8993B(obj2, i11)) {
                    AbstractC1908j1.m8853T(obj, jM8978X, AbstractC1908j1.m8835B(obj2, jM8978X));
                    m9021p0(obj, i11);
                    break;
                }
                break;
            case 2:
                if (m8993B(obj2, i11)) {
                    AbstractC1908j1.m8855V(obj, jM8978X, AbstractC1908j1.m8838E(obj2, jM8978X));
                    m9021p0(obj, i11);
                    break;
                }
                break;
            case 3:
                if (m8993B(obj2, i11)) {
                    AbstractC1908j1.m8855V(obj, jM8978X, AbstractC1908j1.m8838E(obj2, jM8978X));
                    m9021p0(obj, i11);
                    break;
                }
                break;
            case 4:
                if (m8993B(obj2, i11)) {
                    AbstractC1908j1.m8854U(obj, jM8978X, AbstractC1908j1.m8836C(obj2, jM8978X));
                    m9021p0(obj, i11);
                    break;
                }
                break;
            case 5:
                if (m8993B(obj2, i11)) {
                    AbstractC1908j1.m8855V(obj, jM8978X, AbstractC1908j1.m8838E(obj2, jM8978X));
                    m9021p0(obj, i11);
                    break;
                }
                break;
            case 6:
                if (m8993B(obj2, i11)) {
                    AbstractC1908j1.m8854U(obj, jM8978X, AbstractC1908j1.m8836C(obj2, jM8978X));
                    m9021p0(obj, i11);
                    break;
                }
                break;
            case 7:
                if (m8993B(obj2, i11)) {
                    AbstractC1908j1.m8846M(obj, jM8978X, AbstractC1908j1.m8878t(obj2, jM8978X));
                    m9021p0(obj, i11);
                    break;
                }
                break;
            case 8:
                if (m8993B(obj2, i11)) {
                    AbstractC1908j1.m8856W(obj, jM8978X, AbstractC1908j1.m8840G(obj2, jM8978X));
                    m9021p0(obj, i11);
                    break;
                }
                break;
            case 9:
                m9001O(obj, obj2, i11);
                break;
            case 10:
                if (m8993B(obj2, i11)) {
                    AbstractC1908j1.m8856W(obj, jM8978X, AbstractC1908j1.m8840G(obj2, jM8978X));
                    m9021p0(obj, i11);
                    break;
                }
                break;
            case 11:
                if (m8993B(obj2, i11)) {
                    AbstractC1908j1.m8854U(obj, jM8978X, AbstractC1908j1.m8836C(obj2, jM8978X));
                    m9021p0(obj, i11);
                    break;
                }
                break;
            case 12:
                if (m8993B(obj2, i11)) {
                    AbstractC1908j1.m8854U(obj, jM8978X, AbstractC1908j1.m8836C(obj2, jM8978X));
                    m9021p0(obj, i11);
                    break;
                }
                break;
            case 13:
                if (m8993B(obj2, i11)) {
                    AbstractC1908j1.m8854U(obj, jM8978X, AbstractC1908j1.m8836C(obj2, jM8978X));
                    m9021p0(obj, i11);
                    break;
                }
                break;
            case 14:
                if (m8993B(obj2, i11)) {
                    AbstractC1908j1.m8855V(obj, jM8978X, AbstractC1908j1.m8838E(obj2, jM8978X));
                    m9021p0(obj, i11);
                    break;
                }
                break;
            case 15:
                if (m8993B(obj2, i11)) {
                    AbstractC1908j1.m8854U(obj, jM8978X, AbstractC1908j1.m8836C(obj2, jM8978X));
                    m9021p0(obj, i11);
                    break;
                }
                break;
            case 16:
                if (m8993B(obj2, i11)) {
                    AbstractC1908j1.m8855V(obj, jM8978X, AbstractC1908j1.m8838E(obj2, jM8978X));
                    m9021p0(obj, i11);
                    break;
                }
                break;
            case 17:
                m9001O(obj, obj2, i11);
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
                this.f6862n.mo8452b(obj, obj2, jM8978X);
                break;
            case C23082f.MEDIUM_LIMITED_APP_NUM /* 50 */:
                AbstractC1887c1.m8463E(this.f6865q, obj, obj2, jM8978X);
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
                if (m8998J(obj2, iM9006W, i11)) {
                    AbstractC1908j1.m8856W(obj, jM8978X, AbstractC1908j1.m8840G(obj2, jM8978X));
                    m9023q0(obj, iM9006W, i11);
                    break;
                }
                break;
            case 60:
                m9002P(obj, obj2, i11);
                break;
            case 61:
            case 62:
            case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
            case 64:
            case 65:
            case 66:
            case 67:
                if (m8998J(obj2, iM9006W, i11)) {
                    AbstractC1908j1.m8856W(obj, jM8978X, AbstractC1908j1.m8840G(obj2, jM8978X));
                    m9023q0(obj, iM9006W, i11);
                    break;
                }
                break;
            case 68:
                m9002P(obj, obj2, i11);
                break;
        }
    }

    /* renamed from: R */
    public final Object m9004R(Object obj, int i11) {
        InterfaceC1881a1 interfaceC1881a1M9032w = m9032w(i11);
        long jM8978X = m8978X(m9031v0(i11));
        if (!m8993B(obj, i11)) {
            return interfaceC1881a1M9032w.mo8445e();
        }
        Object object = f6848s.getObject(obj, jM8978X);
        if (m8972H(object)) {
            return object;
        }
        Object objMo8445e = interfaceC1881a1M9032w.mo8445e();
        if (object != null) {
            interfaceC1881a1M9032w.mo8441a(objMo8445e, object);
        }
        return objMo8445e;
    }

    /* renamed from: S */
    public final Object m9005S(Object obj, int i11, int i12) {
        InterfaceC1881a1 interfaceC1881a1M9032w = m9032w(i12);
        if (!m8998J(obj, i11, i12)) {
            return interfaceC1881a1M9032w.mo8445e();
        }
        Object object = f6848s.getObject(obj, m8978X(m9031v0(i12)));
        if (m8972H(object)) {
            return object;
        }
        Object objMo8445e = interfaceC1881a1M9032w.mo8445e();
        if (object != null) {
            interfaceC1881a1M9032w.mo8441a(objMo8445e, object);
        }
        return objMo8445e;
    }

    /* renamed from: W */
    public final int m9006W(int i11) {
        return this.f6849a[i11];
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1881a1
    /* renamed from: a */
    public void mo8441a(Object obj, Object obj2) {
        m8985m(obj);
        obj2.getClass();
        for (int i11 = 0; i11 < this.f6849a.length; i11 += 3) {
            m9003Q(obj, obj2, i11);
        }
        AbstractC1887c1.m8464F(this.f6863o, obj, obj2);
        if (this.f6854f) {
            AbstractC1887c1.m8462D(this.f6864p, obj, obj2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006a  */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC1881a1
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo8442b(java.lang.Object r8) {
        /*
            r7 = this;
            boolean r0 = m8972H(r8)
            if (r0 != 0) goto L8
            goto L8e
        L8:
            boolean r0 = r8 instanceof androidx.datastore.preferences.protobuf.GeneratedMessageLite
            if (r0 == 0) goto L18
            r0 = r8
            androidx.datastore.preferences.protobuf.GeneratedMessageLite r0 = (androidx.datastore.preferences.protobuf.GeneratedMessageLite) r0
            r0.m8289m()
            r0.m8288l()
            r0.m8280E()
        L18:
            int[] r0 = r7.f6849a
            int r0 = r0.length
            r1 = 0
        L1c:
            if (r1 >= r0) goto L80
            int r2 = r7.m9031v0(r1)
            long r3 = m8978X(r2)
            int r2 = m8989u0(r2)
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
            sun.misc.Unsafe r2 = androidx.datastore.preferences.protobuf.C1920p0.f6848s
            java.lang.Object r5 = r2.getObject(r8, r3)
            if (r5 == 0) goto L7d
            androidx.datastore.preferences.protobuf.h0 r6 = r7.f6865q
            java.lang.Object r5 = r6.mo8642f(r5)
            r2.putObject(r8, r3, r5)
            goto L7d
        L4c:
            androidx.datastore.preferences.protobuf.b0 r2 = r7.f6862n
            r2.mo8451a(r8, r3)
            goto L7d
        L52:
            int r2 = r7.m9006W(r1)
            boolean r2 = r7.m8998J(r8, r2, r1)
            if (r2 == 0) goto L7d
            androidx.datastore.preferences.protobuf.a1 r2 = r7.m9032w(r1)
            sun.misc.Unsafe r5 = androidx.datastore.preferences.protobuf.C1920p0.f6848s
            java.lang.Object r3 = r5.getObject(r8, r3)
            r2.mo8442b(r3)
            goto L7d
        L6a:
            boolean r2 = r7.m8993B(r8, r1)
            if (r2 == 0) goto L7d
            androidx.datastore.preferences.protobuf.a1 r2 = r7.m9032w(r1)
            sun.misc.Unsafe r5 = androidx.datastore.preferences.protobuf.C1920p0.f6848s
            java.lang.Object r3 = r5.getObject(r8, r3)
            r2.mo8442b(r3)
        L7d:
            int r1 = r1 + 3
            goto L1c
        L80:
            androidx.datastore.preferences.protobuf.g1 r0 = r7.f6863o
            r0.mo8626j(r8)
            boolean r0 = r7.f6854f
            if (r0 == 0) goto L8e
            androidx.datastore.preferences.protobuf.p r0 = r7.f6864p
            r0.mo8964f(r8)
        L8e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C1920p0.mo8442b(java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x007e  */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC1881a1
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean mo8443c(java.lang.Object r15) {
        /*
            r14 = this;
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r1 = 0
            r2 = 0
            r3 = 1048575(0xfffff, float:1.469367E-39)
            r4 = 0
        L9:
            int r5 = r14.f6859k
            r6 = 1
            if (r2 >= r5) goto L9d
            int[] r5 = r14.f6858j
            r9 = r5[r2]
            int r5 = r14.m9006W(r9)
            int r13 = r14.m9031v0(r9)
            int[] r7 = r14.f6849a
            int r8 = r9 + 2
            r7 = r7[r8]
            r8 = r7 & r0
            int r7 = r7 >>> 20
            int r12 = r6 << r7
            if (r8 == r3) goto L34
            if (r8 == r0) goto L31
            sun.misc.Unsafe r3 = androidx.datastore.preferences.protobuf.C1920p0.f6848s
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
            boolean r3 = m8973K(r13)
            r7 = r14
            r8 = r15
            if (r3 == 0) goto L45
            boolean r15 = r7.m8994C(r8, r9, r10, r11, r12)
            if (r15 != 0) goto L45
            return r1
        L45:
            int r15 = m8989u0(r13)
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
            boolean r15 = r14.m8996G(r8, r13, r9)
            if (r15 != 0) goto L96
            return r1
        L6d:
            boolean r15 = r14.m8998J(r8, r5, r9)
            if (r15 == 0) goto L96
            androidx.datastore.preferences.protobuf.a1 r15 = r14.m9032w(r9)
            boolean r15 = m8970D(r8, r13, r15)
            if (r15 != 0) goto L96
            return r1
        L7e:
            boolean r15 = r14.m8995F(r8, r13, r9)
            if (r15 != 0) goto L96
            return r1
        L85:
            boolean r15 = r7.m8994C(r8, r9, r10, r11, r12)
            if (r15 == 0) goto L96
            androidx.datastore.preferences.protobuf.a1 r15 = r14.m9032w(r9)
            boolean r15 = m8970D(r8, r13, r15)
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
            boolean r15 = r7.f6854f
            if (r15 == 0) goto Lb0
            androidx.datastore.preferences.protobuf.p r15 = r7.f6864p
            androidx.datastore.preferences.protobuf.s r15 = r15.mo8961c(r8)
            boolean r15 = r15.m9062k()
            if (r15 != 0) goto Lb0
            return r1
        Lb0:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C1920p0.mo8443c(java.lang.Object):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC1881a1
    /* renamed from: d */
    public int mo8444d(Object obj) {
        int i11;
        int iM8181j;
        int iM8189r;
        int iM8196y;
        int iM8496i;
        int iM8165Q;
        int iM8167S;
        C1920p0 c1920p0 = this;
        Object obj2 = obj;
        Unsafe unsafe = f6848s;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 1048575;
        int i15 = 0;
        int i16 = 0;
        while (i13 < c1920p0.f6849a.length) {
            int iM9031v0 = c1920p0.m9031v0(i13);
            int iM8989u0 = m8989u0(iM9031v0);
            int iM9006W = c1920p0.m9006W(i13);
            int i17 = c1920p0.f6849a[i13 + 2];
            int i18 = i17 & i12;
            if (iM8989u0 <= 17) {
                if (i18 != i14) {
                    i15 = i18 == i12 ? 0 : unsafe.getInt(obj2, i18);
                    i14 = i18;
                }
                i11 = 1 << (i17 >>> 20);
            } else {
                i11 = 0;
            }
            int i19 = i16;
            long jM8978X = m8978X(iM9031v0);
            if (iM8989u0 < FieldType.DOUBLE_LIST_PACKED.m8266id() || iM8989u0 > FieldType.SINT64_LIST_PACKED.m8266id()) {
                i18 = 0;
            }
            switch (iM8989u0) {
                case 0:
                    if (c1920p0.m8994C(obj2, i13, i14, i15, i11)) {
                        iM8181j = CodedOutputStream.m8181j(iM9006W, 0.0d);
                        i16 = i19 + iM8181j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 1:
                    if (c1920p0.m8994C(obj2, i13, i14, i15, i11)) {
                        iM8189r = CodedOutputStream.m8189r(iM9006W, 0.0f);
                        i16 = i19 + iM8189r;
                        c1920p0 = this;
                        obj2 = obj;
                        break;
                    }
                    c1920p0 = this;
                    obj2 = obj;
                    i16 = i19;
                    break;
                case 2:
                    if (c1920p0.m8994C(obj2, i13, i14, i15, i11)) {
                        iM8196y = CodedOutputStream.m8196y(iM9006W, unsafe.getLong(obj2, jM8978X));
                        i16 = i19 + iM8196y;
                        c1920p0 = this;
                        break;
                    }
                    c1920p0 = this;
                    i16 = i19;
                    break;
                case 3:
                    if (c1920p0.m8994C(obj2, i13, i14, i15, i11)) {
                        iM8196y = CodedOutputStream.m8168T(iM9006W, unsafe.getLong(obj2, jM8978X));
                        i16 = i19 + iM8196y;
                        c1920p0 = this;
                        break;
                    }
                    c1920p0 = this;
                    i16 = i19;
                    break;
                case 4:
                    if (c1920p0.m8994C(obj2, i13, i14, i15, i11)) {
                        iM8196y = CodedOutputStream.m8194w(iM9006W, unsafe.getInt(obj2, jM8978X));
                        i16 = i19 + iM8196y;
                        c1920p0 = this;
                        break;
                    }
                    c1920p0 = this;
                    i16 = i19;
                    break;
                case 5:
                    if (c1920p0.m8994C(obj2, i13, i14, i15, i11)) {
                        iM8189r = CodedOutputStream.m8187p(iM9006W, 0L);
                        i16 = i19 + iM8189r;
                        c1920p0 = this;
                        obj2 = obj;
                        break;
                    }
                    c1920p0 = this;
                    obj2 = obj;
                    i16 = i19;
                    break;
                case 6:
                    if (c1920p0.m8994C(obj2, i13, i14, i15, i11)) {
                        iM8189r = CodedOutputStream.m8185n(iM9006W, 0);
                        i16 = i19 + iM8189r;
                        c1920p0 = this;
                        obj2 = obj;
                        break;
                    }
                    c1920p0 = this;
                    obj2 = obj;
                    i16 = i19;
                    break;
                case 7:
                    if (c1920p0.m8994C(obj2, i13, i14, i15, i11)) {
                        iM8189r = CodedOutputStream.m8176e(iM9006W, true);
                        i16 = i19 + iM8189r;
                        c1920p0 = this;
                        obj2 = obj;
                        break;
                    }
                    c1920p0 = this;
                    obj2 = obj;
                    i16 = i19;
                    break;
                case 8:
                    if (c1920p0.m8994C(obj2, i13, i14, i15, i11)) {
                        Object object = unsafe.getObject(obj2, jM8978X);
                        iM8196y = object instanceof ByteString ? CodedOutputStream.m8179h(iM9006W, (ByteString) object) : CodedOutputStream.m8163O(iM9006W, (String) object);
                        i16 = i19 + iM8196y;
                        c1920p0 = this;
                        break;
                    }
                    c1920p0 = this;
                    i16 = i19;
                    break;
                case 9:
                    if (c1920p0.m8994C(obj2, i13, i14, i15, i11)) {
                        iM8181j = AbstractC1887c1.m8502o(iM9006W, unsafe.getObject(obj2, jM8978X), c1920p0.m9032w(i13));
                        i16 = i19 + iM8181j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 10:
                    if (c1920p0.m8994C(obj2, i13, i14, i15, i11)) {
                        iM8196y = CodedOutputStream.m8179h(iM9006W, (ByteString) unsafe.getObject(obj2, jM8978X));
                        i16 = i19 + iM8196y;
                        c1920p0 = this;
                        break;
                    }
                    c1920p0 = this;
                    i16 = i19;
                    break;
                case 11:
                    if (c1920p0.m8994C(obj2, i13, i14, i15, i11)) {
                        iM8196y = CodedOutputStream.m8166R(iM9006W, unsafe.getInt(obj2, jM8978X));
                        i16 = i19 + iM8196y;
                        c1920p0 = this;
                        break;
                    }
                    c1920p0 = this;
                    i16 = i19;
                    break;
                case 12:
                    if (c1920p0.m8994C(obj2, i13, i14, i15, i11)) {
                        iM8196y = CodedOutputStream.m8183l(iM9006W, unsafe.getInt(obj2, jM8978X));
                        i16 = i19 + iM8196y;
                        c1920p0 = this;
                        break;
                    }
                    c1920p0 = this;
                    i16 = i19;
                    break;
                case 13:
                    if (c1920p0.m8994C(obj2, i13, i14, i15, i11)) {
                        iM8189r = CodedOutputStream.m8155G(iM9006W, 0);
                        i16 = i19 + iM8189r;
                        c1920p0 = this;
                        obj2 = obj;
                        break;
                    }
                    c1920p0 = this;
                    obj2 = obj;
                    i16 = i19;
                    break;
                case 14:
                    if (c1920p0.m8994C(obj2, i13, i14, i15, i11)) {
                        iM8189r = CodedOutputStream.m8157I(iM9006W, 0L);
                        i16 = i19 + iM8189r;
                        c1920p0 = this;
                        obj2 = obj;
                        break;
                    }
                    c1920p0 = this;
                    obj2 = obj;
                    i16 = i19;
                    break;
                case 15:
                    if (c1920p0.m8994C(obj2, i13, i14, i15, i11)) {
                        iM8196y = CodedOutputStream.m8159K(iM9006W, unsafe.getInt(obj2, jM8978X));
                        i16 = i19 + iM8196y;
                        c1920p0 = this;
                        break;
                    }
                    c1920p0 = this;
                    i16 = i19;
                    break;
                case 16:
                    if (c1920p0.m8994C(obj2, i13, i14, i15, i11)) {
                        iM8196y = CodedOutputStream.m8161M(iM9006W, unsafe.getLong(obj2, jM8978X));
                        i16 = i19 + iM8196y;
                        c1920p0 = this;
                        break;
                    }
                    c1920p0 = this;
                    i16 = i19;
                    break;
                case 17:
                    if (c1920p0.m8994C(obj2, i13, i14, i15, i11)) {
                        iM8181j = CodedOutputStream.m8191t(iM9006W, (InterfaceC1914m0) unsafe.getObject(obj2, jM8978X), c1920p0.m9032w(i13));
                        i16 = i19 + iM8181j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 18:
                    iM8181j = AbstractC1887c1.m8495h(iM9006W, (List) unsafe.getObject(obj2, jM8978X), false);
                    i16 = i19 + iM8181j;
                    break;
                case 19:
                    iM8181j = AbstractC1887c1.m8493f(iM9006W, (List) unsafe.getObject(obj2, jM8978X), false);
                    i16 = i19 + iM8181j;
                    break;
                case 20:
                    iM8181j = AbstractC1887c1.m8500m(iM9006W, (List) unsafe.getObject(obj2, jM8978X), false);
                    i16 = i19 + iM8181j;
                    break;
                case 21:
                    iM8181j = AbstractC1887c1.m8511x(iM9006W, (List) unsafe.getObject(obj2, jM8978X), false);
                    i16 = i19 + iM8181j;
                    break;
                case 22:
                    iM8181j = AbstractC1887c1.m8498k(iM9006W, (List) unsafe.getObject(obj2, jM8978X), false);
                    i16 = i19 + iM8181j;
                    break;
                case 23:
                    iM8181j = AbstractC1887c1.m8495h(iM9006W, (List) unsafe.getObject(obj2, jM8978X), false);
                    i16 = i19 + iM8181j;
                    break;
                case 24:
                    iM8181j = AbstractC1887c1.m8493f(iM9006W, (List) unsafe.getObject(obj2, jM8978X), false);
                    i16 = i19 + iM8181j;
                    break;
                case 25:
                    iM8181j = AbstractC1887c1.m8485a(iM9006W, (List) unsafe.getObject(obj2, jM8978X), false);
                    i16 = i19 + iM8181j;
                    break;
                case 26:
                    iM8181j = AbstractC1887c1.m8508u(iM9006W, (List) unsafe.getObject(obj2, jM8978X));
                    i16 = i19 + iM8181j;
                    break;
                case C16177c9.f47433J /* 27 */:
                    iM8181j = AbstractC1887c1.m8503p(iM9006W, (List) unsafe.getObject(obj2, jM8978X), c1920p0.m9032w(i13));
                    i16 = i19 + iM8181j;
                    break;
                case 28:
                    iM8181j = AbstractC1887c1.m8489c(iM9006W, (List) unsafe.getObject(obj2, jM8978X));
                    i16 = i19 + iM8181j;
                    break;
                case C16177c9.f47434K /* 29 */:
                    iM8181j = AbstractC1887c1.m8509v(iM9006W, (List) unsafe.getObject(obj2, jM8978X), false);
                    i16 = i19 + iM8181j;
                    break;
                case C23082f.HIGH_LIMITED_APP_NUM /* 30 */:
                    iM8181j = AbstractC1887c1.m8491d(iM9006W, (List) unsafe.getObject(obj2, jM8978X), false);
                    i16 = i19 + iM8181j;
                    break;
                case 31:
                    iM8181j = AbstractC1887c1.m8493f(iM9006W, (List) unsafe.getObject(obj2, jM8978X), false);
                    i16 = i19 + iM8181j;
                    break;
                case 32:
                    iM8181j = AbstractC1887c1.m8495h(iM9006W, (List) unsafe.getObject(obj2, jM8978X), false);
                    i16 = i19 + iM8181j;
                    break;
                case 33:
                    iM8181j = AbstractC1887c1.m8504q(iM9006W, (List) unsafe.getObject(obj2, jM8978X), false);
                    i16 = i19 + iM8181j;
                    break;
                case 34:
                    iM8181j = AbstractC1887c1.m8506s(iM9006W, (List) unsafe.getObject(obj2, jM8978X), false);
                    i16 = i19 + iM8181j;
                    break;
                case C16177c9.f47435L /* 35 */:
                    iM8496i = AbstractC1887c1.m8496i((List) unsafe.getObject(obj2, jM8978X));
                    if (iM8496i > 0) {
                        if (c1920p0.f6857i) {
                            unsafe.putInt(obj2, i18, iM8496i);
                        }
                        iM8165Q = CodedOutputStream.m8165Q(iM9006W);
                        iM8167S = CodedOutputStream.m8167S(iM8496i);
                        i16 = i19 + iM8165Q + iM8167S + iM8496i;
                        break;
                    }
                    i16 = i19;
                    break;
                case 36:
                    iM8496i = AbstractC1887c1.m8494g((List) unsafe.getObject(obj2, jM8978X));
                    if (iM8496i > 0) {
                        if (c1920p0.f6857i) {
                            unsafe.putInt(obj2, i18, iM8496i);
                        }
                        iM8165Q = CodedOutputStream.m8165Q(iM9006W);
                        iM8167S = CodedOutputStream.m8167S(iM8496i);
                        i16 = i19 + iM8165Q + iM8167S + iM8496i;
                        break;
                    }
                    i16 = i19;
                    break;
                case 37:
                    iM8496i = AbstractC1887c1.m8501n((List) unsafe.getObject(obj2, jM8978X));
                    if (iM8496i > 0) {
                        if (c1920p0.f6857i) {
                            unsafe.putInt(obj2, i18, iM8496i);
                        }
                        iM8165Q = CodedOutputStream.m8165Q(iM9006W);
                        iM8167S = CodedOutputStream.m8167S(iM8496i);
                        i16 = i19 + iM8165Q + iM8167S + iM8496i;
                        break;
                    }
                    i16 = i19;
                    break;
                case C16177c9.f47436M /* 38 */:
                    iM8496i = AbstractC1887c1.m8512y((List) unsafe.getObject(obj2, jM8978X));
                    if (iM8496i > 0) {
                        if (c1920p0.f6857i) {
                            unsafe.putInt(obj2, i18, iM8496i);
                        }
                        iM8165Q = CodedOutputStream.m8165Q(iM9006W);
                        iM8167S = CodedOutputStream.m8167S(iM8496i);
                        i16 = i19 + iM8165Q + iM8167S + iM8496i;
                        break;
                    }
                    i16 = i19;
                    break;
                case 39:
                    iM8496i = AbstractC1887c1.m8499l((List) unsafe.getObject(obj2, jM8978X));
                    if (iM8496i > 0) {
                        if (c1920p0.f6857i) {
                            unsafe.putInt(obj2, i18, iM8496i);
                        }
                        iM8165Q = CodedOutputStream.m8165Q(iM9006W);
                        iM8167S = CodedOutputStream.m8167S(iM8496i);
                        i16 = i19 + iM8165Q + iM8167S + iM8496i;
                        break;
                    }
                    i16 = i19;
                    break;
                case 40:
                    iM8496i = AbstractC1887c1.m8496i((List) unsafe.getObject(obj2, jM8978X));
                    if (iM8496i > 0) {
                        if (c1920p0.f6857i) {
                            unsafe.putInt(obj2, i18, iM8496i);
                        }
                        iM8165Q = CodedOutputStream.m8165Q(iM9006W);
                        iM8167S = CodedOutputStream.m8167S(iM8496i);
                        i16 = i19 + iM8165Q + iM8167S + iM8496i;
                        break;
                    }
                    i16 = i19;
                    break;
                case 41:
                    iM8496i = AbstractC1887c1.m8494g((List) unsafe.getObject(obj2, jM8978X));
                    if (iM8496i > 0) {
                        if (c1920p0.f6857i) {
                            unsafe.putInt(obj2, i18, iM8496i);
                        }
                        iM8165Q = CodedOutputStream.m8165Q(iM9006W);
                        iM8167S = CodedOutputStream.m8167S(iM8496i);
                        i16 = i19 + iM8165Q + iM8167S + iM8496i;
                        break;
                    }
                    i16 = i19;
                    break;
                case C16177c9.f47438O /* 42 */:
                    iM8496i = AbstractC1887c1.m8487b((List) unsafe.getObject(obj2, jM8978X));
                    if (iM8496i > 0) {
                        if (c1920p0.f6857i) {
                            unsafe.putInt(obj2, i18, iM8496i);
                        }
                        iM8165Q = CodedOutputStream.m8165Q(iM9006W);
                        iM8167S = CodedOutputStream.m8167S(iM8496i);
                        i16 = i19 + iM8165Q + iM8167S + iM8496i;
                        break;
                    }
                    i16 = i19;
                    break;
                case 43:
                    iM8496i = AbstractC1887c1.m8510w((List) unsafe.getObject(obj2, jM8978X));
                    if (iM8496i > 0) {
                        if (c1920p0.f6857i) {
                            unsafe.putInt(obj2, i18, iM8496i);
                        }
                        iM8165Q = CodedOutputStream.m8165Q(iM9006W);
                        iM8167S = CodedOutputStream.m8167S(iM8496i);
                        i16 = i19 + iM8165Q + iM8167S + iM8496i;
                        break;
                    }
                    i16 = i19;
                    break;
                case 44:
                    iM8496i = AbstractC1887c1.m8492e((List) unsafe.getObject(obj2, jM8978X));
                    if (iM8496i > 0) {
                        if (c1920p0.f6857i) {
                            unsafe.putInt(obj2, i18, iM8496i);
                        }
                        iM8165Q = CodedOutputStream.m8165Q(iM9006W);
                        iM8167S = CodedOutputStream.m8167S(iM8496i);
                        i16 = i19 + iM8165Q + iM8167S + iM8496i;
                        break;
                    }
                    i16 = i19;
                    break;
                case 45:
                    iM8496i = AbstractC1887c1.m8494g((List) unsafe.getObject(obj2, jM8978X));
                    if (iM8496i > 0) {
                        if (c1920p0.f6857i) {
                            unsafe.putInt(obj2, i18, iM8496i);
                        }
                        iM8165Q = CodedOutputStream.m8165Q(iM9006W);
                        iM8167S = CodedOutputStream.m8167S(iM8496i);
                        i16 = i19 + iM8165Q + iM8167S + iM8496i;
                        break;
                    }
                    i16 = i19;
                    break;
                case 46:
                    iM8496i = AbstractC1887c1.m8496i((List) unsafe.getObject(obj2, jM8978X));
                    if (iM8496i > 0) {
                        if (c1920p0.f6857i) {
                            unsafe.putInt(obj2, i18, iM8496i);
                        }
                        iM8165Q = CodedOutputStream.m8165Q(iM9006W);
                        iM8167S = CodedOutputStream.m8167S(iM8496i);
                        i16 = i19 + iM8165Q + iM8167S + iM8496i;
                        break;
                    }
                    i16 = i19;
                    break;
                case 47:
                    iM8496i = AbstractC1887c1.m8505r((List) unsafe.getObject(obj2, jM8978X));
                    if (iM8496i > 0) {
                        if (c1920p0.f6857i) {
                            unsafe.putInt(obj2, i18, iM8496i);
                        }
                        iM8165Q = CodedOutputStream.m8165Q(iM9006W);
                        iM8167S = CodedOutputStream.m8167S(iM8496i);
                        i16 = i19 + iM8165Q + iM8167S + iM8496i;
                        break;
                    }
                    i16 = i19;
                    break;
                case 48:
                    iM8496i = AbstractC1887c1.m8507t((List) unsafe.getObject(obj2, jM8978X));
                    if (iM8496i > 0) {
                        if (c1920p0.f6857i) {
                            unsafe.putInt(obj2, i18, iM8496i);
                        }
                        iM8165Q = CodedOutputStream.m8165Q(iM9006W);
                        iM8167S = CodedOutputStream.m8167S(iM8496i);
                        i16 = i19 + iM8165Q + iM8167S + iM8496i;
                        break;
                    }
                    i16 = i19;
                    break;
                case 49:
                    iM8181j = AbstractC1887c1.m8497j(iM9006W, (List) unsafe.getObject(obj2, jM8978X), c1920p0.m9032w(i13));
                    i16 = i19 + iM8181j;
                    break;
                case C23082f.MEDIUM_LIMITED_APP_NUM /* 50 */:
                    iM8181j = c1920p0.f6865q.mo8643g(iM9006W, unsafe.getObject(obj2, jM8978X), c1920p0.m9030v(i13));
                    i16 = i19 + iM8181j;
                    break;
                case 51:
                    if (c1920p0.m8998J(obj2, iM9006W, i13)) {
                        iM8181j = CodedOutputStream.m8181j(iM9006W, 0.0d);
                        i16 = i19 + iM8181j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 52:
                    if (c1920p0.m8998J(obj2, iM9006W, i13)) {
                        iM8181j = CodedOutputStream.m8189r(iM9006W, 0.0f);
                        i16 = i19 + iM8181j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 53:
                    if (c1920p0.m8998J(obj2, iM9006W, i13)) {
                        iM8181j = CodedOutputStream.m8196y(iM9006W, m8983c0(obj2, jM8978X));
                        i16 = i19 + iM8181j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 54:
                    if (c1920p0.m8998J(obj2, iM9006W, i13)) {
                        iM8181j = CodedOutputStream.m8168T(iM9006W, m8983c0(obj2, jM8978X));
                        i16 = i19 + iM8181j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 55:
                    if (c1920p0.m8998J(obj2, iM9006W, i13)) {
                        iM8181j = CodedOutputStream.m8194w(iM9006W, m8982b0(obj2, jM8978X));
                        i16 = i19 + iM8181j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 56:
                    if (c1920p0.m8998J(obj2, iM9006W, i13)) {
                        iM8181j = CodedOutputStream.m8187p(iM9006W, 0L);
                        i16 = i19 + iM8181j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 57:
                    if (c1920p0.m8998J(obj2, iM9006W, i13)) {
                        iM8181j = CodedOutputStream.m8185n(iM9006W, 0);
                        i16 = i19 + iM8181j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 58:
                    if (c1920p0.m8998J(obj2, iM9006W, i13)) {
                        iM8181j = CodedOutputStream.m8176e(iM9006W, true);
                        i16 = i19 + iM8181j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 59:
                    if (c1920p0.m8998J(obj2, iM9006W, i13)) {
                        Object object2 = unsafe.getObject(obj2, jM8978X);
                        iM8181j = object2 instanceof ByteString ? CodedOutputStream.m8179h(iM9006W, (ByteString) object2) : CodedOutputStream.m8163O(iM9006W, (String) object2);
                        i16 = i19 + iM8181j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 60:
                    if (c1920p0.m8998J(obj2, iM9006W, i13)) {
                        iM8181j = AbstractC1887c1.m8502o(iM9006W, unsafe.getObject(obj2, jM8978X), c1920p0.m9032w(i13));
                        i16 = i19 + iM8181j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 61:
                    if (c1920p0.m8998J(obj2, iM9006W, i13)) {
                        iM8181j = CodedOutputStream.m8179h(iM9006W, (ByteString) unsafe.getObject(obj2, jM8978X));
                        i16 = i19 + iM8181j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 62:
                    if (c1920p0.m8998J(obj2, iM9006W, i13)) {
                        iM8181j = CodedOutputStream.m8166R(iM9006W, m8982b0(obj2, jM8978X));
                        i16 = i19 + iM8181j;
                        break;
                    }
                    i16 = i19;
                    break;
                case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
                    if (c1920p0.m8998J(obj2, iM9006W, i13)) {
                        iM8181j = CodedOutputStream.m8183l(iM9006W, m8982b0(obj2, jM8978X));
                        i16 = i19 + iM8181j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 64:
                    if (c1920p0.m8998J(obj2, iM9006W, i13)) {
                        iM8181j = CodedOutputStream.m8155G(iM9006W, 0);
                        i16 = i19 + iM8181j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 65:
                    if (c1920p0.m8998J(obj2, iM9006W, i13)) {
                        iM8181j = CodedOutputStream.m8157I(iM9006W, 0L);
                        i16 = i19 + iM8181j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 66:
                    if (c1920p0.m8998J(obj2, iM9006W, i13)) {
                        iM8181j = CodedOutputStream.m8159K(iM9006W, m8982b0(obj2, jM8978X));
                        i16 = i19 + iM8181j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 67:
                    if (c1920p0.m8998J(obj2, iM9006W, i13)) {
                        iM8181j = CodedOutputStream.m8161M(iM9006W, m8983c0(obj2, jM8978X));
                        i16 = i19 + iM8181j;
                        break;
                    }
                    i16 = i19;
                    break;
                case 68:
                    if (c1920p0.m8998J(obj2, iM9006W, i13)) {
                        iM8181j = CodedOutputStream.m8191t(iM9006W, (InterfaceC1914m0) unsafe.getObject(obj2, jM8978X), c1920p0.m9032w(i13));
                        i16 = i19 + iM8181j;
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
        int iM9035y = i16 + c1920p0.m9035y(c1920p0.f6863o, obj2);
        return c1920p0.f6854f ? iM9035y + c1920p0.f6864p.mo8961c(obj2).m9060h() : iM9035y;
    }

    /* renamed from: d0 */
    public final int m9007d0(Object obj, byte[] bArr, int i11, int i12, int i13, long j11, AbstractC1891e.a aVar) {
        Unsafe unsafe = f6848s;
        Object objM9030v = m9030v(i13);
        Object object = unsafe.getObject(obj, j11);
        if (this.f6865q.mo8644h(object)) {
            Object objMo8640d = this.f6865q.mo8640d(objM9030v);
            this.f6865q.mo8637a(objMo8640d, object);
            unsafe.putObject(obj, j11, objMo8640d);
            object = objMo8640d;
        }
        return m9018n(bArr, i11, i12, this.f6865q.mo8638b(objM9030v), this.f6865q.mo8639c(object), aVar);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1881a1
    /* renamed from: e */
    public Object mo8445e() {
        return this.f6861m.mo9046a(this.f6853e);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:27:0x009c. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0408 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0436  */
    /* renamed from: e0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m9008e0(java.lang.Object r27, byte[] r28, int r29, int r30, int r31, androidx.datastore.preferences.protobuf.AbstractC1891e.a r32) {
        /*
            Method dump skipped, instructions count: 1224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C1920p0.m9008e0(java.lang.Object, byte[], int, int, int, androidx.datastore.preferences.protobuf.e$a):int");
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1881a1
    /* renamed from: f */
    public int mo8446f(Object obj) {
        int i11;
        int iM9081f;
        int length = this.f6849a.length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int iM9031v0 = m9031v0(i13);
            int iM9006W = m9006W(i13);
            long jM8978X = m8978X(iM9031v0);
            int iHashCode = 37;
            switch (m8989u0(iM9031v0)) {
                case 0:
                    i11 = i12 * 53;
                    iM9081f = AbstractC1933w.m9081f(Double.doubleToLongBits(AbstractC1908j1.m8834A(obj, jM8978X)));
                    i12 = i11 + iM9081f;
                    break;
                case 1:
                    i11 = i12 * 53;
                    iM9081f = Float.floatToIntBits(AbstractC1908j1.m8835B(obj, jM8978X));
                    i12 = i11 + iM9081f;
                    break;
                case 2:
                    i11 = i12 * 53;
                    iM9081f = AbstractC1933w.m9081f(AbstractC1908j1.m8838E(obj, jM8978X));
                    i12 = i11 + iM9081f;
                    break;
                case 3:
                    i11 = i12 * 53;
                    iM9081f = AbstractC1933w.m9081f(AbstractC1908j1.m8838E(obj, jM8978X));
                    i12 = i11 + iM9081f;
                    break;
                case 4:
                    i11 = i12 * 53;
                    iM9081f = AbstractC1908j1.m8836C(obj, jM8978X);
                    i12 = i11 + iM9081f;
                    break;
                case 5:
                    i11 = i12 * 53;
                    iM9081f = AbstractC1933w.m9081f(AbstractC1908j1.m8838E(obj, jM8978X));
                    i12 = i11 + iM9081f;
                    break;
                case 6:
                    i11 = i12 * 53;
                    iM9081f = AbstractC1908j1.m8836C(obj, jM8978X);
                    i12 = i11 + iM9081f;
                    break;
                case 7:
                    i11 = i12 * 53;
                    iM9081f = AbstractC1933w.m9078c(AbstractC1908j1.m8878t(obj, jM8978X));
                    i12 = i11 + iM9081f;
                    break;
                case 8:
                    i11 = i12 * 53;
                    iM9081f = ((String) AbstractC1908j1.m8840G(obj, jM8978X)).hashCode();
                    i12 = i11 + iM9081f;
                    break;
                case 9:
                    Object objM8840G = AbstractC1908j1.m8840G(obj, jM8978X);
                    if (objM8840G != null) {
                        iHashCode = objM8840G.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode;
                    break;
                case 10:
                    i11 = i12 * 53;
                    iM9081f = AbstractC1908j1.m8840G(obj, jM8978X).hashCode();
                    i12 = i11 + iM9081f;
                    break;
                case 11:
                    i11 = i12 * 53;
                    iM9081f = AbstractC1908j1.m8836C(obj, jM8978X);
                    i12 = i11 + iM9081f;
                    break;
                case 12:
                    i11 = i12 * 53;
                    iM9081f = AbstractC1908j1.m8836C(obj, jM8978X);
                    i12 = i11 + iM9081f;
                    break;
                case 13:
                    i11 = i12 * 53;
                    iM9081f = AbstractC1908j1.m8836C(obj, jM8978X);
                    i12 = i11 + iM9081f;
                    break;
                case 14:
                    i11 = i12 * 53;
                    iM9081f = AbstractC1933w.m9081f(AbstractC1908j1.m8838E(obj, jM8978X));
                    i12 = i11 + iM9081f;
                    break;
                case 15:
                    i11 = i12 * 53;
                    iM9081f = AbstractC1908j1.m8836C(obj, jM8978X);
                    i12 = i11 + iM9081f;
                    break;
                case 16:
                    i11 = i12 * 53;
                    iM9081f = AbstractC1933w.m9081f(AbstractC1908j1.m8838E(obj, jM8978X));
                    i12 = i11 + iM9081f;
                    break;
                case 17:
                    Object objM8840G2 = AbstractC1908j1.m8840G(obj, jM8978X);
                    if (objM8840G2 != null) {
                        iHashCode = objM8840G2.hashCode();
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
                    iM9081f = AbstractC1908j1.m8840G(obj, jM8978X).hashCode();
                    i12 = i11 + iM9081f;
                    break;
                case C23082f.MEDIUM_LIMITED_APP_NUM /* 50 */:
                    i11 = i12 * 53;
                    iM9081f = AbstractC1908j1.m8840G(obj, jM8978X).hashCode();
                    i12 = i11 + iM9081f;
                    break;
                case 51:
                    if (m8998J(obj, iM9006W, i13)) {
                        i11 = i12 * 53;
                        iM9081f = AbstractC1933w.m9081f(Double.doubleToLongBits(m8980Z(obj, jM8978X)));
                        i12 = i11 + iM9081f;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (m8998J(obj, iM9006W, i13)) {
                        i11 = i12 * 53;
                        iM9081f = Float.floatToIntBits(m8981a0(obj, jM8978X));
                        i12 = i11 + iM9081f;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (m8998J(obj, iM9006W, i13)) {
                        i11 = i12 * 53;
                        iM9081f = AbstractC1933w.m9081f(m8983c0(obj, jM8978X));
                        i12 = i11 + iM9081f;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (m8998J(obj, iM9006W, i13)) {
                        i11 = i12 * 53;
                        iM9081f = AbstractC1933w.m9081f(m8983c0(obj, jM8978X));
                        i12 = i11 + iM9081f;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (m8998J(obj, iM9006W, i13)) {
                        i11 = i12 * 53;
                        iM9081f = m8982b0(obj, jM8978X);
                        i12 = i11 + iM9081f;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (m8998J(obj, iM9006W, i13)) {
                        i11 = i12 * 53;
                        iM9081f = AbstractC1933w.m9081f(m8983c0(obj, jM8978X));
                        i12 = i11 + iM9081f;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (m8998J(obj, iM9006W, i13)) {
                        i11 = i12 * 53;
                        iM9081f = m8982b0(obj, jM8978X);
                        i12 = i11 + iM9081f;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (m8998J(obj, iM9006W, i13)) {
                        i11 = i12 * 53;
                        iM9081f = AbstractC1933w.m9078c(m8979Y(obj, jM8978X));
                        i12 = i11 + iM9081f;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (m8998J(obj, iM9006W, i13)) {
                        i11 = i12 * 53;
                        iM9081f = ((String) AbstractC1908j1.m8840G(obj, jM8978X)).hashCode();
                        i12 = i11 + iM9081f;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (m8998J(obj, iM9006W, i13)) {
                        i11 = i12 * 53;
                        iM9081f = AbstractC1908j1.m8840G(obj, jM8978X).hashCode();
                        i12 = i11 + iM9081f;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (m8998J(obj, iM9006W, i13)) {
                        i11 = i12 * 53;
                        iM9081f = AbstractC1908j1.m8840G(obj, jM8978X).hashCode();
                        i12 = i11 + iM9081f;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (m8998J(obj, iM9006W, i13)) {
                        i11 = i12 * 53;
                        iM9081f = m8982b0(obj, jM8978X);
                        i12 = i11 + iM9081f;
                        break;
                    } else {
                        break;
                    }
                case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
                    if (m8998J(obj, iM9006W, i13)) {
                        i11 = i12 * 53;
                        iM9081f = m8982b0(obj, jM8978X);
                        i12 = i11 + iM9081f;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (m8998J(obj, iM9006W, i13)) {
                        i11 = i12 * 53;
                        iM9081f = m8982b0(obj, jM8978X);
                        i12 = i11 + iM9081f;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (m8998J(obj, iM9006W, i13)) {
                        i11 = i12 * 53;
                        iM9081f = AbstractC1933w.m9081f(m8983c0(obj, jM8978X));
                        i12 = i11 + iM9081f;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (m8998J(obj, iM9006W, i13)) {
                        i11 = i12 * 53;
                        iM9081f = m8982b0(obj, jM8978X);
                        i12 = i11 + iM9081f;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (m8998J(obj, iM9006W, i13)) {
                        i11 = i12 * 53;
                        iM9081f = AbstractC1933w.m9081f(m8983c0(obj, jM8978X));
                        i12 = i11 + iM9081f;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (m8998J(obj, iM9006W, i13)) {
                        i11 = i12 * 53;
                        iM9081f = AbstractC1908j1.m8840G(obj, jM8978X).hashCode();
                        i12 = i11 + iM9081f;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int iHashCode2 = (i12 * 53) + this.f6863o.mo8623g(obj).hashCode();
        return this.f6854f ? (iHashCode2 * 53) + this.f6864p.mo8961c(obj).hashCode() : iHashCode2;
    }

    /* renamed from: f0 */
    public final int m9009f0(Object obj, byte[] bArr, int i11, int i12, int i13, int i14, int i15, int i16, int i17, long j11, int i18, AbstractC1891e.a aVar) throws InvalidProtocolBufferException {
        Unsafe unsafe = f6848s;
        long j12 = this.f6849a[i18 + 2] & 1048575;
        switch (i17) {
            case 51:
                if (i15 != 1) {
                    return i11;
                }
                unsafe.putObject(obj, j11, Double.valueOf(AbstractC1891e.m8567e(bArr, i11)));
                int i19 = i11 + 8;
                unsafe.putInt(obj, j12, i14);
                return i19;
            case 52:
                if (i15 != 5) {
                    return i11;
                }
                unsafe.putObject(obj, j11, Float.valueOf(AbstractC1891e.m8574l(bArr, i11)));
                int i21 = i11 + 4;
                unsafe.putInt(obj, j12, i14);
                return i21;
            case 53:
            case 54:
                if (i15 != 0) {
                    return i11;
                }
                int iM8558L = AbstractC1891e.m8558L(bArr, i11, aVar);
                unsafe.putObject(obj, j11, Long.valueOf(aVar.f6733b));
                unsafe.putInt(obj, j12, i14);
                return iM8558L;
            case 55:
            case 62:
                if (i15 != 0) {
                    return i11;
                }
                int iM8555I = AbstractC1891e.m8555I(bArr, i11, aVar);
                unsafe.putObject(obj, j11, Integer.valueOf(aVar.f6732a));
                unsafe.putInt(obj, j12, i14);
                return iM8555I;
            case 56:
            case 65:
                if (i15 != 1) {
                    return i11;
                }
                unsafe.putObject(obj, j11, Long.valueOf(AbstractC1891e.m8572j(bArr, i11)));
                int i22 = i11 + 8;
                unsafe.putInt(obj, j12, i14);
                return i22;
            case 57:
            case 64:
                if (i15 != 5) {
                    return i11;
                }
                unsafe.putObject(obj, j11, Integer.valueOf(AbstractC1891e.m8570h(bArr, i11)));
                int i23 = i11 + 4;
                unsafe.putInt(obj, j12, i14);
                return i23;
            case 58:
                if (i15 != 0) {
                    return i11;
                }
                int iM8558L2 = AbstractC1891e.m8558L(bArr, i11, aVar);
                unsafe.putObject(obj, j11, Boolean.valueOf(aVar.f6733b != 0));
                unsafe.putInt(obj, j12, i14);
                return iM8558L2;
            case 59:
                if (i15 != 2) {
                    return i11;
                }
                int iM8555I2 = AbstractC1891e.m8555I(bArr, i11, aVar);
                int i24 = aVar.f6732a;
                if (i24 == 0) {
                    unsafe.putObject(obj, j11, "");
                } else {
                    if ((i16 & UCCore.VERIFY_POLICY_PAK_QUICK) != 0 && !Utf8.m8343s(bArr, iM8555I2, iM8555I2 + i24)) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    unsafe.putObject(obj, j11, new String(bArr, iM8555I2, i24, AbstractC1933w.f6883b));
                    iM8555I2 += i24;
                }
                unsafe.putInt(obj, j12, i14);
                return iM8555I2;
            case 60:
                if (i15 != 2) {
                    return i11;
                }
                Object objM9005S = m9005S(obj, i14, i18);
                int iM8561O = AbstractC1891e.m8561O(objM9005S, m9032w(i18), bArr, i11, i12, aVar);
                m9028t0(obj, i14, i18, objM9005S);
                return iM8561O;
            case 61:
                if (i15 != 2) {
                    return i11;
                }
                int iM8565c = AbstractC1891e.m8565c(bArr, i11, aVar);
                unsafe.putObject(obj, j11, aVar.f6734c);
                unsafe.putInt(obj, j12, i14);
                return iM8565c;
            case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
                if (i15 != 0) {
                    return i11;
                }
                int iM8555I3 = AbstractC1891e.m8555I(bArr, i11, aVar);
                int i25 = aVar.f6732a;
                AbstractC1933w.c cVarM9029u = m9029u(i18);
                if (cVarM9029u != null && !cVarM9029u.mo8265a(i25)) {
                    m8990x(obj).m8660n(i13, Long.valueOf(i25));
                    return iM8555I3;
                }
                unsafe.putObject(obj, j11, Integer.valueOf(i25));
                unsafe.putInt(obj, j12, i14);
                return iM8555I3;
            case 66:
                if (i15 != 0) {
                    return i11;
                }
                int iM8555I4 = AbstractC1891e.m8555I(bArr, i11, aVar);
                unsafe.putObject(obj, j11, Integer.valueOf(AbstractC1903i.m8663c(aVar.f6732a)));
                unsafe.putInt(obj, j12, i14);
                return iM8555I4;
            case 67:
                if (i15 != 0) {
                    return i11;
                }
                int iM8558L3 = AbstractC1891e.m8558L(bArr, i11, aVar);
                unsafe.putObject(obj, j11, Long.valueOf(AbstractC1903i.m8664d(aVar.f6733b)));
                unsafe.putInt(obj, j12, i14);
                return iM8558L3;
            case 68:
                if (i15 == 3) {
                    Object objM9005S2 = m9005S(obj, i14, i18);
                    int iM8560N = AbstractC1891e.m8560N(objM9005S2, m9032w(i18), bArr, i11, i12, (i13 & (-8)) | 4, aVar);
                    m9028t0(obj, i14, i18, objM9005S2);
                    return iM8560N;
                }
                break;
        }
        return i11;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1881a1
    /* renamed from: g */
    public boolean mo8447g(Object obj, Object obj2) {
        int length = this.f6849a.length;
        for (int i11 = 0; i11 < length; i11 += 3) {
            if (!m9022q(obj, obj2, i11)) {
                return false;
            }
        }
        if (!this.f6863o.mo8623g(obj).equals(this.f6863o.mo8623g(obj2))) {
            return false;
        }
        if (this.f6854f) {
            return this.f6864p.mo8961c(obj).equals(this.f6864p.mo8961c(obj2));
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: g0 */
    public final int m9010g0(Object obj, byte[] bArr, int i11, int i12, int i13, int i14, int i15, int i16, long j11, int i17, long j12, AbstractC1891e.a aVar) throws InvalidProtocolBufferException {
        int iM8556J;
        Unsafe unsafe = f6848s;
        AbstractC1933w.d dVarMo9083a = (AbstractC1933w.d) unsafe.getObject(obj, j12);
        if (!dVarMo9083a.mo8457j()) {
            int size = dVarMo9083a.size();
            dVarMo9083a = dVarMo9083a.mo9083a(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j12, dVarMo9083a);
        }
        AbstractC1933w.d dVar = dVarMo9083a;
        switch (i17) {
            case 18:
            case C16177c9.f47435L /* 35 */:
                if (i15 == 2) {
                    return AbstractC1891e.m8581s(bArr, i11, dVar, aVar);
                }
                if (i15 == 1) {
                    return AbstractC1891e.m8568f(i13, bArr, i11, i12, dVar, aVar);
                }
                return i11;
            case 19:
            case 36:
                if (i15 == 2) {
                    return AbstractC1891e.m8584v(bArr, i11, dVar, aVar);
                }
                if (i15 == 5) {
                    return AbstractC1891e.m8575m(i13, bArr, i11, i12, dVar, aVar);
                }
                return i11;
            case 20:
            case 21:
            case 37:
            case C16177c9.f47436M /* 38 */:
                if (i15 == 2) {
                    return AbstractC1891e.m8588z(bArr, i11, dVar, aVar);
                }
                if (i15 == 0) {
                    return AbstractC1891e.m8559M(i13, bArr, i11, i12, dVar, aVar);
                }
                return i11;
            case 22:
            case C16177c9.f47434K /* 29 */:
            case 39:
            case 43:
                if (i15 == 2) {
                    return AbstractC1891e.m8587y(bArr, i11, dVar, aVar);
                }
                if (i15 == 0) {
                    return AbstractC1891e.m8556J(i13, bArr, i11, i12, dVar, aVar);
                }
                return i11;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i15 == 2) {
                    return AbstractC1891e.m8583u(bArr, i11, dVar, aVar);
                }
                if (i15 == 1) {
                    return AbstractC1891e.m8573k(i13, bArr, i11, i12, dVar, aVar);
                }
                return i11;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i15 == 2) {
                    return AbstractC1891e.m8582t(bArr, i11, dVar, aVar);
                }
                if (i15 == 5) {
                    return AbstractC1891e.m8571i(i13, bArr, i11, i12, dVar, aVar);
                }
                return i11;
            case 25:
            case C16177c9.f47438O /* 42 */:
                if (i15 == 2) {
                    return AbstractC1891e.m8580r(bArr, i11, dVar, aVar);
                }
                if (i15 == 0) {
                    return AbstractC1891e.m8564b(i13, bArr, i11, i12, dVar, aVar);
                }
                return i11;
            case 26:
                if (i15 == 2) {
                    return (j11 & 536870912) == 0 ? AbstractC1891e.m8550D(i13, bArr, i11, i12, dVar, aVar) : AbstractC1891e.m8551E(i13, bArr, i11, i12, dVar, aVar);
                }
                return i11;
            case C16177c9.f47433J /* 27 */:
                if (i15 == 2) {
                    return AbstractC1891e.m8579q(m9032w(i16), i13, bArr, i11, i12, dVar, aVar);
                }
                return i11;
            case 28:
                if (i15 == 2) {
                    return AbstractC1891e.m8566d(i13, bArr, i11, i12, dVar, aVar);
                }
                return i11;
            case C23082f.HIGH_LIMITED_APP_NUM /* 30 */:
            case 44:
                if (i15 != 2) {
                    if (i15 == 0) {
                        iM8556J = AbstractC1891e.m8556J(i13, bArr, i11, i12, dVar, aVar);
                    }
                    return i11;
                }
                iM8556J = AbstractC1891e.m8587y(bArr, i11, dVar, aVar);
                AbstractC1887c1.m8513z(obj, i14, dVar, m9029u(i16), null, this.f6863o);
                return iM8556J;
            case 33:
            case 47:
                if (i15 == 2) {
                    return AbstractC1891e.m8585w(bArr, i11, dVar, aVar);
                }
                if (i15 == 0) {
                    return AbstractC1891e.m8547A(i13, bArr, i11, i12, dVar, aVar);
                }
                return i11;
            case 34:
            case 48:
                if (i15 == 2) {
                    return AbstractC1891e.m8586x(bArr, i11, dVar, aVar);
                }
                if (i15 == 0) {
                    return AbstractC1891e.m8548B(i13, bArr, i11, i12, dVar, aVar);
                }
                return i11;
            case 49:
                if (i15 == 3) {
                    return AbstractC1891e.m8577o(m9032w(i16), i13, bArr, i11, i12, dVar, aVar);
                }
                return i11;
            default:
                return i11;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1881a1
    /* renamed from: h */
    public void mo8448h(Object obj, InterfaceC1940z0 interfaceC1940z0, C1917o c1917o) throws Throwable {
        c1917o.getClass();
        m8985m(obj);
        m8999M(this.f6863o, this.f6864p, obj, interfaceC1940z0, c1917o);
    }

    /* renamed from: h0 */
    public final int m9011h0(int i11) {
        if (i11 < this.f6851c || i11 > this.f6852d) {
            return -1;
        }
        return m9025r0(i11, 0);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1881a1
    /* renamed from: i */
    public void mo8449i(Object obj, Writer writer) {
        if (writer.mo8422t() == Writer.FieldOrder.DESCENDING) {
            m9034x0(obj, writer);
        } else {
            m9033w0(obj, writer);
        }
    }

    /* renamed from: i0 */
    public final int m9012i0(int i11, int i12) {
        if (i11 < this.f6851c || i11 > this.f6852d) {
            return -1;
        }
        return m9025r0(i11, i12);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1881a1
    /* renamed from: j */
    public void mo8450j(Object obj, byte[] bArr, int i11, int i12, AbstractC1891e.a aVar) {
        m9008e0(obj, bArr, i11, i12, 0, aVar);
    }

    /* renamed from: j0 */
    public final int m9013j0(int i11) {
        return this.f6849a[i11 + 2];
    }

    /* renamed from: k */
    public final boolean m9014k(Object obj, Object obj2, int i11) {
        return m8993B(obj, i11) == m8993B(obj2, i11);
    }

    /* renamed from: k0 */
    public final void m9015k0(Object obj, long j11, InterfaceC1940z0 interfaceC1940z0, InterfaceC1881a1 interfaceC1881a1, C1917o c1917o) {
        interfaceC1940z0.mo8793N(this.f6862n.mo8453c(obj, j11), interfaceC1881a1, c1917o);
    }

    /* renamed from: l0 */
    public final void m9016l0(Object obj, int i11, InterfaceC1940z0 interfaceC1940z0, InterfaceC1881a1 interfaceC1881a1, C1917o c1917o) {
        interfaceC1940z0.mo8790K(this.f6862n.mo8453c(obj, m8978X(i11)), interfaceC1881a1, c1917o);
    }

    /* renamed from: m0 */
    public final void m9017m0(Object obj, int i11, InterfaceC1940z0 interfaceC1940z0) {
        if (m8969A(i11)) {
            AbstractC1908j1.m8856W(obj, m8978X(i11), interfaceC1940z0.mo8788I());
        } else if (this.f6855g) {
            AbstractC1908j1.m8856W(obj, m8978X(i11), interfaceC1940z0.mo8830z());
        } else {
            AbstractC1908j1.m8856W(obj, m8978X(i11), interfaceC1940z0.mo8819o());
        }
    }

    /* renamed from: n */
    public final int m9018n(byte[] bArr, int i11, int i12, C1898g0.a aVar, Map map, AbstractC1891e.a aVar2) throws InvalidProtocolBufferException {
        int iM8555I = AbstractC1891e.m8555I(bArr, i11, aVar2);
        int i13 = aVar2.f6732a;
        if (i13 < 0 || i13 > i12 - iM8555I) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i14 = iM8555I + i13;
        Object obj = aVar.f6749b;
        Object obj2 = aVar.f6751d;
        while (iM8555I < i14) {
            int iM8554H = iM8555I + 1;
            int i15 = bArr[iM8555I];
            if (i15 < 0) {
                iM8554H = AbstractC1891e.m8554H(i15, bArr, iM8554H, aVar2);
                i15 = aVar2.f6732a;
            }
            int i16 = iM8554H;
            int i17 = i15 >>> 3;
            int i18 = i15 & 7;
            if (i17 != 1) {
                if (i17 == 2 && i18 == aVar.f6750c.getWireType()) {
                    iM8555I = m9020o(bArr, i16, i12, aVar.f6750c, aVar.f6751d.getClass(), aVar2);
                    obj2 = aVar2.f6734c;
                } else {
                    iM8555I = AbstractC1891e.m8562P(i15, bArr, i16, i12, aVar2);
                }
            } else if (i18 == aVar.f6748a.getWireType()) {
                iM8555I = m9020o(bArr, i16, i12, aVar.f6748a, null, aVar2);
                obj = aVar2.f6734c;
            } else {
                iM8555I = AbstractC1891e.m8562P(i15, bArr, i16, i12, aVar2);
            }
        }
        if (iM8555I != i14) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        map.put(obj, obj2);
        return i14;
    }

    /* renamed from: n0 */
    public final void m9019n0(Object obj, int i11, InterfaceC1940z0 interfaceC1940z0) {
        if (m8969A(i11)) {
            interfaceC1940z0.mo8818n(this.f6862n.mo8453c(obj, m8978X(i11)));
        } else {
            interfaceC1940z0.mo8781B(this.f6862n.mo8453c(obj, m8978X(i11)));
        }
    }

    /* renamed from: o */
    public final int m9020o(byte[] bArr, int i11, int i12, WireFormat.FieldType fieldType, Class cls, AbstractC1891e.a aVar) {
        switch (a.f6866a[fieldType.ordinal()]) {
            case 1:
                int iM8558L = AbstractC1891e.m8558L(bArr, i11, aVar);
                aVar.f6734c = Boolean.valueOf(aVar.f6733b != 0);
                return iM8558L;
            case 2:
                return AbstractC1891e.m8565c(bArr, i11, aVar);
            case 3:
                aVar.f6734c = Double.valueOf(AbstractC1891e.m8567e(bArr, i11));
                return i11 + 8;
            case 4:
            case 5:
                aVar.f6734c = Integer.valueOf(AbstractC1891e.m8570h(bArr, i11));
                return i11 + 4;
            case 6:
            case 7:
                aVar.f6734c = Long.valueOf(AbstractC1891e.m8572j(bArr, i11));
                return i11 + 8;
            case 8:
                aVar.f6734c = Float.valueOf(AbstractC1891e.m8574l(bArr, i11));
                return i11 + 4;
            case 9:
            case 10:
            case 11:
                int iM8555I = AbstractC1891e.m8555I(bArr, i11, aVar);
                aVar.f6734c = Integer.valueOf(aVar.f6732a);
                return iM8555I;
            case 12:
            case 13:
                int iM8558L2 = AbstractC1891e.m8558L(bArr, i11, aVar);
                aVar.f6734c = Long.valueOf(aVar.f6733b);
                return iM8558L2;
            case 14:
                return AbstractC1891e.m8578p(C1934w0.m9084a().m9086c(cls), bArr, i11, i12, aVar);
            case 15:
                int iM8555I2 = AbstractC1891e.m8555I(bArr, i11, aVar);
                aVar.f6734c = Integer.valueOf(AbstractC1903i.m8663c(aVar.f6732a));
                return iM8555I2;
            case 16:
                int iM8558L3 = AbstractC1891e.m8558L(bArr, i11, aVar);
                aVar.f6734c = Long.valueOf(AbstractC1903i.m8664d(aVar.f6733b));
                return iM8558L3;
            case 17:
                return AbstractC1891e.m8552F(bArr, i11, aVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    /* renamed from: p0 */
    public final void m9021p0(Object obj, int i11) {
        int iM9013j0 = m9013j0(i11);
        long j11 = 1048575 & iM9013j0;
        if (j11 == 1048575) {
            return;
        }
        AbstractC1908j1.m8854U(obj, j11, (1 << (iM9013j0 >>> 20)) | AbstractC1908j1.m8836C(obj, j11));
    }

    /* renamed from: q */
    public final boolean m9022q(Object obj, Object obj2, int i11) {
        int iM9031v0 = m9031v0(i11);
        long jM8978X = m8978X(iM9031v0);
        switch (m8989u0(iM9031v0)) {
            case 0:
                if (!m9014k(obj, obj2, i11) || Double.doubleToLongBits(AbstractC1908j1.m8834A(obj, jM8978X)) != Double.doubleToLongBits(AbstractC1908j1.m8834A(obj2, jM8978X))) {
                }
                break;
            case 1:
                if (!m9014k(obj, obj2, i11) || Float.floatToIntBits(AbstractC1908j1.m8835B(obj, jM8978X)) != Float.floatToIntBits(AbstractC1908j1.m8835B(obj2, jM8978X))) {
                }
                break;
            case 2:
                if (!m9014k(obj, obj2, i11) || AbstractC1908j1.m8838E(obj, jM8978X) != AbstractC1908j1.m8838E(obj2, jM8978X)) {
                }
                break;
            case 3:
                if (!m9014k(obj, obj2, i11) || AbstractC1908j1.m8838E(obj, jM8978X) != AbstractC1908j1.m8838E(obj2, jM8978X)) {
                }
                break;
            case 4:
                if (!m9014k(obj, obj2, i11) || AbstractC1908j1.m8836C(obj, jM8978X) != AbstractC1908j1.m8836C(obj2, jM8978X)) {
                }
                break;
            case 5:
                if (!m9014k(obj, obj2, i11) || AbstractC1908j1.m8838E(obj, jM8978X) != AbstractC1908j1.m8838E(obj2, jM8978X)) {
                }
                break;
            case 6:
                if (!m9014k(obj, obj2, i11) || AbstractC1908j1.m8836C(obj, jM8978X) != AbstractC1908j1.m8836C(obj2, jM8978X)) {
                }
                break;
            case 7:
                if (!m9014k(obj, obj2, i11) || AbstractC1908j1.m8878t(obj, jM8978X) != AbstractC1908j1.m8878t(obj2, jM8978X)) {
                }
                break;
            case 8:
                if (!m9014k(obj, obj2, i11) || !AbstractC1887c1.m8466H(AbstractC1908j1.m8840G(obj, jM8978X), AbstractC1908j1.m8840G(obj2, jM8978X))) {
                }
                break;
            case 9:
                if (!m9014k(obj, obj2, i11) || !AbstractC1887c1.m8466H(AbstractC1908j1.m8840G(obj, jM8978X), AbstractC1908j1.m8840G(obj2, jM8978X))) {
                }
                break;
            case 10:
                if (!m9014k(obj, obj2, i11) || !AbstractC1887c1.m8466H(AbstractC1908j1.m8840G(obj, jM8978X), AbstractC1908j1.m8840G(obj2, jM8978X))) {
                }
                break;
            case 11:
                if (!m9014k(obj, obj2, i11) || AbstractC1908j1.m8836C(obj, jM8978X) != AbstractC1908j1.m8836C(obj2, jM8978X)) {
                }
                break;
            case 12:
                if (!m9014k(obj, obj2, i11) || AbstractC1908j1.m8836C(obj, jM8978X) != AbstractC1908j1.m8836C(obj2, jM8978X)) {
                }
                break;
            case 13:
                if (!m9014k(obj, obj2, i11) || AbstractC1908j1.m8836C(obj, jM8978X) != AbstractC1908j1.m8836C(obj2, jM8978X)) {
                }
                break;
            case 14:
                if (!m9014k(obj, obj2, i11) || AbstractC1908j1.m8838E(obj, jM8978X) != AbstractC1908j1.m8838E(obj2, jM8978X)) {
                }
                break;
            case 15:
                if (!m9014k(obj, obj2, i11) || AbstractC1908j1.m8836C(obj, jM8978X) != AbstractC1908j1.m8836C(obj2, jM8978X)) {
                }
                break;
            case 16:
                if (!m9014k(obj, obj2, i11) || AbstractC1908j1.m8838E(obj, jM8978X) != AbstractC1908j1.m8838E(obj2, jM8978X)) {
                }
                break;
            case 17:
                if (!m9014k(obj, obj2, i11) || !AbstractC1887c1.m8466H(AbstractC1908j1.m8840G(obj, jM8978X), AbstractC1908j1.m8840G(obj2, jM8978X))) {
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
                if (!m8997I(obj, obj2, i11) || !AbstractC1887c1.m8466H(AbstractC1908j1.m8840G(obj, jM8978X), AbstractC1908j1.m8840G(obj2, jM8978X))) {
                }
                break;
        }
        return true;
    }

    /* renamed from: q0 */
    public final void m9023q0(Object obj, int i11, int i12) {
        AbstractC1908j1.m8854U(obj, m9013j0(i12) & 1048575, i11);
    }

    /* renamed from: r */
    public final Object m9024r(Object obj, int i11, Object obj2, AbstractC1899g1 abstractC1899g1, Object obj3) {
        AbstractC1933w.c cVarM9029u;
        int iM9006W = m9006W(i11);
        Object objM8840G = AbstractC1908j1.m8840G(obj, m8978X(m9031v0(i11)));
        return (objM8840G == null || (cVarM9029u = m9029u(i11)) == null) ? obj2 : m9026s(i11, iM9006W, this.f6865q.mo8639c(objM8840G), cVarM9029u, obj2, abstractC1899g1, obj3);
    }

    /* renamed from: r0 */
    public final int m9025r0(int i11, int i12) {
        int length = (this.f6849a.length / 3) - 1;
        while (i12 <= length) {
            int i13 = (length + i12) >>> 1;
            int i14 = i13 * 3;
            int iM9006W = m9006W(i14);
            if (i11 == iM9006W) {
                return i14;
            }
            if (i11 < iM9006W) {
                length = i13 - 1;
            } else {
                i12 = i13 + 1;
            }
        }
        return -1;
    }

    /* renamed from: s */
    public final Object m9026s(int i11, int i12, Map map, AbstractC1933w.c cVar, Object obj, AbstractC1899g1 abstractC1899g1, Object obj2) {
        C1898g0.a aVarMo8638b = this.f6865q.mo8638b(m9030v(i11));
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!cVar.mo8265a(((Integer) entry.getValue()).intValue())) {
                if (obj == null) {
                    obj = abstractC1899g1.mo8622f(obj2);
                }
                ByteString.C1808g c1808gNewCodedBuilder = ByteString.newCodedBuilder(C1898g0.m8612b(aVarMo8638b, entry.getKey(), entry.getValue()));
                try {
                    C1898g0.m8614e(c1808gNewCodedBuilder.m8146b(), aVarMo8638b, entry.getKey(), entry.getValue());
                    abstractC1899g1.mo8620d(obj, i12, c1808gNewCodedBuilder.m8145a());
                    it.remove();
                } catch (IOException e11) {
                    throw new RuntimeException(e11);
                }
            }
        }
        return obj;
    }

    /* renamed from: s0 */
    public final void m9027s0(Object obj, int i11, Object obj2) {
        f6848s.putObject(obj, m8978X(m9031v0(i11)), obj2);
        m9021p0(obj, i11);
    }

    /* renamed from: t0 */
    public final void m9028t0(Object obj, int i11, int i12, Object obj2) {
        f6848s.putObject(obj, m8978X(m9031v0(i12)), obj2);
        m9023q0(obj, i11, i12);
    }

    /* renamed from: u */
    public final AbstractC1933w.c m9029u(int i11) {
        return (AbstractC1933w.c) this.f6850b[((i11 / 3) * 2) + 1];
    }

    /* renamed from: v */
    public final Object m9030v(int i11) {
        return this.f6850b[(i11 / 3) * 2];
    }

    /* renamed from: v0 */
    public final int m9031v0(int i11) {
        return this.f6849a[i11 + 1];
    }

    /* renamed from: w */
    public final InterfaceC1881a1 m9032w(int i11) {
        int i12 = (i11 / 3) * 2;
        InterfaceC1881a1 interfaceC1881a1 = (InterfaceC1881a1) this.f6850b[i12];
        if (interfaceC1881a1 != null) {
            return interfaceC1881a1;
        }
        InterfaceC1881a1 interfaceC1881a1M9086c = C1934w0.m9084a().m9086c((Class) this.f6850b[i12 + 1]);
        this.f6850b[i12] = interfaceC1881a1M9086c;
        return interfaceC1881a1M9086c;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0022  */
    /* renamed from: w0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m9033w0(java.lang.Object r19, androidx.datastore.preferences.protobuf.Writer r20) {
        /*
            Method dump skipped, instructions count: 1416
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C1920p0.m9033w0(java.lang.Object, androidx.datastore.preferences.protobuf.Writer):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /* renamed from: x0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m9034x0(java.lang.Object r11, androidx.datastore.preferences.protobuf.Writer r12) {
        /*
            Method dump skipped, instructions count: 1586
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C1920p0.m9034x0(java.lang.Object, androidx.datastore.preferences.protobuf.Writer):void");
    }

    /* renamed from: y */
    public final int m9035y(AbstractC1899g1 abstractC1899g1, Object obj) {
        return abstractC1899g1.mo8624h(abstractC1899g1.mo8623g(obj));
    }

    /* renamed from: y0 */
    public final void m9036y0(Writer writer, int i11, Object obj, int i12) {
        if (obj != null) {
            writer.mo8400M(i11, this.f6865q.mo8638b(m9030v(i12)), this.f6865q.mo8641e(obj));
        }
    }

    /* renamed from: z0 */
    public final void m9037z0(int i11, Object obj, Writer writer) {
        if (obj instanceof String) {
            writer.mo8407e(i11, (String) obj);
        } else {
            writer.mo8398K(i11, (ByteString) obj);
        }
    }
}
