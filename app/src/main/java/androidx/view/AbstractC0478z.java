package androidx.view;

import android.graphics.Rect;
import android.view.View;

/* renamed from: androidx.activity.z */
/* loaded from: classes3.dex */
public abstract class AbstractC0478z {
    /* renamed from: b */
    public static final Rect m1276b(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        return rect;
    }
}
