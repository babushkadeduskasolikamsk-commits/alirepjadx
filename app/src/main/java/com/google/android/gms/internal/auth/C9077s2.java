package com.google.android.gms.internal.auth;

import android.support.v4.media.AbstractC0272a;
import com.p125uc.webview.export.extension.UCCore;
import io.appmetrica.analytics.impl.C16177c9;
import java.lang.reflect.Field;
import java.util.Arrays;
import kotlin.KotlinVersion;
import p764y.C23082f;
import sun.misc.Unsafe;

/* renamed from: com.google.android.gms.internal.auth.s2 */
/* loaded from: classes5.dex */
public final class C9077s2 implements InterfaceC8983b3 {

    /* renamed from: o */
    public static final int[] f28716o = new int[0];

    /* renamed from: p */
    public static final Unsafe f28717p = AbstractC9068q3.m34500g();

    /* renamed from: a */
    public final int[] f28718a;

    /* renamed from: b */
    public final Object[] f28719b;

    /* renamed from: c */
    public final int f28720c;

    /* renamed from: d */
    public final int f28721d;

    /* renamed from: e */
    public final InterfaceC9062p2 f28722e;

    /* renamed from: f */
    public final boolean f28723f;

    /* renamed from: g */
    public final int[] f28724g;

    /* renamed from: h */
    public final int f28725h;

    /* renamed from: i */
    public final int f28726i;

    /* renamed from: j */
    public final AbstractC9012g2 f28727j;

    /* renamed from: k */
    public final AbstractC9007f3 f28728k;

    /* renamed from: l */
    public final AbstractC9056o1 f28729l;

    /* renamed from: m */
    public final C9092v2 f28730m;

    /* renamed from: n */
    public final C9036k2 f28731n;

    public C9077s2(int[] iArr, Object[] objArr, int i11, int i12, InterfaceC9062p2 interfaceC9062p2, boolean z11, boolean z12, int[] iArr2, int i13, int i14, C9092v2 c9092v2, AbstractC9012g2 abstractC9012g2, AbstractC9007f3 abstractC9007f3, AbstractC9056o1 abstractC9056o1, C9036k2 c9036k2, byte[] bArr) {
        this.f28718a = iArr;
        this.f28719b = objArr;
        this.f28720c = i11;
        this.f28721d = i12;
        this.f28723f = z11;
        this.f28724g = iArr2;
        this.f28725h = i13;
        this.f28726i = i14;
        this.f28730m = c9092v2;
        this.f28727j = abstractC9012g2;
        this.f28728k = abstractC9007f3;
        this.f28729l = abstractC9056o1;
        this.f28722e = interfaceC9062p2;
        this.f28731n = c9036k2;
    }

    /* renamed from: E */
    public static int m34530E(int i11) {
        return (i11 >>> 20) & KotlinVersion.MAX_COMPONENT_VALUE;
    }

    /* renamed from: G */
    public static long m34531G(Object obj, long j11) {
        return ((Long) AbstractC9068q3.m34499f(obj, j11)).longValue();
    }

