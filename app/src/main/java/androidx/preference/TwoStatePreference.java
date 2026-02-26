package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import androidx.preference.Preference;

/* loaded from: classes3.dex */
public abstract class TwoStatePreference extends Preference {

    /* renamed from: D */
    public boolean f8734D;

    /* renamed from: E */
    public CharSequence f8735E;

    /* renamed from: F */
    public CharSequence f8736F;

    /* renamed from: G */
    public boolean f8737G;

    /* renamed from: H */
    public boolean f8738H;

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C2440a();

        /* renamed from: a */
        public boolean f8739a;

        /* renamed from: androidx.preference.TwoStatePreference$SavedState$a */
        public static class C2440a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f8739a = parcel.readInt() == 1;
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f8739a ? 1 : 0);
        }
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
    }

    @Override // androidx.preference.Preference
    /* renamed from: H */
    public boolean mo11385H() {
        return (this.f8738H ? this.f8734D : !this.f8734D) || super.mo11385H();
    }

    /* renamed from: J */
    public boolean m11454J() {
        return this.f8734D;
    }

    /* renamed from: K */
    public void m11455K(boolean z11) {
        boolean z12 = this.f8734D != z11;
        if (z12 || !this.f8737G) {
            this.f8734D = z11;
            this.f8737G = true;
            m11409D(z11);
            if (z12) {
                mo11430w(mo11385H());
                mo11384v();
            }
        }
    }

    /* renamed from: L */
    public void m11456L(boolean z11) {
        this.f8738H = z11;
    }

    /* renamed from: M */
    public void m11457M(CharSequence charSequence) {
        this.f8736F = charSequence;
        if (m11454J()) {
            return;
        }
        mo11384v();
    }

    /* renamed from: N */
    public void m11458N(CharSequence charSequence) {
        this.f8735E = charSequence;
        if (m11454J()) {
            mo11384v();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m11459O(android.view.View r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof android.widget.TextView
            if (r0 != 0) goto L5
            goto L4c
        L5:
            android.widget.TextView r5 = (android.widget.TextView) r5
            boolean r0 = r4.f8734D
            r1 = 0
            if (r0 == 0) goto L1b
            java.lang.CharSequence r0 = r4.f8735E
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L1b
            java.lang.CharSequence r0 = r4.f8735E
            r5.setText(r0)
        L19:
            r0 = 0
            goto L2e
        L1b:
            boolean r0 = r4.f8734D
            if (r0 != 0) goto L2d
            java.lang.CharSequence r0 = r4.f8736F
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L2d
            java.lang.CharSequence r0 = r4.f8736F
            r5.setText(r0)
            goto L19
        L2d:
            r0 = 1
        L2e:
            if (r0 == 0) goto L3e
            java.lang.CharSequence r2 = r4.mo11400p()
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto L3e
            r5.setText(r2)
            r0 = 0
        L3e:
            if (r0 != 0) goto L41
            goto L43
        L41:
            r1 = 8
        L43:
            int r0 = r5.getVisibility()
            if (r1 == r0) goto L4c
            r5.setVisibility(r1)
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.preference.TwoStatePreference.m11459O(android.view.View):void");
    }

    @Override // androidx.preference.Preference
    /* renamed from: x */
    public void mo11381x() {
        super.mo11381x();
        boolean z11 = !m11454J();
        if (m11414a(Boolean.valueOf(z11))) {
            m11455K(z11);
        }
    }

    @Override // androidx.preference.Preference
    /* renamed from: z */
    public Object mo11387z(TypedArray typedArray, int i11) {
        return Boolean.valueOf(typedArray.getBoolean(i11, false));
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
