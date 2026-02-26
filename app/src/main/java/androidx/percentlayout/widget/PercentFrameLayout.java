package androidx.percentlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.percentlayout.widget.C2422a;

@Deprecated
/* loaded from: classes3.dex */
public class PercentFrameLayout extends FrameLayout {

    /* renamed from: a */
    public final C2422a f8624a;

    public PercentFrameLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f8624a = new C2422a(this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C2420a generateDefaultLayoutParams() {
        return new C2420a(-1, -1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C2420a generateLayoutParams(AttributeSet attributeSet) {
        return new C2420a(getContext(), attributeSet);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        this.f8624a.m11373e();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        this.f8624a.m11371a(i11, i12);
        super.onMeasure(i11, i12);
        if (this.f8624a.m11372d()) {
            super.onMeasure(i11, i12);
        }
    }

    /* renamed from: androidx.percentlayout.widget.PercentFrameLayout$a */
    public static class C2420a extends FrameLayout.LayoutParams implements C2422a.b {

        /* renamed from: a */
        public C2422a.a f8625a;

        public C2420a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f8625a = C2422a.m11368c(context, attributeSet);
        }

        @Override // androidx.percentlayout.widget.C2422a.b
        /* renamed from: a */
        public C2422a.a mo11364a() {
            if (this.f8625a == null) {
                this.f8625a = new C2422a.a();
            }
            return this.f8625a;
        }

        @Override // android.view.ViewGroup.LayoutParams
        public void setBaseAttributes(TypedArray typedArray, int i11, int i12) {
            C2422a.m11367b(this, typedArray, i11, i12);
        }

        public C2420a(int i11, int i12) {
            super(i11, i12);
        }
    }
}
