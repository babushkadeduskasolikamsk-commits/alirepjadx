package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import androidx.collection.C1390g0;
import androidx.preference.Preference;
import java.util.ArrayList;
import java.util.List;
import p541r2.AbstractC20623i;

/* loaded from: classes3.dex */
public abstract class PreferenceGroup extends Preference {

    /* renamed from: D */
    public final C1390g0 f8698D;

    /* renamed from: E */
    public final Handler f8699E;

    /* renamed from: F */
    public List f8700F;

    /* renamed from: G */
    public boolean f8701G;

    /* renamed from: H */
    public int f8702H;

    /* renamed from: I */
    public boolean f8703I;

    /* renamed from: J */
    public int f8704J;

    /* renamed from: K */
    public final Runnable f8705K;

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C2433a();

        /* renamed from: a */
        public int f8706a;

        /* renamed from: androidx.preference.PreferenceGroup$SavedState$a */
        public static class C2433a implements Parcelable.Creator {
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
            this.f8706a = parcel.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f8706a);
        }
    }

    /* renamed from: androidx.preference.PreferenceGroup$a */
    public class RunnableC2434a implements Runnable {
        public RunnableC2434a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                PreferenceGroup.this.f8698D.clear();
            }
        }
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f8698D = new C1390g0();
        this.f8699E = new Handler();
        this.f8701G = true;
        this.f8702H = 0;
        this.f8703I = false;
        this.f8704J = Integer.MAX_VALUE;
        this.f8705K = new RunnableC2434a();
        this.f8700F = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2447g.f8845e1, i11, i12);
        int i13 = AbstractC2447g.f8851g1;
        this.f8701G = AbstractC20623i.m65982b(typedArrayObtainStyledAttributes, i13, i13, true);
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC2447g.f8848f1)) {
            int i14 = AbstractC2447g.f8848f1;
            m11436L(AbstractC20623i.m65984d(typedArrayObtainStyledAttributes, i14, i14, Integer.MAX_VALUE));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: J */
    public Preference m11434J(int i11) {
        return (Preference) this.f8700F.get(i11);
    }

    /* renamed from: K */
    public int m11435K() {
        return this.f8700F.size();
    }

    /* renamed from: L */
    public void m11436L(int i11) {
        if (i11 != Integer.MAX_VALUE && !m11427s()) {
            Log.e("PreferenceGroup", getClass().getSimpleName() + " should have a key defined if it contains an expandable preference");
        }
        this.f8704J = i11;
    }

    @Override // androidx.preference.Preference
    /* renamed from: w */
    public void mo11430w(boolean z11) {
        super.mo11430w(z11);
        int iM11435K = m11435K();
        for (int i11 = 0; i11 < iM11435K; i11++) {
            m11434J(i11).m11407A(this, z11);
        }
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
