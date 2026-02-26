package com.alibaba.aliexpress.painter.util;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import java.util.Random;

/* renamed from: com.alibaba.aliexpress.painter.util.b */
/* loaded from: classes4.dex */
public abstract class AbstractC4097b {

    /* renamed from: a */
    public static int[] f13972a = {-3028796, -2106409, -1842209, -1910315, -1187625, -2237218, -2765110, -3356985, -2501679, -724759, -1579806, -2107940};

    /* renamed from: a */
    public static Drawable m17286a() {
        return new ColorDrawable(f13972a[new Random().nextInt(f13972a.length)]);
    }
}
