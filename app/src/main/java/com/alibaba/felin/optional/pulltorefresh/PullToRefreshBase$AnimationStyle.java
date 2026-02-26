package com.alibaba.felin.optional.pulltorefresh;

import android.content.Context;
import android.content.res.TypedArray;
import p703wa.AbstractC22716b;
import p703wa.C22715a;
import p703wa.C22717c;
import va.AbstractC22442a;

/* loaded from: classes4.dex */
public enum PullToRefreshBase$AnimationStyle {
    ROTATE,
    FLIP;

    public static PullToRefreshBase$AnimationStyle getDefault() {
        return ROTATE;
    }

    public static PullToRefreshBase$AnimationStyle mapIntToValue(int i11) {
        return i11 != 1 ? ROTATE : FLIP;
    }

    public AbstractC22716b createLoadingLayout(Context context, PullToRefreshBase$Mode pullToRefreshBase$Mode, PullToRefreshBase$Orientation pullToRefreshBase$Orientation, TypedArray typedArray) {
        return AbstractC22442a.f66720d[ordinal()] != 2 ? new C22717c(context, pullToRefreshBase$Mode, pullToRefreshBase$Orientation, typedArray) : new C22715a(context, pullToRefreshBase$Mode, pullToRefreshBase$Orientation, typedArray);
    }
}
