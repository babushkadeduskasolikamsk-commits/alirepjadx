package p183ea;

import android.R;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.StateSet;
import androidx.core.content.ContextCompat;
import p613t2.AbstractC21672a;
import p620t9.AbstractC21813f;

/* renamed from: ea.a */
/* loaded from: classes4.dex */
public class C14197a {

    /* renamed from: a */
    public int f41960a = 0;

    /* renamed from: b */
    public int f41961b = 0;

    /* renamed from: c */
    public int f41962c = -1;

    /* renamed from: d */
    public int f41963d = 0;

    /* renamed from: a */
    public Drawable m50213a(Context context) {
        if (this.f41963d != 1) {
            Drawable drawableM69447r = AbstractC21672a.m69447r(ContextCompat.m6903g(context, AbstractC21813f.f64386n).mutate());
            AbstractC21672a.m69445p(drawableM69447r, PorterDuff.Mode.MULTIPLY);
            AbstractC21672a.m69443n(drawableM69447r, this.f41960a);
            return drawableM69447r;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        GradientDrawable gradientDrawable = (GradientDrawable) ContextCompat.m6903g(context, AbstractC21813f.f64385m);
        GradientDrawable gradientDrawable2 = (GradientDrawable) gradientDrawable.getConstantState().newDrawable().mutate();
        gradientDrawable.setColor(this.f41960a);
        gradientDrawable2.setColor(this.f41961b);
        int i11 = this.f41962c;
        if (i11 > -1) {
            gradientDrawable.setCornerRadius(i11);
            gradientDrawable2.setCornerRadius(this.f41962c);
        }
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawable2);
        stateListDrawable.addState(StateSet.WILD_CARD, gradientDrawable);
        return stateListDrawable;
    }

    /* renamed from: b */
    public C14197a m50214b(int i11) {
        this.f41960a = i11;
        return this;
    }

    /* renamed from: c */
    public C14197a m50215c(int i11) {
        this.f41961b = i11;
        return this;
    }

    /* renamed from: d */
    public C14197a m50216d(int i11) {
        this.f41962c = i11;
        return this;
    }

    /* renamed from: e */
    public C14197a m50217e(int i11) {
        this.f41963d = i11;
        return this;
    }
}
