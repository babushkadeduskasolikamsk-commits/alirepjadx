package com.google.android.material.textview;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import d20.AbstractC13951b;
import d20.AbstractC13952c;
import k10.AbstractC17635c;
import k10.AbstractC17645m;
import k20.AbstractC17651a;

/* loaded from: classes.dex */
public class MaterialTextView extends AppCompatTextView {
    public MaterialTextView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    /* renamed from: r */
    public static boolean m40304r(Context context) {
        return AbstractC13951b.m49392b(context, AbstractC17635c.f50889p0, true);
    }

    /* renamed from: s */
    public static int m40305s(Resources.Theme theme, AttributeSet attributeSet, int i11, int i12) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, AbstractC17645m.f51881t6, i11, i12);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(AbstractC17645m.f51895u6, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    /* renamed from: u */
    public static int m40306u(Context context, TypedArray typedArray, int... iArr) {
        int iM49400d = -1;
        for (int i11 = 0; i11 < iArr.length && iM49400d < 0; i11++) {
            iM49400d = AbstractC13952c.m49400d(context, typedArray, iArr[i11], -1);
        }
        return iM49400d;
    }

    /* renamed from: v */
    public static boolean m40307v(Context context, Resources.Theme theme, AttributeSet attributeSet, int i11, int i12) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, AbstractC17645m.f51881t6, i11, i12);
        int iM40306u = m40306u(context, typedArrayObtainStyledAttributes, AbstractC17645m.f51909v6, AbstractC17645m.f51923w6);
        typedArrayObtainStyledAttributes.recycle();
        return iM40306u != -1;
    }

    /* renamed from: q */
    public final void m40308q(Resources.Theme theme, int i11) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(i11, AbstractC17645m.f51825p6);
        int iM40306u = m40306u(getContext(), typedArrayObtainStyledAttributes, AbstractC17645m.f51853r6, AbstractC17645m.f51867s6);
        typedArrayObtainStyledAttributes.recycle();
        if (iM40306u >= 0) {
            setLineHeight(iM40306u);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextAppearance(Context context, int i11) throws Resources.NotFoundException {
        super.setTextAppearance(context, i11);
        if (m40304r(context)) {
            m40308q(context.getTheme(), i11);
        }
    }

    /* renamed from: t */
    public final void m40309t(AttributeSet attributeSet, int i11, int i12) throws Resources.NotFoundException {
        int iM40305s;
        Context context = getContext();
        if (m40304r(context)) {
            Resources.Theme theme = context.getTheme();
            if (m40307v(context, theme, attributeSet, i11, i12) || (iM40305s = m40305s(theme, attributeSet, i11, i12)) == -1) {
                return;
            }
            m40308q(theme, iM40305s);
        }
    }

    public MaterialTextView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) throws Resources.NotFoundException {
        super(AbstractC17651a.m57529c(context, attributeSet, i11, 0), attributeSet, i11);
        m40309t(attributeSet, i11, 0);
    }
}
