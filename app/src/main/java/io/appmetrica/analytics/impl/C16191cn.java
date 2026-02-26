package io.appmetrica.analytics.impl;

import android.util.SparseArray;
import java.util.HashMap;

/* renamed from: io.appmetrica.analytics.impl.cn */
/* loaded from: classes6.dex */
public final class C16191cn {

    /* renamed from: c */
    public static final int[] f47494c = {0, 1, 2, 3};

    /* renamed from: a */
    public final SparseArray f47495a = new SparseArray();

    /* renamed from: b */
    public int f47496b = 0;

    public C16191cn(int[] iArr) {
        for (int i11 : iArr) {
            this.f47495a.put(i11, new HashMap());
        }
    }
}
