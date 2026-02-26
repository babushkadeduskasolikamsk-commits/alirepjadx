package androidx.recyclerview.widget;

import androidx.recyclerview.widget.C2593a;
import java.util.List;

/* renamed from: androidx.recyclerview.widget.r */
/* loaded from: classes.dex */
public class C2611r {

    /* renamed from: a */
    public final a f9534a;

    /* renamed from: androidx.recyclerview.widget.r$a */
    public interface a {
        /* renamed from: a */
        C2593a.b mo12237a(int i11, int i12, int i13, Object obj);

        /* renamed from: b */
        void mo12238b(C2593a.b bVar);
    }

    public C2611r(a aVar) {
        this.f9534a = aVar;
    }

    /* renamed from: a */
    public final int m12445a(List list) {
        boolean z11 = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (((C2593a.b) list.get(size)).f9318a != 8) {
                z11 = true;
            } else if (z11) {
                return size;
            }
        }
        return -1;
    }

    /* renamed from: b */
    public void m12446b(List list) {
        while (true) {
            int iM12445a = m12445a(list);
            if (iM12445a == -1) {
                return;
            } else {
                m12448d(list, iM12445a, iM12445a + 1);
            }
        }
    }

    /* renamed from: c */
    public final void m12447c(List list, int i11, C2593a.b bVar, int i12, C2593a.b bVar2) {
        int i13 = bVar.f9321d;
        int i14 = bVar2.f9319b;
        int i15 = i13 < i14 ? -1 : 0;
        int i16 = bVar.f9319b;
        if (i16 < i14) {
            i15++;
        }
        if (i14 <= i16) {
            bVar.f9319b = i16 + bVar2.f9321d;
        }
        int i17 = bVar2.f9319b;
        if (i17 <= i13) {
            bVar.f9321d = i13 + bVar2.f9321d;
        }
        bVar2.f9319b = i17 + i15;
        list.set(i11, bVar2);
        list.set(i12, bVar);
    }

    /* renamed from: d */
    public final void m12448d(List list, int i11, int i12) {
        C2593a.b bVar = (C2593a.b) list.get(i11);
        C2593a.b bVar2 = (C2593a.b) list.get(i12);
        int i13 = bVar2.f9318a;
        if (i13 == 1) {
            m12447c(list, i11, bVar, i12, bVar2);
        } else if (i13 == 2) {
            m12449e(list, i11, bVar, i12, bVar2);
        } else {
            if (i13 != 4) {
                return;
            }
            m12450f(list, i11, bVar, i12, bVar2);
        }
    }

    /* renamed from: e */
    public void m12449e(List list, int i11, C2593a.b bVar, int i12, C2593a.b bVar2) {
        boolean z11;
        int i13 = bVar.f9319b;
        int i14 = bVar.f9321d;
        boolean z12 = false;
        if (i13 < i14) {
            if (bVar2.f9319b == i13 && bVar2.f9321d == i14 - i13) {
                z11 = false;
                z12 = true;
            } else {
                z11 = false;
            }
        } else if (bVar2.f9319b == i14 + 1 && bVar2.f9321d == i13 - i14) {
            z11 = true;
            z12 = true;
        } else {
            z11 = true;
        }
        int i15 = bVar2.f9319b;
        if (i14 < i15) {
            bVar2.f9319b = i15 - 1;
        } else {
            int i16 = bVar2.f9321d;
            if (i14 < i15 + i16) {
                bVar2.f9321d = i16 - 1;
                bVar.f9318a = 2;
                bVar.f9321d = 1;
                if (bVar2.f9321d == 0) {
                    list.remove(i12);
                    this.f9534a.mo12238b(bVar2);
                    return;
                }
                return;
            }
        }
        int i17 = bVar.f9319b;
        int i18 = bVar2.f9319b;
        C2593a.b bVarMo12237a = null;
        if (i17 <= i18) {
            bVar2.f9319b = i18 + 1;
        } else {
            int i19 = bVar2.f9321d;
            if (i17 < i18 + i19) {
                bVarMo12237a = this.f9534a.mo12237a(2, i17 + 1, (i18 + i19) - i17, null);
                bVar2.f9321d = bVar.f9319b - bVar2.f9319b;
            }
        }
        if (z12) {
            list.set(i11, bVar2);
            list.remove(i12);
            this.f9534a.mo12238b(bVar);
            return;
        }
        if (z11) {
            if (bVarMo12237a != null) {
                int i21 = bVar.f9319b;
                if (i21 > bVarMo12237a.f9319b) {
                    bVar.f9319b = i21 - bVarMo12237a.f9321d;
                }
                int i22 = bVar.f9321d;
                if (i22 > bVarMo12237a.f9319b) {
                    bVar.f9321d = i22 - bVarMo12237a.f9321d;
                }
            }
            int i23 = bVar.f9319b;
            if (i23 > bVar2.f9319b) {
                bVar.f9319b = i23 - bVar2.f9321d;
            }
            int i24 = bVar.f9321d;
            if (i24 > bVar2.f9319b) {
                bVar.f9321d = i24 - bVar2.f9321d;
            }
        } else {
            if (bVarMo12237a != null) {
                int i25 = bVar.f9319b;
                if (i25 >= bVarMo12237a.f9319b) {
                    bVar.f9319b = i25 - bVarMo12237a.f9321d;
                }
                int i26 = bVar.f9321d;
                if (i26 >= bVarMo12237a.f9319b) {
                    bVar.f9321d = i26 - bVarMo12237a.f9321d;
                }
            }
            int i27 = bVar.f9319b;
            if (i27 >= bVar2.f9319b) {
                bVar.f9319b = i27 - bVar2.f9321d;
            }
            int i28 = bVar.f9321d;
            if (i28 >= bVar2.f9319b) {
                bVar.f9321d = i28 - bVar2.f9321d;
            }
        }
        list.set(i11, bVar2);
        if (bVar.f9319b != bVar.f9321d) {
            list.set(i12, bVar);
        } else {
            list.remove(i12);
        }
        if (bVarMo12237a != null) {
            list.add(i11, bVarMo12237a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m12450f(java.util.List r9, int r10, androidx.recyclerview.widget.C2593a.b r11, int r12, androidx.recyclerview.widget.C2593a.b r13) {
        /*
            r8 = this;
            int r0 = r11.f9321d
            int r1 = r13.f9319b
            r2 = 4
            r3 = 1
            r4 = 0
            if (r0 >= r1) goto Ld
            int r1 = r1 - r3
            r13.f9319b = r1
            goto L20
        Ld:
            int r5 = r13.f9321d
            int r1 = r1 + r5
            if (r0 >= r1) goto L20
            int r5 = r5 - r3
            r13.f9321d = r5
            androidx.recyclerview.widget.r$a r0 = r8.f9534a
            int r1 = r11.f9319b
            java.lang.Object r5 = r13.f9320c
            androidx.recyclerview.widget.a$b r0 = r0.mo12237a(r2, r1, r3, r5)
            goto L21
        L20:
            r0 = r4
        L21:
            int r1 = r11.f9319b
            int r5 = r13.f9319b
            if (r1 > r5) goto L2b
            int r5 = r5 + r3
            r13.f9319b = r5
            goto L41
        L2b:
            int r6 = r13.f9321d
            int r7 = r5 + r6
            if (r1 >= r7) goto L41
            int r5 = r5 + r6
            int r5 = r5 - r1
            androidx.recyclerview.widget.r$a r4 = r8.f9534a
            int r1 = r1 + r3
            java.lang.Object r3 = r13.f9320c
            androidx.recyclerview.widget.a$b r4 = r4.mo12237a(r2, r1, r5, r3)
            int r1 = r13.f9321d
            int r1 = r1 - r5
            r13.f9321d = r1
        L41:
            r9.set(r12, r11)
            int r11 = r13.f9321d
            if (r11 <= 0) goto L4c
            r9.set(r10, r13)
            goto L54
        L4c:
            r9.remove(r10)
            androidx.recyclerview.widget.r$a r11 = r8.f9534a
            r11.mo12238b(r13)
        L54:
            if (r0 == 0) goto L59
            r9.add(r10, r0)
        L59:
            if (r4 == 0) goto L5e
            r9.add(r10, r4)
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.C2611r.m12450f(java.util.List, int, androidx.recyclerview.widget.a$b, int, androidx.recyclerview.widget.a$b):void");
    }
}
