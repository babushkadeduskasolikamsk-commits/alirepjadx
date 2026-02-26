package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;

/* renamed from: com.google.android.material.internal.f0 */
/* loaded from: classes5.dex */
public abstract class AbstractC10948f0 {

    /* renamed from: com.google.android.material.internal.f0$a */
    public static class a {
        /* renamed from: a */
        public static Rect m39135a(WindowManager windowManager) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            Rect rect = new Rect();
            rect.right = point.x;
            rect.bottom = point.y;
            return rect;
        }
    }

    /* renamed from: com.google.android.material.internal.f0$b */
    public static class b {
        /* renamed from: a */
        public static Rect m39136a(WindowManager windowManager) {
            return windowManager.getCurrentWindowMetrics().getBounds();
        }
    }

    /* renamed from: a */
    public static Rect m39134a(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        return Build.VERSION.SDK_INT >= 30 ? b.m39136a(windowManager) : a.m39135a(windowManager);
    }
}
