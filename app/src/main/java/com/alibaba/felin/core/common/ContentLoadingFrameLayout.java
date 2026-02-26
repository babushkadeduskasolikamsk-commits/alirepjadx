package com.alibaba.felin.core.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import p620t9.AbstractC21814g;
import p620t9.AbstractC21816i;

/* loaded from: classes4.dex */
public class ContentLoadingFrameLayout extends FrameLayout {

    /* renamed from: com.alibaba.felin.core.common.ContentLoadingFrameLayout$a */
    public class RunnableC4268a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ View f14558a;

        public RunnableC4268a(View view) {
            this.f14558a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f14558a.setVisibility(0);
        }
    }

    public ContentLoadingFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: a */
    public final void m18012a() {
        View.inflate(getContext(), AbstractC21816i.f64442a, this);
        View viewFindViewById = findViewById(AbstractC21814g.f64416c);
        setClickable(true);
        postDelayed(new RunnableC4268a(viewFindViewById), 300L);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        if (isInEditMode()) {
            return;
        }
        m18012a();
    }
}
