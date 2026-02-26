package g20;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.internal.AbstractC10946e0;
import com.google.android.material.shape.MaterialShapeDrawable;

/* renamed from: g20.i */
/* loaded from: classes.dex */
public abstract class AbstractC14700i {
    /* renamed from: a */
    public static AbstractC14696e m51796a(int i11) {
        return i11 != 0 ? i11 != 1 ? m51797b() : new C14697f() : new C14703l();
    }

    /* renamed from: b */
    public static AbstractC14696e m51797b() {
        return new C14703l();
    }

    /* renamed from: c */
    public static C14698g m51798c() {
        return new C14698g();
    }

    /* renamed from: d */
    public static void m51799d(View view, float f11) {
        Drawable background = view.getBackground();
        if (background instanceof MaterialShapeDrawable) {
            ((MaterialShapeDrawable) background).setElevation(f11);
        }
    }

    /* renamed from: e */
    public static void m51800e(View view) {
        Drawable background = view.getBackground();
        if (background instanceof MaterialShapeDrawable) {
            m51801f(view, (MaterialShapeDrawable) background);
        }
    }

    /* renamed from: f */
    public static void m51801f(View view, MaterialShapeDrawable materialShapeDrawable) {
        if (materialShapeDrawable.m39487x()) {
            materialShapeDrawable.setParentAbsoluteElevation(AbstractC10946e0.m39126m(view));
        }
    }
}
