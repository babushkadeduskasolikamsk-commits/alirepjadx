package com.google.android.gms.internal.measurement;

import android.support.v4.media.AbstractC0272a;
import com.p125uc.webview.export.extension.UCCore;
import io.appmetrica.analytics.impl.C16177c9;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import kotlin.KotlinVersion;
import p764y.C23082f;
import sun.misc.Unsafe;

/* renamed from: com.google.android.gms.internal.measurement.ob */
/* loaded from: classes5.dex */
public final class C9459ob implements InterfaceC9593wb {

    /* renamed from: l */
    public static final int[] f29220l = new int[0];

    /* renamed from: m */
    public static final Unsafe f29221m = AbstractC9443nc.m35258v();

    /* renamed from: a */
    public final int[] f29222a;

    /* renamed from: b */
    public final Object[] f29223b;

    /* renamed from: c */
    public final int f29224c;

    /* renamed from: d */
    public final int f29225d;

    /* renamed from: e */
    public final InterfaceC9408lb f29226e;

    /* renamed from: f */
    public final boolean f29227f = false;

    /* renamed from: g */
    public final int[] f29228g;

    /* renamed from: h */
    public final int f29229h;

    /* renamed from: i */
    public final int f29230i;

    /* renamed from: j */
    public final AbstractC9325gc f29231j;

    /* renamed from: k */
    public final AbstractC9272da f29232k;

