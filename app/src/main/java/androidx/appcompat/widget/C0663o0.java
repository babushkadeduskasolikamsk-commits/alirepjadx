package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.core.content.res.AbstractC1576a;
import p404m0.AbstractC19008a;

/* renamed from: androidx.appcompat.widget.o0 */
/* loaded from: classes.dex */
public class C0663o0 {

    /* renamed from: a */
    public final Context f2429a;

    /* renamed from: b */
    public final TypedArray f2430b;

    /* renamed from: c */
    public TypedValue f2431c;

    public C0663o0(Context context, TypedArray typedArray) {
        this.f2429a = context;
        this.f2430b = typedArray;
    }

    /* renamed from: t */
    public static C0663o0 m2344t(Context context, int i11, int[] iArr) {
        return new C0663o0(context, context.obtainStyledAttributes(i11, iArr));
    }

    /* renamed from: u */
    public static C0663o0 m2345u(Context context, AttributeSet attributeSet, int[] iArr) {
        return new C0663o0(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    /* renamed from: v */
    public static C0663o0 m2346v(Context context, AttributeSet attributeSet, int[] iArr, int i11, int i12) {
        return new C0663o0(context, context.obtainStyledAttributes(attributeSet, iArr, i11, i12));
    }

    /* renamed from: a */
    public boolean m2347a(int i11, boolean z11) {
        return this.f2430b.getBoolean(i11, z11);
    }

    /* renamed from: b */
    public int m2348b(int i11, int i12) {
        return this.f2430b.getColor(i11, i12);
    }

    /* renamed from: c */
    public ColorStateList m2349c(int i11) {
        int resourceId;
        ColorStateList colorStateListM60965a;
        return (!this.f2430b.hasValue(i11) || (resourceId = this.f2430b.getResourceId(i11, 0)) == 0 || (colorStateListM60965a = AbstractC19008a.m60965a(this.f2429a, resourceId)) == null) ? this.f2430b.getColorStateList(i11) : colorStateListM60965a;
    }

    /* renamed from: d */
    public float m2350d(int i11, float f11) {
        return this.f2430b.getDimension(i11, f11);
    }

    /* renamed from: e */
    public int m2351e(int i11, int i12) {
        return this.f2430b.getDimensionPixelOffset(i11, i12);
    }

    /* renamed from: f */
    public int m2352f(int i11, int i12) {
        return this.f2430b.getDimensionPixelSize(i11, i12);
    }

    /* renamed from: g */
    public Drawable m2353g(int i11) {
        int resourceId;
        return (!this.f2430b.hasValue(i11) || (resourceId = this.f2430b.getResourceId(i11, 0)) == 0) ? this.f2430b.getDrawable(i11) : AbstractC19008a.m60966b(this.f2429a, resourceId);
    }

    /* renamed from: h */
    public Drawable m2354h(int i11) {
        int resourceId;
        if (!this.f2430b.hasValue(i11) || (resourceId = this.f2430b.getResourceId(i11, 0)) == 0) {
            return null;
        }
        return C0646g.m2248b().m2253d(this.f2429a, resourceId, true);
    }

    /* renamed from: i */
    public float m2355i(int i11, float f11) {
        return this.f2430b.getFloat(i11, f11);
    }

    /* renamed from: j */
    public Typeface m2356j(int i11, int i12, AbstractC1576a.e eVar) {
        int resourceId = this.f2430b.getResourceId(i11, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f2431c == null) {
            this.f2431c = new TypedValue();
        }
        return AbstractC1576a.m7007i(this.f2429a, resourceId, this.f2431c, i12, eVar);
    }

    /* renamed from: k */
    public int m2357k(int i11, int i12) {
        return this.f2430b.getInt(i11, i12);
    }

    /* renamed from: l */
    public int m2358l(int i11, int i12) {
        return this.f2430b.getInteger(i11, i12);
    }

    /* renamed from: m */
    public int m2359m(int i11, int i12) {
        return this.f2430b.getLayoutDimension(i11, i12);
    }

    /* renamed from: n */
    public int m2360n(int i11, int i12) {
        return this.f2430b.getResourceId(i11, i12);
    }

    /* renamed from: o */
    public String m2361o(int i11) {
        return this.f2430b.getString(i11);
    }

    /* renamed from: p */
    public CharSequence m2362p(int i11) {
        return this.f2430b.getText(i11);
    }

    /* renamed from: q */
    public CharSequence[] m2363q(int i11) {
        return this.f2430b.getTextArray(i11);
    }

    /* renamed from: r */
    public TypedArray m2364r() {
        return this.f2430b;
    }

    /* renamed from: s */
    public boolean m2365s(int i11) {
        return this.f2430b.hasValue(i11);
    }

    /* renamed from: w */
    public TypedValue m2366w(int i11) {
        return this.f2430b.peekValue(i11);
    }

    /* renamed from: x */
    public void m2367x() {
        this.f2430b.recycle();
    }
}
