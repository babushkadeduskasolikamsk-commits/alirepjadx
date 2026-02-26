package androidx.work.impl;

import androidx.work.AbstractC2995m;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.work.impl.b0 */
/* loaded from: classes3.dex */
public abstract class AbstractC2936b0 {

    /* renamed from: a */
    public static final String f10632a;

    /* renamed from: b */
    public static final String[] f10633b;

    static {
        String strM14049i = AbstractC2995m.m14049i("WrkDbPathHelper");
        Intrinsics.checkNotNullExpressionValue(strM14049i, "tagWithPrefix(\"WrkDbPathHelper\")");
        f10632a = strM14049i;
        f10633b = new String[]{"-journal", "-shm", "-wal"};
    }
}
