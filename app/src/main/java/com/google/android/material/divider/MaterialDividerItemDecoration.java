package com.google.android.material.divider;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.internal.AbstractC10946e0;
import com.google.android.material.internal.AbstractC10968z;
import d20.AbstractC13952c;
import k10.AbstractC17635c;
import k10.AbstractC17637e;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import p613t2.AbstractC21672a;

/* loaded from: classes5.dex */
public class MaterialDividerItemDecoration extends RecyclerView.AbstractC2570l {

    /* renamed from: i */
    public static final int f33434i = AbstractC17644l.f51216L;

    /* renamed from: a */
    public Drawable f33435a;

    /* renamed from: b */
    public int f33436b;

    /* renamed from: c */
    public int f33437c;

    /* renamed from: d */
    public int f33438d;

    /* renamed from: e */
    public int f33439e;

    /* renamed from: f */
    public int f33440f;

    /* renamed from: g */
    public boolean f33441g;

    /* renamed from: h */
    public final Rect f33442h;

    public MaterialDividerItemDecoration(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        this(context, attributeSet, AbstractC17635c.f50841J, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2570l
    /* renamed from: e */
    public void mo11979e(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C2581w c2581w) {
        rect.set(0, 0, 0, 0);
        if (m38786o(recyclerView, view)) {
            if (this.f33438d == 1) {
                rect.bottom = this.f33436b;
            } else if (AbstractC10946e0.m39128o(recyclerView)) {
                rect.left = this.f33436b;
            } else {
                rect.right = this.f33436b;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2570l
    /* renamed from: g */
    public void mo11981g(Canvas canvas, RecyclerView recyclerView, RecyclerView.C2581w c2581w) {
        if (recyclerView.getLayoutManager() == null) {
            return;
        }
        if (this.f33438d == 1) {
            m38782k(canvas, recyclerView);
        } else {
            m38781j(canvas, recyclerView);
        }
    }

    /* renamed from: j */
    public final void m38781j(Canvas canvas, RecyclerView recyclerView) {
        int height;
        int paddingTop;
        int i11;
        int i12;
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            paddingTop = recyclerView.getPaddingTop();
            height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
            canvas.clipRect(recyclerView.getPaddingLeft(), paddingTop, recyclerView.getWidth() - recyclerView.getPaddingRight(), height);
        } else {
            height = recyclerView.getHeight();
            paddingTop = 0;
        }
        int i13 = paddingTop + this.f33439e;
        int i14 = height - this.f33440f;
        boolean zM39128o = AbstractC10946e0.m39128o(recyclerView);
        int childCount = recyclerView.getChildCount();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = recyclerView.getChildAt(i15);
            if (m38786o(recyclerView, childAt)) {
                recyclerView.getLayoutManager().getDecoratedBoundsWithMargins(childAt, this.f33442h);
                int iRound = Math.round(childAt.getTranslationX());
                if (zM39128o) {
                    i12 = this.f33442h.left + iRound;
                    i11 = this.f33436b + i12;
                } else {
                    i11 = iRound + this.f33442h.right;
                    i12 = i11 - this.f33436b;
                }
                this.f33435a.setBounds(i12, i13, i11, i14);
                this.f33435a.draw(canvas);
            }
        }
        canvas.restore();
    }

    /* renamed from: k */
    public final void m38782k(Canvas canvas, RecyclerView recyclerView) {
        int width;
        int paddingLeft;
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            paddingLeft = recyclerView.getPaddingLeft();
            width = recyclerView.getWidth() - recyclerView.getPaddingRight();
            canvas.clipRect(paddingLeft, recyclerView.getPaddingTop(), width, recyclerView.getHeight() - recyclerView.getPaddingBottom());
        } else {
            width = recyclerView.getWidth();
            paddingLeft = 0;
        }
        boolean zM39128o = AbstractC10946e0.m39128o(recyclerView);
        int i11 = paddingLeft + (zM39128o ? this.f33440f : this.f33439e);
        int i12 = width - (zM39128o ? this.f33439e : this.f33440f);
        int childCount = recyclerView.getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = recyclerView.getChildAt(i13);
            if (m38786o(recyclerView, childAt)) {
                recyclerView.getLayoutManager().getDecoratedBoundsWithMargins(childAt, this.f33442h);
                int iRound = this.f33442h.bottom + Math.round(childAt.getTranslationY());
                this.f33435a.setBounds(i11, iRound - this.f33436b, i12, iRound);
                this.f33435a.draw(canvas);
            }
        }
        canvas.restore();
    }

    /* renamed from: l */
    public void m38783l(int i11) {
        this.f33437c = i11;
        Drawable drawableM69447r = AbstractC21672a.m69447r(this.f33435a);
        this.f33435a = drawableM69447r;
        AbstractC21672a.m69443n(drawableM69447r, i11);
    }

    /* renamed from: m */
    public void m38784m(int i11) {
        if (i11 == 0 || i11 == 1) {
            this.f33438d = i11;
            return;
        }
        throw new IllegalArgumentException("Invalid orientation: " + i11 + ". It should be either HORIZONTAL or VERTICAL");
    }

    /* renamed from: n */
    public boolean m38785n(int i11, RecyclerView.Adapter adapter) {
        return true;
    }

    /* renamed from: o */
    public final boolean m38786o(RecyclerView recyclerView, View view) {
        int iM11840l0 = recyclerView.m11840l0(view);
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        return iM11840l0 != -1 && (!(adapter != null && iM11840l0 == adapter.mo11122g() - 1) || this.f33441g) && m38785n(iM11840l0, adapter);
    }

    public MaterialDividerItemDecoration(Context context, AttributeSet attributeSet, int i11, int i12) {
        this.f33442h = new Rect();
        TypedArray typedArrayM39242i = AbstractC10968z.m39242i(context, attributeSet, AbstractC17645m.f51549V5, i11, f33434i, new int[0]);
        this.f33437c = AbstractC13952c.m49397a(context, typedArrayM39242i, AbstractC17645m.f51562W5).getDefaultColor();
        this.f33436b = typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51601Z5, context.getResources().getDimensionPixelSize(AbstractC17637e.f50969Y));
        this.f33439e = typedArrayM39242i.getDimensionPixelOffset(AbstractC17645m.f51588Y5, 0);
        this.f33440f = typedArrayM39242i.getDimensionPixelOffset(AbstractC17645m.f51575X5, 0);
        this.f33441g = typedArrayM39242i.getBoolean(AbstractC17645m.f51615a6, true);
        typedArrayM39242i.recycle();
        this.f33435a = new ShapeDrawable();
        m38783l(this.f33437c);
        m38784m(i12);
    }
}
