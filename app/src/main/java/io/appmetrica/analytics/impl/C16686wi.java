package io.appmetrica.analytics.impl;

import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.Display;
import io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import java.lang.reflect.Method;

/* renamed from: io.appmetrica.analytics.impl.wi */
/* loaded from: classes6.dex */
public final class C16686wi implements FunctionWithThrowable {
    @Override // io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable
    public final Object apply(Object obj) {
        int width;
        int height;
        int i11;
        int i12;
        Display display = (Display) obj;
        if (AndroidUtils.isApiAchieved(17)) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            display.getRealMetrics(displayMetrics);
            i12 = displayMetrics.widthPixels;
            i11 = displayMetrics.heightPixels;
        } else {
            try {
                Method method = Display.class.getMethod("getRawHeight", null);
                width = ((Integer) Display.class.getMethod("getRawWidth", null).invoke(display, null)).intValue();
                height = ((Integer) method.invoke(display, null)).intValue();
            } catch (Throwable unused) {
                width = display.getWidth();
                height = display.getHeight();
            }
            int i13 = width;
            i11 = height;
            i12 = i13;
        }
        return new Point(i12, i11);
    }
}
