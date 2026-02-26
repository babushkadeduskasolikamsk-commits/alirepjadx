package androidx.percentlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import androidx.percentlayout.widget.C2422a;

@Deprecated
/* loaded from: classes3.dex */
public class PercentRelativeLayout extends RelativeLayout {

    /* renamed from: a */
    public final C2422a f8626a;

    public PercentRelativeLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f8626a = new C2422a(this);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C2421a generateDefaultLayoutParams() {
        return new C2421a(-1, -1);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C2421a generateLayoutParams(AttributeSet attributeSet) {
        return new C2421a(getContext(), attributeSet);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        this.f8626a.m11373e();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        this.f8626a.m11371a(i11, i12);
        super.onMeasure(i11, i12);
        if (this.f8626a.m11372d()) {
            super.onMeasure(i11, i12);
        }
    }

    /* renamed from: androidx.percentlayout.widget.PercentRelativeLayout$a */
    public static class C2421a extends RelativeLayout.LayoutParams implements C2422a.b {

        /* renamed from: a */
        public C2422a.a f8627a;

        public C2421a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f8627a = C2422a.m11368c(context, attributeSet);
        }

        @Override // androidx.percentlayout.widget.C2422a.b
        /* renamed from: a */
        public C2422a.a mo11364a() {
            if (this.f8627a == null) {
                this.f8627a = new C2422a.a();
            }
            return this.f8627a;
        }

        @Override // android.view.ViewGroup.LayoutParams
        public void setBaseAttributes(TypedArray typedArray, int i11, int i12) {
            C2422a.m11367b(this, typedArray, i11, i12);
        }

        public C2421a(int i11, int i12) {
            super(i11, i12);
        }
    }
}
