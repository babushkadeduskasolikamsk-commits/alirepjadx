package com.aliexpress.aer.home.fusion.tabs;

import android.R;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import com.p125uc.webview.export.extension.UCExtension;

/* renamed from: com.aliexpress.aer.home.fusion.tabs.h */
/* loaded from: classes.dex */
public final class C5543h {

    /* renamed from: a */
    public static final C5543h f18971a = new C5543h();

    /* renamed from: a */
    public StateListDrawable m22332a() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        float f11 = (int) (14 * Resources.getSystem().getDisplayMetrics().density);
        int i11 = (int) (2 * Resources.getSystem().getDisplayMetrics().density);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadii(new float[]{f11, f11, f11, f11, f11, f11, f11, f11});
        gradientDrawable.setColor(0);
        gradientDrawable.setStroke(i11, UCExtension.EXTEND_INPUT_TYPE_MASK);
        stateListDrawable.addState(new int[]{R.attr.state_selected}, gradientDrawable);
        stateListDrawable.addState(new int[0], new ColorDrawable(0));
        return stateListDrawable;
    }
}
