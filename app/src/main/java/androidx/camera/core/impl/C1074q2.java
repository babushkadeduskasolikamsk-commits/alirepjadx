package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: androidx.camera.core.impl.q2 */
/* loaded from: classes3.dex */
public final class C1074q2 {

    /* renamed from: a */
    public final List f3811a = new ArrayList();

    /* renamed from: b */
    public static void m4237b(List list, int i11, int[] iArr, int i12) {
        if (i12 >= iArr.length) {
            list.add((int[]) iArr.clone());
            return;
        }
        for (int i13 = 0; i13 < i11; i13++) {
            int i14 = 0;
            while (true) {
                if (i14 >= i12) {
                    iArr[i12] = i13;
                    m4237b(list, i11, iArr, i12 + 1);
                    break;
                } else if (i13 == iArr[i14]) {
                    break;
                } else {
                    i14++;
                }
            }
        }
    }

    /* renamed from: a */
    public boolean m4238a(SurfaceConfig surfaceConfig) {
        return this.f3811a.add(surfaceConfig);
    }

    /* renamed from: c */
    public final List m4239c(int i11) {
        ArrayList arrayList = new ArrayList();
        m4237b(arrayList, i11, new int[i11], 0);
        return arrayList;
    }

    /* renamed from: d */
    public List m4240d(List list) {
        int i11;
        if (list.isEmpty()) {
            return new ArrayList();
        }
        if (list.size() != this.f3811a.size()) {
            return null;
        }
        List listM4239c = m4239c(this.f3811a.size());
        SurfaceConfig[] surfaceConfigArr = new SurfaceConfig[list.size()];
        Iterator it = listM4239c.iterator();
        while (true) {
            i11 = 0;
            if (!it.hasNext()) {
                break;
            }
            int[] iArr = (int[]) it.next();
            boolean zM4035g = true;
            while (i11 < this.f3811a.size()) {
                if (iArr[i11] < list.size()) {
                    zM4035g &= ((SurfaceConfig) this.f3811a.get(i11)).m4035g((SurfaceConfig) list.get(iArr[i11]));
                    if (!zM4035g) {
                        break;
                    }
                    surfaceConfigArr[iArr[i11]] = (SurfaceConfig) this.f3811a.get(i11);
                }
                i11++;
            }
            if (zM4035g) {
                i11 = 1;
                break;
            }
        }
        if (i11 != 0) {
            return Arrays.asList(surfaceConfigArr);
        }
        return null;
    }
}