    public C9459ob(int[] iArr, Object[] objArr, int i11, int i12, InterfaceC9408lb interfaceC9408lb, boolean z11, int[] iArr2, int i13, int i14, C9493qb c9493qb, C9608xa c9608xa, AbstractC9325gc abstractC9325gc, AbstractC9272da abstractC9272da, C9324gb c9324gb) {
        this.f29222a = iArr;
        this.f29223b = objArr;
        this.f29224c = i11;
        this.f29225d = i12;
        this.f29228g = iArr2;
        this.f29229h = i13;
        this.f29230i = i14;
        this.f29231j = abstractC9325gc;
        this.f29232k = abstractC9272da;
        this.f29226e = interfaceC9408lb;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03a5  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.gms.internal.measurement.C9459ob m35344A(java.lang.Class r32, com.google.android.gms.internal.measurement.InterfaceC9358ib r33, com.google.android.gms.internal.measurement.C9493qb r34, com.google.android.gms.internal.measurement.C9608xa r35, com.google.android.gms.internal.measurement.AbstractC9325gc r36, com.google.android.gms.internal.measurement.AbstractC9272da r37, com.google.android.gms.internal.measurement.C9324gb r38) {
        /*
            Method dump skipped, instructions count: 1045
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C9459ob.m35344A(java.lang.Class, com.google.android.gms.internal.measurement.ib, com.google.android.gms.internal.measurement.qb, com.google.android.gms.internal.measurement.xa, com.google.android.gms.internal.measurement.gc, com.google.android.gms.internal.measurement.da, com.google.android.gms.internal.measurement.gb):com.google.android.gms.internal.measurement.ob");
    }

    /* renamed from: B */
    public static Field m35345B(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e11) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 11 + name.length() + 29 + String.valueOf(string).length());
            sb2.append("Field ");
            sb2.append(str);
            sb2.append(" for ");
            sb2.append(name);
            sb2.append(" not found. Known fields are ");
            sb2.append(string);
            throw new RuntimeException(sb2.toString(), e11);
        }
    }

    /* renamed from: L */
    public static boolean m35346L(Object obj, int i11, InterfaceC9593wb interfaceC9593wb) {
        return interfaceC9593wb.mo35372d(AbstractC9443nc.m35255s(obj, i11 & 1048575));
    }

    /* renamed from: O */
    public static int m35347O(int i11) {
        return (i11 >>> 20) & KotlinVersion.MAX_COMPONENT_VALUE;
    }

    /* renamed from: i */
    public static boolean m35348i(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC9458oa) {
            return ((AbstractC9458oa) obj).m35336j();
        }
        return true;
    }

    /* renamed from: j */
    public static void m35349j(Object obj) {
        if (!m35348i(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    /* renamed from: k */
    public static double m35350k(Object obj, long j11) {
        return ((Double) AbstractC9443nc.m35255s(obj, j11)).doubleValue();
    }

    /* renamed from: l */
    public static float m35351l(Object obj, long j11) {
        return ((Float) AbstractC9443nc.m35255s(obj, j11)).floatValue();
    }

    /* renamed from: m */
    public static int m35352m(Object obj, long j11) {
        return ((Integer) AbstractC9443nc.m35255s(obj, j11)).intValue();
    }

    /* renamed from: n */
    public static long m35353n(Object obj, long j11) {
        return ((Long) AbstractC9443nc.m35255s(obj, j11)).longValue();
    }

    /* renamed from: o */
    public static boolean m35354o(Object obj, long j11) {
        return ((Boolean) AbstractC9443nc.m35255s(obj, j11)).booleanValue();
    }

    /* renamed from: w */
    public static final int m35355w(byte[] bArr, int i11, int i12, zzos zzosVar, Class cls, C9406l9 c9406l9) {
        zzos zzosVar2 = zzos.zza;
        switch (zzosVar.ordinal()) {
            case 0:
                int i13 = i11 + 8;
                c9406l9.f29160c = Double.valueOf(Double.longBitsToDouble(AbstractC9423m9.m35191e(bArr, i11)));
                return i13;
            case 1:
                int i14 = i11 + 4;
                c9406l9.f29160c = Float.valueOf(Float.intBitsToFloat(AbstractC9423m9.m35190d(bArr, i11)));
                return i14;
            case 2:
            case 3:
                int iM35189c = AbstractC9423m9.m35189c(bArr, i11, c9406l9);
                c9406l9.f29160c = Long.valueOf(c9406l9.f29159b);
                return iM35189c;
            case 4:
            case 12:
            case 13:
                int iM35187a = AbstractC9423m9.m35187a(bArr, i11, c9406l9);
                c9406l9.f29160c = Integer.valueOf(c9406l9.f29158a);
                return iM35187a;
            case 5:
            case 15:
                int i15 = i11 + 8;
                c9406l9.f29160c = Long.valueOf(AbstractC9423m9.m35191e(bArr, i11));
                return i15;
            case 6:
            case 14:
                int i16 = i11 + 4;
                c9406l9.f29160c = Integer.valueOf(AbstractC9423m9.m35190d(bArr, i11));
                return i16;
            case 7:
                int iM35189c2 = AbstractC9423m9.m35189c(bArr, i11, c9406l9);
                c9406l9.f29160c = Boolean.valueOf(c9406l9.f29159b != 0);
                return iM35189c2;
            case 8:
                return AbstractC9423m9.m35192f(bArr, i11, c9406l9);
            case 9:
            default:
                throw new RuntimeException("unsupported field type.");
            case 10:
                return AbstractC9423m9.m35194h(C9544tb.m35607a().m35608b(cls), bArr, i11, i12, c9406l9);
            case 11:
                return AbstractC9423m9.m35193g(bArr, i11, c9406l9);
            case 16:
                int iM35187a2 = AbstractC9423m9.m35187a(bArr, i11, c9406l9);
                c9406l9.f29160c = Integer.valueOf(AbstractC9575v9.m35839a(c9406l9.f29158a));
                return iM35187a2;
            case 17:
                int iM35189c3 = AbstractC9423m9.m35189c(bArr, i11, c9406l9);
                c9406l9.f29160c = Long.valueOf(AbstractC9575v9.m35840b(c9406l9.f29159b));
                return iM35189c3;
        }
    }

    /* renamed from: x */
    public static final void m35356x(int i11, Object obj, InterfaceC9494qc interfaceC9494qc) {
        if (obj instanceof String) {
            interfaceC9494qc.mo35452i(i11, (String) obj);
        } else {
            interfaceC9494qc.mo35462s(i11, (zzlg) obj);
        }
    }

    /* renamed from: y */
    public static C9342hc m35357y(Object obj) {
        AbstractC9458oa abstractC9458oa = (AbstractC9458oa) obj;
        C9342hc c9342hc = abstractC9458oa.zzc;
        if (c9342hc != C9342hc.m35001a()) {
            return c9342hc;
        }
        C9342hc c9342hcM35002b = C9342hc.m35002b();
        abstractC9458oa.zzc = c9342hcM35002b;
        return c9342hcM35002b;
    }

    /* renamed from: C */
    public final void m35358C(Object obj, Object obj2, int i11) {
        if (m35379r(obj2, i11)) {
            int iM35367M = m35367M(i11) & 1048575;
            Unsafe unsafe = f29221m;
            long j11 = iM35367M;
            Object object = unsafe.getObject(obj2, j11);
            if (object == null) {
                int i12 = this.f29222a[i11];
                String string = obj2.toString();
                StringBuilder sb2 = new StringBuilder(String.valueOf(i12).length() + 38 + string.length());
                sb2.append("Source subfield ");
                sb2.append(i12);
                sb2.append(" is present but null: ");
                sb2.append(string);
                throw new IllegalStateException(sb2.toString());
            }
            InterfaceC9593wb interfaceC9593wbM35360E = m35360E(i11);
            if (!m35379r(obj, i11)) {
                if (m35348i(object)) {
                    Object objZza = interfaceC9593wbM35360E.zza();
                    interfaceC9593wbM35360E.mo35371c(objZza, object);
                    unsafe.putObject(obj, j11, objZza);
                } else {
                    unsafe.putObject(obj, j11, object);
                }
                m35380s(obj, i11);
                return;
            }
            Object object2 = unsafe.getObject(obj, j11);
            if (!m35348i(object2)) {
                Object objZza2 = interfaceC9593wbM35360E.zza();
                interfaceC9593wbM35360E.mo35371c(objZza2, object2);
                unsafe.putObject(obj, j11, objZza2);
                object2 = objZza2;
            }
            interfaceC9593wbM35360E.mo35371c(object2, object);
        }
    }

    /* renamed from: D */
    public final void m35359D(Object obj, Object obj2, int i11) {
        int[] iArr = this.f29222a;
        int i12 = iArr[i11];
        if (m35381t(obj2, i12, i11)) {
            int iM35367M = m35367M(i11) & 1048575;
            Unsafe unsafe = f29221m;
            long j11 = iM35367M;
            Object object = unsafe.getObject(obj2, j11);
            if (object == null) {
                int i13 = iArr[i11];
                String string = obj2.toString();
                StringBuilder sb2 = new StringBuilder(String.valueOf(i13).length() + 38 + string.length());
                sb2.append("Source subfield ");
                sb2.append(i13);
                sb2.append(" is present but null: ");
                sb2.append(string);
                throw new IllegalStateException(sb2.toString());
            }
            InterfaceC9593wb interfaceC9593wbM35360E = m35360E(i11);
            if (!m35381t(obj, i12, i11)) {
                if (m35348i(object)) {
                    Object objZza = interfaceC9593wbM35360E.zza();
                    interfaceC9593wbM35360E.mo35371c(objZza, object);
                    unsafe.putObject(obj, j11, objZza);
                } else {
                    unsafe.putObject(obj, j11, object);
                }
                m35382u(obj, i12, i11);
                return;
            }
            Object object2 = unsafe.getObject(obj, j11);
            if (!m35348i(object2)) {
                Object objZza2 = interfaceC9593wbM35360E.zza();
                interfaceC9593wbM35360E.mo35371c(objZza2, object2);
                unsafe.putObject(obj, j11, objZza2);
                object2 = objZza2;
            }
            interfaceC9593wbM35360E.mo35371c(object2, object);
        }
    }

    /* renamed from: E */
    public final InterfaceC9593wb m35360E(int i11) {
        Object[] objArr = this.f29223b;
        int i12 = i11 / 3;
        int i13 = i12 + i12;
        InterfaceC9593wb interfaceC9593wb = (InterfaceC9593wb) objArr[i13];
        if (interfaceC9593wb != null) {
            return interfaceC9593wb;
        }
        InterfaceC9593wb interfaceC9593wbM35608b = C9544tb.m35607a().m35608b((Class) objArr[i13 + 1]);
        objArr[i13] = interfaceC9593wbM35608b;
        return interfaceC9593wbM35608b;
    }

    /* renamed from: F */
    public final Object m35361F(int i11) {
        int i12 = i11 / 3;
        return this.f29223b[i12 + i12];
    }

    /* renamed from: G */
    public final InterfaceC9509ra m35362G(int i11) {
        int i12 = i11 / 3;
        return (InterfaceC9509ra) this.f29223b[i12 + i12 + 1];
    }

    /* renamed from: H */
    public final Object m35363H(Object obj, int i11) {
        InterfaceC9593wb interfaceC9593wbM35360E = m35360E(i11);
        int iM35367M = m35367M(i11) & 1048575;
        if (!m35379r(obj, i11)) {
            return interfaceC9593wbM35360E.zza();
        }
        Object object = f29221m.getObject(obj, iM35367M);
        if (m35348i(object)) {
            return object;
        }
        Object objZza = interfaceC9593wbM35360E.zza();
        if (object != null) {
            interfaceC9593wbM35360E.mo35371c(objZza, object);
        }
        return objZza;
    }

    /* renamed from: I */
    public final void m35364I(Object obj, int i11, Object obj2) {
        f29221m.putObject(obj, m35367M(i11) & 1048575, obj2);
        m35380s(obj, i11);
    }

    /* renamed from: J */
    public final Object m35365J(Object obj, int i11, int i12) {
        InterfaceC9593wb interfaceC9593wbM35360E = m35360E(i12);
        if (!m35381t(obj, i11, i12)) {
            return interfaceC9593wbM35360E.zza();
        }
        Object object = f29221m.getObject(obj, m35367M(i12) & 1048575);
        if (m35348i(object)) {
            return object;
        }
        Object objZza = interfaceC9593wbM35360E.zza();
        if (object != null) {
            interfaceC9593wbM35360E.mo35371c(objZza, object);
        }
        return objZza;
    }

    /* renamed from: K */
    public final void m35366K(Object obj, int i11, int i12, Object obj2) {
        f29221m.putObject(obj, m35367M(i12) & 1048575, obj2);
        m35382u(obj, i11, i12);
    }

    /* renamed from: M */
    public final int m35367M(int i11) {
        return this.f29222a[i11 + 1];
    }

    /* renamed from: N */
    public final int m35368N(int i11) {
        return this.f29222a[i11 + 2];
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x01e1  */
    @Override // com.google.android.gms.internal.measurement.InterfaceC9593wb
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int mo35369a(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 1948
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C9459ob.mo35369a(java.lang.Object):int");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9593wb
    /* renamed from: b */
    public final int mo35370b(Object obj) {
        int i11;
        long jDoubleToLongBits;
        int i12;
        int iFloatToIntBits;
        int i13;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            int[] iArr = this.f29222a;
            if (i14 >= iArr.length) {
                int iHashCode = (i15 * 53) + ((AbstractC9458oa) obj).zzc.hashCode();
                if (!this.f29227f) {
                    return iHashCode;
                }
                AbstractC0272a.m854a(obj);
                throw null;
            }
            int iM35367M = m35367M(i14);
            int i16 = 1048575 & iM35367M;
            int iM35347O = m35347O(iM35367M);
            int i17 = iArr[i14];
            long j11 = i16;
            int iHashCode2 = 37;
            switch (iM35347O) {
                case 0:
                    i11 = i15 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(AbstractC9443nc.m35253q(obj, j11));
                    Charset charset = AbstractC9576va.f29355a;
                    i15 = i11 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 1:
                    i12 = i15 * 53;
                    iFloatToIntBits = Float.floatToIntBits(AbstractC9443nc.m35251o(obj, j11));
                    i15 = i12 + iFloatToIntBits;
                    break;
                case 2:
                    i11 = i15 * 53;
                    jDoubleToLongBits = AbstractC9443nc.m35247k(obj, j11);
                    Charset charset2 = AbstractC9576va.f29355a;
                    i15 = i11 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 3:
                    i11 = i15 * 53;
                    jDoubleToLongBits = AbstractC9443nc.m35247k(obj, j11);
                    Charset charset3 = AbstractC9576va.f29355a;
                    i15 = i11 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 4:
                    i12 = i15 * 53;
                    iFloatToIntBits = AbstractC9443nc.m35245i(obj, j11);
                    i15 = i12 + iFloatToIntBits;
                    break;
                case 5:
                    i11 = i15 * 53;
                    jDoubleToLongBits = AbstractC9443nc.m35247k(obj, j11);
                    Charset charset4 = AbstractC9576va.f29355a;
                    i15 = i11 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 6:
                    i12 = i15 * 53;
                    iFloatToIntBits = AbstractC9443nc.m35245i(obj, j11);
                    i15 = i12 + iFloatToIntBits;
                    break;
                case 7:
                    i12 = i15 * 53;
                    iFloatToIntBits = AbstractC9576va.m35842b(AbstractC9443nc.m35249m(obj, j11));
                    i15 = i12 + iFloatToIntBits;
                    break;
                case 8:
                    i12 = i15 * 53;
                    iFloatToIntBits = ((String) AbstractC9443nc.m35255s(obj, j11)).hashCode();
                    i15 = i12 + iFloatToIntBits;
                    break;
                case 9:
                    i13 = i15 * 53;
                    Object objM35255s = AbstractC9443nc.m35255s(obj, j11);
                    if (objM35255s != null) {
                        iHashCode2 = objM35255s.hashCode();
                    }
                    i15 = i13 + iHashCode2;
                    break;
                case 10:
                    i12 = i15 * 53;
                    iFloatToIntBits = AbstractC9443nc.m35255s(obj, j11).hashCode();
                    i15 = i12 + iFloatToIntBits;
                    break;
                case 11:
                    i12 = i15 * 53;
                    iFloatToIntBits = AbstractC9443nc.m35245i(obj, j11);
                    i15 = i12 + iFloatToIntBits;
                    break;
                case 12:
                    i12 = i15 * 53;
                    iFloatToIntBits = AbstractC9443nc.m35245i(obj, j11);
                    i15 = i12 + iFloatToIntBits;
                    break;
                case 13:
                    i12 = i15 * 53;
                    iFloatToIntBits = AbstractC9443nc.m35245i(obj, j11);
                    i15 = i12 + iFloatToIntBits;
                    break;
                case 14:
                    i11 = i15 * 53;
                    jDoubleToLongBits = AbstractC9443nc.m35247k(obj, j11);
                    Charset charset5 = AbstractC9576va.f29355a;
                    i15 = i11 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 15:
                    i12 = i15 * 53;
                    iFloatToIntBits = AbstractC9443nc.m35245i(obj, j11);
                    i15 = i12 + iFloatToIntBits;
                    break;
                case 16:
                    i11 = i15 * 53;
                    jDoubleToLongBits = AbstractC9443nc.m35247k(obj, j11);
                    Charset charset6 = AbstractC9576va.f29355a;
                    i15 = i11 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 17:
                    i13 = i15 * 53;
                    Object objM35255s2 = AbstractC9443nc.m35255s(obj, j11);
                    if (objM35255s2 != null) {
                        iHashCode2 = objM35255s2.hashCode();
                    }
                    i15 = i13 + iHashCode2;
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
                    i12 = i15 * 53;
                    iFloatToIntBits = AbstractC9443nc.m35255s(obj, j11).hashCode();
                    i15 = i12 + iFloatToIntBits;
                    break;
                case C23082f.MEDIUM_LIMITED_APP_NUM /* 50 */:
                    i12 = i15 * 53;
                    iFloatToIntBits = AbstractC9443nc.m35255s(obj, j11).hashCode();
                    i15 = i12 + iFloatToIntBits;
                    break;
                case 51:
                    if (!m35381t(obj, i17, i14)) {
                        break;
                    } else {
                        i11 = i15 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(m35350k(obj, j11));
                        Charset charset7 = AbstractC9576va.f29355a;
                        i15 = i11 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        break;
                    }
                case 52:
                    if (!m35381t(obj, i17, i14)) {
                        break;
                    } else {
                        i12 = i15 * 53;
                        iFloatToIntBits = Float.floatToIntBits(m35351l(obj, j11));
                        i15 = i12 + iFloatToIntBits;
                        break;
                    }
                case 53:
                    if (!m35381t(obj, i17, i14)) {
                        break;
                    } else {
                        i11 = i15 * 53;
                        jDoubleToLongBits = m35353n(obj, j11);
                        Charset charset8 = AbstractC9576va.f29355a;
                        i15 = i11 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        break;
                    }
                case 54:
                    if (!m35381t(obj, i17, i14)) {
                        break;
                    } else {
                        i11 = i15 * 53;
                        jDoubleToLongBits = m35353n(obj, j11);
                        Charset charset9 = AbstractC9576va.f29355a;
                        i15 = i11 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        break;
                    }
                case 55:
                    if (!m35381t(obj, i17, i14)) {
                        break;
                    } else {
                        i12 = i15 * 53;
                        iFloatToIntBits = m35352m(obj, j11);
                        i15 = i12 + iFloatToIntBits;
                        break;
                    }
                case 56:
                    if (!m35381t(obj, i17, i14)) {
                        break;
                    } else {
                        i11 = i15 * 53;
                        jDoubleToLongBits = m35353n(obj, j11);
                        Charset charset10 = AbstractC9576va.f29355a;
                        i15 = i11 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        break;
                    }
                case 57:
                    if (!m35381t(obj, i17, i14)) {
                        break;
                    } else {
                        i12 = i15 * 53;
                        iFloatToIntBits = m35352m(obj, j11);
                        i15 = i12 + iFloatToIntBits;
                        break;
                    }
                case 58:
                    if (!m35381t(obj, i17, i14)) {
                        break;
                    } else {
                        i12 = i15 * 53;
                        iFloatToIntBits = AbstractC9576va.m35842b(m35354o(obj, j11));
                        i15 = i12 + iFloatToIntBits;
                        break;
                    }
                case 59:
                    if (!m35381t(obj, i17, i14)) {
                        break;
                    } else {
                        i12 = i15 * 53;
                        iFloatToIntBits = ((String) AbstractC9443nc.m35255s(obj, j11)).hashCode();
                        i15 = i12 + iFloatToIntBits;
                        break;
                    }
                case 60:
                    if (!m35381t(obj, i17, i14)) {
                        break;
                    } else {
                        i12 = i15 * 53;
                        iFloatToIntBits = AbstractC9443nc.m35255s(obj, j11).hashCode();
                        i15 = i12 + iFloatToIntBits;
                        break;
                    }
                case 61:
                    if (!m35381t(obj, i17, i14)) {
                        break;
                    } else {
                        i12 = i15 * 53;
                        iFloatToIntBits = AbstractC9443nc.m35255s(obj, j11).hashCode();
                        i15 = i12 + iFloatToIntBits;
                        break;
                    }
                case 62:
                    if (!m35381t(obj, i17, i14)) {
                        break;
                    } else {
                        i12 = i15 * 53;
                        iFloatToIntBits = m35352m(obj, j11);
                        i15 = i12 + iFloatToIntBits;
                        break;
                    }
                case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
                    if (!m35381t(obj, i17, i14)) {
                        break;
                    } else {
                        i12 = i15 * 53;
                        iFloatToIntBits = m35352m(obj, j11);
                        i15 = i12 + iFloatToIntBits;
                        break;
                    }
                case 64:
                    if (!m35381t(obj, i17, i14)) {
                        break;
                    } else {
                        i12 = i15 * 53;
                        iFloatToIntBits = m35352m(obj, j11);
                        i15 = i12 + iFloatToIntBits;
                        break;
                    }
                case 65:
                    if (!m35381t(obj, i17, i14)) {
                        break;
                    } else {
                        i11 = i15 * 53;
                        jDoubleToLongBits = m35353n(obj, j11);
                        Charset charset11 = AbstractC9576va.f29355a;
                        i15 = i11 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        break;
                    }
                case 66:
                    if (!m35381t(obj, i17, i14)) {
                        break;
                    } else {
                        i12 = i15 * 53;
                        iFloatToIntBits = m35352m(obj, j11);
                        i15 = i12 + iFloatToIntBits;
                        break;
                    }
                case 67:
                    if (!m35381t(obj, i17, i14)) {
                        break;
                    } else {
                        i11 = i15 * 53;
                        jDoubleToLongBits = m35353n(obj, j11);
                        Charset charset12 = AbstractC9576va.f29355a;
                        i15 = i11 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                        break;
                    }
                case 68:
                    if (!m35381t(obj, i17, i14)) {
                        break;
                    } else {
                        i12 = i15 * 53;
                        iFloatToIntBits = AbstractC9443nc.m35255s(obj, j11).hashCode();
                        i15 = i12 + iFloatToIntBits;
                        break;
                    }
            }
            i14 += 3;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9593wb
    /* renamed from: c */
    public final void mo35371c(Object obj, Object obj2) {
        m35349j(obj);
        obj2.getClass();
        int i11 = 0;
        while (true) {
            int[] iArr = this.f29222a;
            if (i11 >= iArr.length) {
                AbstractC9625yb.m36203d(this.f29231j, obj, obj2);
                if (this.f29227f) {
                    AbstractC9625yb.m36202c(this.f29232k, obj, obj2);
                    return;
                }
                return;
            }
            int iM35367M = m35367M(i11);
            int i12 = 1048575 & iM35367M;
            int iM35347O = m35347O(iM35367M);
            int i13 = iArr[i11];
            long j11 = i12;
            switch (iM35347O) {
                case 0:
                    if (!m35379r(obj2, i11)) {
                        break;
                    } else {
                        AbstractC9443nc.m35254r(obj, j11, AbstractC9443nc.m35253q(obj2, j11));
                        m35380s(obj, i11);
                        break;
                    }
                case 1:
                    if (!m35379r(obj2, i11)) {
                        break;
                    } else {
                        AbstractC9443nc.m35252p(obj, j11, AbstractC9443nc.m35251o(obj2, j11));
                        m35380s(obj, i11);
                        break;
                    }
                case 2:
                    if (!m35379r(obj2, i11)) {
                        break;
                    } else {
                        AbstractC9443nc.m35248l(obj, j11, AbstractC9443nc.m35247k(obj2, j11));
                        m35380s(obj, i11);
                        break;
                    }
                case 3:
                    if (!m35379r(obj2, i11)) {
                        break;
                    } else {
                        AbstractC9443nc.m35248l(obj, j11, AbstractC9443nc.m35247k(obj2, j11));
                        m35380s(obj, i11);
                        break;
                    }
                case 4:
                    if (!m35379r(obj2, i11)) {
                        break;
                    } else {
                        AbstractC9443nc.m35246j(obj, j11, AbstractC9443nc.m35245i(obj2, j11));
                        m35380s(obj, i11);
                        break;
                    }
                case 5:
                    if (!m35379r(obj2, i11)) {
                        break;
                    } else {
                        AbstractC9443nc.m35248l(obj, j11, AbstractC9443nc.m35247k(obj2, j11));
                        m35380s(obj, i11);
                        break;
                    }
                case 6:
                    if (!m35379r(obj2, i11)) {
                        break;
                    } else {
                        AbstractC9443nc.m35246j(obj, j11, AbstractC9443nc.m35245i(obj2, j11));
                        m35380s(obj, i11);
                        break;
                    }
                case 7:
                    if (!m35379r(obj2, i11)) {
                        break;
                    } else {
                        AbstractC9443nc.m35250n(obj, j11, AbstractC9443nc.m35249m(obj2, j11));
                        m35380s(obj, i11);
                        break;
                    }
                case 8:
                    if (!m35379r(obj2, i11)) {
                        break;
                    } else {
                        AbstractC9443nc.m35256t(obj, j11, AbstractC9443nc.m35255s(obj2, j11));
                        m35380s(obj, i11);
                        break;
                    }
                case 9:
                    m35358C(obj, obj2, i11);
                    break;
                case 10:
                    if (!m35379r(obj2, i11)) {
                        break;
                    } else {
                        AbstractC9443nc.m35256t(obj, j11, AbstractC9443nc.m35255s(obj2, j11));
                        m35380s(obj, i11);
                        break;
                    }
                case 11:
                    if (!m35379r(obj2, i11)) {
                        break;
                    } else {
                        AbstractC9443nc.m35246j(obj, j11, AbstractC9443nc.m35245i(obj2, j11));
                        m35380s(obj, i11);
                        break;
                    }
                case 12:
                    if (!m35379r(obj2, i11)) {
                        break;
                    } else {
                        AbstractC9443nc.m35246j(obj, j11, AbstractC9443nc.m35245i(obj2, j11));
                        m35380s(obj, i11);
                        break;
                    }
                case 13:
                    if (!m35379r(obj2, i11)) {
                        break;
                    } else {
                        AbstractC9443nc.m35246j(obj, j11, AbstractC9443nc.m35245i(obj2, j11));
                        m35380s(obj, i11);
                        break;
                    }
                case 14:
                    if (!m35379r(obj2, i11)) {
                        break;
                    } else {
                        AbstractC9443nc.m35248l(obj, j11, AbstractC9443nc.m35247k(obj2, j11));
                        m35380s(obj, i11);
                        break;
                    }
                case 15:
                    if (!m35379r(obj2, i11)) {
                        break;
                    } else {
                        AbstractC9443nc.m35246j(obj, j11, AbstractC9443nc.m35245i(obj2, j11));
                        m35380s(obj, i11);
                        break;
                    }
                case 16:
                    if (!m35379r(obj2, i11)) {
                        break;
                    } else {
                        AbstractC9443nc.m35248l(obj, j11, AbstractC9443nc.m35247k(obj2, j11));
                        m35380s(obj, i11);
                        break;
                    }
                case 17:
                    m35358C(obj, obj2, i11);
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
                    InterfaceC9560ua interfaceC9560uaMo35401F0 = (InterfaceC9560ua) AbstractC9443nc.m35255s(obj, j11);
                    InterfaceC9560ua interfaceC9560ua = (InterfaceC9560ua) AbstractC9443nc.m35255s(obj2, j11);
                    int size = interfaceC9560uaMo35401F0.size();
                    int size2 = interfaceC9560ua.size();
                    if (size > 0 && size2 > 0) {
                        if (!interfaceC9560uaMo35401F0.zza()) {
                            interfaceC9560uaMo35401F0 = interfaceC9560uaMo35401F0.mo35401F0(size2 + size);
                        }
                        interfaceC9560uaMo35401F0.addAll(interfaceC9560ua);
                    }
                    if (size > 0) {
                        interfaceC9560ua = interfaceC9560uaMo35401F0;
                    }
                    AbstractC9443nc.m35256t(obj, j11, interfaceC9560ua);
                    break;
                case C23082f.MEDIUM_LIMITED_APP_NUM /* 50 */:
                    AbstractC9325gc abstractC9325gc = AbstractC9625yb.f29474a;
                    AbstractC9443nc.m35256t(obj, j11, C9324gb.m34960a(AbstractC9443nc.m35255s(obj, j11), AbstractC9443nc.m35255s(obj2, j11)));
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
                    if (!m35381t(obj2, i13, i11)) {
                        break;
                    } else {
                        AbstractC9443nc.m35256t(obj, j11, AbstractC9443nc.m35255s(obj2, j11));
                        m35382u(obj, i13, i11);
                        break;
                    }
                case 60:
                    m35359D(obj, obj2, i11);
                    break;
                case 61:
                case 62:
                case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (!m35381t(obj2, i13, i11)) {
                        break;
                    } else {
                        AbstractC9443nc.m35256t(obj, j11, AbstractC9443nc.m35255s(obj2, j11));
                        m35382u(obj, i13, i11);
                        break;
                    }
                case 68:
                    m35359D(obj, obj2, i11);
                    break;
            }
            i11 += 3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00c5  */
    @Override // com.google.android.gms.internal.measurement.InterfaceC9593wb
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean mo35372d(java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C9459ob.mo35372d(java.lang.Object):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    @Override // com.google.android.gms.internal.measurement.InterfaceC9593wb
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo35373e(java.lang.Object r8) {
        /*
            r7 = this;
            boolean r0 = m35348i(r8)
            if (r0 != 0) goto L8
            goto L93
        L8:
            boolean r0 = r8 instanceof com.google.android.gms.internal.measurement.AbstractC9458oa
            r1 = 0
            if (r0 == 0) goto L1b
            r0 = r8
            com.google.android.gms.internal.measurement.oa r0 = (com.google.android.gms.internal.measurement.AbstractC9458oa) r0
            r2 = 2147483647(0x7fffffff, float:NaN)
            r0.m35343q(r2)
            r0.zza = r1
            r0.m35337k()
        L1b:
            int[] r0 = r7.f29222a
        L1d:
            int r2 = r0.length
            if (r1 >= r2) goto L85
            int r2 = r7.m35367M(r1)
            r3 = 1048575(0xfffff, float:1.469367E-39)
            r3 = r3 & r2
            int r2 = m35347O(r2)
            long r3 = (long) r3
            r5 = 9
            if (r2 == r5) goto L6f
            r5 = 60
            if (r2 == r5) goto L59
            r5 = 68
            if (r2 == r5) goto L59
            switch(r2) {
                case 17: goto L6f;
                case 18: goto L4f;
                case 19: goto L4f;
                case 20: goto L4f;
                case 21: goto L4f;
                case 22: goto L4f;
                case 23: goto L4f;
                case 24: goto L4f;
                case 25: goto L4f;
                case 26: goto L4f;
                case 27: goto L4f;
                case 28: goto L4f;
                case 29: goto L4f;
                case 30: goto L4f;
                case 31: goto L4f;
                case 32: goto L4f;
                case 33: goto L4f;
                case 34: goto L4f;
                case 35: goto L4f;
                case 36: goto L4f;
                case 37: goto L4f;
                case 38: goto L4f;
                case 39: goto L4f;
                case 40: goto L4f;
                case 41: goto L4f;
                case 42: goto L4f;
                case 43: goto L4f;
                case 44: goto L4f;
                case 45: goto L4f;
                case 46: goto L4f;
                case 47: goto L4f;
                case 48: goto L4f;
                case 49: goto L4f;
                case 50: goto L3d;
                default: goto L3c;
            }
        L3c:
            goto L82
        L3d:
            sun.misc.Unsafe r2 = com.google.android.gms.internal.measurement.C9459ob.f29221m
            java.lang.Object r5 = r2.getObject(r8, r3)
            if (r5 == 0) goto L82
            r6 = r5
            com.google.android.gms.internal.measurement.zznf r6 = (com.google.android.gms.internal.measurement.zznf) r6
            r6.zzd()
            r2.putObject(r8, r3, r5)
            goto L82
        L4f:
            java.lang.Object r2 = com.google.android.gms.internal.measurement.AbstractC9443nc.m35255s(r8, r3)
            com.google.android.gms.internal.measurement.ua r2 = (com.google.android.gms.internal.measurement.InterfaceC9560ua) r2
            r2.zzb()
            goto L82
        L59:
            r2 = r0[r1]
            boolean r2 = r7.m35381t(r8, r2, r1)
            if (r2 == 0) goto L82
            com.google.android.gms.internal.measurement.wb r2 = r7.m35360E(r1)
            sun.misc.Unsafe r5 = com.google.android.gms.internal.measurement.C9459ob.f29221m
            java.lang.Object r3 = r5.getObject(r8, r3)
            r2.mo35373e(r3)
            goto L82
        L6f:
            boolean r2 = r7.m35379r(r8, r1)
            if (r2 == 0) goto L82
            com.google.android.gms.internal.measurement.wb r2 = r7.m35360E(r1)
            sun.misc.Unsafe r5 = com.google.android.gms.internal.measurement.C9459ob.f29221m
            java.lang.Object r3 = r5.getObject(r8, r3)
            r2.mo35373e(r3)
        L82:
            int r1 = r1 + 3
            goto L1d
        L85:
            com.google.android.gms.internal.measurement.gc r0 = r7.f29231j
            r0.mo34962b(r8)
            boolean r0 = r7.f29227f
            if (r0 == 0) goto L93
            com.google.android.gms.internal.measurement.da r0 = r7.f29232k
            r0.mo34870a(r8)
        L93:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C9459ob.mo35373e(java.lang.Object):void");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9593wb
    /* renamed from: f */
    public final void mo35374f(Object obj, InterfaceC9494qc interfaceC9494qc) {
        int i11;
        C9459ob c9459ob = this;
        if (c9459ob.f29227f) {
            AbstractC0272a.m854a(obj);
            throw null;
        }
        int[] iArr = c9459ob.f29222a;
        Unsafe unsafe = f29221m;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 1048575;
        int i15 = 0;
        while (i13 < iArr.length) {
            int iM35367M = c9459ob.m35367M(i13);
            int iM35347O = m35347O(iM35367M);
            int i16 = iArr[i13];
            if (iM35347O <= 17) {
                int i17 = iArr[i13 + 2];
                int i18 = i17 & i12;
                if (i18 != i14) {
                    i15 = i18 == i12 ? 0 : unsafe.getInt(obj, i18);
                    i14 = i18;
                }
                i11 = 1 << (i17 >>> 20);
            } else {
                i11 = 0;
            }
            long j11 = iM35367M & i12;
            switch (iM35347O) {
                case 0:
                    if (c9459ob.m35378q(obj, i13, i14, i15, i11)) {
                        interfaceC9494qc.mo35453j(i16, AbstractC9443nc.m35253q(obj, j11));
                        continue;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    c9459ob = this;
                case 1:
                    if (c9459ob.m35378q(obj, i13, i14, i15, i11)) {
                        interfaceC9494qc.mo35459p(i16, AbstractC9443nc.m35251o(obj, j11));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    c9459ob = this;
                case 2:
                    if (c9459ob.m35378q(obj, i13, i14, i15, i11)) {
                        interfaceC9494qc.mo35447d(i16, unsafe.getLong(obj, j11));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    c9459ob = this;
                case 3:
                    if (c9459ob.m35378q(obj, i13, i14, i15, i11)) {
                        interfaceC9494qc.mo35467x(i16, unsafe.getLong(obj, j11));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    c9459ob = this;
                case 4:
                    if (c9459ob.m35378q(obj, i13, i14, i15, i11)) {
                        interfaceC9494qc.mo35468y(i16, unsafe.getInt(obj, j11));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    c9459ob = this;
                case 5:
                    if (c9459ob.m35378q(obj, i13, i14, i15, i11)) {
                        interfaceC9494qc.mo35460q(i16, unsafe.getLong(obj, j11));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    c9459ob = this;
                case 6:
                    if (c9459ob.m35378q(obj, i13, i14, i15, i11)) {
                        interfaceC9494qc.mo35464u(i16, unsafe.getInt(obj, j11));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    c9459ob = this;
                case 7:
                    if (c9459ob.m35378q(obj, i13, i14, i15, i11)) {
                        interfaceC9494qc.mo35441I(i16, AbstractC9443nc.m35249m(obj, j11));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    c9459ob = this;
                case 8:
                    if (c9459ob.m35378q(obj, i13, i14, i15, i11)) {
                        m35356x(i16, unsafe.getObject(obj, j11), interfaceC9494qc);
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    c9459ob = this;
                case 9:
                    if (c9459ob.m35378q(obj, i13, i14, i15, i11)) {
                        interfaceC9494qc.mo35444a(i16, unsafe.getObject(obj, j11), c9459ob.m35360E(i13));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    c9459ob = this;
                case 10:
                    if (c9459ob.m35378q(obj, i13, i14, i15, i11)) {
                        interfaceC9494qc.mo35462s(i16, (zzlg) unsafe.getObject(obj, j11));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    c9459ob = this;
                case 11:
                    if (c9459ob.m35378q(obj, i13, i14, i15, i11)) {
                        interfaceC9494qc.mo35436D(i16, unsafe.getInt(obj, j11));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    c9459ob = this;
                case 12:
                    if (c9459ob.m35378q(obj, i13, i14, i15, i11)) {
                        interfaceC9494qc.mo35457n(i16, unsafe.getInt(obj, j11));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    c9459ob = this;
                case 13:
                    if (c9459ob.m35378q(obj, i13, i14, i15, i11)) {
                        interfaceC9494qc.mo35445b(i16, unsafe.getInt(obj, j11));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    c9459ob = this;
                case 14:
                    if (c9459ob.m35378q(obj, i13, i14, i15, i11)) {
                        interfaceC9494qc.mo35458o(i16, unsafe.getLong(obj, j11));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    c9459ob = this;
                case 15:
                    if (c9459ob.m35378q(obj, i13, i14, i15, i11)) {
                        interfaceC9494qc.mo35438F(i16, unsafe.getInt(obj, j11));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    c9459ob = this;
                case 16:
                    if (c9459ob.m35378q(obj, i13, i14, i15, i11)) {
                        interfaceC9494qc.mo35448e(i16, unsafe.getLong(obj, j11));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    c9459ob = this;
                case 17:
                    if (c9459ob.m35378q(obj, i13, i14, i15, i11)) {
                        interfaceC9494qc.mo35446c(i16, unsafe.getObject(obj, j11), c9459ob.m35360E(i13));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i12 = 1048575;
                    c9459ob = this;
                case 18:
                    AbstractC9625yb.m36205f(iArr[i13], (List) unsafe.getObject(obj, j11), interfaceC9494qc, false);
                    continue;
                    i13 += 3;
                    i12 = 1048575;
                    c9459ob = this;
                case 19:
                    AbstractC9625yb.m36206g(iArr[i13], (List) unsafe.getObject(obj, j11), interfaceC9494qc, false);
                    continue;
                    i13 += 3;
                    i12 = 1048575;
                    c9459ob = this;
                case 20:
                    AbstractC9625yb.m36207h(iArr[i13], (List) unsafe.getObject(obj, j11), interfaceC9494qc, false);
                    continue;
                    i13 += 3;
                    i12 = 1048575;
                    c9459ob = this;
                case 21:
                    AbstractC9625yb.m36208i(iArr[i13], (List) unsafe.getObject(obj, j11), interfaceC9494qc, false);
                    continue;
                    i13 += 3;
                    i12 = 1048575;
                    c9459ob = this;
                case 22:
                    AbstractC9625yb.m36212m(iArr[i13], (List) unsafe.getObject(obj, j11), interfaceC9494qc, false);
                    continue;
                    i13 += 3;
                    i12 = 1048575;
                    c9459ob = this;
                case 23:
                    AbstractC9625yb.m36210k(iArr[i13], (List) unsafe.getObject(obj, j11), interfaceC9494qc, false);
                    continue;
                    i13 += 3;
                    i12 = 1048575;
                    c9459ob = this;
                case 24:
                    AbstractC9625yb.m36215p(iArr[i13], (List) unsafe.getObject(obj, j11), interfaceC9494qc, false);
                    continue;
                    i13 += 3;
                    i12 = 1048575;
                    c9459ob = this;
                case 25:
                    AbstractC9625yb.m36218s(iArr[i13], (List) unsafe.getObject(obj, j11), interfaceC9494qc, false);
                    continue;
                    i13 += 3;
                    i12 = 1048575;
                    c9459ob = this;
                case 26:
                    int i19 = iArr[i13];
                    List list = (List) unsafe.getObject(obj, j11);
                    AbstractC9325gc abstractC9325gc = AbstractC9625yb.f29474a;
                    if (list != null && !list.isEmpty()) {
                        interfaceC9494qc.mo35437E(i19, list);
                        break;
                    }
                    break;
                case C16177c9.f47433J /* 27 */:
                    int i21 = iArr[i13];
                    List list2 = (List) unsafe.getObject(obj, j11);
                    InterfaceC9593wb interfaceC9593wbM35360E = c9459ob.m35360E(i13);
                    AbstractC9325gc abstractC9325gc2 = AbstractC9625yb.f29474a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i22 = 0; i22 < list2.size(); i22++) {
                            ((C9623y9) interfaceC9494qc).mo35444a(i21, list2.get(i22), interfaceC9593wbM35360E);
                        }
                        break;
                    }
                    break;
                case 28:
                    int i23 = iArr[i13];
                    List list3 = (List) unsafe.getObject(obj, j11);
                    AbstractC9325gc abstractC9325gc3 = AbstractC9625yb.f29474a;
                    if (list3 != null && !list3.isEmpty()) {
                        interfaceC9494qc.mo35434B(i23, list3);
                        break;
                    }
                    break;
                case C16177c9.f47434K /* 29 */:
                    AbstractC9625yb.m36213n(iArr[i13], (List) unsafe.getObject(obj, j11), interfaceC9494qc, false);
                    continue;
                    i13 += 3;
                    i12 = 1048575;
                    c9459ob = this;
                case C23082f.HIGH_LIMITED_APP_NUM /* 30 */:
                    AbstractC9625yb.m36217r(iArr[i13], (List) unsafe.getObject(obj, j11), interfaceC9494qc, false);
                    continue;
                    i13 += 3;
                    i12 = 1048575;
                    c9459ob = this;
                case 31:
                    AbstractC9625yb.m36216q(iArr[i13], (List) unsafe.getObject(obj, j11), interfaceC9494qc, false);
                    continue;
                    i13 += 3;
                    i12 = 1048575;
                    c9459ob = this;
                case 32:
                    AbstractC9625yb.m36211l(iArr[i13], (List) unsafe.getObject(obj, j11), interfaceC9494qc, false);
                    continue;
                    i13 += 3;
                    i12 = 1048575;
                    c9459ob = this;
                case 33:
                    AbstractC9625yb.m36214o(iArr[i13], (List) unsafe.getObject(obj, j11), interfaceC9494qc, false);
                    continue;
                    i13 += 3;
                    i12 = 1048575;
                    c9459ob = this;
                case 34:
                    AbstractC9625yb.m36209j(iArr[i13], (List) unsafe.getObject(obj, j11), interfaceC9494qc, false);
                    continue;
                    i13 += 3;
                    i12 = 1048575;
                    c9459ob = this;
                case C16177c9.f47435L /* 35 */:
                    AbstractC9625yb.m36205f(iArr[i13], (List) unsafe.getObject(obj, j11), interfaceC9494qc, true);
                    break;
                case 36:
                    AbstractC9625yb.m36206g(iArr[i13], (List) unsafe.getObject(obj, j11), interfaceC9494qc, true);
                    break;
                case 37:
                    AbstractC9625yb.m36207h(iArr[i13], (List) unsafe.getObject(obj, j11), interfaceC9494qc, true);
                    break;
                case C16177c9.f47436M /* 38 */:
                    AbstractC9625yb.m36208i(iArr[i13], (List) unsafe.getObject(obj, j11), interfaceC9494qc, true);
                    break;
                case 39:
                    AbstractC9625yb.m36212m(iArr[i13], (List) unsafe.getObject(obj, j11), interfaceC9494qc, true);
                    break;
                case 40:
                    AbstractC9625yb.m36210k(iArr[i13], (List) unsafe.getObject(obj, j11), interfaceC9494qc, true);
                    break;
                case 41:
                    AbstractC9625yb.m36215p(iArr[i13], (List) unsafe.getObject(obj, j11), interfaceC9494qc, true);
                    break;
                case C16177c9.f47438O /* 42 */:
                    AbstractC9625yb.m36218s(iArr[i13], (List) unsafe.getObject(obj, j11), interfaceC9494qc, true);
                    break;
                case 43:
                    AbstractC9625yb.m36213n(iArr[i13], (List) unsafe.getObject(obj, j11), interfaceC9494qc, true);
                    break;
                case 44:
                    AbstractC9625yb.m36217r(iArr[i13], (List) unsafe.getObject(obj, j11), interfaceC9494qc, true);
                    break;
                case 45:
                    AbstractC9625yb.m36216q(iArr[i13], (List) unsafe.getObject(obj, j11), interfaceC9494qc, true);
                    break;
                case 46:
                    AbstractC9625yb.m36211l(iArr[i13], (List) unsafe.getObject(obj, j11), interfaceC9494qc, true);
                    break;
                case 47:
                    AbstractC9625yb.m36214o(iArr[i13], (List) unsafe.getObject(obj, j11), interfaceC9494qc, true);
                    break;
                case 48:
                    AbstractC9625yb.m36209j(iArr[i13], (List) unsafe.getObject(obj, j11), interfaceC9494qc, true);
                    break;
                case 49:
                    int i24 = iArr[i13];
                    List list4 = (List) unsafe.getObject(obj, j11);
                    InterfaceC9593wb interfaceC9593wbM35360E2 = c9459ob.m35360E(i13);
                    AbstractC9325gc abstractC9325gc4 = AbstractC9625yb.f29474a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i25 = 0; i25 < list4.size(); i25++) {
                            ((C9623y9) interfaceC9494qc).mo35446c(i24, list4.get(i25), interfaceC9593wbM35360E2);
                        }
                        break;
                    }
                    break;
                case C23082f.MEDIUM_LIMITED_APP_NUM /* 50 */:
                    Object object = unsafe.getObject(obj, j11);
                    if (object != null) {
                        interfaceC9494qc.mo35454k(i16, ((C9307fb) c9459ob.m35361F(i13)).m34941e(), (zznf) object);
                        break;
                    }
                    break;
                case 51:
                    if (c9459ob.m35381t(obj, i16, i13)) {
                        interfaceC9494qc.mo35453j(i16, m35350k(obj, j11));
                        break;
                    }
                    break;
                case 52:
                    if (c9459ob.m35381t(obj, i16, i13)) {
                        interfaceC9494qc.mo35459p(i16, m35351l(obj, j11));
                        break;
                    }
                    break;
                case 53:
                    if (c9459ob.m35381t(obj, i16, i13)) {
                        interfaceC9494qc.mo35447d(i16, m35353n(obj, j11));
                        break;
                    }
                    break;
                case 54:
                    if (c9459ob.m35381t(obj, i16, i13)) {
                        interfaceC9494qc.mo35467x(i16, m35353n(obj, j11));
                        break;
                    }
                    break;
                case 55:
                    if (c9459ob.m35381t(obj, i16, i13)) {
                        interfaceC9494qc.mo35468y(i16, m35352m(obj, j11));
                        break;
                    }
                    break;
                case 56:
                    if (c9459ob.m35381t(obj, i16, i13)) {
                        interfaceC9494qc.mo35460q(i16, m35353n(obj, j11));
                        break;
                    }
                    break;
                case 57:
                    if (c9459ob.m35381t(obj, i16, i13)) {
                        interfaceC9494qc.mo35464u(i16, m35352m(obj, j11));
                        break;
                    }
                    break;
                case 58:
                    if (c9459ob.m35381t(obj, i16, i13)) {
                        interfaceC9494qc.mo35441I(i16, m35354o(obj, j11));
                        break;
                    }
                    break;
                case 59:
                    if (c9459ob.m35381t(obj, i16, i13)) {
                        m35356x(i16, unsafe.getObject(obj, j11), interfaceC9494qc);
                        break;
                    }
                    break;
                case 60:
                    if (c9459ob.m35381t(obj, i16, i13)) {
                        interfaceC9494qc.mo35444a(i16, unsafe.getObject(obj, j11), c9459ob.m35360E(i13));
                        break;
                    }
                    break;
                case 61:
                    if (c9459ob.m35381t(obj, i16, i13)) {
                        interfaceC9494qc.mo35462s(i16, (zzlg) unsafe.getObject(obj, j11));
                        break;
                    }
                    break;
                case 62:
                    if (c9459ob.m35381t(obj, i16, i13)) {
                        interfaceC9494qc.mo35436D(i16, m35352m(obj, j11));
                        break;
                    }
                    break;
                case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
                    if (c9459ob.m35381t(obj, i16, i13)) {
                        interfaceC9494qc.mo35457n(i16, m35352m(obj, j11));
                        break;
                    }
                    break;
                case 64:
                    if (c9459ob.m35381t(obj, i16, i13)) {
                        interfaceC9494qc.mo35445b(i16, m35352m(obj, j11));
                        break;
                    }
                    break;
                case 65:
                    if (c9459ob.m35381t(obj, i16, i13)) {
                        interfaceC9494qc.mo35458o(i16, m35353n(obj, j11));
                        break;
                    }
                    break;
                case 66:
                    if (c9459ob.m35381t(obj, i16, i13)) {
                        interfaceC9494qc.mo35438F(i16, m35352m(obj, j11));
                        break;
                    }
                    break;
                case 67:
                    if (c9459ob.m35381t(obj, i16, i13)) {
                        interfaceC9494qc.mo35448e(i16, m35353n(obj, j11));
                        break;
                    }
                    break;
                case 68:
                    if (c9459ob.m35381t(obj, i16, i13)) {
                        interfaceC9494qc.mo35446c(i16, unsafe.getObject(obj, j11), c9459ob.m35360E(i13));
                        break;
                    }
                    break;
            }
            i13 += 3;
            i12 = 1048575;
            c9459ob = this;
        }
        ((AbstractC9458oa) obj).zzc.m35006f(interfaceC9494qc);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9593wb
    /* renamed from: g */
    public final void mo35375g(Object obj, byte[] bArr, int i11, int i12, C9406l9 c9406l9) {
        m35384z(obj, bArr, i11, i12, 0, c9406l9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9593wb
    /* renamed from: h */
    public final boolean mo35376h(Object obj, Object obj2) {
        boolean zM36201b;
        for (int i11 = 0; i11 < this.f29222a.length; i11 += 3) {
            int iM35367M = m35367M(i11);
            long j11 = iM35367M & 1048575;
            switch (m35347O(iM35367M)) {
                case 0:
                    if (!m35377p(obj, obj2, i11) || Double.doubleToLongBits(AbstractC9443nc.m35253q(obj, j11)) != Double.doubleToLongBits(AbstractC9443nc.m35253q(obj2, j11))) {
                        return false;
                    }
                    continue;
                    break;
                case 1:
                    if (!m35377p(obj, obj2, i11) || Float.floatToIntBits(AbstractC9443nc.m35251o(obj, j11)) != Float.floatToIntBits(AbstractC9443nc.m35251o(obj2, j11))) {
                        return false;
                    }
                    continue;
                    break;
                case 2:
                    if (!m35377p(obj, obj2, i11) || AbstractC9443nc.m35247k(obj, j11) != AbstractC9443nc.m35247k(obj2, j11)) {
                        return false;
                    }
                    continue;
                    break;
                case 3:
                    if (!m35377p(obj, obj2, i11) || AbstractC9443nc.m35247k(obj, j11) != AbstractC9443nc.m35247k(obj2, j11)) {
                        return false;
                    }
                    continue;
                    break;
                case 4:
                    if (!m35377p(obj, obj2, i11) || AbstractC9443nc.m35245i(obj, j11) != AbstractC9443nc.m35245i(obj2, j11)) {
                        return false;
                    }
                    continue;
                    break;
                case 5:
                    if (!m35377p(obj, obj2, i11) || AbstractC9443nc.m35247k(obj, j11) != AbstractC9443nc.m35247k(obj2, j11)) {
                        return false;
                    }
                    continue;
                    break;
                case 6:
                    if (!m35377p(obj, obj2, i11) || AbstractC9443nc.m35245i(obj, j11) != AbstractC9443nc.m35245i(obj2, j11)) {
                        return false;
                    }
                    continue;
                    break;
                case 7:
                    if (!m35377p(obj, obj2, i11) || AbstractC9443nc.m35249m(obj, j11) != AbstractC9443nc.m35249m(obj2, j11)) {
                        return false;
                    }
                    continue;
                    break;
                case 8:
                    if (!m35377p(obj, obj2, i11) || !AbstractC9625yb.m36201b(AbstractC9443nc.m35255s(obj, j11), AbstractC9443nc.m35255s(obj2, j11))) {
                        return false;
                    }
                    continue;
                    break;
                case 9:
                    if (!m35377p(obj, obj2, i11) || !AbstractC9625yb.m36201b(AbstractC9443nc.m35255s(obj, j11), AbstractC9443nc.m35255s(obj2, j11))) {
                        return false;
                    }
                    continue;
                    break;
                case 10:
                    if (!m35377p(obj, obj2, i11) || !AbstractC9625yb.m36201b(AbstractC9443nc.m35255s(obj, j11), AbstractC9443nc.m35255s(obj2, j11))) {
                        return false;
                    }
                    continue;
                    break;
                case 11:
                    if (!m35377p(obj, obj2, i11) || AbstractC9443nc.m35245i(obj, j11) != AbstractC9443nc.m35245i(obj2, j11)) {
                        return false;
                    }
                    continue;
                    break;
                case 12:
                    if (!m35377p(obj, obj2, i11) || AbstractC9443nc.m35245i(obj, j11) != AbstractC9443nc.m35245i(obj2, j11)) {
                        return false;
                    }
                    continue;
                    break;
                case 13:
                    if (!m35377p(obj, obj2, i11) || AbstractC9443nc.m35245i(obj, j11) != AbstractC9443nc.m35245i(obj2, j11)) {
                        return false;
                    }
                    continue;
                    break;
                case 14:
                    if (!m35377p(obj, obj2, i11) || AbstractC9443nc.m35247k(obj, j11) != AbstractC9443nc.m35247k(obj2, j11)) {
                        return false;
                    }
                    continue;
                    break;
                case 15:
                    if (!m35377p(obj, obj2, i11) || AbstractC9443nc.m35245i(obj, j11) != AbstractC9443nc.m35245i(obj2, j11)) {
                        return false;
                    }
                    continue;
                    break;
                case 16:
                    if (!m35377p(obj, obj2, i11) || AbstractC9443nc.m35247k(obj, j11) != AbstractC9443nc.m35247k(obj2, j11)) {
                        return false;
                    }
                    continue;
                    break;
                case 17:
                    if (!m35377p(obj, obj2, i11) || !AbstractC9625yb.m36201b(AbstractC9443nc.m35255s(obj, j11), AbstractC9443nc.m35255s(obj2, j11))) {
                        return false;
                    }
                    continue;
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
                    zM36201b = AbstractC9625yb.m36201b(AbstractC9443nc.m35255s(obj, j11), AbstractC9443nc.m35255s(obj2, j11));
                    break;
                case C23082f.MEDIUM_LIMITED_APP_NUM /* 50 */:
                    zM36201b = AbstractC9625yb.m36201b(AbstractC9443nc.m35255s(obj, j11), AbstractC9443nc.m35255s(obj2, j11));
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
                    long jM35368N = m35368N(i11) & 1048575;
                    if (AbstractC9443nc.m35245i(obj, jM35368N) != AbstractC9443nc.m35245i(obj2, jM35368N) || !AbstractC9625yb.m36201b(AbstractC9443nc.m35255s(obj, j11), AbstractC9443nc.m35255s(obj2, j11))) {
                        return false;
                    }
                    continue;
                    break;
                default:
            }
            if (!zM36201b) {
                return false;
            }
        }
        if (!((AbstractC9458oa) obj).zzc.equals(((AbstractC9458oa) obj2).zzc)) {
            return false;
        }
        if (!this.f29227f) {
            return true;
        }
        AbstractC0272a.m854a(obj);
        throw null;
    }

    /* renamed from: p */
    public final boolean m35377p(Object obj, Object obj2, int i11) {
        return m35379r(obj, i11) == m35379r(obj2, i11);
    }

    /* renamed from: q */
    public final boolean m35378q(Object obj, int i11, int i12, int i13, int i14) {
        return i12 == 1048575 ? m35379r(obj, i11) : (i13 & i14) != 0;
    }

    /* renamed from: r */
    public final boolean m35379r(Object obj, int i11) {
        int iM35368N = m35368N(i11);
        long j11 = iM35368N & 1048575;
        if (j11 != 1048575) {
            return (AbstractC9443nc.m35245i(obj, j11) & (1 << (iM35368N >>> 20))) != 0;
        }
        int iM35367M = m35367M(i11);
        long j12 = iM35367M & 1048575;
        switch (m35347O(iM35367M)) {
            case 0:
                return Double.doubleToRawLongBits(AbstractC9443nc.m35253q(obj, j12)) != 0;
            case 1:
                return Float.floatToRawIntBits(AbstractC9443nc.m35251o(obj, j12)) != 0;
            case 2:
                return AbstractC9443nc.m35247k(obj, j12) != 0;
            case 3:
                return AbstractC9443nc.m35247k(obj, j12) != 0;
            case 4:
                return AbstractC9443nc.m35245i(obj, j12) != 0;
            case 5:
                return AbstractC9443nc.m35247k(obj, j12) != 0;
            case 6:
                return AbstractC9443nc.m35245i(obj, j12) != 0;
            case 7:
                return AbstractC9443nc.m35249m(obj, j12);
            case 8:
                Object objM35255s = AbstractC9443nc.m35255s(obj, j12);
                if (objM35255s instanceof String) {
                    return !((String) objM35255s).isEmpty();
                }
                if (objM35255s instanceof zzlg) {
                    return !zzlg.zzb.equals(objM35255s);
                }
                throw new IllegalArgumentException();
            case 9:
                return AbstractC9443nc.m35255s(obj, j12) != null;
            case 10:
                return !zzlg.zzb.equals(AbstractC9443nc.m35255s(obj, j12));
            case 11:
                return AbstractC9443nc.m35245i(obj, j12) != 0;
            case 12:
                return AbstractC9443nc.m35245i(obj, j12) != 0;
            case 13:
                return AbstractC9443nc.m35245i(obj, j12) != 0;
            case 14:
                return AbstractC9443nc.m35247k(obj, j12) != 0;
            case 15:
                return AbstractC9443nc.m35245i(obj, j12) != 0;
            case 16:
                return AbstractC9443nc.m35247k(obj, j12) != 0;
            case 17:
                return AbstractC9443nc.m35255s(obj, j12) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    /* renamed from: s */
    public final void m35380s(Object obj, int i11) {
        int iM35368N = m35368N(i11);
        long j11 = 1048575 & iM35368N;
        if (j11 == 1048575) {
            return;
        }
        AbstractC9443nc.m35246j(obj, j11, (1 << (iM35368N >>> 20)) | AbstractC9443nc.m35245i(obj, j11));
    }

    /* renamed from: t */
    public final boolean m35381t(Object obj, int i11, int i12) {
        return AbstractC9443nc.m35245i(obj, (long) (m35368N(i12) & 1048575)) == i11;
    }

    /* renamed from: u */
    public final void m35382u(Object obj, int i11, int i12) {
        AbstractC9443nc.m35246j(obj, m35368N(i12) & 1048575, i11);
    }

    /* renamed from: v */
    public final int m35383v(int i11, int i12) {
        int[] iArr = this.f29222a;
        int length = (iArr.length / 3) - 1;
        while (i12 <= length) {
            int i13 = (length + i12) >>> 1;
            int i14 = i13 * 3;
            int i15 = iArr[i14];
            if (i11 == i15) {
                return i14;
            }
            if (i11 < i15) {
                length = i13 - 1;
            } else {
                i12 = i13 + 1;
            }
        }
        return -1;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* renamed from: z */
    public final int m35384z(java.lang.Object r36, byte[] r37, int r38, int r39, int r40, com.google.android.gms.internal.measurement.C9406l9 r41) {
        /*
            Method dump skipped, instructions count: 3962
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C9459ob.m35384z(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.l9):int");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9593wb
    public final Object zza() {
        return ((AbstractC9458oa) this.f29226e).m35338l();
    }
}
