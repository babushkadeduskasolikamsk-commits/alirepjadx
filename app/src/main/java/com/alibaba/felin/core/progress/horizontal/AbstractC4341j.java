package com.alibaba.felin.core.progress.horizontal;

import android.animation.ObjectAnimator;
import android.graphics.Path;

/* renamed from: com.alibaba.felin.core.progress.horizontal.j */
/* loaded from: classes4.dex */
public abstract class AbstractC4341j {
    /* renamed from: a */
    public static ObjectAnimator m18252a(Object obj, String str, String str2, Path path) {
        return ObjectAnimator.ofFloat(obj, str, str2, path);
    }
}
