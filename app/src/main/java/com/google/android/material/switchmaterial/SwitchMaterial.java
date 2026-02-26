package com.google.android.material.switchmaterial;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import com.google.android.material.internal.AbstractC10946e0;
import com.google.android.material.internal.AbstractC10968z;
import k10.AbstractC17635c;
import k10.AbstractC17637e;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import k20.AbstractC17651a;
import t10.AbstractC21671a;
import w10.C22625a;

/* loaded from: classes5.dex */
public class SwitchMaterial extends SwitchCompat {

    /* renamed from: q0 */
    public static final int f34339q0 = AbstractC17644l.f51211G;

    /* renamed from: r0 */
    public static final int[][] f34340r0 = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* renamed from: W */
    public final C22625a f34341W;

    /* renamed from: c0 */
    public ColorStateList f34342c0;

    /* renamed from: k0 */
    public ColorStateList f34343k0;

    /* renamed from: p0 */
    public boolean f34344p0;

    /* JADX WARN: Illegal instructions before constructor call */
    public SwitchMaterial(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        int i12 = f34339q0;
        super(AbstractC17651a.m57529c(context, attributeSet, i11, i12), attributeSet, i11);
        Context context2 = getContext();
        this.f34341W = new C22625a(context2);
        TypedArray typedArrayM39242i = AbstractC10968z.m39242i(context2, attributeSet, AbstractC17645m.f51745ja, i11, i12, new int[0]);
        this.f34344p0 = typedArrayM39242i.getBoolean(AbstractC17645m.f51759ka, false);
        typedArrayM39242i.recycle();
    }

    private ColorStateList getMaterialThemeColorsThumbTintList() throws Resources.NotFoundException {
        if (this.f34342c0 == null) {
            int iM69419d = AbstractC21671a.m69419d(this, AbstractC17635c.f50894s);
            int iM69419d2 = AbstractC21671a.m69419d(this, AbstractC17635c.f50878k);
            float dimension = getResources().getDimension(AbstractC17637e.f50964V0);
            if (this.f34341W.m72044e()) {
                dimension += AbstractC10946e0.m39126m(this);
            }
            int iM72042c = this.f34341W.m72042c(iM69419d, dimension);
            int[][] iArr = f34340r0;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = AbstractC21671a.m69426k(iM69419d, iM69419d2, 1.0f);
            iArr2[1] = iM72042c;
            iArr2[2] = AbstractC21671a.m69426k(iM69419d, iM69419d2, 0.38f);
            iArr2[3] = iM72042c;
            this.f34342c0 = new ColorStateList(iArr, iArr2);
        }
        return this.f34342c0;
    }

    private ColorStateList getMaterialThemeColorsTrackTintList() {
        if (this.f34343k0 == null) {
            int[][] iArr = f34340r0;
            int[] iArr2 = new int[iArr.length];
            int iM69419d = AbstractC21671a.m69419d(this, AbstractC17635c.f50894s);
            int iM69419d2 = AbstractC21671a.m69419d(this, AbstractC17635c.f50878k);
            int iM69419d3 = AbstractC21671a.m69419d(this, AbstractC17635c.f50886o);
            iArr2[0] = AbstractC21671a.m69426k(iM69419d, iM69419d2, 0.54f);
            iArr2[1] = AbstractC21671a.m69426k(iM69419d, iM69419d3, 0.32f);
            iArr2[2] = AbstractC21671a.m69426k(iM69419d, iM69419d2, 0.12f);
            iArr2[3] = AbstractC21671a.m69426k(iM69419d, iM69419d3, 0.12f);
            this.f34343k0 = new ColorStateList(iArr, iArr2);
        }
        return this.f34343k0;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f34344p0 && getThumbTintList() == null) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
        }
        if (this.f34344p0 && getTrackTintList() == null) {
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        }
    }

    public void setUseMaterialThemeColors(boolean z11) {
        this.f34344p0 = z11;
        if (z11) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        } else {
            setThumbTintList(null);
            setTrackTintList(null);
        }
    }
}
