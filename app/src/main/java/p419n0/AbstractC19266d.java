package p419n0;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;
import p419n0.AbstractC19264b;

/* renamed from: n0.d */
/* loaded from: classes3.dex */
public abstract class AbstractC19266d extends AbstractC19264b {

    /* renamed from: m */
    public a f56478m;

    /* renamed from: n */
    public boolean f56479n;

    /* renamed from: n0.d$a */
    public static class a extends AbstractC19264b.d {

        /* renamed from: J */
        public int[][] f56480J;

        public a(a aVar, AbstractC19266d abstractC19266d, Resources resources) {
            super(aVar, abstractC19266d, resources);
            if (aVar != null) {
                this.f56480J = aVar.f56480J;
            } else {
                this.f56480J = new int[m61876f()][];
            }
        }

        /* renamed from: A */
        public int m61896A(int[] iArr) {
            int[][] iArr2 = this.f56480J;
            int iM61878h = m61878h();
            for (int i11 = 0; i11 < iM61878h; i11++) {
                if (StateSet.stateSetMatches(iArr2[i11], iArr)) {
                    return i11;
                }
            }
            return -1;
        }

        @Override // p419n0.AbstractC19264b.d
        /* renamed from: o */
        public void mo61885o(int i11, int i12) {
            super.mo61885o(i11, i12);
            int[][] iArr = new int[i12][];
            System.arraycopy(this.f56480J, 0, iArr, 0, i11);
            this.f56480J = iArr;
        }

        @Override // p419n0.AbstractC19264b.d
        /* renamed from: r */
        public abstract void mo61855r();

        /* renamed from: z */
        public int m61897z(int[] iArr, Drawable drawable) {
            int iM61871a = m61871a(drawable);
            this.f56480J[iM61871a] = iArr;
            return iM61871a;
        }
    }

    public AbstractC19266d(a aVar) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (aVar != null) {
            setConstantState(aVar);
        }
    }

    @Override // p419n0.AbstractC19264b, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    public int getStateCount() {
        return this.f56478m.m61878h();
    }

    public a getStateListState() {
        return this.f56478m;
    }

    /* renamed from: h */
    public int[] m61895h(AttributeSet attributeSet) {
        int attributeCount = attributeSet.getAttributeCount();
        int[] iArr = new int[attributeCount];
        int i11 = 0;
        for (int i12 = 0; i12 < attributeCount; i12++) {
            int attributeNameResource = attributeSet.getAttributeNameResource(i12);
            if (attributeNameResource != 0 && attributeNameResource != 16842960 && attributeNameResource != 16843161) {
                int i13 = i11 + 1;
                if (!attributeSet.getAttributeBooleanValue(i12, false)) {
                    attributeNameResource = -attributeNameResource;
                }
                iArr[i11] = attributeNameResource;
                i11 = i13;
            }
        }
        return StateSet.trimStateSet(iArr, i11);
    }

    @Override // p419n0.AbstractC19264b, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f56479n && super.mutate() == this) {
            this.f56478m.mo61855r();
            this.f56479n = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public abstract boolean onStateChange(int[] iArr);

    @Override // p419n0.AbstractC19264b
    public void setConstantState(@NonNull AbstractC19264b.d dVar) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.setConstantState(dVar);
        if (dVar instanceof a) {
            this.f56478m = (a) dVar;
        }
    }
}
