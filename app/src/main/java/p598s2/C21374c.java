package p598s2;

import android.graphics.Insets;
import android.graphics.Rect;

/* renamed from: s2.c */
/* loaded from: classes.dex */
public final class C21374c {

    /* renamed from: e */
    public static final C21374c f63315e = new C21374c(0, 0, 0, 0);

    /* renamed from: a */
    public final int f63316a;

    /* renamed from: b */
    public final int f63317b;

    /* renamed from: c */
    public final int f63318c;

    /* renamed from: d */
    public final int f63319d;

    /* renamed from: s2.c$a */
    /* loaded from: classes3.dex */
    public static class a {
        /* renamed from: a */
        public static Insets m68593a(int i11, int i12, int i13, int i14) {
            return Insets.of(i11, i12, i13, i14);
        }
    }

    public C21374c(int i11, int i12, int i13, int i14) {
        this.f63316a = i11;
        this.f63317b = i12;
        this.f63318c = i13;
        this.f63319d = i14;
    }

    /* renamed from: a */
    public static C21374c m68587a(C21374c c21374c, C21374c c21374c2) {
        return m68588b(Math.max(c21374c.f63316a, c21374c2.f63316a), Math.max(c21374c.f63317b, c21374c2.f63317b), Math.max(c21374c.f63318c, c21374c2.f63318c), Math.max(c21374c.f63319d, c21374c2.f63319d));
    }

    /* renamed from: b */
    public static C21374c m68588b(int i11, int i12, int i13, int i14) {
        return (i11 == 0 && i12 == 0 && i13 == 0 && i14 == 0) ? f63315e : new C21374c(i11, i12, i13, i14);
    }

    /* renamed from: c */
    public static C21374c m68589c(Rect rect) {
        return m68588b(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: d */
    public static C21374c m68590d(C21374c c21374c, C21374c c21374c2) {
        return m68588b(c21374c.f63316a - c21374c2.f63316a, c21374c.f63317b - c21374c2.f63317b, c21374c.f63318c - c21374c2.f63318c, c21374c.f63319d - c21374c2.f63319d);
    }

    /* renamed from: e */
    public static C21374c m68591e(Insets insets) {
        return m68588b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C21374c.class != obj.getClass()) {
            return false;
        }
        C21374c c21374c = (C21374c) obj;
        return this.f63319d == c21374c.f63319d && this.f63316a == c21374c.f63316a && this.f63318c == c21374c.f63318c && this.f63317b == c21374c.f63317b;
    }

    /* renamed from: f */
    public Insets m68592f() {
        return a.m68593a(this.f63316a, this.f63317b, this.f63318c, this.f63319d);
    }

    public int hashCode() {
        return (((((this.f63316a * 31) + this.f63317b) * 31) + this.f63318c) * 31) + this.f63319d;
    }

    public String toString() {
        return "Insets{left=" + this.f63316a + ", top=" + this.f63317b + ", right=" + this.f63318c + ", bottom=" + this.f63319d + '}';
    }
}
