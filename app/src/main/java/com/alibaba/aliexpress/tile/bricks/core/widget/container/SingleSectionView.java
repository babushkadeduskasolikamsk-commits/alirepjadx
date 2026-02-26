package com.alibaba.aliexpress.tile.bricks.core.widget.container;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;

/* loaded from: classes4.dex */
public class SingleSectionView extends BaseSectionView {
    public static final String TAG = "ae.section.common.container";

    public SingleSectionView(Context context) {
        super(context);
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView
    public ViewGroup onInflateView(LayoutInflater layoutInflater) {
        setClipToPadding(false);
        return this;
    }
}
