package p613t2;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* renamed from: t2.f */
/* loaded from: classes3.dex */
public final class C21677f extends Drawable.ConstantState {

    /* renamed from: a */
    public int f64056a;

    /* renamed from: b */
    public Drawable.ConstantState f64057b;

    /* renamed from: c */
    public ColorStateList f64058c;

    /* renamed from: d */
    public PorterDuff.Mode f64059d;

    public C21677f(C21677f c21677f) {
        this.f64058c = null;
        this.f64059d = AbstractC21675d.f64048g;
        if (c21677f != null) {
            this.f64056a = c21677f.f64056a;
            this.f64057b = c21677f.f64057b;
            this.f64058c = c21677f.f64058c;
            this.f64059d = c21677f.f64059d;
        }
    }

    /* renamed from: a */
    public boolean m69471a() {
        return this.f64057b != null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        int i11 = this.f64056a;
        Drawable.ConstantState constantState = this.f64057b;
        return i11 | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        return newDrawable(null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        return new C21676e(this, resources);
    }
}
