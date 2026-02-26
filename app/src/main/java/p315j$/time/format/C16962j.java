package p315j$.time.format;

import p315j$.time.DateTimeException;
import p315j$.time.temporal.TemporalField;

/* renamed from: j$.time.format.j */
/* loaded from: classes2.dex */
public class C16962j implements InterfaceC16957e {

    /* renamed from: f */
    public static final long[] f49536f = {0, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000, 10000000000L};

    /* renamed from: a */
    public final TemporalField f49537a;

    /* renamed from: b */
    public final int f49538b;

    /* renamed from: c */
    public final int f49539c;

    /* renamed from: d */
    public final EnumC16950D f49540d;

    /* renamed from: e */
    public final int f49541e;

    /* renamed from: a */
    public long mo56177a(C16976x c16976x, long j11) {
        return j11;
    }

    public C16962j(TemporalField temporalField, int i11, int i12, EnumC16950D enumC16950D) {
        this.f49537a = temporalField;
        this.f49538b = i11;
        this.f49539c = i12;
        this.f49540d = enumC16950D;
        this.f49541e = 0;
    }

    public C16962j(TemporalField temporalField, int i11, int i12, EnumC16950D enumC16950D, int i13) {
        this.f49537a = temporalField;
        this.f49538b = i11;
        this.f49539c = i12;
        this.f49540d = enumC16950D;
        this.f49541e = i13;
    }

    /* renamed from: d */
    public C16962j mo56173d() {
        if (this.f49541e == -1) {
            return this;
        }
        return new C16962j(this.f49537a, this.f49538b, this.f49539c, this.f49540d, -1);
    }

    /* renamed from: e */
    public C16962j mo56174e(int i11) {
        return new C16962j(this.f49537a, this.f49538b, this.f49539c, this.f49540d, this.f49541e + i11);
    }

    @Override // p315j$.time.format.InterfaceC16957e
    /* renamed from: h */
    public boolean mo56170h(C16976x c16976x, StringBuilder sb2) {
        TemporalField temporalField = this.f49537a;
        Long lM56199a = c16976x.m56199a(temporalField);
        if (lM56199a == null) {
            return false;
        }
        long jMo56177a = mo56177a(c16976x, lM56199a.longValue());
        C16948B c16948b = c16976x.f49589b.f49504c;
        String string = jMo56177a == Long.MIN_VALUE ? "9223372036854775808" : Long.toString(Math.abs(jMo56177a));
        int length = string.length();
        int i11 = this.f49539c;
        if (length > i11) {
            throw new DateTimeException("Field " + temporalField + " cannot be printed as the value " + jMo56177a + " exceeds the maximum print width of " + i11);
        }
        c16948b.getClass();
        int i12 = this.f49538b;
        EnumC16950D enumC16950D = this.f49540d;
        if (jMo56177a >= 0) {
            int i13 = AbstractC16954b.f49527a[enumC16950D.ordinal()];
            if (i13 != 1) {
                if (i13 == 2) {
                    sb2.append('+');
                }
            } else if (i12 < 19 && jMo56177a >= f49536f[i12]) {
                sb2.append('+');
            }
        } else {
            int i14 = AbstractC16954b.f49527a[enumC16950D.ordinal()];
            if (i14 == 1 || i14 == 2 || i14 == 3) {
                sb2.append('-');
            } else if (i14 == 4) {
                throw new DateTimeException("Field " + temporalField + " cannot be printed as the value " + jMo56177a + " cannot be negative according to the SignStyle");
            }
        }
        for (int i15 = 0; i15 < i12 - string.length(); i15++) {
            sb2.append('0');
        }
        sb2.append(string);
        return true;
    }

    /* renamed from: b */
    public boolean mo56172b(C16974v c16974v) {
        int i11 = this.f49541e;
        if (i11 != -1) {
            return i11 > 0 && this.f49538b == this.f49539c && this.f49540d == EnumC16950D.NOT_NEGATIVE;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x0173, code lost:
    
        if (r6 <= r10) goto L99;
     */
    /* JADX WARN: Removed duplicated region for block: B:120:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0197  */
    @Override // p315j$.time.format.InterfaceC16957e
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int mo56171i(p315j$.time.format.C16974v r27, java.lang.CharSequence r28, int r29) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p315j$.time.format.C16962j.mo56171i(j$.time.format.v, java.lang.CharSequence, int):int");
    }

    /* renamed from: c */
    public int mo56178c(C16974v c16974v, long j11, int i11, int i12) {
        return c16974v.m56197f(this.f49537a, j11, i11, i12);
    }

    public String toString() {
        int i11 = this.f49539c;
        TemporalField temporalField = this.f49537a;
        EnumC16950D enumC16950D = this.f49540d;
        int i12 = this.f49538b;
        if (i12 == 1 && i11 == 19 && enumC16950D == EnumC16950D.NORMAL) {
            return "Value(" + temporalField + ")";
        }
        if (i12 == i11 && enumC16950D == EnumC16950D.NOT_NEGATIVE) {
            return "Value(" + temporalField + "," + i12 + ")";
        }
        return "Value(" + temporalField + "," + i12 + "," + i11 + "," + enumC16950D + ")";
    }
}
