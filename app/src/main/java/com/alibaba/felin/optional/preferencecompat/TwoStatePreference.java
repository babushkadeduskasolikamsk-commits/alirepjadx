package com.alibaba.felin.optional.preferencecompat;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.preference.Preference;
import android.util.AttributeSet;

/* loaded from: classes4.dex */
public abstract class TwoStatePreference extends FelinPreference {

    /* renamed from: g */
    public CharSequence f15917g;

    /* renamed from: h */
    public CharSequence f15918h;

    /* renamed from: i */
    public boolean f15919i;

    /* renamed from: j */
    public boolean f15920j;

    /* renamed from: k */
    public boolean f15921k;

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }

    /* renamed from: b */
    public boolean m18785b() {
        return this.f15919i;
    }

    /* renamed from: c */
    public void m18786c(boolean z11) {
        boolean z12 = this.f15919i != z11;
        if (z12 || !this.f15920j) {
            this.f15919i = z11;
            this.f15920j = true;
            persistBoolean(z11);
            if (z12) {
                notifyDependencyChange(shouldDisableDependents());
                notifyChanged();
            }
        }
    }

    /* renamed from: e */
    public void m18787e(boolean z11) {
        this.f15921k = z11;
    }

    /* renamed from: i */
    public void m18788i(CharSequence charSequence) {
        this.f15918h = charSequence;
        if (m18785b()) {
            return;
        }
        notifyChanged();
    }

    /* renamed from: j */
    public void m18789j(CharSequence charSequence) {
        this.f15917g = charSequence;
        if (m18785b()) {
            notifyChanged();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m18790k(android.view.View r4) {
        /*
            r3 = this;
            boolean r4 = r3.f15919i
            r0 = 0
            if (r4 == 0) goto L16
            java.lang.CharSequence r4 = r3.f15917g
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 != 0) goto L16
            android.widget.TextView r4 = r3.f15908b
            java.lang.CharSequence r1 = r3.f15917g
            r4.setText(r1)
        L14:
            r4 = 0
            goto L2b
        L16:
            boolean r4 = r3.f15919i
            if (r4 != 0) goto L2a
            java.lang.CharSequence r4 = r3.f15918h
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 != 0) goto L2a
            android.widget.TextView r4 = r3.f15908b
            java.lang.CharSequence r1 = r3.f15918h
            r4.setText(r1)
            goto L14
        L2a:
            r4 = 1
        L2b:
            if (r4 == 0) goto L3d
            java.lang.CharSequence r1 = r3.getSummary()
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L3d
            android.widget.TextView r4 = r3.f15908b
            r4.setText(r1)
            r4 = 0
        L3d:
            if (r4 != 0) goto L40
            goto L42
        L40:
            r0 = 8
        L42:
            android.widget.TextView r4 = r3.f15908b
            int r4 = r4.getVisibility()
            if (r0 == r4) goto L4f
            android.widget.TextView r4 = r3.f15908b
            r4.setVisibility(r0)
        L4f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.felin.optional.preferencecompat.TwoStatePreference.m18790k(android.view.View):void");
    }

    @Override // android.preference.Preference
    public void onClick() {
        super.onClick();
        boolean z11 = !m18785b();
        if (callChangeListener(Boolean.valueOf(z11))) {
            m18786c(z11);
        }
    }

    @Override // android.preference.Preference
    public Object onGetDefaultValue(TypedArray typedArray, int i11) {
        return Boolean.valueOf(typedArray.getBoolean(i11, false));
    }

    @Override // android.preference.Preference
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(SavedState.class)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        m18786c(savedState.f15922a);
    }

    @Override // android.preference.Preference
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (isPersistent()) {
            return parcelableOnSaveInstanceState;
        }
        SavedState savedState = new SavedState(parcelableOnSaveInstanceState);
        savedState.f15922a = m18785b();
        return savedState;
    }

    @Override // android.preference.Preference
    public void onSetInitialValue(boolean z11, Object obj) {
        m18786c(z11 ? getPersistedBoolean(this.f15919i) : ((Boolean) obj).booleanValue());
    }

    @Override // android.preference.Preference
    public boolean shouldDisableDependents() {
        return (this.f15921k ? this.f15919i : !this.f15919i) || super.shouldDisableDependents();
    }

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C4472a();

        /* renamed from: a */
        public boolean f15922a;

        /* renamed from: com.alibaba.felin.optional.preferencecompat.TwoStatePreference$SavedState$a */
        public static class C4472a implements Parcelable.Creator {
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
            this.f15922a = parcel.readInt() == 1;
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f15922a ? 1 : 0);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }
}
