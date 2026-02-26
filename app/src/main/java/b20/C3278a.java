package b20;

import android.content.Context;
import android.view.View;
import com.google.android.material.navigation.AbstractC10981c;
import k10.AbstractC17637e;
import k10.AbstractC17641i;

/* renamed from: b20.a */
/* loaded from: classes5.dex */
public final class C3278a extends AbstractC10981c {
    public C3278a(Context context) {
        super(context);
    }

    @Override // com.google.android.material.navigation.AbstractC10981c
    public int getItemDefaultMarginResId() {
        return AbstractC17637e.f50938I0;
    }

    @Override // com.google.android.material.navigation.AbstractC10981c
    public int getItemLayoutResId() {
        return AbstractC17641i.f51120D;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        if (View.MeasureSpec.getMode(i12) == 0) {
            setMeasuredDimension(getMeasuredWidthAndState(), Math.max(getMeasuredHeight(), View.MeasureSpec.getSize(i12)));
        }
    }
}
