package com.google.android.gms.internal.measurement;

import android.os.Build;
import com.p125uc.webview.export.extension.UCExtension;

/* renamed from: com.google.android.gms.internal.measurement.k1 */
/* loaded from: classes5.dex */
public abstract class AbstractC9381k1 {

    /* renamed from: a */
    public static final int f29138a;

    static {
        f29138a = Build.VERSION.SDK_INT >= 31 ? UCExtension.EXTEND_INPUT_TYPE_IDCARD : 0;
    }
}
