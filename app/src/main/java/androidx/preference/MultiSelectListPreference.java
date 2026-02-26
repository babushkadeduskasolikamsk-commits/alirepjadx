package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import androidx.preference.Preference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p541r2.AbstractC20623i;

/* loaded from: classes3.dex */
public class MultiSelectListPreference extends DialogPreference {

    /* renamed from: J */
    public CharSequence[] f8664J;

    /* renamed from: K */
    public CharSequence[] f8665K;

    /* renamed from: L */
    public Set f8666L;

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C2429a();

        /* renamed from: a */
        public Set f8667a;

        /* renamed from: androidx.preference.MultiSelectListPreference$SavedState$a */
        public static class C2429a implements Parcelable.Creator {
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
            int i11 = parcel.readInt();
            this.f8667a = new HashSet();
            String[] strArr = new String[i11];
            parcel.readStringArray(strArr);
            Collections.addAll(this.f8667a, strArr);
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f8667a.size());
            Set set = this.f8667a;
            parcel.writeStringArray((String[]) set.toArray(new String[set.size()]));
        }
    }

    public MultiSelectListPreference(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f8666L = new HashSet();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2447g.f8862k0, i11, i12);
        this.f8664J = AbstractC20623i.m65997q(typedArrayObtainStyledAttributes, AbstractC2447g.f8871n0, AbstractC2447g.f8865l0);
        this.f8665K = AbstractC20623i.m65997q(typedArrayObtainStyledAttributes, AbstractC2447g.f8874o0, AbstractC2447g.f8868m0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    /* renamed from: z */
    public Object mo11387z(TypedArray typedArray, int i11) {
        CharSequence[] textArray = typedArray.getTextArray(i11);
        HashSet hashSet = new HashSet();
        for (CharSequence charSequence : textArray) {
            hashSet.add(charSequence.toString());
        }
        return hashSet;
    }

    public MultiSelectListPreference(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public MultiSelectListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC20623i.m65981a(context, AbstractC2443c.f8741b, R.attr.dialogPreferenceStyle));
    }
}
