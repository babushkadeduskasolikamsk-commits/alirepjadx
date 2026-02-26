package p294ia;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: ia.a */
/* loaded from: classes4.dex */
public class C15347a extends RecyclerView.AbstractC2570l {

    /* renamed from: c */
    public static final int[] f45410c = {R.attr.listDivider};

    /* renamed from: a */
    public Drawable f45411a;

    /* renamed from: b */
    public int f45412b;

    public C15347a(Context context, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f45410c);
        this.f45411a = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        m53395l(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2570l
    /* renamed from: e */
    public void mo11979e(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C2581w c2581w) {
        if (this.f45412b == 1) {
            rect.set(0, 0, 0, this.f45411a.getIntrinsicHeight());
        } else {
            rect.set(0, 0, this.f45411a.getIntrinsicWidth(), 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2570l
    /* renamed from: g */
    public void mo11981g(Canvas canvas, RecyclerView recyclerView, RecyclerView.C2581w c2581w) {
        if (this.f45412b == 1) {
            m53394k(canvas, recyclerView);
        } else {
            m53393j(canvas, recyclerView);
        }
    }

    /* renamed from: j */
    public void m53393j(Canvas canvas, RecyclerView recyclerView) {
        int paddingTop = recyclerView.getPaddingTop();
        int height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
        int childCount = recyclerView.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = recyclerView.getChildAt(i11);
            int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C2571m) childAt.getLayoutParams())).rightMargin;
            this.f45411a.setBounds(right, paddingTop, this.f45411a.getIntrinsicHeight() + right, height);
            this.f45411a.draw(canvas);
        }
    }

    /* renamed from: k */
    public void m53394k(Canvas canvas, RecyclerView recyclerView) {
        int paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        int childCount = recyclerView.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = recyclerView.getChildAt(i11);
            int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C2571m) childAt.getLayoutParams())).bottomMargin;
            this.f45411a.setBounds(paddingLeft, bottom, width, this.f45411a.getIntrinsicHeight() + bottom);
            this.f45411a.draw(canvas);
        }
    }

    /* renamed from: l */
    public void m53395l(int i11) {
        if (i11 != 0 && i11 != 1) {
            throw new IllegalArgumentException("invalid orientation");
        }
        this.f45412b = i11;
    }
}
