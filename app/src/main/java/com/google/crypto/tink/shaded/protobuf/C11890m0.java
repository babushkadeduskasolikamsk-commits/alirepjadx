package com.google.crypto.tink.shaded.protobuf;

import android.support.v4.media.AbstractC0272a;
import com.google.crypto.tink.shaded.protobuf.AbstractC11868d0;
import com.google.crypto.tink.shaded.protobuf.AbstractC11870e;
import com.google.crypto.tink.shaded.protobuf.AbstractC11909w;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.Writer;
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

/* renamed from: com.google.crypto.tink.shaded.protobuf.m0 */
/* loaded from: classes.dex */
public final class C11890m0 implements InterfaceC11912x0 {

    /* renamed from: r */
    public static final int[] f35969r = new int[0];

    /* renamed from: s */
    public static final Unsafe f35970s = AbstractC11878g1.m42479H();

    /* renamed from: a */
    public final int[] f35971a;

    /* renamed from: b */
    public final Object[] f35972b;

    /* renamed from: c */
    public final int f35973c;

    /* renamed from: d */
    public final int f35974d;

    /* renamed from: e */
    public final InterfaceC11884j0 f35975e;

    /* renamed from: f */
    public final boolean f35976f;

    /* renamed from: g */
    public final boolean f35977g;

    /* renamed from: h */
    public final boolean f35978h;

    /* renamed from: i */
    public final boolean f35979i;

    /* renamed from: j */
    public final int[] f35980j;

    /* renamed from: k */
    public final int f35981k;

    /* renamed from: l */
    public final int f35982l;

    /* renamed from: m */
    public final InterfaceC11894o0 f35983m;

    /* renamed from: n */
    public final AbstractC11859a0 f35984n;

    /* renamed from: o */
    public final AbstractC11866c1 f35985o;

    /* renamed from: p */
    public final AbstractC11895p f35986p;

    /* renamed from: q */
    public final InterfaceC11871e0 f35987q;

    public C11890m0(int[] iArr, Object[] objArr, int i11, int i12, InterfaceC11884j0 interfaceC11884j0, boolean z11, boolean z12, int[] iArr2, int i13, int i14, InterfaceC11894o0 interfaceC11894o0, AbstractC11859a0 abstractC11859a0, AbstractC11866c1 abstractC11866c1, AbstractC11895p abstractC11895p, InterfaceC11871e0 interfaceC11871e0) {
        this.f35971a = iArr;
        this.f35972b = objArr;
        this.f35973c = i11;
        this.f35974d = i12;
        this.f35977g = interfaceC11884j0 instanceof GeneratedMessageLite;
        this.f35978h = z11;
        this.f35976f = abstractC11895p != null && abstractC11895p.mo42797e(interfaceC11884j0);
        this.f35979i = z12;
        this.f35980j = iArr2;
        this.f35981k = i13;
        this.f35982l = i14;
        this.f35983m = interfaceC11894o0;
        this.f35984n = abstractC11859a0;
        this.f35985o = abstractC11866c1;
        this.f35986p = abstractC11895p;
        this.f35975e = interfaceC11884j0;
        this.f35987q = interfaceC11871e0;
    }

    /* renamed from: A */
    public static boolean m42706A(int i11) {
        return (i11 & UCCore.VERIFY_POLICY_PAK_QUICK) != 0;
    }

    /* renamed from: D */
    public static boolean m42707D(Object obj, int i11, InterfaceC11912x0 interfaceC11912x0) {
        return interfaceC11912x0.mo42743c(AbstractC11878g1.m42478G(obj, m42714U(i11)));
    }

    /* renamed from: I */
    public static boolean m42708I(int i11) {
        return (i11 & 268435456) != 0;
    }

    /* renamed from: J */
    public static List m42709J(Object obj, long j11) {
        return (List) AbstractC11878g1.m42478G(obj, j11);
    }

    /* renamed from: K */
    public static long m42710K(Object obj, long j11) {
        return AbstractC11878g1.m42476E(obj, j11);
    }

    /* renamed from: Q */
    public static C11890m0 m42711Q(Class cls, InterfaceC11880h0 interfaceC11880h0, InterfaceC11894o0 interfaceC11894o0, AbstractC11859a0 abstractC11859a0, AbstractC11866c1 abstractC11866c1, AbstractC11895p abstractC11895p, InterfaceC11871e0 interfaceC11871e0) {
        if (interfaceC11880h0 instanceof C11908v0) {
            return m42713S((C11908v0) interfaceC11880h0, interfaceC11894o0, abstractC11859a0, abstractC11866c1, abstractC11895p, interfaceC11871e0);
        }
        AbstractC0272a.m854a(interfaceC11880h0);
        return m42712R(null, interfaceC11894o0, abstractC11859a0, abstractC11866c1, abstractC11895p, interfaceC11871e0);
    }

