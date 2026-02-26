package com.google.android.material.bottomnavigation;

import android.content.Context;
import androidx.annotation.DimenRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.google.android.material.navigation.AbstractC10981c;
import k10.AbstractC17637e;
import k10.AbstractC17641i;

@RestrictTo
/* loaded from: classes.dex */
public class BottomNavigationItemView extends AbstractC10981c {
    public BottomNavigationItemView(@NonNull Context context) {
        super(context);
    }

    @Override // com.google.android.material.navigation.AbstractC10981c
    @DimenRes
    public int getItemDefaultMarginResId() {
        return AbstractC17637e.f50984f;
    }

    @Override // com.google.android.material.navigation.AbstractC10981c
    @LayoutRes
    public int getItemLayoutResId() {
        return AbstractC17641i.f51127a;
    }
}
