package d00;

import a00.C0015e;
import android.content.Context;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.C8907a;

/* renamed from: d00.d0 */
/* loaded from: classes.dex */
public final class C13884d0 {

    /* renamed from: a */
    public final SparseIntArray f41291a = new SparseIntArray();

    /* renamed from: b */
    public C0015e f41292b;

    public C13884d0(C0015e c0015e) {
        AbstractC13910m.m49335l(c0015e);
        this.f41292b = c0015e;
    }

    /* renamed from: a */
    public final int m49267a(Context context, C8907a.f fVar) {
        AbstractC13910m.m49335l(context);
        AbstractC13910m.m49335l(fVar);
        int iMo13j = 0;
        if (!fVar.m34029j()) {
            return 0;
        }
        int iMo34034p = fVar.mo34034p();
        int iM49268b = m49268b(context, iMo34034p);
        if (iM49268b != -1) {
            return iM49268b;
        }
        SparseIntArray sparseIntArray = this.f41291a;
        synchronized (sparseIntArray) {
            int i11 = 0;
            while (true) {
                try {
                    if (i11 >= sparseIntArray.size()) {
                        iMo13j = -1;
                        break;
                    }
                    int iKeyAt = sparseIntArray.keyAt(i11);
                    if (iKeyAt > iMo34034p && sparseIntArray.get(iKeyAt) == 0) {
                        break;
                    }
                    i11++;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (iMo13j == -1) {
                iMo13j = this.f41292b.mo13j(context, iMo34034p);
            }
            sparseIntArray.put(iMo34034p, iMo13j);
        }
        return iMo13j;
    }

    /* renamed from: b */
    public final int m49268b(Context context, int i11) {
        int i12;
        SparseIntArray sparseIntArray = this.f41291a;
        synchronized (sparseIntArray) {
            i12 = sparseIntArray.get(i11, -1);
        }
        return i12;
    }

    /* renamed from: c */
    public final void m49269c() {
        SparseIntArray sparseIntArray = this.f41291a;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
    }
}
