package com.alibaba.felin.core.foreground;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: com.alibaba.felin.core.foreground.a */
/* loaded from: classes4.dex */
public abstract class AbstractC4294a {

    /* renamed from: com.alibaba.felin.core.foreground.a$a */
    public interface a {
        /* renamed from: a */
        Drawable mo18116a();

        /* renamed from: b */
        int mo18117b();
    }

    /* renamed from: a */
    public static void m18122a(ViewGroup viewGroup, Canvas canvas) {
        a aVar;
        Drawable drawableMo18116a;
        int childCount = viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if (childAt.getVisibility() == 0 && (drawableMo18116a = (aVar = (a) childAt.getLayoutParams()).mo18116a()) != null) {
                if (aVar.mo18117b() == 0) {
                    drawableMo18116a.setBounds(childAt.getLeft(), childAt.getBottom(), childAt.getRight(), viewGroup.getBottom());
                } else {
                    drawableMo18116a.setBounds(childAt.getLeft(), viewGroup.getTop(), childAt.getRight(), childAt.getTop());
                }
                drawableMo18116a.draw(canvas);
            }
        }
    }
}
