package androidx.constraintlayout.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes3.dex */
public class Group extends ConstraintHelper {
    public Group(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: n */
    public void mo5641n(AttributeSet attributeSet) {
        super.mo5641n(attributeSet);
        this.f5664e = false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m6384h();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: r */
    public void mo5645r(ConstraintLayout constraintLayout) {
        ConstraintLayout.C1493b c1493b = (ConstraintLayout.C1493b) getLayoutParams();
        c1493b.f5746n0.m6090Y0(0);
        c1493b.f5746n0.m6145z0(0);
    }

    @Override // android.view.View
    public void setElevation(float f11) {
        super.setElevation(f11);
        m6384h();
    }

    @Override // android.view.View
    public void setVisibility(int i11) {
        super.setVisibility(i11);
        m6384h();
    }

    public Group(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
