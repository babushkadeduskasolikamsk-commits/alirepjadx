package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.C1458c;
import java.util.ArrayList;

/* renamed from: androidx.constraintlayout.solver.widgets.b */
/* loaded from: classes.dex */
public abstract class AbstractC1479b {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002f A[PHI: r14 r15
  0x002f: PHI (r14v25 boolean) = (r14v1 boolean), (r14v27 boolean) binds: [B:26:0x0041, B:15:0x002d] A[DONT_GENERATE, DONT_INLINE]
  0x002f: PHI (r15v5 boolean) = (r15v1 boolean), (r15v7 boolean) binds: [B:26:0x0041, B:15:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0031 A[PHI: r14 r15
  0x0031: PHI (r14v3 boolean) = (r14v1 boolean), (r14v27 boolean) binds: [B:26:0x0041, B:15:0x002d] A[DONT_GENERATE, DONT_INLINE]
  0x0031: PHI (r15v3 boolean) = (r15v1 boolean), (r15v7 boolean) binds: [B:26:0x0041, B:15:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:279:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0182  */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [androidx.constraintlayout.solver.widgets.ConstraintWidget] */
    /* JADX WARN: Type inference failed for: r13v41 */
    /* JADX WARN: Type inference failed for: r13v42 */
    /* JADX WARN: Type inference failed for: r13v43 */
    /* JADX WARN: Type inference failed for: r4v45, types: [androidx.constraintlayout.solver.widgets.ConstraintWidget] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m6230a(androidx.constraintlayout.solver.widgets.C1481d r36, androidx.constraintlayout.solver.C1458c r37, int r38, int r39, androidx.constraintlayout.solver.widgets.C1480c r40) {
        /*
            Method dump skipped, instructions count: 1278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.AbstractC1479b.m6230a(androidx.constraintlayout.solver.widgets.d, androidx.constraintlayout.solver.c, int, int, androidx.constraintlayout.solver.widgets.c):void");
    }

    /* renamed from: b */
    public static void m6231b(C1481d c1481d, C1458c c1458c, ArrayList arrayList, int i11) {
        int i12;
        C1480c[] c1480cArr;
        int i13;
        if (i11 == 0) {
            i12 = c1481d.f5516X0;
            c1480cArr = c1481d.f5519a1;
            i13 = 0;
        } else {
            i12 = c1481d.f5517Y0;
            c1480cArr = c1481d.f5518Z0;
            i13 = 2;
        }
        for (int i14 = 0; i14 < i12; i14++) {
            C1480c c1480c = c1480cArr[i14];
            c1480c.m6233a();
            if (arrayList == null || arrayList.contains(c1480c.f5485a)) {
                m6230a(c1481d, c1458c, i11, i13, c1480c);
            }
        }
    }
}
