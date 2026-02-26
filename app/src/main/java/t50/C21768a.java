package t50;

/* renamed from: t50.a */
/* loaded from: classes5.dex */
public final class C21768a {

    /* renamed from: h */
    public static final C21768a f64189h = new C21768a(4201, 4096, 1);

    /* renamed from: i */
    public static final C21768a f64190i = new C21768a(1033, 1024, 1);

    /* renamed from: j */
    public static final C21768a f64191j;

    /* renamed from: k */
    public static final C21768a f64192k;

    /* renamed from: l */
    public static final C21768a f64193l;

    /* renamed from: m */
    public static final C21768a f64194m;

    /* renamed from: n */
    public static final C21768a f64195n;

    /* renamed from: o */
    public static final C21768a f64196o;

    /* renamed from: a */
    public final int[] f64197a;

    /* renamed from: b */
    public final int[] f64198b;

    /* renamed from: c */
    public final C21769b f64199c;

    /* renamed from: d */
    public final C21769b f64200d;

    /* renamed from: e */
    public final int f64201e;

    /* renamed from: f */
    public final int f64202f;

    /* renamed from: g */
    public final int f64203g;

    static {
        C21768a c21768a = new C21768a(67, 64, 1);
        f64191j = c21768a;
        f64192k = new C21768a(19, 16, 1);
        f64193l = new C21768a(285, 256, 0);
        C21768a c21768a2 = new C21768a(301, 256, 1);
        f64194m = c21768a2;
        f64195n = c21768a2;
        f64196o = c21768a;
    }

    public C21768a(int i11, int i12, int i13) {
        this.f64202f = i11;
        this.f64201e = i12;
        this.f64203g = i13;
        this.f64197a = new int[i12];
        this.f64198b = new int[i12];
        int i14 = 1;
        for (int i15 = 0; i15 < i12; i15++) {
            this.f64197a[i15] = i14;
            i14 <<= 1;
            if (i14 >= i12) {
                i14 = (i14 ^ i11) & (i12 - 1);
            }
        }
        for (int i16 = 0; i16 < i12 - 1; i16++) {
            this.f64198b[this.f64197a[i16]] = i16;
        }
        this.f64199c = new C21769b(this, new int[]{0});
        this.f64200d = new C21769b(this, new int[]{1});
    }

    /* renamed from: a */
    public static int m69600a(int i11, int i12) {
        return i11 ^ i12;
    }

    /* renamed from: b */
    public C21769b m69601b(int i11, int i12) {
        if (i11 < 0) {
            throw new IllegalArgumentException();
        }
        if (i12 == 0) {
            return this.f64199c;
        }
        int[] iArr = new int[i11 + 1];
        iArr[0] = i12;
        return new C21769b(this, iArr);
    }

    /* renamed from: c */
    public int m69602c(int i11) {
        return this.f64197a[i11];
    }

    /* renamed from: d */
    public int m69603d() {
        return this.f64203g;
    }

    /* renamed from: e */
    public C21769b m69604e() {
        return this.f64200d;
    }

    /* renamed from: f */
    public int m69605f() {
        return this.f64201e;
    }

    /* renamed from: g */
    public C21769b m69606g() {
        return this.f64199c;
    }

    /* renamed from: h */
    public int m69607h(int i11) {
        if (i11 != 0) {
            return this.f64197a[(this.f64201e - this.f64198b[i11]) - 1];
        }
        throw new ArithmeticException();
    }

    /* renamed from: i */
    public int m69608i(int i11) {
        if (i11 != 0) {
            return this.f64198b[i11];
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: j */
    public int m69609j(int i11, int i12) {
        if (i11 == 0 || i12 == 0) {
            return 0;
        }
        int[] iArr = this.f64197a;
        int[] iArr2 = this.f64198b;
        return iArr[(iArr2[i11] + iArr2[i12]) % (this.f64201e - 1)];
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f64202f) + ',' + this.f64201e + ')';
    }
}