    /* renamed from: R */
    public static C11890m0 m42712R(AbstractC11860a1 abstractC11860a1, InterfaceC11894o0 interfaceC11894o0, AbstractC11859a0 abstractC11859a0, AbstractC11866c1 abstractC11866c1, AbstractC11895p abstractC11895p, InterfaceC11871e0 interfaceC11871e0) {
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0367  */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.crypto.tink.shaded.protobuf.C11890m0 m42713S(com.google.crypto.tink.shaded.protobuf.C11908v0 r33, com.google.crypto.tink.shaded.protobuf.InterfaceC11894o0 r34, com.google.crypto.tink.shaded.protobuf.AbstractC11859a0 r35, com.google.crypto.tink.shaded.protobuf.AbstractC11866c1 r36, com.google.crypto.tink.shaded.protobuf.AbstractC11895p r37, com.google.crypto.tink.shaded.protobuf.InterfaceC11871e0 r38) {
        /*
            Method dump skipped, instructions count: 979
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.C11890m0.m42713S(com.google.crypto.tink.shaded.protobuf.v0, com.google.crypto.tink.shaded.protobuf.o0, com.google.crypto.tink.shaded.protobuf.a0, com.google.crypto.tink.shaded.protobuf.c1, com.google.crypto.tink.shaded.protobuf.p, com.google.crypto.tink.shaded.protobuf.e0):com.google.crypto.tink.shaded.protobuf.m0");
    }

    /* renamed from: U */
    public static long m42714U(int i11) {
        return i11 & 1048575;
    }

    /* renamed from: V */
    public static boolean m42715V(Object obj, long j11) {
        return ((Boolean) AbstractC11878g1.m42478G(obj, j11)).booleanValue();
    }

    /* renamed from: W */
    public static double m42716W(Object obj, long j11) {
        return ((Double) AbstractC11878g1.m42478G(obj, j11)).doubleValue();
    }

    /* renamed from: X */
    public static float m42717X(Object obj, long j11) {
        return ((Float) AbstractC11878g1.m42478G(obj, j11)).floatValue();
    }

    /* renamed from: Y */
    public static int m42718Y(Object obj, long j11) {
        return ((Integer) AbstractC11878g1.m42478G(obj, j11)).intValue();
    }

    /* renamed from: Z */
    public static long m42719Z(Object obj, long j11) {
        return ((Long) AbstractC11878g1.m42478G(obj, j11)).longValue();
    }

    /* renamed from: l */
    public static boolean m42720l(Object obj, long j11) {
        return AbstractC11878g1.m42516t(obj, j11);
    }

    /* renamed from: m0 */
    public static Field m42721m0(Class cls, String str) {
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

    /* renamed from: n */
    public static double m42722n(Object obj, long j11) {
        return AbstractC11878g1.m42472A(obj, j11);
    }

    /* renamed from: q0 */
    public static int m42723q0(int i11) {
        return (i11 & 267386880) >>> 20;
    }

    /* renamed from: r */
    public static float m42724r(Object obj, long j11) {
        return AbstractC11878g1.m42473B(obj, j11);
    }

    /* renamed from: v */
    public static C11869d1 m42725v(Object obj) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        C11869d1 c11869d1 = generatedMessageLite.unknownFields;
        if (c11869d1 != C11869d1.m42370c()) {
            return c11869d1;
        }
        C11869d1 c11869d1M42374j = C11869d1.m42374j();
        generatedMessageLite.unknownFields = c11869d1M42374j;
        return c11869d1M42374j;
    }

    /* renamed from: z */
    public static int m42726z(Object obj, long j11) {
        return AbstractC11878g1.m42474C(obj, j11);
    }

    /* renamed from: B */
    public final boolean m42727B(Object obj, int i11) {
        boolean zEquals;
        int iM42754h0 = m42754h0(i11);
        long j11 = 1048575 & iM42754h0;
        if (j11 != 1048575) {
            return (AbstractC11878g1.m42474C(obj, j11) & (1 << (iM42754h0 >>> 20))) != 0;
        }
        int iM42769r0 = m42769r0(i11);
        long jM42714U = m42714U(iM42769r0);
        switch (m42723q0(iM42769r0)) {
            case 0:
                return Double.doubleToRawLongBits(AbstractC11878g1.m42472A(obj, jM42714U)) != 0;
            case 1:
                return Float.floatToRawIntBits(AbstractC11878g1.m42473B(obj, jM42714U)) != 0;
            case 2:
                return AbstractC11878g1.m42476E(obj, jM42714U) != 0;
            case 3:
                return AbstractC11878g1.m42476E(obj, jM42714U) != 0;
            case 4:
                return AbstractC11878g1.m42474C(obj, jM42714U) != 0;
            case 5:
                return AbstractC11878g1.m42476E(obj, jM42714U) != 0;
            case 6:
                return AbstractC11878g1.m42474C(obj, jM42714U) != 0;
            case 7:
                return AbstractC11878g1.m42516t(obj, jM42714U);
            case 8:
                Object objM42478G = AbstractC11878g1.m42478G(obj, jM42714U);
                if (objM42478G instanceof String) {
                    zEquals = ((String) objM42478G).isEmpty();
                    break;
                } else {
                    if (!(objM42478G instanceof ByteString)) {
                        throw new IllegalArgumentException();
                    }
                    zEquals = ByteString.EMPTY.equals(objM42478G);
                    break;
                }
            case 9:
                return AbstractC11878g1.m42478G(obj, jM42714U) != null;
            case 10:
                zEquals = ByteString.EMPTY.equals(AbstractC11878g1.m42478G(obj, jM42714U));
                break;
            case 11:
                return AbstractC11878g1.m42474C(obj, jM42714U) != 0;
            case 12:
                return AbstractC11878g1.m42474C(obj, jM42714U) != 0;
            case 13:
                return AbstractC11878g1.m42474C(obj, jM42714U) != 0;
            case 14:
                return AbstractC11878g1.m42476E(obj, jM42714U) != 0;
            case 15:
                return AbstractC11878g1.m42474C(obj, jM42714U) != 0;
            case 16:
                return AbstractC11878g1.m42476E(obj, jM42714U) != 0;
            case 17:
                return AbstractC11878g1.m42478G(obj, jM42714U) != null;
            default:
                throw new IllegalArgumentException();
        }
        return !zEquals;
    }

    /* renamed from: C */
    public final boolean m42728C(Object obj, int i11, int i12, int i13, int i14) {
        return i12 == 1048575 ? m42727B(obj, i11) : (i13 & i14) != 0;
    }

    /* renamed from: E */
    public final boolean m42729E(Object obj, int i11, int i12) {
        List list = (List) AbstractC11878g1.m42478G(obj, m42714U(i11));
        if (list.isEmpty()) {
            return true;
        }
        InterfaceC11912x0 interfaceC11912x0M42774u = m42774u(i12);
        for (int i13 = 0; i13 < list.size(); i13++) {
            if (!interfaceC11912x0M42774u.mo42743c(list.get(i13))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: F */
    public final boolean m42730F(Object obj, int i11, int i12) {
        if (this.f35987q.mo42429e(AbstractC11878g1.m42478G(obj, m42714U(i11))).isEmpty()) {
            return true;
        }
        this.f35987q.mo42426b(m42772t(i12));
        throw null;
    }

    /* renamed from: G */
    public final boolean m42731G(Object obj, Object obj2, int i11) {
        long jM42754h0 = m42754h0(i11) & 1048575;
        return AbstractC11878g1.m42474C(obj, jM42754h0) == AbstractC11878g1.m42474C(obj2, jM42754h0);
    }

    /* renamed from: H */
    public final boolean m42732H(Object obj, int i11, int i12) {
        return AbstractC11878g1.m42474C(obj, (long) (m42754h0(i12) & 1048575)) == i11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:331:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0075, code lost:
    
        r0 = r13.f35981k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0079, code lost:
    
        if (r0 >= r13.f35982l) goto L328;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x007b, code lost:
    
        r7 = m42766p(r9, r13.f35980j[r0], r7, r14);
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0086, code lost:
    
        if (r7 == null) goto L331;
     */
    /* JADX WARN: Removed duplicated region for block: B:196:0x062d A[LOOP:3: B:194:0x0629->B:196:0x062d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x063a  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0604 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:309:0x05e9 A[SYNTHETIC] */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m42733L(com.google.crypto.tink.shaded.protobuf.AbstractC11866c1 r14, com.google.crypto.tink.shaded.protobuf.AbstractC11895p r15, java.lang.Object r16, com.google.crypto.tink.shaded.protobuf.InterfaceC11910w0 r17, com.google.crypto.tink.shaded.protobuf.C11893o r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1740
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.C11890m0.m42733L(com.google.crypto.tink.shaded.protobuf.c1, com.google.crypto.tink.shaded.protobuf.p, java.lang.Object, com.google.crypto.tink.shaded.protobuf.w0, com.google.crypto.tink.shaded.protobuf.o):void");
    }

    /* renamed from: M */
    public final void m42734M(Object obj, int i11, Object obj2, C11893o c11893o, InterfaceC11910w0 interfaceC11910w0) {
        long jM42714U = m42714U(m42769r0(i11));
        Object objM42478G = AbstractC11878g1.m42478G(obj, jM42714U);
        if (objM42478G == null) {
            objM42478G = this.f35987q.mo42428d(obj2);
            AbstractC11878g1.m42494W(obj, jM42714U, objM42478G);
        } else if (this.f35987q.mo42432h(objM42478G)) {
            Object objMo42428d = this.f35987q.mo42428d(obj2);
            this.f35987q.mo42425a(objMo42428d, objM42478G);
            AbstractC11878g1.m42494W(obj, jM42714U, objMo42428d);
            objM42478G = objMo42428d;
        }
        Map mapMo42427c = this.f35987q.mo42427c(objM42478G);
        this.f35987q.mo42426b(obj2);
        interfaceC11910w0.mo42666K(mapMo42427c, null, c11893o);
    }

    /* renamed from: N */
    public final void m42735N(Object obj, Object obj2, int i11) {
        long jM42714U = m42714U(m42769r0(i11));
        if (m42727B(obj2, i11)) {
            Object objM42478G = AbstractC11878g1.m42478G(obj, jM42714U);
            Object objM42478G2 = AbstractC11878g1.m42478G(obj2, jM42714U);
            if (objM42478G != null && objM42478G2 != null) {
                AbstractC11878g1.m42494W(obj, jM42714U, AbstractC11909w.m42839h(objM42478G, objM42478G2));
                m42763n0(obj, i11);
            } else if (objM42478G2 != null) {
                AbstractC11878g1.m42494W(obj, jM42714U, objM42478G2);
                m42763n0(obj, i11);
            }
        }
    }

    /* renamed from: O */
    public final void m42736O(Object obj, Object obj2, int i11) {
        int iM42769r0 = m42769r0(i11);
        int iM42738T = m42738T(i11);
        long jM42714U = m42714U(iM42769r0);
        if (m42732H(obj2, iM42738T, i11)) {
            Object objM42478G = m42732H(obj, iM42738T, i11) ? AbstractC11878g1.m42478G(obj, jM42714U) : null;
            Object objM42478G2 = AbstractC11878g1.m42478G(obj2, jM42714U);
            if (objM42478G != null && objM42478G2 != null) {
                AbstractC11878g1.m42494W(obj, jM42714U, AbstractC11909w.m42839h(objM42478G, objM42478G2));
                m42765o0(obj, iM42738T, i11);
            } else if (objM42478G2 != null) {
                AbstractC11878g1.m42494W(obj, jM42714U, objM42478G2);
                m42765o0(obj, iM42738T, i11);
            }
        }
    }

    /* renamed from: P */
    public final void m42737P(Object obj, Object obj2, int i11) {
        int iM42769r0 = m42769r0(i11);
        long jM42714U = m42714U(iM42769r0);
        int iM42738T = m42738T(i11);
        switch (m42723q0(iM42769r0)) {
            case 0:
                if (m42727B(obj2, i11)) {
                    AbstractC11878g1.m42490S(obj, jM42714U, AbstractC11878g1.m42472A(obj2, jM42714U));
                    m42763n0(obj, i11);
                    break;
                }
                break;
            case 1:
                if (m42727B(obj2, i11)) {
                    AbstractC11878g1.m42491T(obj, jM42714U, AbstractC11878g1.m42473B(obj2, jM42714U));
                    m42763n0(obj, i11);
                    break;
                }
                break;
            case 2:
                if (m42727B(obj2, i11)) {
                    AbstractC11878g1.m42493V(obj, jM42714U, AbstractC11878g1.m42476E(obj2, jM42714U));
                    m42763n0(obj, i11);
                    break;
                }
                break;
            case 3:
                if (m42727B(obj2, i11)) {
                    AbstractC11878g1.m42493V(obj, jM42714U, AbstractC11878g1.m42476E(obj2, jM42714U));
                    m42763n0(obj, i11);
                    break;
                }
                break;
            case 4:
                if (m42727B(obj2, i11)) {
                    AbstractC11878g1.m42492U(obj, jM42714U, AbstractC11878g1.m42474C(obj2, jM42714U));
                    m42763n0(obj, i11);
                    break;
                }
                break;
            case 5:
                if (m42727B(obj2, i11)) {
                    AbstractC11878g1.m42493V(obj, jM42714U, AbstractC11878g1.m42476E(obj2, jM42714U));
                    m42763n0(obj, i11);
                    break;
                }
                break;
            case 6:
                if (m42727B(obj2, i11)) {
                    AbstractC11878g1.m42492U(obj, jM42714U, AbstractC11878g1.m42474C(obj2, jM42714U));
                    m42763n0(obj, i11);
                    break;
                }
                break;
            case 7:
                if (m42727B(obj2, i11)) {
                    AbstractC11878g1.m42484M(obj, jM42714U, AbstractC11878g1.m42516t(obj2, jM42714U));
                    m42763n0(obj, i11);
                    break;
                }
                break;
            case 8:
                if (m42727B(obj2, i11)) {
                    AbstractC11878g1.m42494W(obj, jM42714U, AbstractC11878g1.m42478G(obj2, jM42714U));
                    m42763n0(obj, i11);
                    break;
                }
                break;
            case 9:
                m42735N(obj, obj2, i11);
                break;
            case 10:
                if (m42727B(obj2, i11)) {
                    AbstractC11878g1.m42494W(obj, jM42714U, AbstractC11878g1.m42478G(obj2, jM42714U));
                    m42763n0(obj, i11);
                    break;
                }
                break;
            case 11:
                if (m42727B(obj2, i11)) {
                    AbstractC11878g1.m42492U(obj, jM42714U, AbstractC11878g1.m42474C(obj2, jM42714U));
                    m42763n0(obj, i11);
                    break;
                }
                break;
            case 12:
                if (m42727B(obj2, i11)) {
                    AbstractC11878g1.m42492U(obj, jM42714U, AbstractC11878g1.m42474C(obj2, jM42714U));
                    m42763n0(obj, i11);
                    break;
                }
                break;
            case 13:
                if (m42727B(obj2, i11)) {
                    AbstractC11878g1.m42492U(obj, jM42714U, AbstractC11878g1.m42474C(obj2, jM42714U));
                    m42763n0(obj, i11);
                    break;
                }
                break;
            case 14:
                if (m42727B(obj2, i11)) {
                    AbstractC11878g1.m42493V(obj, jM42714U, AbstractC11878g1.m42476E(obj2, jM42714U));
                    m42763n0(obj, i11);
                    break;
                }
                break;
            case 15:
                if (m42727B(obj2, i11)) {
                    AbstractC11878g1.m42492U(obj, jM42714U, AbstractC11878g1.m42474C(obj2, jM42714U));
                    m42763n0(obj, i11);
                    break;
                }
                break;
            case 16:
                if (m42727B(obj2, i11)) {
                    AbstractC11878g1.m42493V(obj, jM42714U, AbstractC11878g1.m42476E(obj2, jM42714U));
                    m42763n0(obj, i11);
                    break;
                }
                break;
            case 17:
                m42735N(obj, obj2, i11);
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
                this.f35984n.mo42324d(obj, obj2, jM42714U);
                break;
            case C23082f.MEDIUM_LIMITED_APP_NUM /* 50 */:
                AbstractC11916z0.m42854E(this.f35987q, obj, obj2, jM42714U);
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
                if (m42732H(obj2, iM42738T, i11)) {
                    AbstractC11878g1.m42494W(obj, jM42714U, AbstractC11878g1.m42478G(obj2, jM42714U));
                    m42765o0(obj, iM42738T, i11);
                    break;
                }
                break;
            case 60:
                m42736O(obj, obj2, i11);
                break;
            case 61:
            case 62:
            case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
            case 64:
            case 65:
            case 66:
            case 67:
                if (m42732H(obj2, iM42738T, i11)) {
                    AbstractC11878g1.m42494W(obj, jM42714U, AbstractC11878g1.m42478G(obj2, jM42714U));
                    m42765o0(obj, iM42738T, i11);
                    break;
                }
                break;
            case 68:
                m42736O(obj, obj2, i11);
                break;
        }
    }

    /* renamed from: T */
    public final int m42738T(int i11) {
        return this.f35971a[i11];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11912x0
    /* renamed from: a */
    public void mo42739a(Object obj, Object obj2) {
        obj2.getClass();
        for (int i11 = 0; i11 < this.f35971a.length; i11 += 3) {
            m42737P(obj, obj2, i11);
        }
        AbstractC11916z0.m42855F(this.f35985o, obj, obj2);
        if (this.f35976f) {
            AbstractC11916z0.m42853D(this.f35986p, obj, obj2);
        }
    }

    /* renamed from: a0 */
    public final int m42740a0(Object obj, byte[] bArr, int i11, int i12, int i13, long j11, AbstractC11870e.a aVar) {
        Unsafe unsafe = f35970s;
        Object objM42772t = m42772t(i13);
        Object object = unsafe.getObject(obj, j11);
        if (this.f35987q.mo42432h(object)) {
            Object objMo42428d = this.f35987q.mo42428d(objM42772t);
            this.f35987q.mo42425a(objMo42428d, object);
            unsafe.putObject(obj, j11, objMo42428d);
            object = objMo42428d;
        }
        this.f35987q.mo42426b(objM42772t);
        return m42762m(bArr, i11, i12, null, this.f35987q.mo42427c(object), aVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11912x0
    /* renamed from: b */
    public void mo42741b(Object obj) {
        int i11;
        int i12 = this.f35981k;
        while (true) {
            i11 = this.f35982l;
            if (i12 >= i11) {
                break;
            }
            long jM42714U = m42714U(m42769r0(this.f35980j[i12]));
            Object objM42478G = AbstractC11878g1.m42478G(obj, jM42714U);
            if (objM42478G != null) {
                AbstractC11878g1.m42494W(obj, jM42714U, this.f35987q.mo42430f(objM42478G));
            }
            i12++;
        }
        int length = this.f35980j.length;
        while (i11 < length) {
            this.f35984n.mo42323c(obj, this.f35980j[i11]);
            i11++;
        }
        this.f35985o.mo42354j(obj);
        if (this.f35976f) {
            this.f35986p.mo42798f(obj);
        }
    }

    /* renamed from: b0 */
    public final int m42742b0(Object obj, byte[] bArr, int i11, int i12, int i13, int i14, int i15, int i16, int i17, long j11, int i18, AbstractC11870e.a aVar) throws InvalidProtocolBufferException {
        Object object;
        Unsafe unsafe = f35970s;
        long j12 = this.f35971a[i18 + 2] & 1048575;
        switch (i17) {
            case 51:
                if (i15 != 1) {
                    return i11;
                }
                unsafe.putObject(obj, j11, Double.valueOf(AbstractC11870e.m42402d(bArr, i11)));
                int i19 = i11 + 8;
                unsafe.putInt(obj, j12, i14);
                return i19;
            case 52:
                if (i15 != 5) {
                    return i11;
                }
                unsafe.putObject(obj, j11, Float.valueOf(AbstractC11870e.m42409k(bArr, i11)));
                int i21 = i11 + 4;
                unsafe.putInt(obj, j12, i14);
                return i21;
            case 53:
            case 54:
                if (i15 != 0) {
                    return i11;
                }
                int iM42397K = AbstractC11870e.m42397K(bArr, i11, aVar);
                unsafe.putObject(obj, j11, Long.valueOf(aVar.f35877b));
                unsafe.putInt(obj, j12, i14);
                return iM42397K;
            case 55:
            case 62:
                if (i15 != 0) {
                    return i11;
                }
                int iM42394H = AbstractC11870e.m42394H(bArr, i11, aVar);
                unsafe.putObject(obj, j11, Integer.valueOf(aVar.f35876a));
                unsafe.putInt(obj, j12, i14);
                return iM42394H;
            case 56:
            case 65:
                if (i15 != 1) {
                    return i11;
                }
                unsafe.putObject(obj, j11, Long.valueOf(AbstractC11870e.m42407i(bArr, i11)));
                int i22 = i11 + 8;
                unsafe.putInt(obj, j12, i14);
                return i22;
            case 57:
            case 64:
                if (i15 != 5) {
                    return i11;
                }
                unsafe.putObject(obj, j11, Integer.valueOf(AbstractC11870e.m42405g(bArr, i11)));
                int i23 = i11 + 4;
                unsafe.putInt(obj, j12, i14);
                return i23;
            case 58:
                if (i15 != 0) {
                    return i11;
                }
                int iM42397K2 = AbstractC11870e.m42397K(bArr, i11, aVar);
                unsafe.putObject(obj, j11, Boolean.valueOf(aVar.f35877b != 0));
                unsafe.putInt(obj, j12, i14);
                return iM42397K2;
            case 59:
                if (i15 != 2) {
                    return i11;
                }
                int iM42394H2 = AbstractC11870e.m42394H(bArr, i11, aVar);
                int i24 = aVar.f35876a;
                if (i24 == 0) {
                    unsafe.putObject(obj, j11, "");
                } else {
                    if ((i16 & UCCore.VERIFY_POLICY_PAK_QUICK) != 0 && !Utf8.m42225t(bArr, iM42394H2, iM42394H2 + i24)) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    unsafe.putObject(obj, j11, new String(bArr, iM42394H2, i24, AbstractC11909w.f36015b));
                    iM42394H2 += i24;
                }
                unsafe.putInt(obj, j12, i14);
                return iM42394H2;
            case 60:
                if (i15 != 2) {
                    return i11;
                }
                int iM42413o = AbstractC11870e.m42413o(m42774u(i18), bArr, i11, i12, aVar);
                object = unsafe.getInt(obj, j12) == i14 ? unsafe.getObject(obj, j11) : null;
                if (object == null) {
                    unsafe.putObject(obj, j11, aVar.f35878c);
                } else {
                    unsafe.putObject(obj, j11, AbstractC11909w.m42839h(object, aVar.f35878c));
                }
                unsafe.putInt(obj, j12, i14);
                return iM42413o;
            case 61:
                if (i15 != 2) {
                    return i11;
                }
                int iM42400b = AbstractC11870e.m42400b(bArr, i11, aVar);
                unsafe.putObject(obj, j11, aVar.f35878c);
                unsafe.putInt(obj, j12, i14);
                return iM42400b;
            case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
                if (i15 != 0) {
                    return i11;
                }
                int iM42394H3 = AbstractC11870e.m42394H(bArr, i11, aVar);
                int i25 = aVar.f35876a;
                AbstractC11909w.c cVarM42770s = m42770s(i18);
                if (cVarM42770s != null && !cVarM42770s.mo41999a(i25)) {
                    m42725v(obj).m42384m(i13, Long.valueOf(i25));
                    return iM42394H3;
                }
                unsafe.putObject(obj, j11, Integer.valueOf(i25));
                unsafe.putInt(obj, j12, i14);
                return iM42394H3;
            case 66:
                if (i15 != 0) {
                    return i11;
                }
                int iM42394H4 = AbstractC11870e.m42394H(bArr, i11, aVar);
                unsafe.putObject(obj, j11, Integer.valueOf(AbstractC11881i.m42549b(aVar.f35876a)));
                unsafe.putInt(obj, j12, i14);
                return iM42394H4;
            case 67:
                if (i15 != 0) {
                    return i11;
                }
                int iM42397K3 = AbstractC11870e.m42397K(bArr, i11, aVar);
                unsafe.putObject(obj, j11, Long.valueOf(AbstractC11881i.m42550c(aVar.f35877b)));
                unsafe.putInt(obj, j12, i14);
                return iM42397K3;
            case 68:
                if (i15 == 3) {
                    int iM42411m = AbstractC11870e.m42411m(m42774u(i18), bArr, i11, i12, (i13 & (-8)) | 4, aVar);
                    object = unsafe.getInt(obj, j12) == i14 ? unsafe.getObject(obj, j11) : null;
                    if (object == null) {
                        unsafe.putObject(obj, j11, aVar.f35878c);
                    } else {
                        unsafe.putObject(obj, j11, AbstractC11909w.m42839h(object, aVar.f35878c));
                    }
                    unsafe.putInt(obj, j12, i14);
                    return iM42411m;
                }
                break;
        }
        return i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x007e  */
    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11912x0
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean mo42743c(java.lang.Object r15) {
        /*
            r14 = this;
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r1 = 0
            r2 = 0
            r3 = 1048575(0xfffff, float:1.469367E-39)
            r4 = 0
        L9:
            int r5 = r14.f35981k
            r6 = 1
            if (r2 >= r5) goto L9d
            int[] r5 = r14.f35980j
            r9 = r5[r2]
            int r5 = r14.m42738T(r9)
            int r13 = r14.m42769r0(r9)
            int[] r7 = r14.f35971a
            int r8 = r9 + 2
            r7 = r7[r8]
            r8 = r7 & r0
            int r7 = r7 >>> 20
            int r12 = r6 << r7
            if (r8 == r3) goto L34
            if (r8 == r0) goto L31
            sun.misc.Unsafe r3 = com.google.crypto.tink.shaded.protobuf.C11890m0.f35970s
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
            boolean r3 = m42708I(r13)
            r7 = r14
            r8 = r15
            if (r3 == 0) goto L45
            boolean r15 = r7.m42728C(r8, r9, r10, r11, r12)
            if (r15 != 0) goto L45
            return r1
        L45:
            int r15 = m42723q0(r13)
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
            boolean r15 = r14.m42730F(r8, r13, r9)
            if (r15 != 0) goto L96
            return r1
        L6d:
            boolean r15 = r14.m42732H(r8, r5, r9)
            if (r15 == 0) goto L96
            com.google.crypto.tink.shaded.protobuf.x0 r15 = r14.m42774u(r9)
            boolean r15 = m42707D(r8, r13, r15)
            if (r15 != 0) goto L96
            return r1
        L7e:
            boolean r15 = r14.m42729E(r8, r13, r9)
            if (r15 != 0) goto L96
            return r1
        L85:
            boolean r15 = r7.m42728C(r8, r9, r10, r11, r12)
            if (r15 == 0) goto L96
            com.google.crypto.tink.shaded.protobuf.x0 r15 = r14.m42774u(r9)
            boolean r15 = m42707D(r8, r13, r15)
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
            boolean r15 = r7.f35976f
            if (r15 == 0) goto Lb0
            com.google.crypto.tink.shaded.protobuf.p r15 = r7.f35986p
            com.google.crypto.tink.shaded.protobuf.s r15 = r15.mo42795c(r8)
            boolean r15 = r15.m42813e()
            if (r15 != 0) goto Lb0
            return r1
        Lb0:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.C11890m0.mo42743c(java.lang.Object):boolean");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:22:0x0092. Please report as an issue. */
    /* renamed from: c0 */
    public int m42744c0(Object obj, byte[] bArr, int i11, int i12, int i13, AbstractC11870e.a aVar) {
        int i14;
        Object obj2;
        Unsafe unsafe;
        int i15;
        C11890m0 c11890m0;
        AbstractC11870e.a aVar2;
        int i16;
        int i17;
        int i18;
        int i19;
        int i21;
        Object obj3;
        int i22;
        int iM42392F;
        byte[] bArr2;
        int i23;
        Unsafe unsafe2;
        int i24;
        int i25;
        int i26;
        int iM42394H;
        int i27;
        int i28;
        Unsafe unsafe3;
        int i29;
        byte[] bArr3;
        int i31;
        int i32;
        C11890m0 c11890m02 = this;
        Object obj4 = obj;
        byte[] bArr4 = bArr;
        int i33 = i12;
        AbstractC11870e.a aVar3 = aVar;
        Unsafe unsafe4 = f35970s;
        int i34 = -1;
        int i35 = i11;
        int i36 = -1;
        int i37 = 0;
        int i38 = 1048575;
        int i39 = 0;
        int i41 = 0;
        while (true) {
            if (i35 < i33) {
                int iM42393G = i35 + 1;
                int i42 = bArr4[i35];
                if (i42 < 0) {
                    iM42393G = AbstractC11870e.m42393G(i42, bArr4, iM42393G, aVar3);
                    i42 = aVar3.f35876a;
                }
                int i43 = iM42393G;
                i41 = i42;
                int i44 = i41 >>> 3;
                int i45 = i41 & 7;
                int iM42752g0 = i44 > i36 ? c11890m02.m42752g0(i44, i37 / 3) : c11890m02.m42750f0(i44);
                if (iM42752g0 == i34) {
                    i14 = i13;
                    aVar2 = aVar;
                    i16 = i43;
                    unsafe = unsafe4;
                    i17 = i39;
                    i18 = i41;
                    i19 = i44;
                    i21 = 0;
                    i15 = 1048575;
                    c11890m0 = c11890m02;
                } else {
                    int i46 = c11890m02.f35971a[iM42752g0 + 1];
                    int iM42723q0 = m42723q0(i46);
                    long jM42714U = m42714U(i46);
                    if (iM42723q0 <= 17) {
                        int i47 = c11890m02.f35971a[iM42752g0 + 2];
                        int i48 = 1 << (i47 >>> 20);
                        int i49 = i47 & 1048575;
                        i19 = i44;
                        if (i49 != i38) {
                            if (i38 != 1048575) {
                                unsafe4.putInt(obj4, i38, i39);
                            }
                            i39 = unsafe4.getInt(obj4, i49);
                            i38 = i49;
                        }
                        switch (iM42723q0) {
                            case 0:
                                Unsafe unsafe5 = unsafe4;
                                i29 = i33;
                                unsafe3 = unsafe5;
                                bArr3 = bArr;
                                i23 = iM42752g0;
                                i24 = i38;
                                i25 = i43;
                                aVar2 = aVar;
                                if (i45 == 1) {
                                    AbstractC11878g1.m42490S(obj4, jM42714U, AbstractC11870e.m42402d(bArr3, i25));
                                    i35 = i25 + 8;
                                    i39 |= i48;
                                    int i51 = i29;
                                    unsafe4 = unsafe3;
                                    i33 = i51;
                                    i38 = i24;
                                    aVar3 = aVar2;
                                    i37 = i23;
                                    bArr4 = bArr3;
                                    break;
                                }
                                i38 = i24;
                                c11890m0 = c11890m02;
                                unsafe = unsafe3;
                                i16 = i25;
                                i17 = i39;
                                i18 = i41;
                                i21 = i23;
                                i15 = 1048575;
                                i14 = i13;
                                break;
                            case 1:
                                Unsafe unsafe6 = unsafe4;
                                i29 = i33;
                                unsafe3 = unsafe6;
                                bArr3 = bArr;
                                i23 = iM42752g0;
                                i24 = i38;
                                i25 = i43;
                                aVar2 = aVar;
                                if (i45 == 5) {
                                    AbstractC11878g1.m42491T(obj4, jM42714U, AbstractC11870e.m42409k(bArr3, i25));
                                    i35 = i25 + 4;
                                    i39 |= i48;
                                    int i512 = i29;
                                    unsafe4 = unsafe3;
                                    i33 = i512;
                                    i38 = i24;
                                    aVar3 = aVar2;
                                    i37 = i23;
                                    bArr4 = bArr3;
                                    break;
                                }
                                i38 = i24;
                                c11890m0 = c11890m02;
                                unsafe = unsafe3;
                                i16 = i25;
                                i17 = i39;
                                i18 = i41;
                                i21 = i23;
                                i15 = 1048575;
                                i14 = i13;
                                break;
                            case 2:
                            case 3:
                                bArr3 = bArr;
                                i23 = iM42752g0;
                                unsafe2 = unsafe4;
                                i24 = i38;
                                i25 = i43;
                                aVar2 = aVar;
                                int i52 = i33;
                                if (i45 == 0) {
                                    int iM42397K = AbstractC11870e.m42397K(bArr3, i25, aVar2);
                                    Object obj5 = obj4;
                                    unsafe2.putLong(obj5, jM42714U, aVar2.f35877b);
                                    obj4 = obj5;
                                    i39 |= i48;
                                    unsafe4 = unsafe2;
                                    i33 = i52;
                                    i38 = i24;
                                    i35 = iM42397K;
                                    aVar3 = aVar2;
                                    i37 = i23;
                                    bArr4 = bArr3;
                                    break;
                                }
                                unsafe3 = unsafe2;
                                i38 = i24;
                                c11890m0 = c11890m02;
                                unsafe = unsafe3;
                                i16 = i25;
                                i17 = i39;
                                i18 = i41;
                                i21 = i23;
                                i15 = 1048575;
                                i14 = i13;
                                break;
                            case 4:
                            case 11:
                                bArr2 = bArr;
                                i23 = iM42752g0;
                                unsafe2 = unsafe4;
                                i24 = i38;
                                i25 = i43;
                                aVar2 = aVar;
                                i26 = i33;
                                if (i45 != 0) {
                                    unsafe3 = unsafe2;
                                    i38 = i24;
                                    c11890m0 = c11890m02;
                                    unsafe = unsafe3;
                                    i16 = i25;
                                    i17 = i39;
                                    i18 = i41;
                                    i21 = i23;
                                    i15 = 1048575;
                                    i14 = i13;
                                    break;
                                } else {
                                    iM42394H = AbstractC11870e.m42394H(bArr2, i25, aVar2);
                                    unsafe2.putInt(obj4, jM42714U, aVar2.f35876a);
                                    i39 |= i48;
                                    i38 = i24;
                                    i33 = i26;
                                    aVar3 = aVar2;
                                    i37 = i23;
                                    i36 = i19;
                                    i34 = -1;
                                    unsafe4 = unsafe2;
                                    i35 = iM42394H;
                                    bArr4 = bArr2;
                                }
                            case 5:
                            case 14:
                                bArr2 = bArr;
                                i23 = iM42752g0;
                                unsafe2 = unsafe4;
                                i24 = i38;
                                i26 = i33;
                                i27 = i43;
                                aVar2 = aVar;
                                if (i45 != 1) {
                                    i25 = i27;
                                    unsafe3 = unsafe2;
                                    i38 = i24;
                                    c11890m0 = c11890m02;
                                    unsafe = unsafe3;
                                    i16 = i25;
                                    i17 = i39;
                                    i18 = i41;
                                    i21 = i23;
                                    i15 = 1048575;
                                    i14 = i13;
                                    break;
                                } else {
                                    Object obj6 = obj4;
                                    unsafe2.putLong(obj6, jM42714U, AbstractC11870e.m42407i(bArr2, i27));
                                    unsafe2 = unsafe2;
                                    obj4 = obj6;
                                    iM42394H = i27 + 8;
                                    i39 |= i48;
                                    i38 = i24;
                                    i33 = i26;
                                    aVar3 = aVar2;
                                    i37 = i23;
                                    i36 = i19;
                                    i34 = -1;
                                    unsafe4 = unsafe2;
                                    i35 = iM42394H;
                                    bArr4 = bArr2;
                                }
                            case 6:
                            case 13:
                                bArr2 = bArr;
                                i23 = iM42752g0;
                                unsafe2 = unsafe4;
                                i24 = i38;
                                i26 = i33;
                                i27 = i43;
                                aVar2 = aVar;
                                if (i45 != 5) {
                                    i25 = i27;
                                    unsafe3 = unsafe2;
                                    i38 = i24;
                                    c11890m0 = c11890m02;
                                    unsafe = unsafe3;
                                    i16 = i25;
                                    i17 = i39;
                                    i18 = i41;
                                    i21 = i23;
                                    i15 = 1048575;
                                    i14 = i13;
                                    break;
                                } else {
                                    unsafe2.putInt(obj4, jM42714U, AbstractC11870e.m42405g(bArr2, i27));
                                    iM42394H = i27 + 4;
                                    i39 |= i48;
                                    i38 = i24;
                                    i33 = i26;
                                    aVar3 = aVar2;
                                    i37 = i23;
                                    i36 = i19;
                                    i34 = -1;
                                    unsafe4 = unsafe2;
                                    i35 = iM42394H;
                                    bArr4 = bArr2;
                                }
                            case 7:
                                bArr2 = bArr;
                                i23 = iM42752g0;
                                unsafe2 = unsafe4;
                                i24 = i38;
                                i26 = i33;
                                i27 = i43;
                                aVar2 = aVar;
                                if (i45 != 0) {
                                    i25 = i27;
                                    unsafe3 = unsafe2;
                                    i38 = i24;
                                    c11890m0 = c11890m02;
                                    unsafe = unsafe3;
                                    i16 = i25;
                                    i17 = i39;
                                    i18 = i41;
                                    i21 = i23;
                                    i15 = 1048575;
                                    i14 = i13;
                                    break;
                                } else {
                                    iM42394H = AbstractC11870e.m42397K(bArr2, i27, aVar2);
                                    AbstractC11878g1.m42484M(obj4, jM42714U, aVar2.f35877b != 0);
                                    i39 |= i48;
                                    i38 = i24;
                                    i33 = i26;
                                    aVar3 = aVar2;
                                    i37 = i23;
                                    i36 = i19;
                                    i34 = -1;
                                    unsafe4 = unsafe2;
                                    i35 = iM42394H;
                                    bArr4 = bArr2;
                                }
                            case 8:
                                bArr2 = bArr;
                                i23 = iM42752g0;
                                unsafe2 = unsafe4;
                                i24 = i38;
                                i26 = i33;
                                i27 = i43;
                                aVar2 = aVar;
                                if (i45 != 2) {
                                    i25 = i27;
                                    unsafe3 = unsafe2;
                                    i38 = i24;
                                    c11890m0 = c11890m02;
                                    unsafe = unsafe3;
                                    i16 = i25;
                                    i17 = i39;
                                    i18 = i41;
                                    i21 = i23;
                                    i15 = 1048575;
                                    i14 = i13;
                                    break;
                                } else {
                                    iM42394H = (536870912 & i46) == 0 ? AbstractC11870e.m42388B(bArr2, i27, aVar2) : AbstractC11870e.m42391E(bArr2, i27, aVar2);
                                    unsafe2.putObject(obj4, jM42714U, aVar2.f35878c);
                                    i39 |= i48;
                                    i38 = i24;
                                    i33 = i26;
                                    aVar3 = aVar2;
                                    i37 = i23;
                                    i36 = i19;
                                    i34 = -1;
                                    unsafe4 = unsafe2;
                                    i35 = iM42394H;
                                    bArr4 = bArr2;
                                }
                            case 9:
                                bArr2 = bArr;
                                i23 = iM42752g0;
                                unsafe2 = unsafe4;
                                aVar2 = aVar;
                                i26 = i33;
                                i28 = i43;
                                if (i45 != 2) {
                                    i25 = i28;
                                    i24 = i38;
                                    unsafe3 = unsafe2;
                                    i38 = i24;
                                    c11890m0 = c11890m02;
                                    unsafe = unsafe3;
                                    i16 = i25;
                                    i17 = i39;
                                    i18 = i41;
                                    i21 = i23;
                                    i15 = 1048575;
                                    i14 = i13;
                                    break;
                                } else {
                                    iM42394H = AbstractC11870e.m42413o(c11890m02.m42774u(i23), bArr2, i28, i26, aVar2);
                                    if ((i39 & i48) == 0) {
                                        unsafe2.putObject(obj4, jM42714U, aVar2.f35878c);
                                    } else {
                                        unsafe2.putObject(obj4, jM42714U, AbstractC11909w.m42839h(unsafe2.getObject(obj4, jM42714U), aVar2.f35878c));
                                    }
                                    i39 |= i48;
                                    i33 = i26;
                                    aVar3 = aVar2;
                                    i37 = i23;
                                    i36 = i19;
                                    i34 = -1;
                                    unsafe4 = unsafe2;
                                    i35 = iM42394H;
                                    bArr4 = bArr2;
                                }
                            case 10:
                                bArr2 = bArr;
                                i23 = iM42752g0;
                                unsafe2 = unsafe4;
                                aVar2 = aVar;
                                i26 = i33;
                                i28 = i43;
                                if (i45 != 2) {
                                    i25 = i28;
                                    i24 = i38;
                                    unsafe3 = unsafe2;
                                    i38 = i24;
                                    c11890m0 = c11890m02;
                                    unsafe = unsafe3;
                                    i16 = i25;
                                    i17 = i39;
                                    i18 = i41;
                                    i21 = i23;
                                    i15 = 1048575;
                                    i14 = i13;
                                    break;
                                } else {
                                    iM42394H = AbstractC11870e.m42400b(bArr2, i28, aVar2);
                                    unsafe2.putObject(obj4, jM42714U, aVar2.f35878c);
                                    i39 |= i48;
                                    i33 = i26;
                                    aVar3 = aVar2;
                                    i37 = i23;
                                    i36 = i19;
                                    i34 = -1;
                                    unsafe4 = unsafe2;
                                    i35 = iM42394H;
                                    bArr4 = bArr2;
                                }
                            case 12:
                                bArr2 = bArr;
                                i23 = iM42752g0;
                                unsafe2 = unsafe4;
                                aVar2 = aVar;
                                i26 = i33;
                                i28 = i43;
                                if (i45 != 0) {
                                    i25 = i28;
                                    i24 = i38;
                                    unsafe3 = unsafe2;
                                    i38 = i24;
                                    c11890m0 = c11890m02;
                                    unsafe = unsafe3;
                                    i16 = i25;
                                    i17 = i39;
                                    i18 = i41;
                                    i21 = i23;
                                    i15 = 1048575;
                                    i14 = i13;
                                    break;
                                } else {
                                    iM42394H = AbstractC11870e.m42394H(bArr2, i28, aVar2);
                                    int i53 = aVar2.f35876a;
                                    AbstractC11909w.c cVarM42770s = c11890m02.m42770s(i23);
                                    if (cVarM42770s == null || cVarM42770s.mo41999a(i53)) {
                                        unsafe2.putInt(obj4, jM42714U, i53);
                                        i39 |= i48;
                                        i33 = i26;
                                        aVar3 = aVar2;
                                        i37 = i23;
                                        i36 = i19;
                                        i34 = -1;
                                        unsafe4 = unsafe2;
                                        i35 = iM42394H;
                                        bArr4 = bArr2;
                                    } else {
                                        m42725v(obj4).m42384m(i41, Long.valueOf(i53));
                                        i33 = i26;
                                        aVar3 = aVar2;
                                        i37 = i23;
                                        i36 = i19;
                                        i34 = -1;
                                        unsafe4 = unsafe2;
                                        i35 = iM42394H;
                                        bArr4 = bArr2;
                                    }
                                }
                                break;
                            case 15:
                                bArr2 = bArr;
                                i23 = iM42752g0;
                                unsafe2 = unsafe4;
                                aVar2 = aVar;
                                i26 = i33;
                                i28 = i43;
                                if (i45 != 0) {
                                    i25 = i28;
                                    i24 = i38;
                                    unsafe3 = unsafe2;
                                    i38 = i24;
                                    c11890m0 = c11890m02;
                                    unsafe = unsafe3;
                                    i16 = i25;
                                    i17 = i39;
                                    i18 = i41;
                                    i21 = i23;
                                    i15 = 1048575;
                                    i14 = i13;
                                    break;
                                } else {
                                    iM42394H = AbstractC11870e.m42394H(bArr2, i28, aVar2);
                                    unsafe2.putInt(obj4, jM42714U, AbstractC11881i.m42549b(aVar2.f35876a));
                                    i39 |= i48;
                                    i33 = i26;
                                    aVar3 = aVar2;
                                    i37 = i23;
                                    i36 = i19;
                                    i34 = -1;
                                    unsafe4 = unsafe2;
                                    i35 = iM42394H;
                                    bArr4 = bArr2;
                                }
                            case 16:
                                i23 = iM42752g0;
                                i28 = i43;
                                if (i45 != 0) {
                                    aVar2 = aVar;
                                    unsafe2 = unsafe4;
                                    i25 = i28;
                                    i24 = i38;
                                    unsafe3 = unsafe2;
                                    i38 = i24;
                                    c11890m0 = c11890m02;
                                    unsafe = unsafe3;
                                    i16 = i25;
                                    i17 = i39;
                                    i18 = i41;
                                    i21 = i23;
                                    i15 = 1048575;
                                    i14 = i13;
                                    break;
                                } else {
                                    int iM42397K2 = AbstractC11870e.m42397K(bArr, i28, aVar);
                                    Object obj7 = obj4;
                                    Unsafe unsafe7 = unsafe4;
                                    unsafe7.putLong(obj7, jM42714U, AbstractC11881i.m42550c(aVar.f35877b));
                                    obj4 = obj7;
                                    i39 |= i48;
                                    i33 = i12;
                                    i37 = i23;
                                    bArr4 = bArr;
                                    i36 = i19;
                                    i34 = -1;
                                    unsafe4 = unsafe7;
                                    i35 = iM42397K2;
                                    aVar3 = aVar;
                                }
                            case 17:
                                if (i45 != 3) {
                                    i23 = iM42752g0;
                                    aVar2 = aVar;
                                    unsafe3 = unsafe4;
                                    i24 = i38;
                                    i25 = i43;
                                    i38 = i24;
                                    c11890m0 = c11890m02;
                                    unsafe = unsafe3;
                                    i16 = i25;
                                    i17 = i39;
                                    i18 = i41;
                                    i21 = i23;
                                    i15 = 1048575;
                                    i14 = i13;
                                    break;
                                } else {
                                    int i54 = iM42752g0;
                                    iM42394H = AbstractC11870e.m42411m(c11890m02.m42774u(iM42752g0), bArr, i43, i33, (i19 << 3) | 4, aVar);
                                    bArr2 = bArr;
                                    if ((i39 & i48) == 0) {
                                        unsafe4.putObject(obj4, jM42714U, aVar.f35878c);
                                    } else {
                                        unsafe4.putObject(obj4, jM42714U, AbstractC11909w.m42839h(unsafe4.getObject(obj4, jM42714U), aVar.f35878c));
                                    }
                                    i39 |= i48;
                                    i33 = i12;
                                    aVar3 = aVar;
                                    i37 = i54;
                                    i36 = i19;
                                    i34 = -1;
                                    i35 = iM42394H;
                                    bArr4 = bArr2;
                                }
                            default:
                                unsafe3 = unsafe4;
                                aVar2 = aVar;
                                i23 = iM42752g0;
                                i24 = i38;
                                i25 = i43;
                                i38 = i24;
                                c11890m0 = c11890m02;
                                unsafe = unsafe3;
                                i16 = i25;
                                i17 = i39;
                                i18 = i41;
                                i21 = i23;
                                i15 = 1048575;
                                i14 = i13;
                                break;
                        }
                    } else {
                        Unsafe unsafe8 = unsafe4;
                        i19 = i44;
                        int i55 = iM42752g0;
                        if (iM42723q0 != 27) {
                            i31 = i43;
                            if (iM42723q0 <= 49) {
                                i17 = i39;
                                i32 = i38;
                                unsafe = unsafe8;
                                i15 = 1048575;
                                int iM42748e0 = c11890m02.m42748e0(obj, bArr, i31, i12, i41, i19, i45, i55, i46, iM42723q0, jM42714U, aVar);
                                i41 = i41;
                                i21 = i55;
                                if (iM42748e0 != i31) {
                                    c11890m02 = this;
                                    obj4 = obj;
                                    bArr4 = bArr;
                                    i33 = i12;
                                    i35 = iM42748e0;
                                    i37 = i21;
                                    i38 = i32;
                                    i39 = i17;
                                    unsafe4 = unsafe;
                                    i36 = i19;
                                    i34 = -1;
                                    aVar3 = aVar;
                                } else {
                                    c11890m0 = this;
                                    i14 = i13;
                                    aVar2 = aVar;
                                    i16 = iM42748e0;
                                }
                            } else {
                                i41 = i41;
                                i32 = i38;
                                i17 = i39;
                                i21 = i55;
                                unsafe = unsafe8;
                                i15 = 1048575;
                                if (iM42723q0 != 50) {
                                    i18 = i41;
                                    int iM42742b0 = m42742b0(obj, bArr, i31, i12, i18, i19, i45, i46, iM42723q0, jM42714U, i21, aVar);
                                    c11890m0 = this;
                                    aVar2 = aVar;
                                    if (iM42742b0 != i31) {
                                        obj4 = obj;
                                        bArr4 = bArr;
                                        i33 = i12;
                                        i41 = i18;
                                        i35 = iM42742b0;
                                        c11890m02 = c11890m0;
                                        aVar3 = aVar2;
                                    } else {
                                        i14 = i13;
                                        i16 = iM42742b0;
                                        i38 = i32;
                                    }
                                } else if (i45 == 2) {
                                    int iM42740a0 = m42740a0(obj, bArr, i31, i12, i21, jM42714U, aVar);
                                    if (iM42740a0 != i31) {
                                        c11890m02 = this;
                                        obj4 = obj;
                                        bArr4 = bArr;
                                        i33 = i12;
                                        aVar3 = aVar;
                                        i35 = iM42740a0;
                                    } else {
                                        c11890m0 = this;
                                        i14 = i13;
                                        aVar2 = aVar;
                                        i16 = iM42740a0;
                                    }
                                } else {
                                    c11890m0 = this;
                                    i14 = i13;
                                    aVar2 = aVar;
                                    i16 = i31;
                                }
                                i37 = i21;
                                i38 = i32;
                                i39 = i17;
                                unsafe4 = unsafe;
                            }
                        } else if (i45 == 2) {
                            AbstractC11909w.d dVarMo42827a = (AbstractC11909w.d) unsafe8.getObject(obj4, jM42714U);
                            if (!dVarMo42827a.mo42337j()) {
                                int size = dVarMo42827a.size();
                                dVarMo42827a = dVarMo42827a.mo42827a(size == 0 ? 10 : size * 2);
                                unsafe8.putObject(obj4, jM42714U, dVarMo42827a);
                            }
                            aVar3 = aVar;
                            int iM42414p = AbstractC11870e.m42414p(c11890m02.m42774u(i55), i41, bArr, i43, i12, dVarMo42827a, aVar3);
                            bArr4 = bArr;
                            i33 = i12;
                            i35 = iM42414p;
                            i41 = i41;
                            i37 = i55;
                            unsafe4 = unsafe8;
                            i36 = i19;
                            i34 = -1;
                            obj4 = obj;
                        } else {
                            i31 = i43;
                            i32 = i38;
                            i17 = i39;
                            i21 = i55;
                            unsafe = unsafe8;
                            i15 = 1048575;
                            c11890m0 = this;
                            i14 = i13;
                            aVar2 = aVar;
                            i16 = i31;
                        }
                        i18 = i41;
                        i38 = i32;
                    }
                    i36 = i19;
                    i34 = -1;
                }
                if (i18 != i14 || i14 == 0) {
                    if (!c11890m0.f35976f || aVar2.f35879d == C11893o.m42790b()) {
                        obj3 = obj;
                        i22 = i18;
                        iM42392F = AbstractC11870e.m42392F(i22, bArr, i16, i12, m42725v(obj3), aVar);
                        i33 = i12;
                    } else {
                        i22 = i18;
                        iM42392F = AbstractC11870e.m42404f(i22, bArr, i16, i12, obj, c11890m0.f35975e, c11890m0.f35985o, aVar2);
                        obj3 = obj;
                        i33 = i12;
                    }
                    i35 = iM42392F;
                    bArr4 = bArr;
                    aVar3 = aVar;
                    i41 = i22;
                    obj4 = obj3;
                    c11890m02 = c11890m0;
                    i37 = i21;
                    i39 = i17;
                    unsafe4 = unsafe;
                    i36 = i19;
                    i34 = -1;
                } else {
                    obj2 = obj;
                    i33 = i12;
                    i35 = i16;
                    i41 = i18;
                    i39 = i17;
                }
            } else {
                i14 = i13;
                obj2 = obj4;
                unsafe = unsafe4;
                i15 = 1048575;
                c11890m0 = c11890m02;
            }
        }
        if (i38 != i15) {
            unsafe.putInt(obj2, i38, i39);
        }
        C11869d1 c11869d1 = null;
        for (int i56 = c11890m0.f35981k; i56 < c11890m0.f35982l; i56++) {
            c11869d1 = (C11869d1) c11890m0.m42766p(obj2, c11890m0.f35980j[i56], c11869d1, c11890m0.f35985o);
        }
        if (c11869d1 != null) {
            c11890m0.f35985o.mo42359o(obj2, c11869d1);
        }
        if (i14 == 0) {
            if (i35 != i33) {
                throw InvalidProtocolBufferException.parseFailure();
            }
        } else if (i35 > i33 || i41 != i14) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        return i35;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11912x0
    /* renamed from: d */
    public int mo42745d(Object obj) {
        return this.f35978h ? m42779x(obj) : m42777w(obj);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:27:0x008b. Please report as an issue. */
    /* renamed from: d0 */
    public final int m42746d0(Object obj, byte[] bArr, int i11, int i12, AbstractC11870e.a aVar) throws InvalidProtocolBufferException {
        Object obj2;
        Unsafe unsafe;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int iM42394H;
        int i18;
        int i19;
        int i21;
        int i22;
        int i23;
        C11890m0 c11890m0 = this;
        Object obj3 = obj;
        byte[] bArr2 = bArr;
        int i24 = i12;
        AbstractC11870e.a aVar2 = aVar;
        Unsafe unsafe2 = f35970s;
        int i25 = -1;
        int i26 = i11;
        int i27 = -1;
        int i28 = 0;
        int i29 = 1048575;
        int i31 = 0;
        while (i26 < i24) {
            int iM42393G = i26 + 1;
            int i32 = bArr2[i26];
            if (i32 < 0) {
                iM42393G = AbstractC11870e.m42393G(i32, bArr2, iM42393G, aVar2);
                i32 = aVar2.f35876a;
            }
            int i33 = iM42393G;
            int i34 = i32 >>> 3;
            int i35 = i32 & 7;
            int iM42752g0 = i34 > i27 ? c11890m0.m42752g0(i34, i28 / 3) : c11890m0.m42750f0(i34);
            if (iM42752g0 == i25) {
                obj2 = obj3;
                unsafe = unsafe2;
                i13 = i32;
                i14 = i33;
                i15 = i34;
                i16 = 0;
            } else {
                int i36 = c11890m0.f35971a[iM42752g0 + 1];
                int iM42723q0 = m42723q0(i36);
                i13 = i32;
                int i37 = iM42752g0;
                long jM42714U = m42714U(i36);
                if (iM42723q0 <= 17) {
                    int i38 = c11890m0.f35971a[i37 + 2];
                    int i39 = 1 << (i38 >>> 20);
                    int i41 = i38 & 1048575;
                    if (i41 != i29) {
                        if (i29 != 1048575) {
                            unsafe2.putInt(obj3, i29, i31);
                            i18 = i41;
                        } else {
                            i18 = i41;
                        }
                        if (i18 != 1048575) {
                            i31 = unsafe2.getInt(obj3, i18);
                        }
                        i29 = i18;
                    }
                    switch (iM42723q0) {
                        case 0:
                            i17 = i37;
                            if (i35 != 1) {
                                i37 = i17;
                                int i42 = i37;
                                unsafe = unsafe2;
                                i14 = i33;
                                i16 = i42;
                                obj2 = obj3;
                                i15 = i34;
                                break;
                            } else {
                                AbstractC11878g1.m42490S(obj3, jM42714U, AbstractC11870e.m42402d(bArr2, i33));
                                i26 = i33 + 8;
                                i31 |= i39;
                                i24 = i12;
                                i27 = i34;
                                i28 = i17;
                                i25 = -1;
                                break;
                            }
                        case 1:
                            i17 = i37;
                            if (i35 != 5) {
                                i37 = i17;
                                int i422 = i37;
                                unsafe = unsafe2;
                                i14 = i33;
                                i16 = i422;
                                obj2 = obj3;
                                i15 = i34;
                                break;
                            } else {
                                AbstractC11878g1.m42491T(obj3, jM42714U, AbstractC11870e.m42409k(bArr2, i33));
                                i26 = i33 + 4;
                                i31 |= i39;
                                i24 = i12;
                                i28 = i17;
                                i27 = i34;
                                i25 = -1;
                                break;
                            }
                        case 2:
                        case 3:
                            i17 = i37;
                            if (i35 != 0) {
                                i37 = i17;
                                int i4222 = i37;
                                unsafe = unsafe2;
                                i14 = i33;
                                i16 = i4222;
                                obj2 = obj3;
                                i15 = i34;
                                break;
                            } else {
                                int iM42397K = AbstractC11870e.m42397K(bArr2, i33, aVar2);
                                Unsafe unsafe3 = unsafe2;
                                Object obj4 = obj3;
                                unsafe3.putLong(obj4, jM42714U, aVar2.f35877b);
                                unsafe2 = unsafe3;
                                obj3 = obj4;
                                i31 |= i39;
                                i26 = iM42397K;
                                i28 = i17;
                                i27 = i34;
                                i25 = -1;
                                i24 = i12;
                                break;
                            }
                        case 4:
                        case 11:
                            i17 = i37;
                            if (i35 != 0) {
                                i37 = i17;
                                int i42222 = i37;
                                unsafe = unsafe2;
                                i14 = i33;
                                i16 = i42222;
                                obj2 = obj3;
                                i15 = i34;
                                break;
                            } else {
                                iM42394H = AbstractC11870e.m42394H(bArr2, i33, aVar2);
                                unsafe2.putInt(obj3, jM42714U, aVar2.f35876a);
                                i31 |= i39;
                                i24 = i12;
                                i26 = iM42394H;
                                i28 = i17;
                                i27 = i34;
                                i25 = -1;
                                break;
                            }
                        case 5:
                        case 14:
                            i17 = i37;
                            if (i35 != 1) {
                                i37 = i17;
                                int i422222 = i37;
                                unsafe = unsafe2;
                                i14 = i33;
                                i16 = i422222;
                                obj2 = obj3;
                                i15 = i34;
                                break;
                            } else {
                                Unsafe unsafe4 = unsafe2;
                                Object obj5 = obj3;
                                unsafe4.putLong(obj5, jM42714U, AbstractC11870e.m42407i(bArr2, i33));
                                unsafe2 = unsafe4;
                                obj3 = obj5;
                                i26 = i33 + 8;
                                i31 |= i39;
                                i24 = i12;
                                i28 = i17;
                                i27 = i34;
                                i25 = -1;
                                break;
                            }
                        case 6:
                        case 13:
                            i17 = i37;
                            if (i35 != 5) {
                                i37 = i17;
                                int i4222222 = i37;
                                unsafe = unsafe2;
                                i14 = i33;
                                i16 = i4222222;
                                obj2 = obj3;
                                i15 = i34;
                                break;
                            } else {
                                unsafe2.putInt(obj3, jM42714U, AbstractC11870e.m42405g(bArr2, i33));
                                i26 = i33 + 4;
                                i31 |= i39;
                                i24 = i12;
                                i28 = i17;
                                i27 = i34;
                                i25 = -1;
                                break;
                            }
                        case 7:
                            i17 = i37;
                            if (i35 != 0) {
                                i37 = i17;
                                int i42222222 = i37;
                                unsafe = unsafe2;
                                i14 = i33;
                                i16 = i42222222;
                                obj2 = obj3;
                                i15 = i34;
                                break;
                            } else {
                                int iM42397K2 = AbstractC11870e.m42397K(bArr2, i33, aVar2);
                                AbstractC11878g1.m42484M(obj3, jM42714U, aVar2.f35877b != 0);
                                i31 |= i39;
                                i26 = iM42397K2;
                                i24 = i12;
                                i28 = i17;
                                i27 = i34;
                                i25 = -1;
                                break;
                            }
                        case 8:
                            i17 = i37;
                            if (i35 != 2) {
                                i37 = i17;
                                int i422222222 = i37;
                                unsafe = unsafe2;
                                i14 = i33;
                                i16 = i422222222;
                                obj2 = obj3;
                                i15 = i34;
                                break;
                            } else {
                                iM42394H = (i36 & UCCore.VERIFY_POLICY_PAK_QUICK) == 0 ? AbstractC11870e.m42388B(bArr2, i33, aVar2) : AbstractC11870e.m42391E(bArr2, i33, aVar2);
                                unsafe2.putObject(obj3, jM42714U, aVar2.f35878c);
                                i31 |= i39;
                                i24 = i12;
                                i26 = iM42394H;
                                i28 = i17;
                                i27 = i34;
                                i25 = -1;
                                break;
                            }
                        case 9:
                            i17 = i37;
                            if (i35 != 2) {
                                i37 = i17;
                                int i4222222222 = i37;
                                unsafe = unsafe2;
                                i14 = i33;
                                i16 = i4222222222;
                                obj2 = obj3;
                                i15 = i34;
                                break;
                            } else {
                                iM42394H = AbstractC11870e.m42413o(c11890m0.m42774u(i17), bArr2, i33, i24, aVar2);
                                Object object = unsafe2.getObject(obj3, jM42714U);
                                if (object == null) {
                                    unsafe2.putObject(obj3, jM42714U, aVar2.f35878c);
                                } else {
                                    unsafe2.putObject(obj3, jM42714U, AbstractC11909w.m42839h(object, aVar2.f35878c));
                                }
                                i31 |= i39;
                                i26 = iM42394H;
                                i28 = i17;
                                i27 = i34;
                                i25 = -1;
                                break;
                            }
                        case 10:
                            i17 = i37;
                            if (i35 != 2) {
                                i37 = i17;
                                int i42222222222 = i37;
                                unsafe = unsafe2;
                                i14 = i33;
                                i16 = i42222222222;
                                obj2 = obj3;
                                i15 = i34;
                                break;
                            } else {
                                iM42394H = AbstractC11870e.m42400b(bArr2, i33, aVar2);
                                unsafe2.putObject(obj3, jM42714U, aVar2.f35878c);
                                i31 |= i39;
                                i26 = iM42394H;
                                i28 = i17;
                                i27 = i34;
                                i25 = -1;
                                break;
                            }
                        case 12:
                            i17 = i37;
                            if (i35 != 0) {
                                i37 = i17;
                                int i422222222222 = i37;
                                unsafe = unsafe2;
                                i14 = i33;
                                i16 = i422222222222;
                                obj2 = obj3;
                                i15 = i34;
                                break;
                            } else {
                                iM42394H = AbstractC11870e.m42394H(bArr2, i33, aVar2);
                                unsafe2.putInt(obj3, jM42714U, aVar2.f35876a);
                                i31 |= i39;
                                i26 = iM42394H;
                                i28 = i17;
                                i27 = i34;
                                i25 = -1;
                                break;
                            }
                        case 15:
                            i17 = i37;
                            if (i35 != 0) {
                                i37 = i17;
                                int i4222222222222 = i37;
                                unsafe = unsafe2;
                                i14 = i33;
                                i16 = i4222222222222;
                                obj2 = obj3;
                                i15 = i34;
                                break;
                            } else {
                                iM42394H = AbstractC11870e.m42394H(bArr2, i33, aVar2);
                                unsafe2.putInt(obj3, jM42714U, AbstractC11881i.m42549b(aVar2.f35876a));
                                i31 |= i39;
                                i26 = iM42394H;
                                i28 = i17;
                                i27 = i34;
                                i25 = -1;
                                break;
                            }
                        case 16:
                            if (i35 != 0) {
                                int i42222222222222 = i37;
                                unsafe = unsafe2;
                                i14 = i33;
                                i16 = i42222222222222;
                                obj2 = obj3;
                                i15 = i34;
                                break;
                            } else {
                                int iM42397K3 = AbstractC11870e.m42397K(bArr2, i33, aVar2);
                                Unsafe unsafe5 = unsafe2;
                                Object obj6 = obj3;
                                unsafe5.putLong(obj6, jM42714U, AbstractC11881i.m42550c(aVar2.f35877b));
                                unsafe2 = unsafe5;
                                obj3 = obj6;
                                i31 |= i39;
                                i26 = iM42397K3;
                                i28 = i37;
                                i27 = i34;
                                i25 = -1;
                                break;
                            }
                        default:
                            int i422222222222222 = i37;
                            unsafe = unsafe2;
                            i14 = i33;
                            i16 = i422222222222222;
                            obj2 = obj3;
                            i15 = i34;
                            break;
                    }
                } else {
                    if (iM42723q0 != 27) {
                        Unsafe unsafe6 = unsafe2;
                        if (iM42723q0 <= 49) {
                            i21 = i31;
                            unsafe = unsafe6;
                            i19 = i29;
                            int iM42748e0 = c11890m0.m42748e0(obj, bArr, i33, i12, i13, i34, i35, i37, i36, iM42723q0, jM42714U, aVar);
                            i23 = i34;
                            i16 = i37;
                            if (iM42748e0 != i33) {
                                c11890m0 = this;
                                obj3 = obj;
                                i24 = i12;
                                aVar2 = aVar;
                                i26 = iM42748e0;
                                i27 = i23;
                                i28 = i16;
                                i29 = i19;
                                unsafe2 = unsafe;
                                i31 = i21;
                                i25 = -1;
                                bArr2 = bArr;
                            } else {
                                obj2 = obj;
                                i14 = iM42748e0;
                            }
                        } else {
                            i16 = i37;
                            i21 = i31;
                            unsafe = unsafe6;
                            i22 = i33;
                            i19 = i29;
                            i23 = i34;
                            if (iM42723q0 != 50) {
                                i15 = i23;
                                int iM42742b0 = m42742b0(obj, bArr, i22, i12, i13, i15, i35, i36, iM42723q0, jM42714U, i16, aVar);
                                obj2 = obj;
                                if (iM42742b0 != i22) {
                                    c11890m0 = this;
                                    aVar2 = aVar;
                                    i27 = i15;
                                    i26 = iM42742b0;
                                    obj3 = obj2;
                                    i28 = i16;
                                    i29 = i19;
                                    unsafe2 = unsafe;
                                    i31 = i21;
                                    i25 = -1;
                                    bArr2 = bArr;
                                    i24 = i12;
                                } else {
                                    i14 = iM42742b0;
                                }
                            } else if (i35 == 2) {
                                int iM42740a0 = m42740a0(obj, bArr, i22, i12, i16, jM42714U, aVar);
                                if (iM42740a0 != i22) {
                                    c11890m0 = this;
                                    obj3 = obj;
                                    bArr2 = bArr;
                                    i24 = i12;
                                    aVar2 = aVar;
                                    i26 = iM42740a0;
                                    i27 = i23;
                                    i28 = i16;
                                    i29 = i19;
                                    unsafe2 = unsafe;
                                    i31 = i21;
                                    i25 = -1;
                                } else {
                                    obj2 = obj;
                                    i14 = iM42740a0;
                                }
                            } else {
                                obj2 = obj;
                                i14 = i22;
                            }
                        }
                        i15 = i23;
                    } else if (i35 == 2) {
                        AbstractC11909w.d dVarMo42827a = (AbstractC11909w.d) unsafe2.getObject(obj3, jM42714U);
                        if (!dVarMo42827a.mo42337j()) {
                            int size = dVarMo42827a.size();
                            dVarMo42827a = dVarMo42827a.mo42827a(size == 0 ? 10 : size * 2);
                            unsafe2.putObject(obj3, jM42714U, dVarMo42827a);
                        }
                        int iM42414p = AbstractC11870e.m42414p(c11890m0.m42774u(i37), i13, bArr2, i33, i12, dVarMo42827a, aVar2);
                        bArr2 = bArr;
                        aVar2 = aVar;
                        i26 = iM42414p;
                        i28 = i37;
                        i27 = i34;
                        unsafe2 = unsafe2;
                        i25 = -1;
                        obj3 = obj;
                        i24 = i12;
                    } else {
                        unsafe = unsafe2;
                        i19 = i29;
                        i21 = i31;
                        i22 = i33;
                        i23 = i34;
                        i16 = i37;
                        obj2 = obj;
                        i14 = i22;
                        i15 = i23;
                    }
                    i29 = i19;
                    i31 = i21;
                    int iM42392F = AbstractC11870e.m42392F(i13, bArr, i14, i12, m42725v(obj2), aVar);
                    bArr2 = bArr;
                    aVar2 = aVar;
                    i27 = i15;
                    obj3 = obj2;
                    i28 = i16;
                    unsafe2 = unsafe;
                    i25 = -1;
                    i24 = i12;
                    i26 = iM42392F;
                    c11890m0 = this;
                }
            }
            int iM42392F2 = AbstractC11870e.m42392F(i13, bArr, i14, i12, m42725v(obj2), aVar);
            bArr2 = bArr;
            aVar2 = aVar;
            i27 = i15;
            obj3 = obj2;
            i28 = i16;
            unsafe2 = unsafe;
            i25 = -1;
            i24 = i12;
            i26 = iM42392F2;
            c11890m0 = this;
        }
        Unsafe unsafe7 = unsafe2;
        int i43 = i24;
        int i44 = i29;
        int i45 = i31;
        Object obj7 = obj3;
        if (i44 != 1048575) {
            unsafe7.putInt(obj7, i44, i45);
        }
        if (i26 == i43) {
            return i26;
        }
        throw InvalidProtocolBufferException.parseFailure();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11912x0
    /* renamed from: e */
    public Object mo42747e() {
        return this.f35983m.mo42792a(this.f35975e);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: e0 */
    public final int m42748e0(Object obj, byte[] bArr, int i11, int i12, int i13, int i14, int i15, int i16, long j11, int i17, long j12, AbstractC11870e.a aVar) throws InvalidProtocolBufferException {
        int iM42395I;
        Unsafe unsafe = f35970s;
        AbstractC11909w.d dVarMo42827a = (AbstractC11909w.d) unsafe.getObject(obj, j12);
        if (!dVarMo42827a.mo42337j()) {
            int size = dVarMo42827a.size();
            dVarMo42827a = dVarMo42827a.mo42827a(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j12, dVarMo42827a);
        }
        AbstractC11909w.d dVar = dVarMo42827a;
        switch (i17) {
            case 18:
            case C16177c9.f47435L /* 35 */:
                if (i15 == 2) {
                    return AbstractC11870e.m42416r(bArr, i11, dVar, aVar);
                }
                if (i15 == 1) {
                    return AbstractC11870e.m42403e(i13, bArr, i11, i12, dVar, aVar);
                }
                return i11;
            case 19:
            case 36:
                if (i15 == 2) {
                    return AbstractC11870e.m42419u(bArr, i11, dVar, aVar);
                }
                if (i15 == 5) {
                    return AbstractC11870e.m42410l(i13, bArr, i11, i12, dVar, aVar);
                }
                return i11;
            case 20:
            case 21:
            case 37:
            case C16177c9.f47436M /* 38 */:
                if (i15 == 2) {
                    return AbstractC11870e.m42423y(bArr, i11, dVar, aVar);
                }
                if (i15 == 0) {
                    return AbstractC11870e.m42398L(i13, bArr, i11, i12, dVar, aVar);
                }
                return i11;
            case 22:
            case C16177c9.f47434K /* 29 */:
            case 39:
            case 43:
                if (i15 == 2) {
                    return AbstractC11870e.m42422x(bArr, i11, dVar, aVar);
                }
                if (i15 == 0) {
                    return AbstractC11870e.m42395I(i13, bArr, i11, i12, dVar, aVar);
                }
                return i11;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i15 == 2) {
                    return AbstractC11870e.m42418t(bArr, i11, dVar, aVar);
                }
                if (i15 == 1) {
                    return AbstractC11870e.m42408j(i13, bArr, i11, i12, dVar, aVar);
                }
                return i11;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i15 == 2) {
                    return AbstractC11870e.m42417s(bArr, i11, dVar, aVar);
                }
                if (i15 == 5) {
                    return AbstractC11870e.m42406h(i13, bArr, i11, i12, dVar, aVar);
                }
                return i11;
            case 25:
            case C16177c9.f47438O /* 42 */:
                if (i15 == 2) {
                    return AbstractC11870e.m42415q(bArr, i11, dVar, aVar);
                }
                if (i15 == 0) {
                    return AbstractC11870e.m42399a(i13, bArr, i11, i12, dVar, aVar);
                }
                return i11;
            case 26:
                if (i15 == 2) {
                    return (j11 & 536870912) == 0 ? AbstractC11870e.m42389C(i13, bArr, i11, i12, dVar, aVar) : AbstractC11870e.m42390D(i13, bArr, i11, i12, dVar, aVar);
                }
                return i11;
            case C16177c9.f47433J /* 27 */:
                if (i15 == 2) {
                    return AbstractC11870e.m42414p(m42774u(i16), i13, bArr, i11, i12, dVar, aVar);
                }
                return i11;
            case 28:
                if (i15 == 2) {
                    return AbstractC11870e.m42401c(i13, bArr, i11, i12, dVar, aVar);
                }
                return i11;
            case C23082f.HIGH_LIMITED_APP_NUM /* 30 */:
            case 44:
                if (i15 != 2) {
                    if (i15 == 0) {
                        iM42395I = AbstractC11870e.m42395I(i13, bArr, i11, i12, dVar, aVar);
                    }
                    return i11;
                }
                iM42395I = AbstractC11870e.m42422x(bArr, i11, dVar, aVar);
                GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
                C11869d1 c11869d1 = generatedMessageLite.unknownFields;
                if (c11869d1 == C11869d1.m42370c()) {
                    c11869d1 = null;
                }
                C11869d1 c11869d12 = (C11869d1) AbstractC11916z0.m42905z(i14, dVar, m42770s(i16), c11869d1, this.f35985o);
                if (c11869d12 != null) {
                    generatedMessageLite.unknownFields = c11869d12;
                }
                return iM42395I;
            case 33:
            case 47:
                if (i15 == 2) {
                    return AbstractC11870e.m42420v(bArr, i11, dVar, aVar);
                }
                if (i15 == 0) {
                    return AbstractC11870e.m42424z(i13, bArr, i11, i12, dVar, aVar);
                }
                return i11;
            case 34:
            case 48:
                if (i15 == 2) {
                    return AbstractC11870e.m42421w(bArr, i11, dVar, aVar);
                }
                if (i15 == 0) {
                    return AbstractC11870e.m42387A(i13, bArr, i11, i12, dVar, aVar);
                }
                return i11;
            case 49:
                if (i15 == 3) {
                    return AbstractC11870e.m42412n(m42774u(i16), i13, bArr, i11, i12, dVar, aVar);
                }
                return i11;
            default:
                return i11;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11912x0
    /* renamed from: f */
    public int mo42749f(Object obj) {
        int i11;
        int iM42837f;
        int length = this.f35971a.length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int iM42769r0 = m42769r0(i13);
            int iM42738T = m42738T(i13);
            long jM42714U = m42714U(iM42769r0);
            int iHashCode = 37;
            switch (m42723q0(iM42769r0)) {
                case 0:
                    i11 = i12 * 53;
                    iM42837f = AbstractC11909w.m42837f(Double.doubleToLongBits(AbstractC11878g1.m42472A(obj, jM42714U)));
                    i12 = i11 + iM42837f;
                    break;
                case 1:
                    i11 = i12 * 53;
                    iM42837f = Float.floatToIntBits(AbstractC11878g1.m42473B(obj, jM42714U));
                    i12 = i11 + iM42837f;
                    break;
                case 2:
                    i11 = i12 * 53;
                    iM42837f = AbstractC11909w.m42837f(AbstractC11878g1.m42476E(obj, jM42714U));
                    i12 = i11 + iM42837f;
                    break;
                case 3:
                    i11 = i12 * 53;
                    iM42837f = AbstractC11909w.m42837f(AbstractC11878g1.m42476E(obj, jM42714U));
                    i12 = i11 + iM42837f;
                    break;
                case 4:
                    i11 = i12 * 53;
                    iM42837f = AbstractC11878g1.m42474C(obj, jM42714U);
                    i12 = i11 + iM42837f;
                    break;
                case 5:
                    i11 = i12 * 53;
                    iM42837f = AbstractC11909w.m42837f(AbstractC11878g1.m42476E(obj, jM42714U));
                    i12 = i11 + iM42837f;
                    break;
                case 6:
                    i11 = i12 * 53;
                    iM42837f = AbstractC11878g1.m42474C(obj, jM42714U);
                    i12 = i11 + iM42837f;
                    break;
                case 7:
                    i11 = i12 * 53;
                    iM42837f = AbstractC11909w.m42834c(AbstractC11878g1.m42516t(obj, jM42714U));
                    i12 = i11 + iM42837f;
                    break;
                case 8:
                    i11 = i12 * 53;
                    iM42837f = ((String) AbstractC11878g1.m42478G(obj, jM42714U)).hashCode();
                    i12 = i11 + iM42837f;
                    break;
                case 9:
                    Object objM42478G = AbstractC11878g1.m42478G(obj, jM42714U);
                    if (objM42478G != null) {
                        iHashCode = objM42478G.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode;
                    break;
                case 10:
                    i11 = i12 * 53;
                    iM42837f = AbstractC11878g1.m42478G(obj, jM42714U).hashCode();
                    i12 = i11 + iM42837f;
                    break;
                case 11:
                    i11 = i12 * 53;
                    iM42837f = AbstractC11878g1.m42474C(obj, jM42714U);
                    i12 = i11 + iM42837f;
                    break;
                case 12:
                    i11 = i12 * 53;
                    iM42837f = AbstractC11878g1.m42474C(obj, jM42714U);
                    i12 = i11 + iM42837f;
                    break;
                case 13:
                    i11 = i12 * 53;
                    iM42837f = AbstractC11878g1.m42474C(obj, jM42714U);
                    i12 = i11 + iM42837f;
                    break;
                case 14:
                    i11 = i12 * 53;
                    iM42837f = AbstractC11909w.m42837f(AbstractC11878g1.m42476E(obj, jM42714U));
                    i12 = i11 + iM42837f;
                    break;
                case 15:
                    i11 = i12 * 53;
                    iM42837f = AbstractC11878g1.m42474C(obj, jM42714U);
                    i12 = i11 + iM42837f;
                    break;
                case 16:
                    i11 = i12 * 53;
                    iM42837f = AbstractC11909w.m42837f(AbstractC11878g1.m42476E(obj, jM42714U));
                    i12 = i11 + iM42837f;
                    break;
                case 17:
                    Object objM42478G2 = AbstractC11878g1.m42478G(obj, jM42714U);
                    if (objM42478G2 != null) {
                        iHashCode = objM42478G2.hashCode();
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
                    iM42837f = AbstractC11878g1.m42478G(obj, jM42714U).hashCode();
                    i12 = i11 + iM42837f;
                    break;
                case C23082f.MEDIUM_LIMITED_APP_NUM /* 50 */:
                    i11 = i12 * 53;
                    iM42837f = AbstractC11878g1.m42478G(obj, jM42714U).hashCode();
                    i12 = i11 + iM42837f;
                    break;
                case 51:
                    if (m42732H(obj, iM42738T, i13)) {
                        i11 = i12 * 53;
                        iM42837f = AbstractC11909w.m42837f(Double.doubleToLongBits(m42716W(obj, jM42714U)));
                        i12 = i11 + iM42837f;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (m42732H(obj, iM42738T, i13)) {
                        i11 = i12 * 53;
                        iM42837f = Float.floatToIntBits(m42717X(obj, jM42714U));
                        i12 = i11 + iM42837f;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (m42732H(obj, iM42738T, i13)) {
                        i11 = i12 * 53;
                        iM42837f = AbstractC11909w.m42837f(m42719Z(obj, jM42714U));
                        i12 = i11 + iM42837f;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (m42732H(obj, iM42738T, i13)) {
                        i11 = i12 * 53;
                        iM42837f = AbstractC11909w.m42837f(m42719Z(obj, jM42714U));
                        i12 = i11 + iM42837f;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (m42732H(obj, iM42738T, i13)) {
                        i11 = i12 * 53;
                        iM42837f = m42718Y(obj, jM42714U);
                        i12 = i11 + iM42837f;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (m42732H(obj, iM42738T, i13)) {
                        i11 = i12 * 53;
                        iM42837f = AbstractC11909w.m42837f(m42719Z(obj, jM42714U));
                        i12 = i11 + iM42837f;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (m42732H(obj, iM42738T, i13)) {
                        i11 = i12 * 53;
                        iM42837f = m42718Y(obj, jM42714U);
                        i12 = i11 + iM42837f;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (m42732H(obj, iM42738T, i13)) {
                        i11 = i12 * 53;
                        iM42837f = AbstractC11909w.m42834c(m42715V(obj, jM42714U));
                        i12 = i11 + iM42837f;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (m42732H(obj, iM42738T, i13)) {
                        i11 = i12 * 53;
                        iM42837f = ((String) AbstractC11878g1.m42478G(obj, jM42714U)).hashCode();
                        i12 = i11 + iM42837f;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (m42732H(obj, iM42738T, i13)) {
                        i11 = i12 * 53;
                        iM42837f = AbstractC11878g1.m42478G(obj, jM42714U).hashCode();
                        i12 = i11 + iM42837f;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (m42732H(obj, iM42738T, i13)) {
                        i11 = i12 * 53;
                        iM42837f = AbstractC11878g1.m42478G(obj, jM42714U).hashCode();
                        i12 = i11 + iM42837f;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (m42732H(obj, iM42738T, i13)) {
                        i11 = i12 * 53;
                        iM42837f = m42718Y(obj, jM42714U);
                        i12 = i11 + iM42837f;
                        break;
                    } else {
                        break;
                    }
                case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
                    if (m42732H(obj, iM42738T, i13)) {
                        i11 = i12 * 53;
                        iM42837f = m42718Y(obj, jM42714U);
                        i12 = i11 + iM42837f;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (m42732H(obj, iM42738T, i13)) {
                        i11 = i12 * 53;
                        iM42837f = m42718Y(obj, jM42714U);
                        i12 = i11 + iM42837f;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (m42732H(obj, iM42738T, i13)) {
                        i11 = i12 * 53;
                        iM42837f = AbstractC11909w.m42837f(m42719Z(obj, jM42714U));
                        i12 = i11 + iM42837f;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (m42732H(obj, iM42738T, i13)) {
                        i11 = i12 * 53;
                        iM42837f = m42718Y(obj, jM42714U);
                        i12 = i11 + iM42837f;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (m42732H(obj, iM42738T, i13)) {
                        i11 = i12 * 53;
                        iM42837f = AbstractC11909w.m42837f(m42719Z(obj, jM42714U));
                        i12 = i11 + iM42837f;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (m42732H(obj, iM42738T, i13)) {
                        i11 = i12 * 53;
                        iM42837f = AbstractC11878g1.m42478G(obj, jM42714U).hashCode();
                        i12 = i11 + iM42837f;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int iHashCode2 = (i12 * 53) + this.f35985o.mo42351g(obj).hashCode();
        return this.f35976f ? (iHashCode2 * 53) + this.f35986p.mo42795c(obj).hashCode() : iHashCode2;
    }

    /* renamed from: f0 */
    public final int m42750f0(int i11) {
        if (i11 < this.f35973c || i11 > this.f35974d) {
            return -1;
        }
        return m42767p0(i11, 0);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11912x0
    /* renamed from: g */
    public boolean mo42751g(Object obj, Object obj2) {
        int length = this.f35971a.length;
        for (int i11 = 0; i11 < length; i11 += 3) {
            if (!m42764o(obj, obj2, i11)) {
                return false;
            }
        }
        if (!this.f35985o.mo42351g(obj).equals(this.f35985o.mo42351g(obj2))) {
            return false;
        }
        if (this.f35976f) {
            return this.f35986p.mo42795c(obj).equals(this.f35986p.mo42795c(obj2));
        }
        return true;
    }

    /* renamed from: g0 */
    public final int m42752g0(int i11, int i12) {
        if (i11 < this.f35973c || i11 > this.f35974d) {
            return -1;
        }
        return m42767p0(i11, i12);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11912x0
    /* renamed from: h */
    public void mo42753h(Object obj, byte[] bArr, int i11, int i12, AbstractC11870e.a aVar) throws InvalidProtocolBufferException {
        if (this.f35978h) {
            m42746d0(obj, bArr, i11, i12, aVar);
        } else {
            m42744c0(obj, bArr, i11, i12, 0, aVar);
        }
    }

    /* renamed from: h0 */
    public final int m42754h0(int i11) {
        return this.f35971a[i11 + 2];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11912x0
    /* renamed from: i */
    public void mo42755i(Object obj, InterfaceC11910w0 interfaceC11910w0, C11893o c11893o) throws Throwable {
        c11893o.getClass();
        m42733L(this.f35985o, this.f35986p, obj, interfaceC11910w0, c11893o);
    }

    /* renamed from: i0 */
    public final void m42756i0(Object obj, long j11, InterfaceC11910w0 interfaceC11910w0, InterfaceC11912x0 interfaceC11912x0, C11893o c11893o) {
        interfaceC11910w0.mo42669N(this.f35984n.mo42325e(obj, j11), interfaceC11912x0, c11893o);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11912x0
    /* renamed from: j */
    public void mo42757j(Object obj, Writer writer) {
        if (writer.mo42304t() == Writer.FieldOrder.DESCENDING) {
            m42775u0(obj, writer);
        } else if (this.f35978h) {
            m42773t0(obj, writer);
        } else {
            m42771s0(obj, writer);
        }
    }

    /* renamed from: j0 */
    public final void m42758j0(Object obj, int i11, InterfaceC11910w0 interfaceC11910w0, InterfaceC11912x0 interfaceC11912x0, C11893o c11893o) {
        interfaceC11910w0.mo42667L(this.f35984n.mo42325e(obj, m42714U(i11)), interfaceC11912x0, c11893o);
    }

    /* renamed from: k */
    public final boolean m42759k(Object obj, Object obj2, int i11) {
        return m42727B(obj, i11) == m42727B(obj2, i11);
    }

    /* renamed from: k0 */
    public final void m42760k0(Object obj, int i11, InterfaceC11910w0 interfaceC11910w0) {
        if (m42706A(i11)) {
            AbstractC11878g1.m42494W(obj, m42714U(i11), interfaceC11910w0.mo42664I());
        } else if (this.f35977g) {
            AbstractC11878g1.m42494W(obj, m42714U(i11), interfaceC11910w0.mo42696z());
        } else {
            AbstractC11878g1.m42494W(obj, m42714U(i11), interfaceC11910w0.mo42685o());
        }
    }

    /* renamed from: l0 */
    public final void m42761l0(Object obj, int i11, InterfaceC11910w0 interfaceC11910w0) {
        if (m42706A(i11)) {
            interfaceC11910w0.mo42684n(this.f35984n.mo42325e(obj, m42714U(i11)));
        } else {
            interfaceC11910w0.mo42657B(this.f35984n.mo42325e(obj, m42714U(i11)));
        }
    }

    /* renamed from: m */
    public final int m42762m(byte[] bArr, int i11, int i12, AbstractC11868d0.a aVar, Map map, AbstractC11870e.a aVar2) throws InvalidProtocolBufferException {
        int iM42394H = AbstractC11870e.m42394H(bArr, i11, aVar2);
        int i13 = aVar2.f35876a;
        if (i13 < 0 || i13 > i12 - iM42394H) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        throw null;
    }

    /* renamed from: n0 */
    public final void m42763n0(Object obj, int i11) {
        int iM42754h0 = m42754h0(i11);
        long j11 = 1048575 & iM42754h0;
        if (j11 == 1048575) {
            return;
        }
        AbstractC11878g1.m42492U(obj, j11, (1 << (iM42754h0 >>> 20)) | AbstractC11878g1.m42474C(obj, j11));
    }

    /* renamed from: o */
    public final boolean m42764o(Object obj, Object obj2, int i11) {
        int iM42769r0 = m42769r0(i11);
        long jM42714U = m42714U(iM42769r0);
        switch (m42723q0(iM42769r0)) {
            case 0:
                if (!m42759k(obj, obj2, i11) || Double.doubleToLongBits(AbstractC11878g1.m42472A(obj, jM42714U)) != Double.doubleToLongBits(AbstractC11878g1.m42472A(obj2, jM42714U))) {
                }
                break;
            case 1:
                if (!m42759k(obj, obj2, i11) || Float.floatToIntBits(AbstractC11878g1.m42473B(obj, jM42714U)) != Float.floatToIntBits(AbstractC11878g1.m42473B(obj2, jM42714U))) {
                }
                break;
            case 2:
                if (!m42759k(obj, obj2, i11) || AbstractC11878g1.m42476E(obj, jM42714U) != AbstractC11878g1.m42476E(obj2, jM42714U)) {
                }
                break;
            case 3:
                if (!m42759k(obj, obj2, i11) || AbstractC11878g1.m42476E(obj, jM42714U) != AbstractC11878g1.m42476E(obj2, jM42714U)) {
                }
                break;
            case 4:
                if (!m42759k(obj, obj2, i11) || AbstractC11878g1.m42474C(obj, jM42714U) != AbstractC11878g1.m42474C(obj2, jM42714U)) {
                }
                break;
            case 5:
                if (!m42759k(obj, obj2, i11) || AbstractC11878g1.m42476E(obj, jM42714U) != AbstractC11878g1.m42476E(obj2, jM42714U)) {
                }
                break;
            case 6:
                if (!m42759k(obj, obj2, i11) || AbstractC11878g1.m42474C(obj, jM42714U) != AbstractC11878g1.m42474C(obj2, jM42714U)) {
                }
                break;
            case 7:
                if (!m42759k(obj, obj2, i11) || AbstractC11878g1.m42516t(obj, jM42714U) != AbstractC11878g1.m42516t(obj2, jM42714U)) {
                }
                break;
            case 8:
                if (!m42759k(obj, obj2, i11) || !AbstractC11916z0.m42859J(AbstractC11878g1.m42478G(obj, jM42714U), AbstractC11878g1.m42478G(obj2, jM42714U))) {
                }
                break;
            case 9:
                if (!m42759k(obj, obj2, i11) || !AbstractC11916z0.m42859J(AbstractC11878g1.m42478G(obj, jM42714U), AbstractC11878g1.m42478G(obj2, jM42714U))) {
                }
                break;
            case 10:
                if (!m42759k(obj, obj2, i11) || !AbstractC11916z0.m42859J(AbstractC11878g1.m42478G(obj, jM42714U), AbstractC11878g1.m42478G(obj2, jM42714U))) {
                }
                break;
            case 11:
                if (!m42759k(obj, obj2, i11) || AbstractC11878g1.m42474C(obj, jM42714U) != AbstractC11878g1.m42474C(obj2, jM42714U)) {
                }
                break;
            case 12:
                if (!m42759k(obj, obj2, i11) || AbstractC11878g1.m42474C(obj, jM42714U) != AbstractC11878g1.m42474C(obj2, jM42714U)) {
                }
                break;
            case 13:
                if (!m42759k(obj, obj2, i11) || AbstractC11878g1.m42474C(obj, jM42714U) != AbstractC11878g1.m42474C(obj2, jM42714U)) {
                }
                break;
            case 14:
                if (!m42759k(obj, obj2, i11) || AbstractC11878g1.m42476E(obj, jM42714U) != AbstractC11878g1.m42476E(obj2, jM42714U)) {
                }
                break;
            case 15:
                if (!m42759k(obj, obj2, i11) || AbstractC11878g1.m42474C(obj, jM42714U) != AbstractC11878g1.m42474C(obj2, jM42714U)) {
                }
                break;
            case 16:
                if (!m42759k(obj, obj2, i11) || AbstractC11878g1.m42476E(obj, jM42714U) != AbstractC11878g1.m42476E(obj2, jM42714U)) {
                }
                break;
            case 17:
                if (!m42759k(obj, obj2, i11) || !AbstractC11916z0.m42859J(AbstractC11878g1.m42478G(obj, jM42714U), AbstractC11878g1.m42478G(obj2, jM42714U))) {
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
                if (!m42731G(obj, obj2, i11) || !AbstractC11916z0.m42859J(AbstractC11878g1.m42478G(obj, jM42714U), AbstractC11878g1.m42478G(obj2, jM42714U))) {
                }
                break;
        }
        return true;
    }

    /* renamed from: o0 */
    public final void m42765o0(Object obj, int i11, int i12) {
        AbstractC11878g1.m42492U(obj, m42754h0(i12) & 1048575, i11);
    }

    /* renamed from: p */
    public final Object m42766p(Object obj, int i11, Object obj2, AbstractC11866c1 abstractC11866c1) {
        AbstractC11909w.c cVarM42770s;
        int iM42738T = m42738T(i11);
        Object objM42478G = AbstractC11878g1.m42478G(obj, m42714U(m42769r0(i11)));
        return (objM42478G == null || (cVarM42770s = m42770s(i11)) == null) ? obj2 : m42768q(i11, iM42738T, this.f35987q.mo42427c(objM42478G), cVarM42770s, obj2, abstractC11866c1);
    }

    /* renamed from: p0 */
    public final int m42767p0(int i11, int i12) {
        int length = (this.f35971a.length / 3) - 1;
        while (i12 <= length) {
            int i13 = (length + i12) >>> 1;
            int i14 = i13 * 3;
            int iM42738T = m42738T(i14);
            if (i11 == iM42738T) {
                return i14;
            }
            if (i11 < iM42738T) {
                length = i13 - 1;
            } else {
                i12 = i13 + 1;
            }
        }
        return -1;
    }

    /* renamed from: q */
    public final Object m42768q(int i11, int i12, Map map, AbstractC11909w.c cVar, Object obj, AbstractC11866c1 abstractC11866c1) {
        this.f35987q.mo42426b(m42772t(i11));
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!cVar.mo41999a(((Integer) entry.getValue()).intValue())) {
                if (obj == null) {
                    obj = abstractC11866c1.mo42358n();
                }
                ByteString.C11824g c11824gNewCodedBuilder = ByteString.newCodedBuilder(AbstractC11868d0.m42368a(null, entry.getKey(), entry.getValue()));
                try {
                    AbstractC11868d0.m42369b(c11824gNewCodedBuilder.m42056b(), null, entry.getKey(), entry.getValue());
                    abstractC11866c1.mo42348d(obj, i12, c11824gNewCodedBuilder.m42055a());
                    it.remove();
                } catch (IOException e11) {
                    throw new RuntimeException(e11);
                }
            }
        }
        return obj;
    }

    /* renamed from: r0 */
    public final int m42769r0(int i11) {
        return this.f35971a[i11 + 1];
    }

    /* renamed from: s */
    public final AbstractC11909w.c m42770s(int i11) {
        return (AbstractC11909w.c) this.f35972b[((i11 / 3) * 2) + 1];
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /* renamed from: s0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m42771s0(java.lang.Object r19, com.google.crypto.tink.shaded.protobuf.Writer r20) {
        /*
            Method dump skipped, instructions count: 1336
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.C11890m0.m42771s0(java.lang.Object, com.google.crypto.tink.shaded.protobuf.Writer):void");
    }

    /* renamed from: t */
    public final Object m42772t(int i11) {
        return this.f35972b[(i11 / 3) * 2];
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /* renamed from: t0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m42773t0(java.lang.Object r13, com.google.crypto.tink.shaded.protobuf.Writer r14) {
        /*
            Method dump skipped, instructions count: 1584
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.C11890m0.m42773t0(java.lang.Object, com.google.crypto.tink.shaded.protobuf.Writer):void");
    }

    /* renamed from: u */
    public final InterfaceC11912x0 m42774u(int i11) {
        int i12 = (i11 / 3) * 2;
        InterfaceC11912x0 interfaceC11912x0 = (InterfaceC11912x0) this.f35972b[i12];
        if (interfaceC11912x0 != null) {
            return interfaceC11912x0;
        }
        InterfaceC11912x0 interfaceC11912x0M42820c = C11904t0.m42818a().m42820c((Class) this.f35972b[i12 + 1]);
        this.f35972b[i12] = interfaceC11912x0M42820c;
        return interfaceC11912x0M42820c;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /* renamed from: u0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m42775u0(java.lang.Object r11, com.google.crypto.tink.shaded.protobuf.Writer r12) {
        /*
            Method dump skipped, instructions count: 1586
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.C11890m0.m42775u0(java.lang.Object, com.google.crypto.tink.shaded.protobuf.Writer):void");
    }

    /* renamed from: v0 */
    public final void m42776v0(Writer writer, int i11, Object obj, int i12) {
        if (obj != null) {
            this.f35987q.mo42426b(m42772t(i12));
            writer.mo42279J(i11, null, this.f35987q.mo42429e(obj));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: w */
    public final int m42777w(Object obj) {
        int i11;
        int i12;
        int iM42085i;
        int iM42081e;
        int iM42888i;
        int iM42071M;
        int iM42073O;
        Unsafe unsafe = f35970s;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        int i16 = 1048575;
        int i17 = 0;
        while (i14 < this.f35971a.length) {
            int iM42769r0 = m42769r0(i14);
            int iM42738T = m42738T(i14);
            int iM42723q0 = m42723q0(iM42769r0);
            if (iM42723q0 <= 17) {
                i11 = this.f35971a[i14 + 2];
                int i18 = i11 & i13;
                i12 = 1 << (i11 >>> 20);
                if (i18 != i16) {
                    i17 = unsafe.getInt(obj, i18);
                    i16 = i18;
                }
            } else {
                i11 = (!this.f35979i || iM42723q0 < FieldType.DOUBLE_LIST_PACKED.m42152id() || iM42723q0 > FieldType.SINT64_LIST_PACKED.m42152id()) ? 0 : this.f35971a[i14 + 2] & i13;
                i12 = 0;
            }
            long jM42714U = m42714U(iM42769r0);
            switch (iM42723q0) {
                case 0:
                    if ((i17 & i12) == 0) {
                        break;
                    } else {
                        iM42085i = CodedOutputStream.m42085i(iM42738T, 0.0d);
                        i15 += iM42085i;
                        break;
                    }
                case 1:
                    if ((i17 & i12) == 0) {
                        break;
                    } else {
                        iM42085i = CodedOutputStream.m42093q(iM42738T, 0.0f);
                        i15 += iM42085i;
                        break;
                    }
                case 2:
                    if ((i17 & i12) == 0) {
                        break;
                    } else {
                        iM42085i = CodedOutputStream.m42099w(iM42738T, unsafe.getLong(obj, jM42714U));
                        i15 += iM42085i;
                        break;
                    }
                case 3:
                    if ((i17 & i12) == 0) {
                        break;
                    } else {
                        iM42085i = CodedOutputStream.m42074P(iM42738T, unsafe.getLong(obj, jM42714U));
                        i15 += iM42085i;
                        break;
                    }
                case 4:
                    if ((i17 & i12) == 0) {
                        break;
                    } else {
                        iM42085i = CodedOutputStream.m42097u(iM42738T, unsafe.getInt(obj, jM42714U));
                        i15 += iM42085i;
                        break;
                    }
                case 5:
                    if ((i17 & i12) == 0) {
                        break;
                    } else {
                        iM42085i = CodedOutputStream.m42091o(iM42738T, 0L);
                        i15 += iM42085i;
                        break;
                    }
                case 6:
                    if ((i17 & i12) != 0) {
                        iM42085i = CodedOutputStream.m42089m(iM42738T, 0);
                        i15 += iM42085i;
                        break;
                    }
                    break;
                case 7:
                    if ((i17 & i12) != 0) {
                        iM42081e = CodedOutputStream.m42081e(iM42738T, true);
                        i15 += iM42081e;
                    }
                    break;
                case 8:
                    if ((i17 & i12) != 0) {
                        Object object = unsafe.getObject(obj, jM42714U);
                        iM42081e = object instanceof ByteString ? CodedOutputStream.m42083g(iM42738T, (ByteString) object) : CodedOutputStream.m42069K(iM42738T, (String) object);
                        i15 += iM42081e;
                    }
                    break;
                case 9:
                    if ((i17 & i12) != 0) {
                        iM42081e = AbstractC11916z0.m42894o(iM42738T, unsafe.getObject(obj, jM42714U), m42774u(i14));
                        i15 += iM42081e;
                    }
                    break;
                case 10:
                    if ((i17 & i12) != 0) {
                        iM42081e = CodedOutputStream.m42083g(iM42738T, (ByteString) unsafe.getObject(obj, jM42714U));
                        i15 += iM42081e;
                    }
                    break;
                case 11:
                    if ((i17 & i12) != 0) {
                        iM42081e = CodedOutputStream.m42072N(iM42738T, unsafe.getInt(obj, jM42714U));
                        i15 += iM42081e;
                    }
                    break;
                case 12:
                    if ((i17 & i12) != 0) {
                        iM42081e = CodedOutputStream.m42087k(iM42738T, unsafe.getInt(obj, jM42714U));
                        i15 += iM42081e;
                    }
                    break;
                case 13:
                    if ((i17 & i12) != 0) {
                        iM42081e = CodedOutputStream.m42061C(iM42738T, 0);
                        i15 += iM42081e;
                    }
                    break;
                case 14:
                    if ((i17 & i12) != 0) {
                        iM42081e = CodedOutputStream.m42063E(iM42738T, 0L);
                        i15 += iM42081e;
                    }
                    break;
                case 15:
                    if ((i17 & i12) != 0) {
                        iM42081e = CodedOutputStream.m42065G(iM42738T, unsafe.getInt(obj, jM42714U));
                        i15 += iM42081e;
                    }
                    break;
                case 16:
                    if ((i17 & i12) != 0) {
                        iM42081e = CodedOutputStream.m42067I(iM42738T, unsafe.getLong(obj, jM42714U));
                        i15 += iM42081e;
                    }
                    break;
                case 17:
                    if ((i17 & i12) != 0) {
                        iM42081e = CodedOutputStream.m42095s(iM42738T, (InterfaceC11884j0) unsafe.getObject(obj, jM42714U), m42774u(i14));
                        i15 += iM42081e;
                    }
                    break;
                case 18:
                    iM42081e = AbstractC11916z0.m42887h(iM42738T, (List) unsafe.getObject(obj, jM42714U), false);
                    i15 += iM42081e;
                    break;
                case 19:
                    iM42081e = AbstractC11916z0.m42885f(iM42738T, (List) unsafe.getObject(obj, jM42714U), false);
                    i15 += iM42081e;
                    break;
                case 20:
                    iM42081e = AbstractC11916z0.m42892m(iM42738T, (List) unsafe.getObject(obj, jM42714U), false);
                    i15 += iM42081e;
                    break;
                case 21:
                    iM42081e = AbstractC11916z0.m42903x(iM42738T, (List) unsafe.getObject(obj, jM42714U), false);
                    i15 += iM42081e;
                    break;
                case 22:
                    iM42081e = AbstractC11916z0.m42890k(iM42738T, (List) unsafe.getObject(obj, jM42714U), false);
                    i15 += iM42081e;
                    break;
                case 23:
                    iM42081e = AbstractC11916z0.m42887h(iM42738T, (List) unsafe.getObject(obj, jM42714U), false);
                    i15 += iM42081e;
                    break;
                case 24:
                    iM42081e = AbstractC11916z0.m42885f(iM42738T, (List) unsafe.getObject(obj, jM42714U), false);
                    i15 += iM42081e;
                    break;
                case 25:
                    iM42081e = AbstractC11916z0.m42876a(iM42738T, (List) unsafe.getObject(obj, jM42714U), false);
                    i15 += iM42081e;
                    break;
                case 26:
                    iM42081e = AbstractC11916z0.m42900u(iM42738T, (List) unsafe.getObject(obj, jM42714U));
                    i15 += iM42081e;
                    break;
                case C16177c9.f47433J /* 27 */:
                    iM42081e = AbstractC11916z0.m42895p(iM42738T, (List) unsafe.getObject(obj, jM42714U), m42774u(i14));
                    i15 += iM42081e;
                    break;
                case 28:
                    iM42081e = AbstractC11916z0.m42880c(iM42738T, (List) unsafe.getObject(obj, jM42714U));
                    i15 += iM42081e;
                    break;
                case C16177c9.f47434K /* 29 */:
                    iM42081e = AbstractC11916z0.m42901v(iM42738T, (List) unsafe.getObject(obj, jM42714U), false);
                    i15 += iM42081e;
                    break;
                case C23082f.HIGH_LIMITED_APP_NUM /* 30 */:
                    iM42081e = AbstractC11916z0.m42882d(iM42738T, (List) unsafe.getObject(obj, jM42714U), false);
                    i15 += iM42081e;
                    break;
                case 31:
                    iM42081e = AbstractC11916z0.m42885f(iM42738T, (List) unsafe.getObject(obj, jM42714U), false);
                    i15 += iM42081e;
                    break;
                case 32:
                    iM42081e = AbstractC11916z0.m42887h(iM42738T, (List) unsafe.getObject(obj, jM42714U), false);
                    i15 += iM42081e;
                    break;
                case 33:
                    iM42081e = AbstractC11916z0.m42896q(iM42738T, (List) unsafe.getObject(obj, jM42714U), false);
                    i15 += iM42081e;
                    break;
                case 34:
                    iM42081e = AbstractC11916z0.m42898s(iM42738T, (List) unsafe.getObject(obj, jM42714U), false);
                    i15 += iM42081e;
                    break;
                case C16177c9.f47435L /* 35 */:
                    iM42888i = AbstractC11916z0.m42888i((List) unsafe.getObject(obj, jM42714U));
                    if (iM42888i > 0) {
                        if (this.f35979i) {
                            unsafe.putInt(obj, i11, iM42888i);
                        }
                        iM42071M = CodedOutputStream.m42071M(iM42738T);
                        iM42073O = CodedOutputStream.m42073O(iM42888i);
                        i15 += iM42071M + iM42073O + iM42888i;
                    }
                    break;
                case 36:
                    iM42888i = AbstractC11916z0.m42886g((List) unsafe.getObject(obj, jM42714U));
                    if (iM42888i > 0) {
                        if (this.f35979i) {
                            unsafe.putInt(obj, i11, iM42888i);
                        }
                        iM42071M = CodedOutputStream.m42071M(iM42738T);
                        iM42073O = CodedOutputStream.m42073O(iM42888i);
                        i15 += iM42071M + iM42073O + iM42888i;
                    }
                    break;
                case 37:
                    iM42888i = AbstractC11916z0.m42893n((List) unsafe.getObject(obj, jM42714U));
                    if (iM42888i > 0) {
                        if (this.f35979i) {
                            unsafe.putInt(obj, i11, iM42888i);
                        }
                        iM42071M = CodedOutputStream.m42071M(iM42738T);
                        iM42073O = CodedOutputStream.m42073O(iM42888i);
                        i15 += iM42071M + iM42073O + iM42888i;
                    }
                    break;
                case C16177c9.f47436M /* 38 */:
                    iM42888i = AbstractC11916z0.m42904y((List) unsafe.getObject(obj, jM42714U));
                    if (iM42888i > 0) {
                        if (this.f35979i) {
                            unsafe.putInt(obj, i11, iM42888i);
                        }
                        iM42071M = CodedOutputStream.m42071M(iM42738T);
                        iM42073O = CodedOutputStream.m42073O(iM42888i);
                        i15 += iM42071M + iM42073O + iM42888i;
                    }
                    break;
                case 39:
                    iM42888i = AbstractC11916z0.m42891l((List) unsafe.getObject(obj, jM42714U));
                    if (iM42888i > 0) {
                        if (this.f35979i) {
                            unsafe.putInt(obj, i11, iM42888i);
                        }
                        iM42071M = CodedOutputStream.m42071M(iM42738T);
                        iM42073O = CodedOutputStream.m42073O(iM42888i);
                        i15 += iM42071M + iM42073O + iM42888i;
                    }
                    break;
                case 40:
                    iM42888i = AbstractC11916z0.m42888i((List) unsafe.getObject(obj, jM42714U));
                    if (iM42888i > 0) {
                        if (this.f35979i) {
                            unsafe.putInt(obj, i11, iM42888i);
                        }
                        iM42071M = CodedOutputStream.m42071M(iM42738T);
                        iM42073O = CodedOutputStream.m42073O(iM42888i);
                        i15 += iM42071M + iM42073O + iM42888i;
                    }
                    break;
                case 41:
                    iM42888i = AbstractC11916z0.m42886g((List) unsafe.getObject(obj, jM42714U));
                    if (iM42888i > 0) {
                        if (this.f35979i) {
                            unsafe.putInt(obj, i11, iM42888i);
                        }
                        iM42071M = CodedOutputStream.m42071M(iM42738T);
                        iM42073O = CodedOutputStream.m42073O(iM42888i);
                        i15 += iM42071M + iM42073O + iM42888i;
                    }
                    break;
                case C16177c9.f47438O /* 42 */:
                    iM42888i = AbstractC11916z0.m42878b((List) unsafe.getObject(obj, jM42714U));
                    if (iM42888i > 0) {
                        if (this.f35979i) {
                            unsafe.putInt(obj, i11, iM42888i);
                        }
                        iM42071M = CodedOutputStream.m42071M(iM42738T);
                        iM42073O = CodedOutputStream.m42073O(iM42888i);
                        i15 += iM42071M + iM42073O + iM42888i;
                    }
                    break;
                case 43:
                    iM42888i = AbstractC11916z0.m42902w((List) unsafe.getObject(obj, jM42714U));
                    if (iM42888i > 0) {
                        if (this.f35979i) {
                            unsafe.putInt(obj, i11, iM42888i);
                        }
                        iM42071M = CodedOutputStream.m42071M(iM42738T);
                        iM42073O = CodedOutputStream.m42073O(iM42888i);
                        i15 += iM42071M + iM42073O + iM42888i;
                    }
                    break;
                case 44:
                    iM42888i = AbstractC11916z0.m42884e((List) unsafe.getObject(obj, jM42714U));
                    if (iM42888i > 0) {
                        if (this.f35979i) {
                            unsafe.putInt(obj, i11, iM42888i);
                        }
                        iM42071M = CodedOutputStream.m42071M(iM42738T);
                        iM42073O = CodedOutputStream.m42073O(iM42888i);
                        i15 += iM42071M + iM42073O + iM42888i;
                    }
                    break;
                case 45:
                    iM42888i = AbstractC11916z0.m42886g((List) unsafe.getObject(obj, jM42714U));
                    if (iM42888i > 0) {
                        if (this.f35979i) {
                            unsafe.putInt(obj, i11, iM42888i);
                        }
                        iM42071M = CodedOutputStream.m42071M(iM42738T);
                        iM42073O = CodedOutputStream.m42073O(iM42888i);
                        i15 += iM42071M + iM42073O + iM42888i;
                    }
                    break;
                case 46:
                    iM42888i = AbstractC11916z0.m42888i((List) unsafe.getObject(obj, jM42714U));
                    if (iM42888i > 0) {
                        if (this.f35979i) {
                            unsafe.putInt(obj, i11, iM42888i);
                        }
                        iM42071M = CodedOutputStream.m42071M(iM42738T);
                        iM42073O = CodedOutputStream.m42073O(iM42888i);
                        i15 += iM42071M + iM42073O + iM42888i;
                    }
                    break;
                case 47:
                    iM42888i = AbstractC11916z0.m42897r((List) unsafe.getObject(obj, jM42714U));
                    if (iM42888i > 0) {
                        if (this.f35979i) {
                            unsafe.putInt(obj, i11, iM42888i);
                        }
                        iM42071M = CodedOutputStream.m42071M(iM42738T);
                        iM42073O = CodedOutputStream.m42073O(iM42888i);
                        i15 += iM42071M + iM42073O + iM42888i;
                    }
                    break;
                case 48:
                    iM42888i = AbstractC11916z0.m42899t((List) unsafe.getObject(obj, jM42714U));
                    if (iM42888i > 0) {
                        if (this.f35979i) {
                            unsafe.putInt(obj, i11, iM42888i);
                        }
                        iM42071M = CodedOutputStream.m42071M(iM42738T);
                        iM42073O = CodedOutputStream.m42073O(iM42888i);
                        i15 += iM42071M + iM42073O + iM42888i;
                    }
                    break;
                case 49:
                    iM42081e = AbstractC11916z0.m42889j(iM42738T, (List) unsafe.getObject(obj, jM42714U), m42774u(i14));
                    i15 += iM42081e;
                    break;
                case C23082f.MEDIUM_LIMITED_APP_NUM /* 50 */:
                    iM42081e = this.f35987q.mo42431g(iM42738T, unsafe.getObject(obj, jM42714U), m42772t(i14));
                    i15 += iM42081e;
                    break;
                case 51:
                    if (m42732H(obj, iM42738T, i14)) {
                        iM42081e = CodedOutputStream.m42085i(iM42738T, 0.0d);
                        i15 += iM42081e;
                    }
                    break;
                case 52:
                    if (m42732H(obj, iM42738T, i14)) {
                        iM42081e = CodedOutputStream.m42093q(iM42738T, 0.0f);
                        i15 += iM42081e;
                    }
                    break;
                case 53:
                    if (m42732H(obj, iM42738T, i14)) {
                        iM42081e = CodedOutputStream.m42099w(iM42738T, m42719Z(obj, jM42714U));
                        i15 += iM42081e;
                    }
                    break;
                case 54:
                    if (m42732H(obj, iM42738T, i14)) {
                        iM42081e = CodedOutputStream.m42074P(iM42738T, m42719Z(obj, jM42714U));
                        i15 += iM42081e;
                    }
                    break;
                case 55:
                    if (m42732H(obj, iM42738T, i14)) {
                        iM42081e = CodedOutputStream.m42097u(iM42738T, m42718Y(obj, jM42714U));
                        i15 += iM42081e;
                    }
                    break;
                case 56:
                    if (m42732H(obj, iM42738T, i14)) {
                        iM42081e = CodedOutputStream.m42091o(iM42738T, 0L);
                        i15 += iM42081e;
                    }
                    break;
                case 57:
                    if (m42732H(obj, iM42738T, i14)) {
                        iM42081e = CodedOutputStream.m42089m(iM42738T, 0);
                        i15 += iM42081e;
                    }
                    break;
                case 58:
                    if (m42732H(obj, iM42738T, i14)) {
                        iM42081e = CodedOutputStream.m42081e(iM42738T, true);
                        i15 += iM42081e;
                    }
                    break;
                case 59:
                    if (m42732H(obj, iM42738T, i14)) {
                        Object object2 = unsafe.getObject(obj, jM42714U);
                        iM42081e = object2 instanceof ByteString ? CodedOutputStream.m42083g(iM42738T, (ByteString) object2) : CodedOutputStream.m42069K(iM42738T, (String) object2);
                        i15 += iM42081e;
                    }
                    break;
                case 60:
                    if (m42732H(obj, iM42738T, i14)) {
                        iM42081e = AbstractC11916z0.m42894o(iM42738T, unsafe.getObject(obj, jM42714U), m42774u(i14));
                        i15 += iM42081e;
                    }
                    break;
                case 61:
                    if (m42732H(obj, iM42738T, i14)) {
                        iM42081e = CodedOutputStream.m42083g(iM42738T, (ByteString) unsafe.getObject(obj, jM42714U));
                        i15 += iM42081e;
                    }
                    break;
                case 62:
                    if (m42732H(obj, iM42738T, i14)) {
                        iM42081e = CodedOutputStream.m42072N(iM42738T, m42718Y(obj, jM42714U));
                        i15 += iM42081e;
                    }
                    break;
                case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
                    if (m42732H(obj, iM42738T, i14)) {
                        iM42081e = CodedOutputStream.m42087k(iM42738T, m42718Y(obj, jM42714U));
                        i15 += iM42081e;
                    }
                    break;
                case 64:
                    if (m42732H(obj, iM42738T, i14)) {
                        iM42081e = CodedOutputStream.m42061C(iM42738T, 0);
                        i15 += iM42081e;
                    }
                    break;
                case 65:
                    if (m42732H(obj, iM42738T, i14)) {
                        iM42081e = CodedOutputStream.m42063E(iM42738T, 0L);
                        i15 += iM42081e;
                    }
                    break;
                case 66:
                    if (m42732H(obj, iM42738T, i14)) {
                        iM42081e = CodedOutputStream.m42065G(iM42738T, m42718Y(obj, jM42714U));
                        i15 += iM42081e;
                    }
                    break;
                case 67:
                    if (m42732H(obj, iM42738T, i14)) {
                        iM42081e = CodedOutputStream.m42067I(iM42738T, m42719Z(obj, jM42714U));
                        i15 += iM42081e;
                    }
                    break;
                case 68:
                    if (m42732H(obj, iM42738T, i14)) {
                        iM42081e = CodedOutputStream.m42095s(iM42738T, (InterfaceC11884j0) unsafe.getObject(obj, jM42714U), m42774u(i14));
                        i15 += iM42081e;
                    }
                    break;
            }
            i14 += 3;
            i13 = 1048575;
        }
        int iM42781y = i15 + m42781y(this.f35985o, obj);
        return this.f35976f ? iM42781y + this.f35986p.mo42795c(obj).m42811c() : iM42781y;
    }

    /* renamed from: w0 */
    public final void m42778w0(int i11, Object obj, Writer writer) {
        if (obj instanceof String) {
            writer.mo42289e(i11, (String) obj);
        } else {
            writer.mo42282M(i11, (ByteString) obj);
        }
    }

    /* renamed from: x */
    public final int m42779x(Object obj) {
        int iM42085i;
        int iM42888i;
        int iM42071M;
        int iM42073O;
        Unsafe unsafe = f35970s;
        int i11 = 0;
        for (int i12 = 0; i12 < this.f35971a.length; i12 += 3) {
            int iM42769r0 = m42769r0(i12);
            int iM42723q0 = m42723q0(iM42769r0);
            int iM42738T = m42738T(i12);
            long jM42714U = m42714U(iM42769r0);
            int i13 = (iM42723q0 < FieldType.DOUBLE_LIST_PACKED.m42152id() || iM42723q0 > FieldType.SINT64_LIST_PACKED.m42152id()) ? 0 : this.f35971a[i12 + 2] & 1048575;
            switch (iM42723q0) {
                case 0:
                    if (m42727B(obj, i12)) {
                        iM42085i = CodedOutputStream.m42085i(iM42738T, 0.0d);
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (m42727B(obj, i12)) {
                        iM42085i = CodedOutputStream.m42093q(iM42738T, 0.0f);
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (m42727B(obj, i12)) {
                        iM42085i = CodedOutputStream.m42099w(iM42738T, AbstractC11878g1.m42476E(obj, jM42714U));
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (m42727B(obj, i12)) {
                        iM42085i = CodedOutputStream.m42074P(iM42738T, AbstractC11878g1.m42476E(obj, jM42714U));
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (m42727B(obj, i12)) {
                        iM42085i = CodedOutputStream.m42097u(iM42738T, AbstractC11878g1.m42474C(obj, jM42714U));
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (m42727B(obj, i12)) {
                        iM42085i = CodedOutputStream.m42091o(iM42738T, 0L);
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (m42727B(obj, i12)) {
                        iM42085i = CodedOutputStream.m42089m(iM42738T, 0);
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (m42727B(obj, i12)) {
                        iM42085i = CodedOutputStream.m42081e(iM42738T, true);
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (m42727B(obj, i12)) {
                        Object objM42478G = AbstractC11878g1.m42478G(obj, jM42714U);
                        iM42085i = objM42478G instanceof ByteString ? CodedOutputStream.m42083g(iM42738T, (ByteString) objM42478G) : CodedOutputStream.m42069K(iM42738T, (String) objM42478G);
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 9:
                    if (m42727B(obj, i12)) {
                        iM42085i = AbstractC11916z0.m42894o(iM42738T, AbstractC11878g1.m42478G(obj, jM42714U), m42774u(i12));
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (m42727B(obj, i12)) {
                        iM42085i = CodedOutputStream.m42083g(iM42738T, (ByteString) AbstractC11878g1.m42478G(obj, jM42714U));
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (m42727B(obj, i12)) {
                        iM42085i = CodedOutputStream.m42072N(iM42738T, AbstractC11878g1.m42474C(obj, jM42714U));
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (m42727B(obj, i12)) {
                        iM42085i = CodedOutputStream.m42087k(iM42738T, AbstractC11878g1.m42474C(obj, jM42714U));
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (m42727B(obj, i12)) {
                        iM42085i = CodedOutputStream.m42061C(iM42738T, 0);
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (m42727B(obj, i12)) {
                        iM42085i = CodedOutputStream.m42063E(iM42738T, 0L);
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (m42727B(obj, i12)) {
                        iM42085i = CodedOutputStream.m42065G(iM42738T, AbstractC11878g1.m42474C(obj, jM42714U));
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (m42727B(obj, i12)) {
                        iM42085i = CodedOutputStream.m42067I(iM42738T, AbstractC11878g1.m42476E(obj, jM42714U));
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (m42727B(obj, i12)) {
                        iM42085i = CodedOutputStream.m42095s(iM42738T, (InterfaceC11884j0) AbstractC11878g1.m42478G(obj, jM42714U), m42774u(i12));
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    iM42085i = AbstractC11916z0.m42887h(iM42738T, m42709J(obj, jM42714U), false);
                    i11 += iM42085i;
                    break;
                case 19:
                    iM42085i = AbstractC11916z0.m42885f(iM42738T, m42709J(obj, jM42714U), false);
                    i11 += iM42085i;
                    break;
                case 20:
                    iM42085i = AbstractC11916z0.m42892m(iM42738T, m42709J(obj, jM42714U), false);
                    i11 += iM42085i;
                    break;
                case 21:
                    iM42085i = AbstractC11916z0.m42903x(iM42738T, m42709J(obj, jM42714U), false);
                    i11 += iM42085i;
                    break;
                case 22:
                    iM42085i = AbstractC11916z0.m42890k(iM42738T, m42709J(obj, jM42714U), false);
                    i11 += iM42085i;
                    break;
                case 23:
                    iM42085i = AbstractC11916z0.m42887h(iM42738T, m42709J(obj, jM42714U), false);
                    i11 += iM42085i;
                    break;
                case 24:
                    iM42085i = AbstractC11916z0.m42885f(iM42738T, m42709J(obj, jM42714U), false);
                    i11 += iM42085i;
                    break;
                case 25:
                    iM42085i = AbstractC11916z0.m42876a(iM42738T, m42709J(obj, jM42714U), false);
                    i11 += iM42085i;
                    break;
                case 26:
                    iM42085i = AbstractC11916z0.m42900u(iM42738T, m42709J(obj, jM42714U));
                    i11 += iM42085i;
                    break;
                case C16177c9.f47433J /* 27 */:
                    iM42085i = AbstractC11916z0.m42895p(iM42738T, m42709J(obj, jM42714U), m42774u(i12));
                    i11 += iM42085i;
                    break;
                case 28:
                    iM42085i = AbstractC11916z0.m42880c(iM42738T, m42709J(obj, jM42714U));
                    i11 += iM42085i;
                    break;
                case C16177c9.f47434K /* 29 */:
                    iM42085i = AbstractC11916z0.m42901v(iM42738T, m42709J(obj, jM42714U), false);
                    i11 += iM42085i;
                    break;
                case C23082f.HIGH_LIMITED_APP_NUM /* 30 */:
                    iM42085i = AbstractC11916z0.m42882d(iM42738T, m42709J(obj, jM42714U), false);
                    i11 += iM42085i;
                    break;
                case 31:
                    iM42085i = AbstractC11916z0.m42885f(iM42738T, m42709J(obj, jM42714U), false);
                    i11 += iM42085i;
                    break;
                case 32:
                    iM42085i = AbstractC11916z0.m42887h(iM42738T, m42709J(obj, jM42714U), false);
                    i11 += iM42085i;
                    break;
                case 33:
                    iM42085i = AbstractC11916z0.m42896q(iM42738T, m42709J(obj, jM42714U), false);
                    i11 += iM42085i;
                    break;
                case 34:
                    iM42085i = AbstractC11916z0.m42898s(iM42738T, m42709J(obj, jM42714U), false);
                    i11 += iM42085i;
                    break;
                case C16177c9.f47435L /* 35 */:
                    iM42888i = AbstractC11916z0.m42888i((List) unsafe.getObject(obj, jM42714U));
                    if (iM42888i <= 0) {
                        break;
                    } else {
                        if (this.f35979i) {
                            unsafe.putInt(obj, i13, iM42888i);
                        }
                        iM42071M = CodedOutputStream.m42071M(iM42738T);
                        iM42073O = CodedOutputStream.m42073O(iM42888i);
                        iM42085i = iM42071M + iM42073O + iM42888i;
                        i11 += iM42085i;
                        break;
                    }
                case 36:
                    iM42888i = AbstractC11916z0.m42886g((List) unsafe.getObject(obj, jM42714U));
                    if (iM42888i <= 0) {
                        break;
                    } else {
                        if (this.f35979i) {
                            unsafe.putInt(obj, i13, iM42888i);
                        }
                        iM42071M = CodedOutputStream.m42071M(iM42738T);
                        iM42073O = CodedOutputStream.m42073O(iM42888i);
                        iM42085i = iM42071M + iM42073O + iM42888i;
                        i11 += iM42085i;
                        break;
                    }
                case 37:
                    iM42888i = AbstractC11916z0.m42893n((List) unsafe.getObject(obj, jM42714U));
                    if (iM42888i <= 0) {
                        break;
                    } else {
                        if (this.f35979i) {
                            unsafe.putInt(obj, i13, iM42888i);
                        }
                        iM42071M = CodedOutputStream.m42071M(iM42738T);
                        iM42073O = CodedOutputStream.m42073O(iM42888i);
                        iM42085i = iM42071M + iM42073O + iM42888i;
                        i11 += iM42085i;
                        break;
                    }
                case C16177c9.f47436M /* 38 */:
                    iM42888i = AbstractC11916z0.m42904y((List) unsafe.getObject(obj, jM42714U));
                    if (iM42888i <= 0) {
                        break;
                    } else {
                        if (this.f35979i) {
                            unsafe.putInt(obj, i13, iM42888i);
                        }
                        iM42071M = CodedOutputStream.m42071M(iM42738T);
                        iM42073O = CodedOutputStream.m42073O(iM42888i);
                        iM42085i = iM42071M + iM42073O + iM42888i;
                        i11 += iM42085i;
                        break;
                    }
                case 39:
                    iM42888i = AbstractC11916z0.m42891l((List) unsafe.getObject(obj, jM42714U));
                    if (iM42888i <= 0) {
                        break;
                    } else {
                        if (this.f35979i) {
                            unsafe.putInt(obj, i13, iM42888i);
                        }
                        iM42071M = CodedOutputStream.m42071M(iM42738T);
                        iM42073O = CodedOutputStream.m42073O(iM42888i);
                        iM42085i = iM42071M + iM42073O + iM42888i;
                        i11 += iM42085i;
                        break;
                    }
                case 40:
                    iM42888i = AbstractC11916z0.m42888i((List) unsafe.getObject(obj, jM42714U));
                    if (iM42888i <= 0) {
                        break;
                    } else {
                        if (this.f35979i) {
                            unsafe.putInt(obj, i13, iM42888i);
                        }
                        iM42071M = CodedOutputStream.m42071M(iM42738T);
                        iM42073O = CodedOutputStream.m42073O(iM42888i);
                        iM42085i = iM42071M + iM42073O + iM42888i;
                        i11 += iM42085i;
                        break;
                    }
                case 41:
                    iM42888i = AbstractC11916z0.m42886g((List) unsafe.getObject(obj, jM42714U));
                    if (iM42888i <= 0) {
                        break;
                    } else {
                        if (this.f35979i) {
                            unsafe.putInt(obj, i13, iM42888i);
                        }
                        iM42071M = CodedOutputStream.m42071M(iM42738T);
                        iM42073O = CodedOutputStream.m42073O(iM42888i);
                        iM42085i = iM42071M + iM42073O + iM42888i;
                        i11 += iM42085i;
                        break;
                    }
                case C16177c9.f47438O /* 42 */:
                    iM42888i = AbstractC11916z0.m42878b((List) unsafe.getObject(obj, jM42714U));
                    if (iM42888i <= 0) {
                        break;
                    } else {
                        if (this.f35979i) {
                            unsafe.putInt(obj, i13, iM42888i);
                        }
                        iM42071M = CodedOutputStream.m42071M(iM42738T);
                        iM42073O = CodedOutputStream.m42073O(iM42888i);
                        iM42085i = iM42071M + iM42073O + iM42888i;
                        i11 += iM42085i;
                        break;
                    }
                case 43:
                    iM42888i = AbstractC11916z0.m42902w((List) unsafe.getObject(obj, jM42714U));
                    if (iM42888i <= 0) {
                        break;
                    } else {
                        if (this.f35979i) {
                            unsafe.putInt(obj, i13, iM42888i);
                        }
                        iM42071M = CodedOutputStream.m42071M(iM42738T);
                        iM42073O = CodedOutputStream.m42073O(iM42888i);
                        iM42085i = iM42071M + iM42073O + iM42888i;
                        i11 += iM42085i;
                        break;
                    }
                case 44:
                    iM42888i = AbstractC11916z0.m42884e((List) unsafe.getObject(obj, jM42714U));
                    if (iM42888i <= 0) {
                        break;
                    } else {
                        if (this.f35979i) {
                            unsafe.putInt(obj, i13, iM42888i);
                        }
                        iM42071M = CodedOutputStream.m42071M(iM42738T);
                        iM42073O = CodedOutputStream.m42073O(iM42888i);
                        iM42085i = iM42071M + iM42073O + iM42888i;
                        i11 += iM42085i;
                        break;
                    }
                case 45:
                    iM42888i = AbstractC11916z0.m42886g((List) unsafe.getObject(obj, jM42714U));
                    if (iM42888i <= 0) {
                        break;
                    } else {
                        if (this.f35979i) {
                            unsafe.putInt(obj, i13, iM42888i);
                        }
                        iM42071M = CodedOutputStream.m42071M(iM42738T);
                        iM42073O = CodedOutputStream.m42073O(iM42888i);
                        iM42085i = iM42071M + iM42073O + iM42888i;
                        i11 += iM42085i;
                        break;
                    }
                case 46:
                    iM42888i = AbstractC11916z0.m42888i((List) unsafe.getObject(obj, jM42714U));
                    if (iM42888i <= 0) {
                        break;
                    } else {
                        if (this.f35979i) {
                            unsafe.putInt(obj, i13, iM42888i);
                        }
                        iM42071M = CodedOutputStream.m42071M(iM42738T);
                        iM42073O = CodedOutputStream.m42073O(iM42888i);
                        iM42085i = iM42071M + iM42073O + iM42888i;
                        i11 += iM42085i;
                        break;
                    }
                case 47:
                    iM42888i = AbstractC11916z0.m42897r((List) unsafe.getObject(obj, jM42714U));
                    if (iM42888i <= 0) {
                        break;
                    } else {
                        if (this.f35979i) {
                            unsafe.putInt(obj, i13, iM42888i);
                        }
                        iM42071M = CodedOutputStream.m42071M(iM42738T);
                        iM42073O = CodedOutputStream.m42073O(iM42888i);
                        iM42085i = iM42071M + iM42073O + iM42888i;
                        i11 += iM42085i;
                        break;
                    }
                case 48:
                    iM42888i = AbstractC11916z0.m42899t((List) unsafe.getObject(obj, jM42714U));
                    if (iM42888i <= 0) {
                        break;
                    } else {
                        if (this.f35979i) {
                            unsafe.putInt(obj, i13, iM42888i);
                        }
                        iM42071M = CodedOutputStream.m42071M(iM42738T);
                        iM42073O = CodedOutputStream.m42073O(iM42888i);
                        iM42085i = iM42071M + iM42073O + iM42888i;
                        i11 += iM42085i;
                        break;
                    }
                case 49:
                    iM42085i = AbstractC11916z0.m42889j(iM42738T, m42709J(obj, jM42714U), m42774u(i12));
                    i11 += iM42085i;
                    break;
                case C23082f.MEDIUM_LIMITED_APP_NUM /* 50 */:
                    iM42085i = this.f35987q.mo42431g(iM42738T, AbstractC11878g1.m42478G(obj, jM42714U), m42772t(i12));
                    i11 += iM42085i;
                    break;
                case 51:
                    if (m42732H(obj, iM42738T, i12)) {
                        iM42085i = CodedOutputStream.m42085i(iM42738T, 0.0d);
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (m42732H(obj, iM42738T, i12)) {
                        iM42085i = CodedOutputStream.m42093q(iM42738T, 0.0f);
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (m42732H(obj, iM42738T, i12)) {
                        iM42085i = CodedOutputStream.m42099w(iM42738T, m42719Z(obj, jM42714U));
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (m42732H(obj, iM42738T, i12)) {
                        iM42085i = CodedOutputStream.m42074P(iM42738T, m42719Z(obj, jM42714U));
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (m42732H(obj, iM42738T, i12)) {
                        iM42085i = CodedOutputStream.m42097u(iM42738T, m42718Y(obj, jM42714U));
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (m42732H(obj, iM42738T, i12)) {
                        iM42085i = CodedOutputStream.m42091o(iM42738T, 0L);
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (m42732H(obj, iM42738T, i12)) {
                        iM42085i = CodedOutputStream.m42089m(iM42738T, 0);
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (m42732H(obj, iM42738T, i12)) {
                        iM42085i = CodedOutputStream.m42081e(iM42738T, true);
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (m42732H(obj, iM42738T, i12)) {
                        Object objM42478G2 = AbstractC11878g1.m42478G(obj, jM42714U);
                        iM42085i = objM42478G2 instanceof ByteString ? CodedOutputStream.m42083g(iM42738T, (ByteString) objM42478G2) : CodedOutputStream.m42069K(iM42738T, (String) objM42478G2);
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (m42732H(obj, iM42738T, i12)) {
                        iM42085i = AbstractC11916z0.m42894o(iM42738T, AbstractC11878g1.m42478G(obj, jM42714U), m42774u(i12));
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (m42732H(obj, iM42738T, i12)) {
                        iM42085i = CodedOutputStream.m42083g(iM42738T, (ByteString) AbstractC11878g1.m42478G(obj, jM42714U));
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (m42732H(obj, iM42738T, i12)) {
                        iM42085i = CodedOutputStream.m42072N(iM42738T, m42718Y(obj, jM42714U));
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
                    if (m42732H(obj, iM42738T, i12)) {
                        iM42085i = CodedOutputStream.m42087k(iM42738T, m42718Y(obj, jM42714U));
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (m42732H(obj, iM42738T, i12)) {
                        iM42085i = CodedOutputStream.m42061C(iM42738T, 0);
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (m42732H(obj, iM42738T, i12)) {
                        iM42085i = CodedOutputStream.m42063E(iM42738T, 0L);
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (m42732H(obj, iM42738T, i12)) {
                        iM42085i = CodedOutputStream.m42065G(iM42738T, m42718Y(obj, jM42714U));
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (m42732H(obj, iM42738T, i12)) {
                        iM42085i = CodedOutputStream.m42067I(iM42738T, m42719Z(obj, jM42714U));
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (m42732H(obj, iM42738T, i12)) {
                        iM42085i = CodedOutputStream.m42095s(iM42738T, (InterfaceC11884j0) AbstractC11878g1.m42478G(obj, jM42714U), m42774u(i12));
                        i11 += iM42085i;
                        break;
                    } else {
                        break;
                    }
            }
        }
        return i11 + m42781y(this.f35985o, obj);
    }

    /* renamed from: x0 */
    public final void m42780x0(AbstractC11866c1 abstractC11866c1, Object obj, Writer writer) {
        abstractC11866c1.mo42364t(abstractC11866c1.mo42351g(obj), writer);
    }

    /* renamed from: y */
    public final int m42781y(AbstractC11866c1 abstractC11866c1, Object obj) {
        return abstractC11866c1.mo42352h(abstractC11866c1.mo42351g(obj));
    }
}
