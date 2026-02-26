package com.yandex.pay.core.widgets.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import s60.AbstractC21450d;
import u60.AbstractC22049d;

/* renamed from: com.yandex.pay.core.widgets.view.a */
/* loaded from: classes4.dex */
public final class C13711a extends RecyclerView.AbstractC2570l {

    /* renamed from: a */
    public final int f40904a;

    /* renamed from: b */
    public final int f40905b;

    /* renamed from: c */
    public final int f40906c;

    /* renamed from: d */
    public final Drawable f40907d;

    public /* synthetic */ C13711a(Context context, int i11, int i12, int i13, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, i11, i12, (i14 & 8) != 0 ? 2 : i13);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2570l
    /* renamed from: g */
    public void mo11981g(Canvas c11, RecyclerView parent, RecyclerView.C2581w state) {
        Intrinsics.checkNotNullParameter(c11, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childCount = parent.getChildCount() - 1;
        for (int i11 = 0; i11 < childCount; i11++) {
            int bottom = parent.getChildAt(i11).getBottom();
            this.f40907d.setBounds(this.f40904a + parent.getPaddingStart(), bottom, (parent.getWidth() - parent.getPaddingEnd()) - this.f40905b, this.f40906c + bottom);
            this.f40907d.draw(c11);
        }
    }

    public C13711a(Context context, int i11, int i12, int i13) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f40904a = i11;
        this.f40905b = i12;
        this.f40906c = i13;
        Drawable drawableM70295c = AbstractC22049d.m70295c(context, AbstractC21450d.f63530c);
        if (drawableM70295c == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.f40907d = drawableM70295c;
    }
}
