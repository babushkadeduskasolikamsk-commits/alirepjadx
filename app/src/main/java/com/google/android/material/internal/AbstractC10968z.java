package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.widget.C0663o0;
import d20.AbstractC13951b;
import k10.AbstractC17635c;
import k10.AbstractC17645m;

/* renamed from: com.google.android.material.internal.z */
/* loaded from: classes.dex */
public abstract class AbstractC10968z {

    /* renamed from: a */
    public static final int[] f33825a = {AbstractC17635c.f50890q};

    /* renamed from: b */
    public static final int[] f33826b = {AbstractC17635c.f50892r};

    /* renamed from: a */
    public static void m39234a(Context context) {
        m39238e(context, f33825a, "Theme.AppCompat");
    }

    /* renamed from: b */
    public static void m39235b(Context context, AttributeSet attributeSet, int i11, int i12) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC17645m.f51971zc, i11, i12);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(AbstractC17645m.f51277Bc, false);
        typedArrayObtainStyledAttributes.recycle();
        if (z11) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(AbstractC17635c.f50833B, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                m39236c(context);
            }
        }
        m39234a(context);
    }

    /* renamed from: c */
    public static void m39236c(Context context) {
        m39238e(context, f33826b, "Theme.MaterialComponents");
    }

    /* renamed from: d */
    public static void m39237d(Context context, AttributeSet attributeSet, int[] iArr, int i11, int i12, int... iArr2) {
        boolean zM39239f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC17645m.f51971zc, i11, i12);
        if (!typedArrayObtainStyledAttributes.getBoolean(AbstractC17645m.f51291Cc, false)) {
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        if (iArr2 == null || iArr2.length == 0) {
            zM39239f = typedArrayObtainStyledAttributes.getResourceId(AbstractC17645m.f51263Ac, -1) != -1;
        } else {
            zM39239f = m39239f(context, attributeSet, iArr, i11, i12, iArr2);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!zM39239f) {
            throw new IllegalArgumentException("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
        }
    }

    /* renamed from: e */
    public static void m39238e(Context context, int[] iArr, String str) {
        if (m39241h(context, iArr)) {
            return;
        }
        throw new IllegalArgumentException("The style on this component requires your app theme to be " + str + " (or a descendant).");
    }

    /* renamed from: f */
    public static boolean m39239f(Context context, AttributeSet attributeSet, int[] iArr, int i11, int i12, int... iArr2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i11, i12);
        for (int i13 : iArr2) {
            if (typedArrayObtainStyledAttributes.getResourceId(i13, -1) == -1) {
                typedArrayObtainStyledAttributes.recycle();
                return false;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return true;
    }

    /* renamed from: g */
    public static boolean m39240g(Context context) {
        return AbstractC13951b.m49392b(context, AbstractC17635c.f50832A, false);
    }

    /* renamed from: h */
    public static boolean m39241h(Context context, int[] iArr) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        for (int i11 = 0; i11 < iArr.length; i11++) {
            if (!typedArrayObtainStyledAttributes.hasValue(i11)) {
                typedArrayObtainStyledAttributes.recycle();
                return false;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return true;
    }

    /* renamed from: i */
    public static TypedArray m39242i(Context context, AttributeSet attributeSet, int[] iArr, int i11, int i12, int... iArr2) {
        m39235b(context, attributeSet, i11, i12);
        m39237d(context, attributeSet, iArr, i11, i12, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i11, i12);
    }

    /* renamed from: j */
    public static C0663o0 m39243j(Context context, AttributeSet attributeSet, int[] iArr, int i11, int i12, int... iArr2) {
        m39235b(context, attributeSet, i11, i12);
        m39237d(context, attributeSet, iArr, i11, i12, iArr2);
        return C0663o0.m2346v(context, attributeSet, iArr, i11, i12);
    }
}
