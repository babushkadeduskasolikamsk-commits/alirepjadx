package p321j4;

import android.view.View;
import android.view.ViewGroup;

/* renamed from: j4.b */
/* loaded from: classes.dex */
public abstract class AbstractC17430b {
    /* renamed from: a */
    public static View m56959a(View view, int i11) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View viewFindViewById = viewGroup.getChildAt(i12).findViewById(i11);
            if (viewFindViewById != null) {
                return viewFindViewById;
            }
        }
        return null;
    }
}
