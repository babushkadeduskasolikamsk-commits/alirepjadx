package k20;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import k10.AbstractC17635c;
import p503q0.C20334d;

/* renamed from: k20.a */
/* loaded from: classes.dex */
public abstract class AbstractC17651a {

    /* renamed from: a */
    public static final int[] f52406a = {R.attr.theme, AbstractC17635c.f50895s0};

    /* renamed from: b */
    public static final int[] f52407b = {AbstractC17635c.f50842K};

    /* renamed from: a */
    public static int m57527a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f52406a);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId != 0 ? resourceId : resourceId2;
    }

    /* renamed from: b */
    public static int m57528b(Context context, AttributeSet attributeSet, int i11, int i12) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f52407b, i11, i12);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    /* renamed from: c */
    public static Context m57529c(Context context, AttributeSet attributeSet, int i11, int i12) {
        int iM57528b = m57528b(context, attributeSet, i11, i12);
        boolean z11 = (context instanceof C20334d) && ((C20334d) context).m65040c() == iM57528b;
        if (iM57528b == 0 || z11) {
            return context;
        }
        C20334d c20334d = new C20334d(context, iM57528b);
        int iM57527a = m57527a(context, attributeSet);
        if (iM57527a != 0) {
            c20334d.getTheme().applyStyle(iM57527a, true);
        }
        return c20334d;
    }
}
