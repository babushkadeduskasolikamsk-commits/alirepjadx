package com.google.android.material.radiobutton;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.core.widget.AbstractC1726c;
import com.google.android.material.internal.AbstractC10968z;
import d20.AbstractC13952c;
import k10.AbstractC17635c;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import k20.AbstractC17651a;
import t10.AbstractC21671a;

/* loaded from: classes5.dex */
public class MaterialRadioButton extends AppCompatRadioButton {

    /* renamed from: g */
    public static final int f33917g = AbstractC17644l.f51210F;

    /* renamed from: h */
    public static final int[][] f33918h = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* renamed from: e */
    public ColorStateList f33919e;

    /* renamed from: f */
    public boolean f33920f;

    public MaterialRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC17635c.f50861b0);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f33919e == null) {
            int iM69419d = AbstractC21671a.m69419d(this, AbstractC17635c.f50878k);
            int iM69419d2 = AbstractC21671a.m69419d(this, AbstractC17635c.f50886o);
            int iM69419d3 = AbstractC21671a.m69419d(this, AbstractC17635c.f50894s);
            int[][] iArr = f33918h;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = AbstractC21671a.m69426k(iM69419d3, iM69419d, 1.0f);
            iArr2[1] = AbstractC21671a.m69426k(iM69419d3, iM69419d2, 0.54f);
            iArr2[2] = AbstractC21671a.m69426k(iM69419d3, iM69419d2, 0.38f);
            iArr2[3] = AbstractC21671a.m69426k(iM69419d3, iM69419d2, 0.38f);
            this.f33919e = new ColorStateList(iArr, iArr2);
        }
        return this.f33919e;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f33920f && AbstractC1726c.m7872b(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z11) {
        this.f33920f = z11;
        if (z11) {
            AbstractC1726c.m7874d(this, getMaterialThemeColorsTintList());
        } else {
            AbstractC1726c.m7874d(this, null);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialRadioButton(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        int i12 = f33917g;
        super(AbstractC17651a.m57529c(context, attributeSet, i11, i12), attributeSet, i11);
        Context context2 = getContext();
        TypedArray typedArrayM39242i = AbstractC10968z.m39242i(context2, attributeSet, AbstractC17645m.f51629b6, i11, i12, new int[0]);
        if (typedArrayM39242i.hasValue(AbstractC17645m.f51643c6)) {
            AbstractC1726c.m7874d(this, AbstractC13952c.m49397a(context2, typedArrayM39242i, AbstractC17645m.f51643c6));
        }
        this.f33920f = typedArrayM39242i.getBoolean(AbstractC17645m.f51657d6, false);
        typedArrayM39242i.recycle();
    }
}
