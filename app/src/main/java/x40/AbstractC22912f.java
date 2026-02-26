package x40;

import android.util.SparseIntArray;

/* renamed from: x40.f */
/* loaded from: classes.dex */
public abstract class AbstractC22912f {

    /* renamed from: x40.f$a */
    public static class a {

        /* renamed from: a */
        public int f67823a;

        /* renamed from: b */
        public int f67824b;

        /* renamed from: c */
        public int f67825c;

        public a(int i11, int i12, int i13) {
            this.f67823a = i11;
            this.f67824b = i12;
            this.f67825c = i13;
        }

        /* renamed from: a */
        public a m72567a(a aVar) {
            return new a(this.f67823a - aVar.m72570d(), this.f67824b - aVar.m72569c(), this.f67825c - aVar.m72568b());
        }

        /* renamed from: b */
        public int m72568b() {
            return this.f67825c;
        }

        /* renamed from: c */
        public int m72569c() {
            return this.f67824b;
        }

        /* renamed from: d */
        public int m72570d() {
            return this.f67823a;
        }
    }

    /* renamed from: a */
    public static a m72566a(SparseIntArray[] sparseIntArrayArr) {
        int i11;
        int i12;
        SparseIntArray sparseIntArray;
        int i13 = 0;
        if (sparseIntArrayArr == null || (sparseIntArray = sparseIntArrayArr[0]) == null) {
            i11 = 0;
            i12 = 0;
        } else {
            int i14 = 0;
            i11 = 0;
            i12 = 0;
            while (i13 < sparseIntArray.size()) {
                int iKeyAt = sparseIntArray.keyAt(i13);
                int iValueAt = sparseIntArray.valueAt(i13);
                i14 += iValueAt;
                if (iKeyAt > 700) {
                    i12 += iValueAt;
                }
                if (iKeyAt > 16) {
                    i11 += iValueAt;
                }
                i13++;
            }
            i13 = i14;
        }
        return new a(i13, i11, i12);
    }
}
