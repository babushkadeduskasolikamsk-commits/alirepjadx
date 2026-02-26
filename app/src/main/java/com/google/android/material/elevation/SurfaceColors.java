package com.google.android.material.elevation;

import android.content.Context;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import k10.AbstractC17635c;
import k10.AbstractC17637e;
import t10.AbstractC21671a;
import w10.C22625a;

/* loaded from: classes5.dex */
public enum SurfaceColors {
    SURFACE_0(AbstractC17637e.f50949O),
    SURFACE_1(AbstractC17637e.f50951P),
    SURFACE_2(AbstractC17637e.f50953Q),
    SURFACE_3(AbstractC17637e.f50955R),
    SURFACE_4(AbstractC17637e.f50957S),
    SURFACE_5(AbstractC17637e.f50959T);

    private final int elevationResId;

    SurfaceColors(@DimenRes int i11) {
        this.elevationResId = i11;
    }

    @ColorInt
    public static int getColorForElevation(@NonNull Context context, @Dimension float f11) {
        return new C22625a(context).m72041b(AbstractC21671a.m69417b(context, AbstractC17635c.f50894s, 0), f11);
    }

    @ColorInt
    public int getColor(@NonNull Context context) {
        return getColorForElevation(context, context.getResources().getDimension(this.elevationResId));
    }
}
