package androidx.room.util;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.room.util.m */
/* loaded from: classes.dex */
public abstract class AbstractC2755m {

    /* renamed from: a */
    public static final String[] f9919a = new String[0];

    /* renamed from: a */
    public static final void m13052a(StringBuilder builder, int i11) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        for (int i12 = 0; i12 < i11; i12++) {
            builder.append(WVUtils.URL_DATA_CHAR);
            if (i12 < i11 - 1) {
                builder.append(",");
            }
        }
    }
}