    /* renamed from: h */
    public static Field m34532h(Class cls, String str) {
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
    public static boolean m34533p(Object obj, int i11, InterfaceC8983b3 interfaceC8983b3) {
        return interfaceC8983b3.mo34395g(AbstractC9068q3.m34499f(obj, i11 & 1048575));
    }

    /* renamed from: s */
    public static C9013g3 m34534s(Object obj) {
        AbstractC9086u1 abstractC9086u1 = (AbstractC9086u1) obj;
        C9013g3 c9013g3 = abstractC9086u1.zzc;
        if (c9013g3 != C9013g3.m34426a()) {
            return c9013g3;
        }
        C9013g3 c9013g3M34428c = C9013g3.m34428c();
        abstractC9086u1.zzc = c9013g3M34428c;
        return c9013g3M34428c;
    }

    /* renamed from: t */
    public static C9077s2 m34535t(Class cls, InterfaceC9047m2 interfaceC9047m2, C9092v2 c9092v2, AbstractC9012g2 abstractC9012g2, AbstractC9007f3 abstractC9007f3, AbstractC9056o1 abstractC9056o1, C9036k2 c9036k2) {
        if (interfaceC9047m2 instanceof C8977a3) {
            return m34536u((C8977a3) interfaceC9047m2, c9092v2, abstractC9012g2, abstractC9007f3, abstractC9056o1, c9036k2);
        }
        AbstractC0272a.m854a(interfaceC9047m2);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x038b  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.gms.internal.auth.C9077s2 m34536u(com.google.android.gms.internal.auth.C8977a3 r34, com.google.android.gms.internal.auth.C9092v2 r35, com.google.android.gms.internal.auth.AbstractC9012g2 r36, com.google.android.gms.internal.auth.AbstractC9007f3 r37, com.google.android.gms.internal.auth.AbstractC9056o1 r38, com.google.android.gms.internal.auth.C9036k2 r39) {
        /*
            Method dump skipped, instructions count: 994
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.C9077s2.m34536u(com.google.android.gms.internal.auth.a3, com.google.android.gms.internal.auth.v2, com.google.android.gms.internal.auth.g2, com.google.android.gms.internal.auth.f3, com.google.android.gms.internal.auth.o1, com.google.android.gms.internal.auth.k2):com.google.android.gms.internal.auth.s2");
    }

    /* renamed from: v */
    public static int m34537v(Object obj, long j11) {
        return ((Integer) AbstractC9068q3.m34499f(obj, j11)).intValue();
    }

    /* renamed from: A */
    public final int m34538A(int i11) {
        if (i11 < this.f28720c || i11 > this.f28721d) {
            return -1;
        }
        return m34541D(i11, 0);
    }

    /* renamed from: B */
    public final int m34539B(int i11, int i12) {
        if (i11 < this.f28720c || i11 > this.f28721d) {
            return -1;
        }
        return m34541D(i11, i12);
    }

    /* renamed from: C */
    public final int m34540C(int i11) {
        return this.f28718a[i11 + 2];
    }

    /* renamed from: D */
    public final int m34541D(int i11, int i12) {
        int length = (this.f28718a.length / 3) - 1;
        while (i12 <= length) {
            int i13 = (length + i12) >>> 1;
            int i14 = i13 * 3;
            int i15 = this.f28718a[i14];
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

    /* renamed from: F */
    public final int m34542F(int i11) {
        return this.f28718a[i11 + 1];
    }

    /* renamed from: H */
    public final InterfaceC9091v1 m34543H(int i11) {
        int i12 = i11 / 3;
        AbstractC0272a.m854a(this.f28719b[i12 + i12 + 1]);
        return null;
    }

    /* renamed from: I */
    public final InterfaceC8983b3 m34544I(int i11) {
        int i12 = i11 / 3;
        int i13 = i12 + i12;
        InterfaceC8983b3 interfaceC8983b3 = (InterfaceC8983b3) this.f28719b[i13];
        if (interfaceC8983b3 != null) {
            return interfaceC8983b3;
        }
        InterfaceC8983b3 interfaceC8983b3M34606b = C9107y2.m34605a().m34606b((Class) this.f28719b[i13 + 1]);
        this.f28719b[i13] = interfaceC8983b3M34606b;
        return interfaceC8983b3M34606b;
    }

    /* renamed from: J */
    public final Object m34545J(int i11) {
        int i12 = i11 / 3;
        return this.f28719b[i12 + i12];
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC8983b3
    /* renamed from: a */
    public final void mo34389a(Object obj) {
        int i11;
        int i12 = this.f28725h;
        while (true) {
            i11 = this.f28726i;
            if (i12 >= i11) {
                break;
            }
            long jM34542F = m34542F(this.f28724g[i12]) & 1048575;
            Object objM34499f = AbstractC9068q3.m34499f(obj, jM34542F);
            if (objM34499f != null) {
                ((zzfq) objM34499f).zzc();
                AbstractC9068q3.m34509p(obj, jM34542F, objM34499f);
            }
            i12++;
        }
        int length = this.f28724g.length;
        while (i11 < length) {
            this.f28727j.mo34398a(obj, this.f28724g[i11]);
            i11++;
        }
        this.f28728k.mo34419e(obj);
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC8983b3
    /* renamed from: b */
    public final int mo34390b(Object obj) {
        int i11;
        int iM34594c;
        int length = this.f28718a.length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int iM34542F = m34542F(i13);
            int i14 = this.f28718a[i13];
            long j11 = 1048575 & iM34542F;
            int iHashCode = 37;
            switch (m34530E(iM34542F)) {
                case 0:
                    i11 = i12 * 53;
                    iM34594c = AbstractC9101x1.m34594c(Double.doubleToLongBits(AbstractC9068q3.m34494a(obj, j11)));
                    i12 = i11 + iM34594c;
                    break;
                case 1:
                    i11 = i12 * 53;
                    iM34594c = Float.floatToIntBits(AbstractC9068q3.m34495b(obj, j11));
                    i12 = i11 + iM34594c;
                    break;
                case 2:
                    i11 = i12 * 53;
                    iM34594c = AbstractC9101x1.m34594c(AbstractC9068q3.m34497d(obj, j11));
                    i12 = i11 + iM34594c;
                    break;
                case 3:
                    i11 = i12 * 53;
                    iM34594c = AbstractC9101x1.m34594c(AbstractC9068q3.m34497d(obj, j11));
                    i12 = i11 + iM34594c;
                    break;
                case 4:
                    i11 = i12 * 53;
                    iM34594c = AbstractC9068q3.m34496c(obj, j11);
                    i12 = i11 + iM34594c;
                    break;
                case 5:
                    i11 = i12 * 53;
                    iM34594c = AbstractC9101x1.m34594c(AbstractC9068q3.m34497d(obj, j11));
                    i12 = i11 + iM34594c;
                    break;
                case 6:
                    i11 = i12 * 53;
                    iM34594c = AbstractC9068q3.m34496c(obj, j11);
                    i12 = i11 + iM34594c;
                    break;
                case 7:
                    i11 = i12 * 53;
                    iM34594c = AbstractC9101x1.m34592a(AbstractC9068q3.m34513t(obj, j11));
                    i12 = i11 + iM34594c;
                    break;
                case 8:
                    i11 = i12 * 53;
                    iM34594c = ((String) AbstractC9068q3.m34499f(obj, j11)).hashCode();
                    i12 = i11 + iM34594c;
                    break;
                case 9:
                    Object objM34499f = AbstractC9068q3.m34499f(obj, j11);
                    if (objM34499f != null) {
                        iHashCode = objM34499f.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode;
                    break;
                case 10:
                    i11 = i12 * 53;
                    iM34594c = AbstractC9068q3.m34499f(obj, j11).hashCode();
                    i12 = i11 + iM34594c;
                    break;
                case 11:
                    i11 = i12 * 53;
                    iM34594c = AbstractC9068q3.m34496c(obj, j11);
                    i12 = i11 + iM34594c;
                    break;
                case 12:
                    i11 = i12 * 53;
                    iM34594c = AbstractC9068q3.m34496c(obj, j11);
                    i12 = i11 + iM34594c;
                    break;
                case 13:
                    i11 = i12 * 53;
                    iM34594c = AbstractC9068q3.m34496c(obj, j11);
                    i12 = i11 + iM34594c;
                    break;
                case 14:
                    i11 = i12 * 53;
                    iM34594c = AbstractC9101x1.m34594c(AbstractC9068q3.m34497d(obj, j11));
                    i12 = i11 + iM34594c;
                    break;
                case 15:
                    i11 = i12 * 53;
                    iM34594c = AbstractC9068q3.m34496c(obj, j11);
                    i12 = i11 + iM34594c;
                    break;
                case 16:
                    i11 = i12 * 53;
                    iM34594c = AbstractC9101x1.m34594c(AbstractC9068q3.m34497d(obj, j11));
                    i12 = i11 + iM34594c;
                    break;
                case 17:
                    Object objM34499f2 = AbstractC9068q3.m34499f(obj, j11);
                    if (objM34499f2 != null) {
                        iHashCode = objM34499f2.hashCode();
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
                    iM34594c = AbstractC9068q3.m34499f(obj, j11).hashCode();
                    i12 = i11 + iM34594c;
                    break;
                case C23082f.MEDIUM_LIMITED_APP_NUM /* 50 */:
                    i11 = i12 * 53;
                    iM34594c = AbstractC9068q3.m34499f(obj, j11).hashCode();
                    i12 = i11 + iM34594c;
                    break;
                case 51:
                    if (m34553q(obj, i14, i13)) {
                        i11 = i12 * 53;
                        iM34594c = AbstractC9101x1.m34594c(Double.doubleToLongBits(((Double) AbstractC9068q3.m34499f(obj, j11)).doubleValue()));
                        i12 = i11 + iM34594c;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (m34553q(obj, i14, i13)) {
                        i11 = i12 * 53;
                        iM34594c = Float.floatToIntBits(((Float) AbstractC9068q3.m34499f(obj, j11)).floatValue());
                        i12 = i11 + iM34594c;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (m34553q(obj, i14, i13)) {
                        i11 = i12 * 53;
                        iM34594c = AbstractC9101x1.m34594c(m34531G(obj, j11));
                        i12 = i11 + iM34594c;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (m34553q(obj, i14, i13)) {
                        i11 = i12 * 53;
                        iM34594c = AbstractC9101x1.m34594c(m34531G(obj, j11));
                        i12 = i11 + iM34594c;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (m34553q(obj, i14, i13)) {
                        i11 = i12 * 53;
                        iM34594c = m34537v(obj, j11);
                        i12 = i11 + iM34594c;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (m34553q(obj, i14, i13)) {
                        i11 = i12 * 53;
                        iM34594c = AbstractC9101x1.m34594c(m34531G(obj, j11));
                        i12 = i11 + iM34594c;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (m34553q(obj, i14, i13)) {
                        i11 = i12 * 53;
                        iM34594c = m34537v(obj, j11);
                        i12 = i11 + iM34594c;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (m34553q(obj, i14, i13)) {
                        i11 = i12 * 53;
                        iM34594c = AbstractC9101x1.m34592a(((Boolean) AbstractC9068q3.m34499f(obj, j11)).booleanValue());
                        i12 = i11 + iM34594c;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (m34553q(obj, i14, i13)) {
                        i11 = i12 * 53;
                        iM34594c = ((String) AbstractC9068q3.m34499f(obj, j11)).hashCode();
                        i12 = i11 + iM34594c;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (m34553q(obj, i14, i13)) {
                        i11 = i12 * 53;
                        iM34594c = AbstractC9068q3.m34499f(obj, j11).hashCode();
                        i12 = i11 + iM34594c;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (m34553q(obj, i14, i13)) {
                        i11 = i12 * 53;
                        iM34594c = AbstractC9068q3.m34499f(obj, j11).hashCode();
                        i12 = i11 + iM34594c;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (m34553q(obj, i14, i13)) {
                        i11 = i12 * 53;
                        iM34594c = m34537v(obj, j11);
                        i12 = i11 + iM34594c;
                        break;
                    } else {
                        break;
                    }
                case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
                    if (m34553q(obj, i14, i13)) {
                        i11 = i12 * 53;
                        iM34594c = m34537v(obj, j11);
                        i12 = i11 + iM34594c;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (m34553q(obj, i14, i13)) {
                        i11 = i12 * 53;
                        iM34594c = m34537v(obj, j11);
                        i12 = i11 + iM34594c;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (m34553q(obj, i14, i13)) {
                        i11 = i12 * 53;
                        iM34594c = AbstractC9101x1.m34594c(m34531G(obj, j11));
                        i12 = i11 + iM34594c;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (m34553q(obj, i14, i13)) {
                        i11 = i12 * 53;
                        iM34594c = m34537v(obj, j11);
                        i12 = i11 + iM34594c;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (m34553q(obj, i14, i13)) {
                        i11 = i12 * 53;
                        iM34594c = AbstractC9101x1.m34594c(m34531G(obj, j11));
                        i12 = i11 + iM34594c;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (m34553q(obj, i14, i13)) {
                        i11 = i12 * 53;
                        iM34594c = AbstractC9068q3.m34499f(obj, j11).hashCode();
                        i12 = i11 + iM34594c;
                        break;
                    } else {
                        break;
                    }
            }
        }
        return (i12 * 53) + this.f28728k.mo34415a(obj).hashCode();
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC8983b3
    /* renamed from: c */
    public final boolean mo34391c(Object obj, Object obj2) {
        boolean zM34409h;
        int length = this.f28718a.length;
        for (int i11 = 0; i11 < length; i11 += 3) {
            int iM34542F = m34542F(i11);
            long j11 = iM34542F & 1048575;
            switch (m34530E(iM34542F)) {
                case 0:
                    if (!m34550m(obj, obj2, i11) || Double.doubleToLongBits(AbstractC9068q3.m34494a(obj, j11)) != Double.doubleToLongBits(AbstractC9068q3.m34494a(obj2, j11))) {
                        return false;
                    }
                    continue;
                    break;
                case 1:
                    if (!m34550m(obj, obj2, i11) || Float.floatToIntBits(AbstractC9068q3.m34495b(obj, j11)) != Float.floatToIntBits(AbstractC9068q3.m34495b(obj2, j11))) {
                        return false;
                    }
                    continue;
                    break;
                case 2:
                    if (!m34550m(obj, obj2, i11) || AbstractC9068q3.m34497d(obj, j11) != AbstractC9068q3.m34497d(obj2, j11)) {
                        return false;
                    }
                    continue;
                    break;
                case 3:
                    if (!m34550m(obj, obj2, i11) || AbstractC9068q3.m34497d(obj, j11) != AbstractC9068q3.m34497d(obj2, j11)) {
                        return false;
                    }
                    continue;
                    break;
                case 4:
                    if (!m34550m(obj, obj2, i11) || AbstractC9068q3.m34496c(obj, j11) != AbstractC9068q3.m34496c(obj2, j11)) {
                        return false;
                    }
                    continue;
                    break;
                case 5:
                    if (!m34550m(obj, obj2, i11) || AbstractC9068q3.m34497d(obj, j11) != AbstractC9068q3.m34497d(obj2, j11)) {
                        return false;
                    }
                    continue;
                    break;
                case 6:
                    if (!m34550m(obj, obj2, i11) || AbstractC9068q3.m34496c(obj, j11) != AbstractC9068q3.m34496c(obj2, j11)) {
                        return false;
                    }
                    continue;
                    break;
                case 7:
                    if (!m34550m(obj, obj2, i11) || AbstractC9068q3.m34513t(obj, j11) != AbstractC9068q3.m34513t(obj2, j11)) {
                        return false;
                    }
                    continue;
                    break;
                case 8:
                    if (!m34550m(obj, obj2, i11) || !AbstractC8995d3.m34409h(AbstractC9068q3.m34499f(obj, j11), AbstractC9068q3.m34499f(obj2, j11))) {
                        return false;
                    }
                    continue;
                    break;
                case 9:
                    if (!m34550m(obj, obj2, i11) || !AbstractC8995d3.m34409h(AbstractC9068q3.m34499f(obj, j11), AbstractC9068q3.m34499f(obj2, j11))) {
                        return false;
                    }
                    continue;
                    break;
                case 10:
                    if (!m34550m(obj, obj2, i11) || !AbstractC8995d3.m34409h(AbstractC9068q3.m34499f(obj, j11), AbstractC9068q3.m34499f(obj2, j11))) {
                        return false;
                    }
                    continue;
                    break;
                case 11:
                    if (!m34550m(obj, obj2, i11) || AbstractC9068q3.m34496c(obj, j11) != AbstractC9068q3.m34496c(obj2, j11)) {
                        return false;
                    }
                    continue;
                    break;
                case 12:
                    if (!m34550m(obj, obj2, i11) || AbstractC9068q3.m34496c(obj, j11) != AbstractC9068q3.m34496c(obj2, j11)) {
                        return false;
                    }
                    continue;
                    break;
                case 13:
                    if (!m34550m(obj, obj2, i11) || AbstractC9068q3.m34496c(obj, j11) != AbstractC9068q3.m34496c(obj2, j11)) {
                        return false;
                    }
                    continue;
                    break;
                case 14:
                    if (!m34550m(obj, obj2, i11) || AbstractC9068q3.m34497d(obj, j11) != AbstractC9068q3.m34497d(obj2, j11)) {
                        return false;
                    }
                    continue;
                    break;
                case 15:
                    if (!m34550m(obj, obj2, i11) || AbstractC9068q3.m34496c(obj, j11) != AbstractC9068q3.m34496c(obj2, j11)) {
                        return false;
                    }
                    continue;
                    break;
                case 16:
                    if (!m34550m(obj, obj2, i11) || AbstractC9068q3.m34497d(obj, j11) != AbstractC9068q3.m34497d(obj2, j11)) {
                        return false;
                    }
                    continue;
                    break;
                case 17:
                    if (!m34550m(obj, obj2, i11) || !AbstractC8995d3.m34409h(AbstractC9068q3.m34499f(obj, j11), AbstractC9068q3.m34499f(obj2, j11))) {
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
                    zM34409h = AbstractC8995d3.m34409h(AbstractC9068q3.m34499f(obj, j11), AbstractC9068q3.m34499f(obj2, j11));
                    break;
                case C23082f.MEDIUM_LIMITED_APP_NUM /* 50 */:
                    zM34409h = AbstractC8995d3.m34409h(AbstractC9068q3.m34499f(obj, j11), AbstractC9068q3.m34499f(obj2, j11));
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
                    long jM34540C = m34540C(i11) & 1048575;
                    if (AbstractC9068q3.m34496c(obj, jM34540C) != AbstractC9068q3.m34496c(obj2, jM34540C) || !AbstractC8995d3.m34409h(AbstractC9068q3.m34499f(obj, j11), AbstractC9068q3.m34499f(obj2, j11))) {
                        return false;
                    }
                    continue;
                    break;
                default:
            }
            if (!zM34409h) {
                return false;
            }
        }
        return this.f28728k.mo34415a(obj).equals(this.f28728k.mo34415a(obj2));
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC8983b3
    /* renamed from: d */
    public final Object mo34392d() {
        return ((AbstractC9086u1) this.f28722e).mo34579j(4, null, null);
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC8983b3
    /* renamed from: e */
    public final void mo34393e(Object obj, byte[] bArr, int i11, int i12, C8975a1 c8975a1) throws zzfa {
        if (this.f28723f) {
            m34557y(obj, bArr, i11, i12, c8975a1);
        } else {
            m34554r(obj, bArr, i11, i12, 0, c8975a1);
        }
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC8983b3
    /* renamed from: f */
    public final void mo34394f(Object obj, Object obj2) {
        obj2.getClass();
        for (int i11 = 0; i11 < this.f28718a.length; i11 += 3) {
            int iM34542F = m34542F(i11);
            long j11 = 1048575 & iM34542F;
            int i12 = this.f28718a[i11];
            switch (m34530E(iM34542F)) {
                case 0:
                    if (m34551n(obj2, i11)) {
                        AbstractC9068q3.m34505l(obj, j11, AbstractC9068q3.m34494a(obj2, j11));
                        m34548k(obj, i11);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (m34551n(obj2, i11)) {
                        AbstractC9068q3.m34506m(obj, j11, AbstractC9068q3.m34495b(obj2, j11));
                        m34548k(obj, i11);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (m34551n(obj2, i11)) {
                        AbstractC9068q3.m34508o(obj, j11, AbstractC9068q3.m34497d(obj2, j11));
                        m34548k(obj, i11);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (m34551n(obj2, i11)) {
                        AbstractC9068q3.m34508o(obj, j11, AbstractC9068q3.m34497d(obj2, j11));
                        m34548k(obj, i11);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (m34551n(obj2, i11)) {
                        AbstractC9068q3.m34507n(obj, j11, AbstractC9068q3.m34496c(obj2, j11));
                        m34548k(obj, i11);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (m34551n(obj2, i11)) {
                        AbstractC9068q3.m34508o(obj, j11, AbstractC9068q3.m34497d(obj2, j11));
                        m34548k(obj, i11);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (m34551n(obj2, i11)) {
                        AbstractC9068q3.m34507n(obj, j11, AbstractC9068q3.m34496c(obj2, j11));
                        m34548k(obj, i11);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (m34551n(obj2, i11)) {
                        AbstractC9068q3.m34504k(obj, j11, AbstractC9068q3.m34513t(obj2, j11));
                        m34548k(obj, i11);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (m34551n(obj2, i11)) {
                        AbstractC9068q3.m34509p(obj, j11, AbstractC9068q3.m34499f(obj2, j11));
                        m34548k(obj, i11);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    m34546i(obj, obj2, i11);
                    break;
                case 10:
                    if (m34551n(obj2, i11)) {
                        AbstractC9068q3.m34509p(obj, j11, AbstractC9068q3.m34499f(obj2, j11));
                        m34548k(obj, i11);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (m34551n(obj2, i11)) {
                        AbstractC9068q3.m34507n(obj, j11, AbstractC9068q3.m34496c(obj2, j11));
                        m34548k(obj, i11);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (m34551n(obj2, i11)) {
                        AbstractC9068q3.m34507n(obj, j11, AbstractC9068q3.m34496c(obj2, j11));
                        m34548k(obj, i11);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (m34551n(obj2, i11)) {
                        AbstractC9068q3.m34507n(obj, j11, AbstractC9068q3.m34496c(obj2, j11));
                        m34548k(obj, i11);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (m34551n(obj2, i11)) {
                        AbstractC9068q3.m34508o(obj, j11, AbstractC9068q3.m34497d(obj2, j11));
                        m34548k(obj, i11);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (m34551n(obj2, i11)) {
                        AbstractC9068q3.m34507n(obj, j11, AbstractC9068q3.m34496c(obj2, j11));
                        m34548k(obj, i11);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (m34551n(obj2, i11)) {
                        AbstractC9068q3.m34508o(obj, j11, AbstractC9068q3.m34497d(obj2, j11));
                        m34548k(obj, i11);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    m34546i(obj, obj2, i11);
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
                    this.f28727j.mo34399b(obj, obj2, j11);
                    break;
                case C23082f.MEDIUM_LIMITED_APP_NUM /* 50 */:
                    AbstractC8995d3.m34410i(this.f28731n, obj, obj2, j11);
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
                    if (m34553q(obj2, i12, i11)) {
                        AbstractC9068q3.m34509p(obj, j11, AbstractC9068q3.m34499f(obj2, j11));
                        m34549l(obj, i12, i11);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    m34547j(obj, obj2, i11);
                    break;
                case 61:
                case 62:
                case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (m34553q(obj2, i12, i11)) {
                        AbstractC9068q3.m34509p(obj, j11, AbstractC9068q3.m34499f(obj2, j11));
                        m34549l(obj, i12, i11);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    m34547j(obj, obj2, i11);
                    break;
            }
        }
        AbstractC8995d3.m34407f(this.f28728k, obj, obj2);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0090  */
    @Override // com.google.android.gms.internal.auth.InterfaceC8983b3
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean mo34395g(java.lang.Object r15) {
        /*
            r14 = this;
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r1 = 0
            r2 = 0
            r3 = 1048575(0xfffff, float:1.469367E-39)
            r4 = 0
        L9:
            int r5 = r14.f28725h
            r6 = 1
            if (r2 >= r5) goto Ld0
            int[] r5 = r14.f28724g
            r9 = r5[r2]
            int[] r5 = r14.f28718a
            r5 = r5[r9]
            int r13 = r14.m34542F(r9)
            int[] r7 = r14.f28718a
            int r8 = r9 + 2
            r7 = r7[r8]
            r8 = r7 & r0
            int r7 = r7 >>> 20
            int r12 = r6 << r7
            if (r8 == r3) goto L34
            if (r8 == r0) goto L31
            sun.misc.Unsafe r3 = com.google.android.gms.internal.auth.C9077s2.f28717p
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
            r3 = 268435456(0x10000000, float:2.524355E-29)
            r3 = r3 & r13
            r7 = r14
            r8 = r15
            if (r3 == 0) goto L45
            boolean r15 = r7.m34552o(r8, r9, r10, r11, r12)
            if (r15 == 0) goto L44
            goto L45
        L44:
            return r1
        L45:
            int r15 = m34530E(r13)
            r3 = 9
            if (r15 == r3) goto Lb8
            r3 = 17
            if (r15 == r3) goto Lb8
            r3 = 27
            if (r15 == r3) goto L90
            r3 = 60
            if (r15 == r3) goto L7f
            r3 = 68
            if (r15 == r3) goto L7f
            r3 = 49
            if (r15 == r3) goto L90
            r3 = 50
            if (r15 == r3) goto L66
            goto Lc9
        L66:
            r15 = r13 & r0
            long r3 = (long) r15
            java.lang.Object r15 = com.google.android.gms.internal.auth.AbstractC9068q3.m34499f(r8, r3)
            com.google.android.gms.internal.auth.zzfq r15 = (com.google.android.gms.internal.auth.zzfq) r15
            boolean r15 = r15.isEmpty()
            if (r15 == 0) goto L76
            goto Lc9
        L76:
            java.lang.Object r15 = r14.m34545J(r9)
            android.support.v4.media.AbstractC0272a.m854a(r15)
            r15 = 0
            throw r15
        L7f:
            boolean r15 = r14.m34553q(r8, r5, r9)
            if (r15 == 0) goto Lc9
            com.google.android.gms.internal.auth.b3 r15 = r14.m34544I(r9)
            boolean r15 = m34533p(r8, r13, r15)
            if (r15 != 0) goto Lc9
            return r1
        L90:
            r15 = r13 & r0
            long r3 = (long) r15
            java.lang.Object r15 = com.google.android.gms.internal.auth.AbstractC9068q3.m34499f(r8, r3)
            java.util.List r15 = (java.util.List) r15
            boolean r3 = r15.isEmpty()
            if (r3 != 0) goto Lc9
            com.google.android.gms.internal.auth.b3 r3 = r14.m34544I(r9)
            r4 = 0
        La4:
            int r5 = r15.size()
            if (r4 >= r5) goto Lc9
            java.lang.Object r5 = r15.get(r4)
            boolean r5 = r3.mo34395g(r5)
            if (r5 != 0) goto Lb5
            return r1
        Lb5:
            int r4 = r4 + 1
            goto La4
        Lb8:
            boolean r15 = r7.m34552o(r8, r9, r10, r11, r12)
            if (r15 == 0) goto Lc9
            com.google.android.gms.internal.auth.b3 r15 = r14.m34544I(r9)
            boolean r15 = m34533p(r8, r13, r15)
            if (r15 != 0) goto Lc9
            return r1
        Lc9:
            int r2 = r2 + 1
            r15 = r8
            r3 = r10
            r4 = r11
            goto L9
        Ld0:
            r7 = r14
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.C9077s2.mo34395g(java.lang.Object):boolean");
    }

    /* renamed from: i */
    public final void m34546i(Object obj, Object obj2, int i11) {
        long jM34542F = m34542F(i11) & 1048575;
        if (m34551n(obj2, i11)) {
            Object objM34499f = AbstractC9068q3.m34499f(obj, jM34542F);
            Object objM34499f2 = AbstractC9068q3.m34499f(obj2, jM34542F);
            if (objM34499f != null && objM34499f2 != null) {
                AbstractC9068q3.m34509p(obj, jM34542F, AbstractC9101x1.m34598g(objM34499f, objM34499f2));
                m34548k(obj, i11);
            } else if (objM34499f2 != null) {
                AbstractC9068q3.m34509p(obj, jM34542F, objM34499f2);
                m34548k(obj, i11);
            }
        }
    }

    /* renamed from: j */
    public final void m34547j(Object obj, Object obj2, int i11) {
        int iM34542F = m34542F(i11);
        int i12 = this.f28718a[i11];
        long j11 = iM34542F & 1048575;
        if (m34553q(obj2, i12, i11)) {
            Object objM34499f = m34553q(obj, i12, i11) ? AbstractC9068q3.m34499f(obj, j11) : null;
            Object objM34499f2 = AbstractC9068q3.m34499f(obj2, j11);
            if (objM34499f != null && objM34499f2 != null) {
                AbstractC9068q3.m34509p(obj, j11, AbstractC9101x1.m34598g(objM34499f, objM34499f2));
                m34549l(obj, i12, i11);
            } else if (objM34499f2 != null) {
                AbstractC9068q3.m34509p(obj, j11, objM34499f2);
                m34549l(obj, i12, i11);
            }
        }
    }

    /* renamed from: k */
    public final void m34548k(Object obj, int i11) {
        int iM34540C = m34540C(i11);
        long j11 = 1048575 & iM34540C;
        if (j11 == 1048575) {
            return;
        }
        AbstractC9068q3.m34507n(obj, j11, (1 << (iM34540C >>> 20)) | AbstractC9068q3.m34496c(obj, j11));
    }

    /* renamed from: l */
    public final void m34549l(Object obj, int i11, int i12) {
        AbstractC9068q3.m34507n(obj, m34540C(i12) & 1048575, i11);
    }

    /* renamed from: m */
    public final boolean m34550m(Object obj, Object obj2, int i11) {
        return m34551n(obj, i11) == m34551n(obj2, i11);
    }

    /* renamed from: n */
    public final boolean m34551n(Object obj, int i11) {
        int iM34540C = m34540C(i11);
        long j11 = iM34540C & 1048575;
        if (j11 != 1048575) {
            return (AbstractC9068q3.m34496c(obj, j11) & (1 << (iM34540C >>> 20))) != 0;
        }
        int iM34542F = m34542F(i11);
        long j12 = iM34542F & 1048575;
        switch (m34530E(iM34542F)) {
            case 0:
                return Double.doubleToRawLongBits(AbstractC9068q3.m34494a(obj, j12)) != 0;
            case 1:
                return Float.floatToRawIntBits(AbstractC9068q3.m34495b(obj, j12)) != 0;
            case 2:
                return AbstractC9068q3.m34497d(obj, j12) != 0;
            case 3:
                return AbstractC9068q3.m34497d(obj, j12) != 0;
            case 4:
                return AbstractC9068q3.m34496c(obj, j12) != 0;
            case 5:
                return AbstractC9068q3.m34497d(obj, j12) != 0;
            case 6:
                return AbstractC9068q3.m34496c(obj, j12) != 0;
            case 7:
                return AbstractC9068q3.m34513t(obj, j12);
            case 8:
                Object objM34499f = AbstractC9068q3.m34499f(obj, j12);
                if (objM34499f instanceof String) {
                    return !((String) objM34499f).isEmpty();
                }
                if (objM34499f instanceof zzee) {
                    return !zzee.zzb.equals(objM34499f);
                }
                throw new IllegalArgumentException();
            case 9:
                return AbstractC9068q3.m34499f(obj, j12) != null;
            case 10:
                return !zzee.zzb.equals(AbstractC9068q3.m34499f(obj, j12));
            case 11:
                return AbstractC9068q3.m34496c(obj, j12) != 0;
            case 12:
                return AbstractC9068q3.m34496c(obj, j12) != 0;
            case 13:
                return AbstractC9068q3.m34496c(obj, j12) != 0;
            case 14:
                return AbstractC9068q3.m34497d(obj, j12) != 0;
            case 15:
                return AbstractC9068q3.m34496c(obj, j12) != 0;
            case 16:
                return AbstractC9068q3.m34497d(obj, j12) != 0;
            case 17:
                return AbstractC9068q3.m34499f(obj, j12) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    /* renamed from: o */
    public final boolean m34552o(Object obj, int i11, int i12, int i13, int i14) {
        return i12 == 1048575 ? m34551n(obj, i11) : (i13 & i14) != 0;
    }

    /* renamed from: q */
    public final boolean m34553q(Object obj, int i11, int i12) {
        return AbstractC9068q3.m34496c(obj, (long) (m34540C(i12) & 1048575)) == i11;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:24:0x0088. Please report as an issue. */
    /* renamed from: r */
    public final int m34554r(Object obj, byte[] bArr, int i11, int i12, int i13, C8975a1 c8975a1) throws zzfa {
        int i14;
        C9077s2 c9077s2;
        Unsafe unsafe;
        int i15;
        Object obj2;
        int i16;
        int i17;
        byte[] bArr2;
        Unsafe unsafe2;
        int i18;
        C8975a1 c8975a12;
        int iM34384j;
        int i19;
        int i21;
        Object obj3;
        Unsafe unsafe3;
        byte[] bArr3;
        C8975a1 c8975a13;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        C9077s2 c9077s22 = this;
        Object obj4 = obj;
        byte[] bArr4 = bArr;
        int i27 = i12;
        C8975a1 c8975a14 = c8975a1;
        Unsafe unsafe4 = f28717p;
        int i28 = -1;
        int i29 = i11;
        int i31 = 0;
        int i32 = -1;
        int i33 = 1048575;
        int i34 = 0;
        int iM34539B = 0;
        while (true) {
            if (i29 < i27) {
                int iM34385k = i29 + 1;
                int i35 = bArr4[i29];
                if (i35 < 0) {
                    iM34385k = AbstractC8981b1.m34385k(i35, bArr4, iM34385k, c8975a14);
                    i35 = c8975a14.f28587a;
                }
                int i36 = i35;
                int i37 = iM34385k;
                int i38 = i36 >>> 3;
                int i39 = i36 & 7;
                iM34539B = i38 > i32 ? c9077s22.m34539B(i38, iM34539B / 3) : c9077s22.m34538A(i38);
                if (iM34539B == i28) {
                    i14 = i13;
                    c9077s2 = c9077s22;
                    i16 = i37;
                    i17 = i38;
                    unsafe = unsafe4;
                    i31 = i36;
                    iM34539B = 0;
                    i15 = 1048575;
                    obj2 = obj4;
                } else {
                    int[] iArr = c9077s22.f28718a;
                    int i41 = iArr[iM34539B + 1];
                    int iM34530E = m34530E(i41);
                    long j11 = i41 & 1048575;
                    if (iM34530E <= 17) {
                        int i42 = iArr[iM34539B + 2];
                        int i43 = 1 << (i42 >>> 20);
                        int i44 = i42 & 1048575;
                        if (i44 != i33) {
                            if (i33 != 1048575) {
                                unsafe4.putInt(obj4, i33, i34);
                            }
                            i34 = unsafe4.getInt(obj4, i44);
                            i33 = i44;
                        }
                        switch (iM34530E) {
                            case 0:
                                bArr3 = bArr;
                                c8975a13 = c8975a1;
                                obj3 = obj4;
                                unsafe3 = unsafe4;
                                i18 = i37;
                                i17 = i38;
                                if (i39 != 1) {
                                    i14 = i13;
                                    c9077s2 = c9077s22;
                                    i16 = i18;
                                    obj2 = obj3;
                                    i31 = i36;
                                    i15 = 1048575;
                                    unsafe = unsafe3;
                                    break;
                                } else {
                                    AbstractC9068q3.m34505l(obj3, j11, Double.longBitsToDouble(AbstractC8981b1.m34388n(bArr3, i18)));
                                    i29 = i18 + 8;
                                    i34 |= i43;
                                    i27 = i12;
                                    unsafe4 = unsafe3;
                                    bArr4 = bArr3;
                                    c8975a14 = c8975a13;
                                    obj4 = obj3;
                                    i31 = i36;
                                    i32 = i17;
                                    i28 = -1;
                                }
                            case 1:
                                bArr3 = bArr;
                                c8975a13 = c8975a1;
                                obj3 = obj4;
                                unsafe3 = unsafe4;
                                i18 = i37;
                                i17 = i38;
                                if (i39 != 5) {
                                    i14 = i13;
                                    c9077s2 = c9077s22;
                                    i16 = i18;
                                    obj2 = obj3;
                                    i31 = i36;
                                    i15 = 1048575;
                                    unsafe = unsafe3;
                                    break;
                                } else {
                                    AbstractC9068q3.m34506m(obj3, j11, Float.intBitsToFloat(AbstractC8981b1.m34376b(bArr3, i18)));
                                    i29 = i18 + 4;
                                    i34 |= i43;
                                    i27 = i12;
                                    unsafe4 = unsafe3;
                                    bArr4 = bArr3;
                                    c8975a14 = c8975a13;
                                    obj4 = obj3;
                                    i31 = i36;
                                    i32 = i17;
                                    i28 = -1;
                                }
                            case 2:
                            case 3:
                                bArr3 = bArr;
                                unsafe2 = unsafe4;
                                i18 = i37;
                                i17 = i38;
                                c8975a13 = c8975a1;
                                if (i39 != 0) {
                                    obj3 = obj4;
                                    unsafe3 = unsafe2;
                                    i14 = i13;
                                    c9077s2 = c9077s22;
                                    i16 = i18;
                                    obj2 = obj3;
                                    i31 = i36;
                                    i15 = 1048575;
                                    unsafe = unsafe3;
                                    break;
                                } else {
                                    int iM34387m = AbstractC8981b1.m34387m(bArr3, i18, c8975a13);
                                    unsafe2.putLong(obj, j11, c8975a13.f28588b);
                                    obj3 = obj;
                                    i34 |= i43;
                                    i27 = i12;
                                    unsafe4 = unsafe2;
                                    i29 = iM34387m;
                                    bArr4 = bArr3;
                                    c8975a14 = c8975a13;
                                    obj4 = obj3;
                                    i31 = i36;
                                    i32 = i17;
                                    i28 = -1;
                                }
                            case 4:
                            case 11:
                                bArr2 = bArr;
                                unsafe2 = unsafe4;
                                i18 = i37;
                                i17 = i38;
                                c8975a12 = c8975a1;
                                if (i39 != 0) {
                                    obj3 = obj4;
                                    unsafe3 = unsafe2;
                                    i14 = i13;
                                    c9077s2 = c9077s22;
                                    i16 = i18;
                                    obj2 = obj3;
                                    i31 = i36;
                                    i15 = 1048575;
                                    unsafe = unsafe3;
                                    break;
                                } else {
                                    iM34384j = AbstractC8981b1.m34384j(bArr2, i18, c8975a12);
                                    unsafe2.putInt(obj4, j11, c8975a12.f28587a);
                                    i34 |= i43;
                                    i27 = i12;
                                    unsafe4 = unsafe2;
                                    c8975a14 = c8975a12;
                                    i31 = i36;
                                    i32 = i17;
                                    i28 = -1;
                                    i29 = iM34384j;
                                    bArr4 = bArr2;
                                }
                            case 5:
                            case 14:
                                bArr2 = bArr;
                                unsafe2 = unsafe4;
                                i17 = i38;
                                c8975a12 = c8975a1;
                                if (i39 != 1) {
                                    i18 = i37;
                                    obj3 = obj4;
                                    unsafe3 = unsafe2;
                                    i14 = i13;
                                    c9077s2 = c9077s22;
                                    i16 = i18;
                                    obj2 = obj3;
                                    i31 = i36;
                                    i15 = 1048575;
                                    unsafe = unsafe3;
                                    break;
                                } else {
                                    Object obj5 = obj4;
                                    unsafe2.putLong(obj5, j11, AbstractC8981b1.m34388n(bArr2, i37));
                                    unsafe2 = unsafe2;
                                    obj4 = obj5;
                                    iM34384j = i37 + 8;
                                    i34 |= i43;
                                    i27 = i12;
                                    unsafe4 = unsafe2;
                                    c8975a14 = c8975a12;
                                    i31 = i36;
                                    i32 = i17;
                                    i28 = -1;
                                    i29 = iM34384j;
                                    bArr4 = bArr2;
                                }
                            case 6:
                            case 13:
                                bArr2 = bArr;
                                unsafe2 = unsafe4;
                                i19 = i37;
                                i17 = i38;
                                c8975a12 = c8975a1;
                                if (i39 != 5) {
                                    obj3 = obj4;
                                    unsafe3 = unsafe2;
                                    i18 = i19;
                                    i14 = i13;
                                    c9077s2 = c9077s22;
                                    i16 = i18;
                                    obj2 = obj3;
                                    i31 = i36;
                                    i15 = 1048575;
                                    unsafe = unsafe3;
                                    break;
                                } else {
                                    unsafe2.putInt(obj4, j11, AbstractC8981b1.m34376b(bArr2, i19));
                                    iM34384j = i19 + 4;
                                    i34 |= i43;
                                    i27 = i12;
                                    unsafe4 = unsafe2;
                                    c8975a14 = c8975a12;
                                    i31 = i36;
                                    i32 = i17;
                                    i28 = -1;
                                    i29 = iM34384j;
                                    bArr4 = bArr2;
                                }
                            case 7:
                                bArr2 = bArr;
                                unsafe2 = unsafe4;
                                i19 = i37;
                                i17 = i38;
                                c8975a12 = c8975a1;
                                if (i39 != 0) {
                                    obj3 = obj4;
                                    unsafe3 = unsafe2;
                                    i18 = i19;
                                    i14 = i13;
                                    c9077s2 = c9077s22;
                                    i16 = i18;
                                    obj2 = obj3;
                                    i31 = i36;
                                    i15 = 1048575;
                                    unsafe = unsafe3;
                                    break;
                                } else {
                                    iM34384j = AbstractC8981b1.m34387m(bArr2, i19, c8975a12);
                                    AbstractC9068q3.m34504k(obj4, j11, c8975a12.f28588b != 0);
                                    i34 |= i43;
                                    i27 = i12;
                                    unsafe4 = unsafe2;
                                    c8975a14 = c8975a12;
                                    i31 = i36;
                                    i32 = i17;
                                    i28 = -1;
                                    i29 = iM34384j;
                                    bArr4 = bArr2;
                                }
                            case 8:
                                bArr2 = bArr;
                                unsafe2 = unsafe4;
                                i19 = i37;
                                i17 = i38;
                                c8975a12 = c8975a1;
                                if (i39 != 2) {
                                    obj3 = obj4;
                                    unsafe3 = unsafe2;
                                    i18 = i19;
                                    i14 = i13;
                                    c9077s2 = c9077s22;
                                    i16 = i18;
                                    obj2 = obj3;
                                    i31 = i36;
                                    i15 = 1048575;
                                    unsafe = unsafe3;
                                    break;
                                } else {
                                    iM34384j = (536870912 & i41) == 0 ? AbstractC8981b1.m34381g(bArr2, i19, c8975a12) : AbstractC8981b1.m34382h(bArr2, i19, c8975a12);
                                    unsafe2.putObject(obj4, j11, c8975a12.f28589c);
                                    i34 |= i43;
                                    i27 = i12;
                                    unsafe4 = unsafe2;
                                    c8975a14 = c8975a12;
                                    i31 = i36;
                                    i32 = i17;
                                    i28 = -1;
                                    i29 = iM34384j;
                                    bArr4 = bArr2;
                                }
                            case 9:
                                bArr2 = bArr;
                                i21 = i12;
                                unsafe2 = unsafe4;
                                i19 = i37;
                                i17 = i38;
                                c8975a12 = c8975a1;
                                if (i39 != 2) {
                                    obj3 = obj4;
                                    unsafe3 = unsafe2;
                                    i18 = i19;
                                    i14 = i13;
                                    c9077s2 = c9077s22;
                                    i16 = i18;
                                    obj2 = obj3;
                                    i31 = i36;
                                    i15 = 1048575;
                                    unsafe = unsafe3;
                                    break;
                                } else {
                                    iM34384j = AbstractC8981b1.m34378d(c9077s22.m34544I(iM34539B), bArr2, i19, i21, c8975a12);
                                    if ((i34 & i43) == 0) {
                                        unsafe2.putObject(obj4, j11, c8975a12.f28589c);
                                    } else {
                                        unsafe2.putObject(obj4, j11, AbstractC9101x1.m34598g(unsafe2.getObject(obj4, j11), c8975a12.f28589c));
                                    }
                                    i34 |= i43;
                                    unsafe4 = unsafe2;
                                    i27 = i21;
                                    c8975a14 = c8975a12;
                                    i31 = i36;
                                    i32 = i17;
                                    i28 = -1;
                                    i29 = iM34384j;
                                    bArr4 = bArr2;
                                }
                            case 10:
                                bArr2 = bArr;
                                i21 = i12;
                                unsafe2 = unsafe4;
                                i19 = i37;
                                i17 = i38;
                                c8975a12 = c8975a1;
                                if (i39 != 2) {
                                    obj3 = obj4;
                                    unsafe3 = unsafe2;
                                    i18 = i19;
                                    i14 = i13;
                                    c9077s2 = c9077s22;
                                    i16 = i18;
                                    obj2 = obj3;
                                    i31 = i36;
                                    i15 = 1048575;
                                    unsafe = unsafe3;
                                    break;
                                } else {
                                    iM34384j = AbstractC8981b1.m34375a(bArr2, i19, c8975a12);
                                    unsafe2.putObject(obj4, j11, c8975a12.f28589c);
                                    i34 |= i43;
                                    unsafe4 = unsafe2;
                                    i27 = i21;
                                    c8975a14 = c8975a12;
                                    i31 = i36;
                                    i32 = i17;
                                    i28 = -1;
                                    i29 = iM34384j;
                                    bArr4 = bArr2;
                                }
                            case 12:
                                bArr2 = bArr;
                                i21 = i12;
                                unsafe2 = unsafe4;
                                i19 = i37;
                                i17 = i38;
                                c8975a12 = c8975a1;
                                if (i39 != 0) {
                                    obj3 = obj4;
                                    unsafe3 = unsafe2;
                                    i18 = i19;
                                    i14 = i13;
                                    c9077s2 = c9077s22;
                                    i16 = i18;
                                    obj2 = obj3;
                                    i31 = i36;
                                    i15 = 1048575;
                                    unsafe = unsafe3;
                                    break;
                                } else {
                                    iM34384j = AbstractC8981b1.m34384j(bArr2, i19, c8975a12);
                                    int i45 = c8975a12.f28587a;
                                    c9077s22.m34543H(iM34539B);
                                    unsafe2.putInt(obj4, j11, i45);
                                    i34 |= i43;
                                    unsafe4 = unsafe2;
                                    i27 = i21;
                                    c8975a14 = c8975a12;
                                    i31 = i36;
                                    i32 = i17;
                                    i28 = -1;
                                    i29 = iM34384j;
                                    bArr4 = bArr2;
                                }
                            case 15:
                                bArr2 = bArr;
                                i21 = i12;
                                unsafe2 = unsafe4;
                                i19 = i37;
                                i17 = i38;
                                c8975a12 = c8975a1;
                                if (i39 != 0) {
                                    obj3 = obj4;
                                    unsafe3 = unsafe2;
                                    i18 = i19;
                                    i14 = i13;
                                    c9077s2 = c9077s22;
                                    i16 = i18;
                                    obj2 = obj3;
                                    i31 = i36;
                                    i15 = 1048575;
                                    unsafe = unsafe3;
                                    break;
                                } else {
                                    iM34384j = AbstractC8981b1.m34384j(bArr2, i19, c8975a12);
                                    unsafe2.putInt(obj4, j11, AbstractC9046m1.m34455a(c8975a12.f28587a));
                                    i34 |= i43;
                                    unsafe4 = unsafe2;
                                    i27 = i21;
                                    c8975a14 = c8975a12;
                                    i31 = i36;
                                    i32 = i17;
                                    i28 = -1;
                                    i29 = iM34384j;
                                    bArr4 = bArr2;
                                }
                            case 16:
                                i19 = i37;
                                i17 = i38;
                                if (i39 != 0) {
                                    obj3 = obj4;
                                    unsafe3 = unsafe4;
                                    i18 = i19;
                                    i14 = i13;
                                    c9077s2 = c9077s22;
                                    i16 = i18;
                                    obj2 = obj3;
                                    i31 = i36;
                                    i15 = 1048575;
                                    unsafe = unsafe3;
                                    break;
                                } else {
                                    int iM34387m2 = AbstractC8981b1.m34387m(bArr, i19, c8975a1);
                                    Object obj6 = obj4;
                                    Unsafe unsafe5 = unsafe4;
                                    unsafe5.putLong(obj6, j11, AbstractC9046m1.m34456b(c8975a1.f28588b));
                                    obj4 = obj6;
                                    i34 |= i43;
                                    unsafe4 = unsafe5;
                                    i29 = iM34387m2;
                                    bArr4 = bArr;
                                    i27 = i12;
                                    c8975a14 = c8975a1;
                                    i31 = i36;
                                    i32 = i17;
                                    i28 = -1;
                                }
                            default:
                                if (i39 != 3) {
                                    i19 = i37;
                                    i17 = i38;
                                    obj3 = obj4;
                                    unsafe3 = unsafe4;
                                    i18 = i19;
                                    i14 = i13;
                                    c9077s2 = c9077s22;
                                    i16 = i18;
                                    obj2 = obj3;
                                    i31 = i36;
                                    i15 = 1048575;
                                    unsafe = unsafe3;
                                    break;
                                } else {
                                    i17 = i38;
                                    iM34384j = AbstractC8981b1.m34377c(c9077s22.m34544I(iM34539B), bArr, i37, i12, (i38 << 3) | 4, c8975a1);
                                    bArr2 = bArr;
                                    if ((i34 & i43) == 0) {
                                        unsafe4.putObject(obj4, j11, c8975a1.f28589c);
                                    } else {
                                        unsafe4.putObject(obj4, j11, AbstractC9101x1.m34598g(unsafe4.getObject(obj4, j11), c8975a1.f28589c));
                                    }
                                    i34 |= i43;
                                    c8975a14 = c8975a1;
                                    i27 = i12;
                                    i31 = i36;
                                    i32 = i17;
                                    i28 = -1;
                                    i29 = iM34384j;
                                    bArr4 = bArr2;
                                }
                        }
                    } else {
                        Object obj7 = obj4;
                        Unsafe unsafe6 = unsafe4;
                        i17 = i38;
                        if (iM34530E == 27) {
                            if (i39 == 2) {
                                InterfaceC9096w1 interfaceC9096w1Mo34589n = (InterfaceC9096w1) unsafe6.getObject(obj7, j11);
                                if (!interfaceC9096w1Mo34589n.mo34588c()) {
                                    int size = interfaceC9096w1Mo34589n.size();
                                    interfaceC9096w1Mo34589n = interfaceC9096w1Mo34589n.mo34589n(size == 0 ? 10 : size + size);
                                    unsafe6.putObject(obj7, j11, interfaceC9096w1Mo34589n);
                                }
                                unsafe4 = unsafe6;
                                int iM34379e = AbstractC8981b1.m34379e(c9077s22.m34544I(iM34539B), i36, bArr, i37, i12, interfaceC9096w1Mo34589n, c8975a1);
                                i31 = i36;
                                bArr4 = bArr;
                                i27 = i12;
                                c8975a14 = c8975a1;
                                i29 = iM34379e;
                                obj4 = obj7;
                                i32 = i17;
                                i28 = -1;
                            } else {
                                i22 = i37;
                                i23 = i33;
                                i24 = i34;
                                i25 = iM34539B;
                                i26 = i36;
                                i15 = 1048575;
                                unsafe = unsafe6;
                                c9077s2 = this;
                                obj2 = obj;
                                i33 = i23;
                                i14 = i13;
                                i16 = i22;
                                i31 = i26;
                                iM34539B = i25;
                                i34 = i24;
                            }
                        } else if (iM34530E <= 49) {
                            int i46 = i33;
                            unsafe = unsafe6;
                            i24 = i34;
                            i15 = 1048575;
                            int iM34558z = c9077s22.m34558z(obj7, bArr, i37, i12, i36, i17, i39, iM34539B, i41, iM34530E, j11, c8975a1);
                            i25 = iM34539B;
                            if (iM34558z != i37) {
                                c9077s22 = this;
                                obj4 = obj;
                                bArr4 = bArr;
                                i33 = i46;
                                i27 = i12;
                                i29 = iM34558z;
                                i31 = i36;
                                iM34539B = i25;
                                i34 = i24;
                                unsafe4 = unsafe;
                                i32 = i17;
                                i28 = -1;
                                c8975a14 = c8975a1;
                            } else {
                                c9077s2 = this;
                                obj2 = obj;
                                i33 = i46;
                                i16 = iM34558z;
                                i31 = i36;
                                iM34539B = i25;
                                i34 = i24;
                                i14 = i13;
                            }
                        } else {
                            unsafe = unsafe6;
                            i23 = i33;
                            i24 = i34;
                            i25 = iM34539B;
                            i15 = 1048575;
                            i26 = i36;
                            i22 = i37;
                            if (iM34530E != 50) {
                                i31 = i26;
                                int iM34556x = m34556x(obj, bArr, i22, i12, i31, i17, i39, i41, iM34530E, j11, i25, c8975a1);
                                obj2 = obj;
                                c9077s2 = this;
                                if (iM34556x != i22) {
                                    bArr4 = bArr;
                                    i33 = i23;
                                    i27 = i12;
                                    c9077s22 = c9077s2;
                                    i29 = iM34556x;
                                    obj4 = obj2;
                                    iM34539B = i25;
                                    i34 = i24;
                                    unsafe4 = unsafe;
                                    i32 = i17;
                                    i28 = -1;
                                    c8975a14 = c8975a1;
                                } else {
                                    i33 = i23;
                                    i16 = iM34556x;
                                    iM34539B = i25;
                                    i34 = i24;
                                    i14 = i13;
                                }
                            } else if (i39 == 2) {
                                int iM34555w = m34555w(obj, bArr, i22, i12, i25, j11, c8975a1);
                                if (iM34555w != i22) {
                                    c9077s22 = this;
                                    obj4 = obj;
                                    bArr4 = bArr;
                                    i33 = i23;
                                    i27 = i12;
                                    c8975a14 = c8975a1;
                                    i29 = iM34555w;
                                    i31 = i26;
                                    iM34539B = i25;
                                    i34 = i24;
                                    unsafe4 = unsafe;
                                    i32 = i17;
                                    i28 = -1;
                                } else {
                                    obj2 = obj;
                                    i33 = i23;
                                    i14 = i13;
                                    i16 = iM34555w;
                                    i31 = i26;
                                    iM34539B = i25;
                                    i34 = i24;
                                    c9077s2 = this;
                                }
                            } else {
                                c9077s2 = this;
                                obj2 = obj;
                                i33 = i23;
                                i14 = i13;
                                i16 = i22;
                                i31 = i26;
                                iM34539B = i25;
                                i34 = i24;
                            }
                        }
                    }
                }
                if (i31 != i14 || i14 == 0) {
                    int i47 = i31;
                    int iM34383i = AbstractC8981b1.m34383i(i47, bArr, i16, i12, m34534s(obj2), c8975a1);
                    i31 = i47;
                    c8975a14 = c8975a1;
                    i27 = i12;
                    c9077s22 = c9077s2;
                    obj4 = obj2;
                    unsafe4 = unsafe;
                    i32 = i17;
                    i28 = -1;
                    i29 = iM34383i;
                    bArr4 = bArr;
                } else {
                    i27 = i12;
                    i29 = i16;
                }
            } else {
                i14 = i13;
                c9077s2 = c9077s22;
                unsafe = unsafe4;
                i15 = 1048575;
                obj2 = obj4;
            }
        }
        if (i33 != i15) {
            unsafe.putInt(obj2, i33, i34);
        }
        for (int i48 = c9077s2.f28725h; i48 < c9077s2.f28726i; i48++) {
            int i49 = c9077s2.f28724g[i48];
            int i51 = c9077s2.f28718a[i49];
            if (AbstractC9068q3.m34499f(obj2, c9077s2.m34542F(i49) & i15) != null) {
                c9077s2.m34543H(i49);
            }
        }
        if (i14 == 0) {
            if (i29 != i27) {
                throw zzfa.zzd();
            }
        } else if (i29 > i27 || i31 != i14) {
            throw zzfa.zzd();
        }
        return i29;
    }

    /* renamed from: w */
    public final int m34555w(Object obj, byte[] bArr, int i11, int i12, int i13, long j11, C8975a1 c8975a1) {
        Unsafe unsafe = f28717p;
        Object objM34545J = m34545J(i13);
        Object object = unsafe.getObject(obj, j11);
        if (!((zzfq) object).zze()) {
            zzfq zzfqVarZzb = zzfq.zza().zzb();
            C9036k2.m34439a(zzfqVarZzb, object);
            unsafe.putObject(obj, j11, zzfqVarZzb);
        }
        AbstractC0272a.m854a(objM34545J);
        throw null;
    }

    /* renamed from: x */
    public final int m34556x(Object obj, byte[] bArr, int i11, int i12, int i13, int i14, int i15, int i16, int i17, long j11, int i18, C8975a1 c8975a1) throws zzfa {
        Object object;
        Unsafe unsafe = f28717p;
        long j12 = this.f28718a[i18 + 2] & 1048575;
        switch (i17) {
            case 51:
                if (i15 != 1) {
                    return i11;
                }
                unsafe.putObject(obj, j11, Double.valueOf(Double.longBitsToDouble(AbstractC8981b1.m34388n(bArr, i11))));
                unsafe.putInt(obj, j12, i14);
                return i11 + 8;
            case 52:
                if (i15 != 5) {
                    return i11;
                }
                unsafe.putObject(obj, j11, Float.valueOf(Float.intBitsToFloat(AbstractC8981b1.m34376b(bArr, i11))));
                unsafe.putInt(obj, j12, i14);
                return i11 + 4;
            case 53:
            case 54:
                if (i15 != 0) {
                    return i11;
                }
                int iM34387m = AbstractC8981b1.m34387m(bArr, i11, c8975a1);
                unsafe.putObject(obj, j11, Long.valueOf(c8975a1.f28588b));
                unsafe.putInt(obj, j12, i14);
                return iM34387m;
            case 55:
            case 62:
                if (i15 != 0) {
                    return i11;
                }
                int iM34384j = AbstractC8981b1.m34384j(bArr, i11, c8975a1);
                unsafe.putObject(obj, j11, Integer.valueOf(c8975a1.f28587a));
                unsafe.putInt(obj, j12, i14);
                return iM34384j;
            case 56:
            case 65:
                if (i15 != 1) {
                    return i11;
                }
                unsafe.putObject(obj, j11, Long.valueOf(AbstractC8981b1.m34388n(bArr, i11)));
                unsafe.putInt(obj, j12, i14);
                return i11 + 8;
            case 57:
            case 64:
                if (i15 != 5) {
                    return i11;
                }
                unsafe.putObject(obj, j11, Integer.valueOf(AbstractC8981b1.m34376b(bArr, i11)));
                unsafe.putInt(obj, j12, i14);
                return i11 + 4;
            case 58:
                if (i15 != 0) {
                    return i11;
                }
                int iM34387m2 = AbstractC8981b1.m34387m(bArr, i11, c8975a1);
                unsafe.putObject(obj, j11, Boolean.valueOf(c8975a1.f28588b != 0));
                unsafe.putInt(obj, j12, i14);
                return iM34387m2;
            case 59:
                if (i15 != 2) {
                    return i11;
                }
                int iM34384j2 = AbstractC8981b1.m34384j(bArr, i11, c8975a1);
                int i19 = c8975a1.f28587a;
                if (i19 == 0) {
                    unsafe.putObject(obj, j11, "");
                } else {
                    if ((i16 & UCCore.VERIFY_POLICY_PAK_QUICK) != 0 && !AbstractC9088u3.m34584d(bArr, iM34384j2, iM34384j2 + i19)) {
                        throw zzfa.zzb();
                    }
                    unsafe.putObject(obj, j11, new String(bArr, iM34384j2, i19, AbstractC9101x1.f28755b));
                    iM34384j2 += i19;
                }
                unsafe.putInt(obj, j12, i14);
                return iM34384j2;
            case 60:
                if (i15 != 2) {
                    return i11;
                }
                int iM34378d = AbstractC8981b1.m34378d(m34544I(i18), bArr, i11, i12, c8975a1);
                object = unsafe.getInt(obj, j12) == i14 ? unsafe.getObject(obj, j11) : null;
                if (object == null) {
                    unsafe.putObject(obj, j11, c8975a1.f28589c);
                } else {
                    unsafe.putObject(obj, j11, AbstractC9101x1.m34598g(object, c8975a1.f28589c));
                }
                unsafe.putInt(obj, j12, i14);
                return iM34378d;
            case 61:
                if (i15 != 2) {
                    return i11;
                }
                int iM34375a = AbstractC8981b1.m34375a(bArr, i11, c8975a1);
                unsafe.putObject(obj, j11, c8975a1.f28589c);
                unsafe.putInt(obj, j12, i14);
                return iM34375a;
            case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
                if (i15 != 0) {
                    return i11;
                }
                int iM34384j3 = AbstractC8981b1.m34384j(bArr, i11, c8975a1);
                int i21 = c8975a1.f28587a;
                m34543H(i18);
                unsafe.putObject(obj, j11, Integer.valueOf(i21));
                unsafe.putInt(obj, j12, i14);
                return iM34384j3;
            case 66:
                if (i15 != 0) {
                    return i11;
                }
                int iM34384j4 = AbstractC8981b1.m34384j(bArr, i11, c8975a1);
                unsafe.putObject(obj, j11, Integer.valueOf(AbstractC9046m1.m34455a(c8975a1.f28587a)));
                unsafe.putInt(obj, j12, i14);
                return iM34384j4;
            case 67:
                if (i15 != 0) {
                    return i11;
                }
                int iM34387m3 = AbstractC8981b1.m34387m(bArr, i11, c8975a1);
                unsafe.putObject(obj, j11, Long.valueOf(AbstractC9046m1.m34456b(c8975a1.f28588b)));
                unsafe.putInt(obj, j12, i14);
                return iM34387m3;
            case 68:
                if (i15 == 3) {
                    int iM34377c = AbstractC8981b1.m34377c(m34544I(i18), bArr, i11, i12, (i13 & (-8)) | 4, c8975a1);
                    object = unsafe.getInt(obj, j12) == i14 ? unsafe.getObject(obj, j11) : null;
                    if (object == null) {
                        unsafe.putObject(obj, j11, c8975a1.f28589c);
                    } else {
                        unsafe.putObject(obj, j11, AbstractC9101x1.m34598g(object, c8975a1.f28589c));
                    }
                    unsafe.putInt(obj, j12, i14);
                    return iM34377c;
                }
                break;
        }
        return i11;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:24:0x007f. Please report as an issue. */
    /* renamed from: y */
    public final int m34557y(Object obj, byte[] bArr, int i11, int i12, C8975a1 c8975a1) throws zzfa {
        Object obj2;
        Unsafe unsafe;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i21;
        int i22;
        C9077s2 c9077s2 = this;
        Object obj3 = obj;
        byte[] bArr2 = bArr;
        int i23 = i12;
        C8975a1 c8975a12 = c8975a1;
        Unsafe unsafe2 = f28717p;
        int i24 = -1;
        int iM34387m = i11;
        int i25 = -1;
        int i26 = 0;
        int i27 = 1048575;
        int i28 = 0;
        while (iM34387m < i23) {
            int iM34385k = iM34387m + 1;
            int i29 = bArr2[iM34387m];
            if (i29 < 0) {
                iM34385k = AbstractC8981b1.m34385k(i29, bArr2, iM34385k, c8975a12);
                i29 = c8975a12.f28587a;
            }
            int i31 = iM34385k;
            int i32 = i29 >>> 3;
            int i33 = i29 & 7;
            int iM34539B = i32 > i25 ? c9077s2.m34539B(i32, i26 / 3) : c9077s2.m34538A(i32);
            if (iM34539B == i24) {
                obj2 = obj3;
                unsafe = unsafe2;
                i13 = i29;
                i14 = i32;
                i15 = 0;
            } else {
                int[] iArr = c9077s2.f28718a;
                int i34 = iArr[iM34539B + 1];
                int iM34530E = m34530E(i34);
                int i35 = i29;
                int i36 = iM34539B;
                long j11 = i34 & 1048575;
                if (iM34530E <= 17) {
                    int i37 = iArr[i36 + 2];
                    int i38 = 1 << (i37 >>> 20);
                    int i39 = i37 & 1048575;
                    if (i39 != i27) {
                        int i41 = 1048575;
                        if (i27 != 1048575) {
                            unsafe2.putInt(obj3, i27, i28);
                            i41 = 1048575;
                        }
                        if (i39 != i41) {
                            i28 = unsafe2.getInt(obj3, i39);
                        }
                        i27 = i39;
                    }
                    switch (iM34530E) {
                        case 0:
                            i22 = i36;
                            if (i33 != 1) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i14 = i32;
                                i15 = i22;
                                i13 = i35;
                                break;
                            } else {
                                AbstractC9068q3.m34505l(obj3, j11, Double.longBitsToDouble(AbstractC8981b1.m34388n(bArr2, i31)));
                                iM34387m = i31 + 8;
                                i28 |= i38;
                                i23 = i12;
                                i25 = i32;
                                i26 = i22;
                                i24 = -1;
                                break;
                            }
                        case 1:
                            i22 = i36;
                            if (i33 != 5) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i14 = i32;
                                i15 = i22;
                                i13 = i35;
                                break;
                            } else {
                                AbstractC9068q3.m34506m(obj3, j11, Float.intBitsToFloat(AbstractC8981b1.m34376b(bArr2, i31)));
                                iM34387m = i31 + 4;
                                i28 |= i38;
                                i23 = i12;
                                i25 = i32;
                                i26 = i22;
                                i24 = -1;
                                break;
                            }
                        case 2:
                        case 3:
                            i22 = i36;
                            if (i33 != 0) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i14 = i32;
                                i15 = i22;
                                i13 = i35;
                                break;
                            } else {
                                int iM34387m2 = AbstractC8981b1.m34387m(bArr2, i31, c8975a12);
                                Unsafe unsafe3 = unsafe2;
                                Object obj4 = obj3;
                                unsafe3.putLong(obj4, j11, c8975a12.f28588b);
                                unsafe2 = unsafe3;
                                obj3 = obj4;
                                i28 |= i38;
                                iM34387m = iM34387m2;
                                i25 = i32;
                                i26 = i22;
                                i24 = -1;
                                i23 = i12;
                                break;
                            }
                        case 4:
                        case 11:
                            i22 = i36;
                            if (i33 != 0) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i14 = i32;
                                i15 = i22;
                                i13 = i35;
                                break;
                            } else {
                                int iM34384j = AbstractC8981b1.m34384j(bArr2, i31, c8975a12);
                                unsafe2.putInt(obj3, j11, c8975a12.f28587a);
                                i28 |= i38;
                                i23 = i12;
                                iM34387m = iM34384j;
                                i25 = i32;
                                i26 = i22;
                                i24 = -1;
                                break;
                            }
                        case 5:
                        case 14:
                            i22 = i36;
                            if (i33 != 1) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i14 = i32;
                                i15 = i22;
                                i13 = i35;
                                break;
                            } else {
                                Unsafe unsafe4 = unsafe2;
                                Object obj5 = obj3;
                                unsafe4.putLong(obj5, j11, AbstractC8981b1.m34388n(bArr2, i31));
                                unsafe2 = unsafe4;
                                obj3 = obj5;
                                iM34387m = i31 + 8;
                                i28 |= i38;
                                i23 = i12;
                                i25 = i32;
                                i26 = i22;
                                i24 = -1;
                                break;
                            }
                        case 6:
                        case 13:
                            i22 = i36;
                            if (i33 != 5) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i14 = i32;
                                i15 = i22;
                                i13 = i35;
                                break;
                            } else {
                                unsafe2.putInt(obj3, j11, AbstractC8981b1.m34376b(bArr2, i31));
                                iM34387m = i31 + 4;
                                i28 |= i38;
                                i23 = i12;
                                i25 = i32;
                                i26 = i22;
                                i24 = -1;
                                break;
                            }
                        case 7:
                            i22 = i36;
                            if (i33 != 0) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i14 = i32;
                                i15 = i22;
                                i13 = i35;
                                break;
                            } else {
                                iM34387m = AbstractC8981b1.m34387m(bArr2, i31, c8975a12);
                                AbstractC9068q3.m34504k(obj3, j11, c8975a12.f28588b != 0);
                                i28 |= i38;
                                i23 = i12;
                                i25 = i32;
                                i26 = i22;
                                i24 = -1;
                                break;
                            }
                        case 8:
                            i22 = i36;
                            if (i33 != 2) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i14 = i32;
                                i15 = i22;
                                i13 = i35;
                                break;
                            } else {
                                iM34387m = (536870912 & i34) == 0 ? AbstractC8981b1.m34381g(bArr2, i31, c8975a12) : AbstractC8981b1.m34382h(bArr2, i31, c8975a12);
                                unsafe2.putObject(obj3, j11, c8975a12.f28589c);
                                i28 |= i38;
                                i25 = i32;
                                i26 = i22;
                                i24 = -1;
                                break;
                            }
                        case 9:
                            i22 = i36;
                            if (i33 != 2) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i14 = i32;
                                i15 = i22;
                                i13 = i35;
                                break;
                            } else {
                                iM34387m = AbstractC8981b1.m34378d(c9077s2.m34544I(i22), bArr2, i31, i23, c8975a12);
                                Object object = unsafe2.getObject(obj3, j11);
                                if (object == null) {
                                    unsafe2.putObject(obj3, j11, c8975a12.f28589c);
                                } else {
                                    unsafe2.putObject(obj3, j11, AbstractC9101x1.m34598g(object, c8975a12.f28589c));
                                }
                                i28 |= i38;
                                i25 = i32;
                                i26 = i22;
                                i24 = -1;
                                break;
                            }
                        case 10:
                            i22 = i36;
                            if (i33 != 2) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i14 = i32;
                                i15 = i22;
                                i13 = i35;
                                break;
                            } else {
                                iM34387m = AbstractC8981b1.m34375a(bArr2, i31, c8975a12);
                                unsafe2.putObject(obj3, j11, c8975a12.f28589c);
                                i28 |= i38;
                                i25 = i32;
                                i26 = i22;
                                i24 = -1;
                                break;
                            }
                        case 12:
                            i22 = i36;
                            if (i33 != 0) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i14 = i32;
                                i15 = i22;
                                i13 = i35;
                                break;
                            } else {
                                iM34387m = AbstractC8981b1.m34384j(bArr2, i31, c8975a12);
                                unsafe2.putInt(obj3, j11, c8975a12.f28587a);
                                i28 |= i38;
                                i25 = i32;
                                i26 = i22;
                                i24 = -1;
                                break;
                            }
                        case 15:
                            i22 = i36;
                            if (i33 != 0) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i14 = i32;
                                i15 = i22;
                                i13 = i35;
                                break;
                            } else {
                                iM34387m = AbstractC8981b1.m34384j(bArr2, i31, c8975a12);
                                unsafe2.putInt(obj3, j11, AbstractC9046m1.m34455a(c8975a12.f28587a));
                                i28 |= i38;
                                i25 = i32;
                                i26 = i22;
                                i24 = -1;
                                break;
                            }
                        case 16:
                            if (i33 != 0) {
                                i22 = i36;
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i14 = i32;
                                i15 = i22;
                                i13 = i35;
                                break;
                            } else {
                                int iM34387m3 = AbstractC8981b1.m34387m(bArr2, i31, c8975a12);
                                Unsafe unsafe5 = unsafe2;
                                Object obj6 = obj3;
                                i22 = i36;
                                unsafe5.putLong(obj6, j11, AbstractC9046m1.m34456b(c8975a12.f28588b));
                                unsafe2 = unsafe5;
                                obj3 = obj6;
                                i28 |= i38;
                                iM34387m = iM34387m3;
                                i25 = i32;
                                i26 = i22;
                                i24 = -1;
                                break;
                            }
                        default:
                            i22 = i36;
                            obj2 = obj3;
                            unsafe = unsafe2;
                            i14 = i32;
                            i15 = i22;
                            i13 = i35;
                            break;
                    }
                } else {
                    i15 = i36;
                    if (iM34530E != 27) {
                        i16 = i31;
                        Unsafe unsafe6 = unsafe2;
                        if (iM34530E <= 49) {
                            i17 = i28;
                            unsafe = unsafe6;
                            i19 = i27;
                            int iM34558z = c9077s2.m34558z(obj, bArr, i16, i12, i35, i32, i33, i15, i34, iM34530E, j11, c8975a1);
                            i18 = i35;
                            i21 = i32;
                            if (iM34558z != i16) {
                                c9077s2 = this;
                                obj3 = obj;
                                c8975a12 = c8975a1;
                                iM34387m = iM34558z;
                                i26 = i15;
                                i25 = i21;
                                i27 = i19;
                                i28 = i17;
                                unsafe2 = unsafe;
                                i24 = -1;
                                bArr2 = bArr;
                                i23 = i12;
                            } else {
                                obj2 = obj;
                                i31 = iM34558z;
                                i14 = i21;
                                i13 = i18;
                            }
                        } else {
                            i17 = i28;
                            unsafe = unsafe6;
                            i18 = i35;
                            i19 = i27;
                            i21 = i32;
                            if (iM34530E != 50) {
                                i14 = i21;
                                int iM34556x = m34556x(obj, bArr, i16, i12, i18, i14, i33, i34, iM34530E, j11, i15, c8975a1);
                                obj2 = obj;
                                i13 = i18;
                                i15 = i15;
                                if (iM34556x != i16) {
                                    c9077s2 = this;
                                    c8975a12 = c8975a1;
                                    i25 = i14;
                                    iM34387m = iM34556x;
                                    i26 = i15;
                                    obj3 = obj2;
                                    i27 = i19;
                                    i28 = i17;
                                    unsafe2 = unsafe;
                                    i24 = -1;
                                    bArr2 = bArr;
                                    i23 = i12;
                                } else {
                                    i31 = iM34556x;
                                }
                            } else if (i33 == 2) {
                                int iM34555w = m34555w(obj, bArr, i16, i12, i15, j11, c8975a1);
                                i15 = i15;
                                if (iM34555w != i16) {
                                    c9077s2 = this;
                                    obj3 = obj;
                                    bArr2 = bArr;
                                    c8975a12 = c8975a1;
                                    iM34387m = iM34555w;
                                    i26 = i15;
                                    i25 = i21;
                                    i27 = i19;
                                    i28 = i17;
                                    unsafe2 = unsafe;
                                    i24 = -1;
                                    i23 = i12;
                                } else {
                                    obj2 = obj;
                                    i31 = iM34555w;
                                    i14 = i21;
                                    i13 = i18;
                                }
                            } else {
                                i15 = i15;
                                obj2 = obj;
                                i31 = i16;
                                i14 = i21;
                                i13 = i18;
                            }
                        }
                    } else if (i33 == 2) {
                        InterfaceC9096w1 interfaceC9096w1Mo34589n = (InterfaceC9096w1) unsafe2.getObject(obj3, j11);
                        if (!interfaceC9096w1Mo34589n.mo34588c()) {
                            int size = interfaceC9096w1Mo34589n.size();
                            interfaceC9096w1Mo34589n = interfaceC9096w1Mo34589n.mo34589n(size == 0 ? 10 : size + size);
                            unsafe2.putObject(obj3, j11, interfaceC9096w1Mo34589n);
                        }
                        int iM34379e = AbstractC8981b1.m34379e(c9077s2.m34544I(i15), i35, bArr2, i31, i12, interfaceC9096w1Mo34589n, c8975a12);
                        bArr2 = bArr;
                        c8975a12 = c8975a1;
                        iM34387m = iM34379e;
                        i26 = i15;
                        unsafe2 = unsafe2;
                        i25 = i32;
                        i24 = -1;
                        obj3 = obj;
                        i23 = i12;
                    } else {
                        i16 = i31;
                        i19 = i27;
                        i17 = i28;
                        unsafe = unsafe2;
                        i21 = i32;
                        i18 = i35;
                        obj2 = obj;
                        i31 = i16;
                        i14 = i21;
                        i13 = i18;
                    }
                    i27 = i19;
                    i28 = i17;
                }
            }
            int iM34383i = AbstractC8981b1.m34383i(i13, bArr, i31, i12, m34534s(obj2), c8975a1);
            bArr2 = bArr;
            c8975a12 = c8975a1;
            i25 = i14;
            i26 = i15;
            obj3 = obj2;
            unsafe2 = unsafe;
            i24 = -1;
            i23 = i12;
            iM34387m = iM34383i;
            c9077s2 = this;
        }
        Object obj7 = obj3;
        Unsafe unsafe7 = unsafe2;
        int i42 = i23;
        int i43 = i27;
        int i44 = i28;
        if (i43 != 1048575) {
            unsafe7.putInt(obj7, i43, i44);
        }
        if (iM34387m == i42) {
            return iM34387m;
        }
        throw zzfa.zzd();
    }

    /* renamed from: z */
    public final int m34558z(Object obj, byte[] bArr, int i11, int i12, int i13, int i14, int i15, int i16, long j11, int i17, long j12, C8975a1 c8975a1) throws zzfa {
        int iM34386l;
        Unsafe unsafe = f28717p;
        InterfaceC9096w1 interfaceC9096w1Mo34589n = (InterfaceC9096w1) unsafe.getObject(obj, j12);
        if (!interfaceC9096w1Mo34589n.mo34588c()) {
            int size = interfaceC9096w1Mo34589n.size();
            interfaceC9096w1Mo34589n = interfaceC9096w1Mo34589n.mo34589n(size == 0 ? 10 : size + size);
            unsafe.putObject(obj, j12, interfaceC9096w1Mo34589n);
        }
        InterfaceC9096w1 interfaceC9096w1 = interfaceC9096w1Mo34589n;
        switch (i17) {
            case 18:
            case C16177c9.f47435L /* 35 */:
                if (i15 != 2) {
                    if (i15 == 1) {
                        AbstractC0272a.m854a(interfaceC9096w1);
                        Double.longBitsToDouble(AbstractC8981b1.m34388n(bArr, i11));
                        throw null;
                    }
                    return i11;
                }
                AbstractC0272a.m854a(interfaceC9096w1);
                int iM34384j = AbstractC8981b1.m34384j(bArr, i11, c8975a1);
                int i18 = c8975a1.f28587a + iM34384j;
                if (iM34384j < i18) {
                    Double.longBitsToDouble(AbstractC8981b1.m34388n(bArr, iM34384j));
                    throw null;
                }
                if (iM34384j == i18) {
                    return iM34384j;
                }
                throw zzfa.zzf();
            case 19:
            case 36:
                if (i15 != 2) {
                    if (i15 == 5) {
                        AbstractC0272a.m854a(interfaceC9096w1);
                        Float.intBitsToFloat(AbstractC8981b1.m34376b(bArr, i11));
                        throw null;
                    }
                    return i11;
                }
                AbstractC0272a.m854a(interfaceC9096w1);
                int iM34384j2 = AbstractC8981b1.m34384j(bArr, i11, c8975a1);
                int i19 = c8975a1.f28587a + iM34384j2;
                if (iM34384j2 < i19) {
                    Float.intBitsToFloat(AbstractC8981b1.m34376b(bArr, iM34384j2));
                    throw null;
                }
                if (iM34384j2 == i19) {
                    return iM34384j2;
                }
                throw zzfa.zzf();
            case 20:
            case 21:
            case 37:
            case C16177c9.f47436M /* 38 */:
                if (i15 != 2) {
                    if (i15 == 0) {
                        AbstractC0272a.m854a(interfaceC9096w1);
                        AbstractC8981b1.m34387m(bArr, i11, c8975a1);
                        long j13 = c8975a1.f28588b;
                        throw null;
                    }
                    return i11;
                }
                AbstractC0272a.m854a(interfaceC9096w1);
                int iM34384j3 = AbstractC8981b1.m34384j(bArr, i11, c8975a1);
                int i21 = c8975a1.f28587a + iM34384j3;
                if (iM34384j3 < i21) {
                    AbstractC8981b1.m34387m(bArr, iM34384j3, c8975a1);
                    throw null;
                }
                if (iM34384j3 == i21) {
                    return iM34384j3;
                }
                throw zzfa.zzf();
            case 22:
            case C16177c9.f47434K /* 29 */:
            case 39:
            case 43:
                if (i15 == 2) {
                    return AbstractC8981b1.m34380f(bArr, i11, interfaceC9096w1, c8975a1);
                }
                if (i15 == 0) {
                    return AbstractC8981b1.m34386l(i13, bArr, i11, i12, interfaceC9096w1, c8975a1);
                }
                return i11;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i15 != 2) {
                    if (i15 == 1) {
                        AbstractC0272a.m854a(interfaceC9096w1);
                        AbstractC8981b1.m34388n(bArr, i11);
                        throw null;
                    }
                    return i11;
                }
                AbstractC0272a.m854a(interfaceC9096w1);
                int iM34384j4 = AbstractC8981b1.m34384j(bArr, i11, c8975a1);
                int i22 = c8975a1.f28587a + iM34384j4;
                if (iM34384j4 < i22) {
                    AbstractC8981b1.m34388n(bArr, iM34384j4);
                    throw null;
                }
                if (iM34384j4 == i22) {
                    return iM34384j4;
                }
                throw zzfa.zzf();
            case 24:
            case 31:
            case 41:
            case 45:
                if (i15 != 2) {
                    if (i15 == 5) {
                        AbstractC0272a.m854a(interfaceC9096w1);
                        AbstractC8981b1.m34376b(bArr, i11);
                        throw null;
                    }
                    return i11;
                }
                AbstractC0272a.m854a(interfaceC9096w1);
                int iM34384j5 = AbstractC8981b1.m34384j(bArr, i11, c8975a1);
                int i23 = c8975a1.f28587a + iM34384j5;
                if (iM34384j5 < i23) {
                    AbstractC8981b1.m34376b(bArr, iM34384j5);
                    throw null;
                }
                if (iM34384j5 == i23) {
                    return iM34384j5;
                }
                throw zzfa.zzf();
            case 25:
            case C16177c9.f47438O /* 42 */:
                if (i15 != 2) {
                    if (i15 == 0) {
                        AbstractC0272a.m854a(interfaceC9096w1);
                        AbstractC8981b1.m34387m(bArr, i11, c8975a1);
                        long j14 = c8975a1.f28588b;
                        throw null;
                    }
                    return i11;
                }
                AbstractC0272a.m854a(interfaceC9096w1);
                int iM34384j6 = AbstractC8981b1.m34384j(bArr, i11, c8975a1);
                int i24 = c8975a1.f28587a + iM34384j6;
                if (iM34384j6 < i24) {
                    AbstractC8981b1.m34387m(bArr, iM34384j6, c8975a1);
                    throw null;
                }
                if (iM34384j6 == i24) {
                    return iM34384j6;
                }
                throw zzfa.zzf();
            case 26:
                if (i15 == 2) {
                    if ((j11 & 536870912) == 0) {
                        int iM34384j7 = AbstractC8981b1.m34384j(bArr, i11, c8975a1);
                        int i25 = c8975a1.f28587a;
                        if (i25 < 0) {
                            throw zzfa.zzc();
                        }
                        if (i25 == 0) {
                            interfaceC9096w1.add("");
                        } else {
                            interfaceC9096w1.add(new String(bArr, iM34384j7, i25, AbstractC9101x1.f28755b));
                            iM34384j7 += i25;
                        }
                        while (iM34384j7 < i12) {
                            int iM34384j8 = AbstractC8981b1.m34384j(bArr, iM34384j7, c8975a1);
                            if (i13 != c8975a1.f28587a) {
                                return iM34384j7;
                            }
                            iM34384j7 = AbstractC8981b1.m34384j(bArr, iM34384j8, c8975a1);
                            int i26 = c8975a1.f28587a;
                            if (i26 < 0) {
                                throw zzfa.zzc();
                            }
                            if (i26 == 0) {
                                interfaceC9096w1.add("");
                            } else {
                                interfaceC9096w1.add(new String(bArr, iM34384j7, i26, AbstractC9101x1.f28755b));
                                iM34384j7 += i26;
                            }
                        }
                        return iM34384j7;
                    }
                    int iM34384j9 = AbstractC8981b1.m34384j(bArr, i11, c8975a1);
                    int i27 = c8975a1.f28587a;
                    if (i27 < 0) {
                        throw zzfa.zzc();
                    }
                    if (i27 == 0) {
                        interfaceC9096w1.add("");
                    } else {
                        int i28 = iM34384j9 + i27;
                        if (!AbstractC9088u3.m34584d(bArr, iM34384j9, i28)) {
                            throw zzfa.zzb();
                        }
                        interfaceC9096w1.add(new String(bArr, iM34384j9, i27, AbstractC9101x1.f28755b));
                        iM34384j9 = i28;
                    }
                    while (iM34384j9 < i12) {
                        int iM34384j10 = AbstractC8981b1.m34384j(bArr, iM34384j9, c8975a1);
                        if (i13 != c8975a1.f28587a) {
                            return iM34384j9;
                        }
                        iM34384j9 = AbstractC8981b1.m34384j(bArr, iM34384j10, c8975a1);
                        int i29 = c8975a1.f28587a;
                        if (i29 < 0) {
                            throw zzfa.zzc();
                        }
                        if (i29 == 0) {
                            interfaceC9096w1.add("");
                        } else {
                            int i31 = iM34384j9 + i29;
                            if (!AbstractC9088u3.m34584d(bArr, iM34384j9, i31)) {
                                throw zzfa.zzb();
                            }
                            interfaceC9096w1.add(new String(bArr, iM34384j9, i29, AbstractC9101x1.f28755b));
                            iM34384j9 = i31;
                        }
                    }
                    return iM34384j9;
                }
                return i11;
            case C16177c9.f47433J /* 27 */:
                if (i15 == 2) {
                    return AbstractC8981b1.m34379e(m34544I(i16), i13, bArr, i11, i12, interfaceC9096w1, c8975a1);
                }
                return i11;
            case 28:
                if (i15 == 2) {
                    int iM34384j11 = AbstractC8981b1.m34384j(bArr, i11, c8975a1);
                    int i32 = c8975a1.f28587a;
                    if (i32 < 0) {
                        throw zzfa.zzc();
                    }
                    if (i32 > bArr.length - iM34384j11) {
                        throw zzfa.zzf();
                    }
                    if (i32 == 0) {
                        interfaceC9096w1.add(zzee.zzb);
                    } else {
                        interfaceC9096w1.add(zzee.zzk(bArr, iM34384j11, i32));
                        iM34384j11 += i32;
                    }
                    while (iM34384j11 < i12) {
                        int iM34384j12 = AbstractC8981b1.m34384j(bArr, iM34384j11, c8975a1);
                        if (i13 != c8975a1.f28587a) {
                            return iM34384j11;
                        }
                        iM34384j11 = AbstractC8981b1.m34384j(bArr, iM34384j12, c8975a1);
                        int i33 = c8975a1.f28587a;
                        if (i33 < 0) {
                            throw zzfa.zzc();
                        }
                        if (i33 > bArr.length - iM34384j11) {
                            throw zzfa.zzf();
                        }
                        if (i33 == 0) {
                            interfaceC9096w1.add(zzee.zzb);
                        } else {
                            interfaceC9096w1.add(zzee.zzk(bArr, iM34384j11, i33));
                            iM34384j11 += i33;
                        }
                    }
                    return iM34384j11;
                }
                return i11;
            case C23082f.HIGH_LIMITED_APP_NUM /* 30 */:
            case 44:
                if (i15 != 2) {
                    if (i15 == 0) {
                        iM34386l = AbstractC8981b1.m34386l(i13, bArr, i11, i12, interfaceC9096w1, c8975a1);
                    }
                    return i11;
                }
                iM34386l = AbstractC8981b1.m34380f(bArr, i11, interfaceC9096w1, c8975a1);
                AbstractC9086u1 abstractC9086u1 = (AbstractC9086u1) obj;
                C9013g3 c9013g3 = abstractC9086u1.zzc;
                if (c9013g3 == C9013g3.m34426a()) {
                    c9013g3 = null;
                }
                m34543H(i16);
                Object objM34405d = AbstractC8995d3.m34405d(i14, interfaceC9096w1, null, c9013g3, this.f28728k);
                if (objM34405d == null) {
                    return iM34386l;
                }
                abstractC9086u1.zzc = (C9013g3) objM34405d;
                return iM34386l;
            case 33:
            case 47:
                if (i15 != 2) {
                    if (i15 == 0) {
                        AbstractC0272a.m854a(interfaceC9096w1);
                        AbstractC8981b1.m34384j(bArr, i11, c8975a1);
                        AbstractC9046m1.m34455a(c8975a1.f28587a);
                        throw null;
                    }
                    return i11;
                }
                AbstractC0272a.m854a(interfaceC9096w1);
                int iM34384j13 = AbstractC8981b1.m34384j(bArr, i11, c8975a1);
                int i34 = c8975a1.f28587a + iM34384j13;
                if (iM34384j13 >= i34) {
                    if (iM34384j13 == i34) {
                        return iM34384j13;
                    }
                    throw zzfa.zzf();
                }
                AbstractC8981b1.m34384j(bArr, iM34384j13, c8975a1);
                AbstractC9046m1.m34455a(c8975a1.f28587a);
                throw null;
            case 34:
            case 48:
                if (i15 != 2) {
                    if (i15 == 0) {
                        AbstractC0272a.m854a(interfaceC9096w1);
                        AbstractC8981b1.m34387m(bArr, i11, c8975a1);
                        AbstractC9046m1.m34456b(c8975a1.f28588b);
                        throw null;
                    }
                    return i11;
                }
                AbstractC0272a.m854a(interfaceC9096w1);
                int iM34384j14 = AbstractC8981b1.m34384j(bArr, i11, c8975a1);
                int i35 = c8975a1.f28587a + iM34384j14;
                if (iM34384j14 >= i35) {
                    if (iM34384j14 == i35) {
                        return iM34384j14;
                    }
                    throw zzfa.zzf();
                }
                AbstractC8981b1.m34387m(bArr, iM34384j14, c8975a1);
                AbstractC9046m1.m34456b(c8975a1.f28588b);
                throw null;
            default:
                if (i15 == 3) {
                    InterfaceC8983b3 interfaceC8983b3M34544I = m34544I(i16);
                    int i36 = (i13 & (-8)) | 4;
                    int iM34377c = AbstractC8981b1.m34377c(interfaceC8983b3M34544I, bArr, i11, i12, i36, c8975a1);
                    int i37 = i36;
                    C8975a1 c8975a12 = c8975a1;
                    interfaceC9096w1.add(c8975a12.f28589c);
                    while (iM34377c < i12) {
                        int iM34384j15 = AbstractC8981b1.m34384j(bArr, iM34377c, c8975a12);
                        if (i13 != c8975a12.f28587a) {
                            return iM34377c;
                        }
                        int i38 = i37;
                        C8975a1 c8975a13 = c8975a12;
                        iM34377c = AbstractC8981b1.m34377c(interfaceC8983b3M34544I, bArr, iM34384j15, i12, i38, c8975a13);
                        interfaceC9096w1.add(c8975a13.f28589c);
                        i37 = i38;
                        c8975a12 = c8975a13;
                    }
                    return iM34377c;
                }
                return i11;
        }
    }
}
