package com.alibaba.felin.optional.dialog;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ListView;

/* loaded from: classes4.dex */
public class PickerListView extends ListView {
    public PickerListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.widget.ListView, android.widget.AbsListView
    public void layoutChildren() {
        super.layoutChildren();
    }

    public void setCallback(MaterialPickerViewDialog materialPickerViewDialog) {
    }
}
