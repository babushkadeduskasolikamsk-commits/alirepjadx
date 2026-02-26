package com.google.common.collect;

import com.p125uc.webview.export.extension.UCCore;

/* renamed from: com.google.common.collect.f0 */
/* loaded from: classes5.dex */
public abstract class AbstractC11595f0 {
    /* renamed from: a */
    public static int m41426a(int i11, double d11) {
        int iMax = Math.max(i11, 2);
        int iHighestOneBit = Integer.highestOneBit(iMax);
        if (iMax <= ((int) (d11 * iHighestOneBit))) {
            return iHighestOneBit;
        }
        int i12 = iHighestOneBit << 1;
        return i12 > 0 ? i12 : UCCore.VERIFY_POLICY_QUICK;
    }

    /* renamed from: b */
    public static boolean m41427b(int i11, int i12, double d11) {
        return ((double) i11) > d11 * ((double) i12) && i12 < 1073741824;
    }

    /* renamed from: c */
    public static int m41428c(int i11) {
        return (int) (Integer.rotateLeft((int) (i11 * (-862048943)), 15) * 461845907);
    }

    /* renamed from: d */
    public static int m41429d(Object obj) {
        return m41428c(obj == null ? 0 : obj.hashCode());
    }
}
