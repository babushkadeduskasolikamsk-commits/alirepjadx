package androidx.constraintlayout.solver;

import java.util.Arrays;
import java.util.HashSet;

/* loaded from: classes.dex */
public class SolverVariable {

    /* renamed from: r */
    public static int f5212r = 1;

    /* renamed from: a */
    public boolean f5213a;

    /* renamed from: b */
    public String f5214b;

    /* renamed from: f */
    public float f5218f;

    /* renamed from: j */
    public Type f5222j;

    /* renamed from: c */
    public int f5215c = -1;

    /* renamed from: d */
    public int f5216d = -1;

    /* renamed from: e */
    public int f5217e = 0;

    /* renamed from: g */
    public boolean f5219g = false;

    /* renamed from: h */
    public float[] f5220h = new float[9];

    /* renamed from: i */
    public float[] f5221i = new float[9];

    /* renamed from: k */
    public C1457b[] f5223k = new C1457b[16];

    /* renamed from: l */
    public int f5224l = 0;

    /* renamed from: m */
    public int f5225m = 0;

    /* renamed from: n */
    public boolean f5226n = false;

    /* renamed from: o */
    public int f5227o = -1;

    /* renamed from: p */
    public float f5228p = 0.0f;

    /* renamed from: q */
    public HashSet f5229q = null;

    public enum Type {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public SolverVariable(Type type, String str) {
        this.f5222j = type;
    }

    /* renamed from: b */
    public static void m5926b() {
        f5212r++;
    }

    /* renamed from: a */
    public final void m5927a(C1457b c1457b) {
        int i11 = 0;
        while (true) {
            int i12 = this.f5224l;
            if (i11 >= i12) {
                C1457b[] c1457bArr = this.f5223k;
                if (i12 >= c1457bArr.length) {
                    this.f5223k = (C1457b[]) Arrays.copyOf(c1457bArr, c1457bArr.length * 2);
                }
                C1457b[] c1457bArr2 = this.f5223k;
                int i13 = this.f5224l;
                c1457bArr2[i13] = c1457b;
                this.f5224l = i13 + 1;
                return;
            }
            if (this.f5223k[i11] == c1457b) {
                return;
            } else {
                i11++;
            }
        }
    }

    /* renamed from: c */
    public final void m5928c(C1457b c1457b) {
        int i11 = this.f5224l;
        int i12 = 0;
        while (i12 < i11) {
            if (this.f5223k[i12] == c1457b) {
                while (i12 < i11 - 1) {
                    C1457b[] c1457bArr = this.f5223k;
                    int i13 = i12 + 1;
                    c1457bArr[i12] = c1457bArr[i13];
                    i12 = i13;
                }
                this.f5224l--;
                return;
            }
            i12++;
        }
    }

    /* renamed from: d */
    public void m5929d() {
        this.f5214b = null;
        this.f5222j = Type.UNKNOWN;
        this.f5217e = 0;
        this.f5215c = -1;
        this.f5216d = -1;
        this.f5218f = 0.0f;
        this.f5219g = false;
        this.f5226n = false;
        this.f5227o = -1;
        this.f5228p = 0.0f;
        int i11 = this.f5224l;
        for (int i12 = 0; i12 < i11; i12++) {
            this.f5223k[i12] = null;
        }
        this.f5224l = 0;
        this.f5225m = 0;
        this.f5213a = false;
        Arrays.fill(this.f5221i, 0.0f);
    }

    /* renamed from: e */
    public void m5930e(C1458c c1458c, float f11) {
        this.f5218f = f11;
        this.f5219g = true;
        this.f5226n = false;
        this.f5227o = -1;
        this.f5228p = 0.0f;
        int i11 = this.f5224l;
        this.f5216d = -1;
        for (int i12 = 0; i12 < i11; i12++) {
            this.f5223k[i12].m5944A(c1458c, this, false);
        }
        this.f5224l = 0;
    }

    /* renamed from: f */
    public void m5931f(Type type, String str) {
        this.f5222j = type;
    }

    /* renamed from: g */
    public final void m5932g(C1458c c1458c, C1457b c1457b) {
        int i11 = this.f5224l;
        for (int i12 = 0; i12 < i11; i12++) {
            this.f5223k[i12].mo5945B(c1458c, c1457b, false);
        }
        this.f5224l = 0;
    }

    public String toString() {
        if (this.f5214b != null) {
            return "" + this.f5214b;
        }
        return "" + this.f5215c;
    }
}
