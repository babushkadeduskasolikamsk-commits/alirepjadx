package androidx.appcompat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.AbstractC1731h;
import p378l0.AbstractC18824j;

/* loaded from: classes3.dex */
class AppCompatPopupWindow extends PopupWindow {

    /* renamed from: b */
    public static final boolean f1978b = false;

    /* renamed from: a */
    public boolean f1979a;

    public AppCompatPopupWindow(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super(context, attributeSet, i11);
        m1910a(context, attributeSet, i11, 0);
    }

    /* renamed from: a */
    public final void m1910a(Context context, AttributeSet attributeSet, int i11, int i12) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        C0663o0 c0663o0M2346v = C0663o0.m2346v(context, attributeSet, AbstractC18824j.f54821i2, i11, i12);
        if (c0663o0M2346v.m2365s(AbstractC18824j.f54831k2)) {
            m1911b(c0663o0M2346v.m2347a(AbstractC18824j.f54831k2, false));
        }
        setBackgroundDrawable(c0663o0M2346v.m2353g(AbstractC18824j.f54826j2));
        c0663o0M2346v.m2367x();
    }

    /* renamed from: b */
    public final void m1911b(boolean z11) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (f1978b) {
            this.f1979a = z11;
        } else {
            AbstractC1731h.m7901a(this, z11);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i11, int i12) {
        if (f1978b && this.f1979a) {
            i12 -= view.getHeight();
        }
        super.showAsDropDown(view, i11, i12);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i11, int i12, int i13, int i14) {
        if (f1978b && this.f1979a) {
            i12 -= view.getHeight();
        }
        super.update(view, i11, i12, i13, i14);
    }

    public AppCompatPopupWindow(Context context, AttributeSet attributeSet, int i11, int i12) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super(context, attributeSet, i11, i12);
        m1910a(context, attributeSet, i11, i12);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i11, int i12, int i13) {
        if (f1978b && this.f1979a) {
            i12 -= view.getHeight();
        }
        super.showAsDropDown(view, i11, i12, i13);
    }
}
