package com.alibaba.felin.core.recycler;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes4.dex */
public class LinearLayoutManagerFixed extends LinearLayoutManager {
    public LinearLayoutManagerFixed(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View onFocusSearchFailed(View view, int i11, RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        try {
            return super.onFocusSearchFailed(view, i11, c2577s, c2581w);
        } catch (Exception unused) {
            return null;
        }
    }
}
