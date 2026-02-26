package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.preference.Preference;
import p541r2.AbstractC20623i;

/* loaded from: classes3.dex */
public class EditTextPreference extends DialogPreference {

    /* renamed from: J */
    public String f8654J;

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C2425a();

        /* renamed from: a */
        public String f8655a;

        /* renamed from: androidx.preference.EditTextPreference$SavedState$a */
        public static class C2425a implements Parcelable.Creator {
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
            this.f8655a = parcel.readString();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeString(this.f8655a);
        }
    }

    /* renamed from: androidx.preference.EditTextPreference$a */
    public static final class C2426a implements Preference.InterfaceC2432b {

        /* renamed from: a */
        public static C2426a f8656a;

        /* renamed from: b */
        public static C2426a m11390b() {
            if (f8656a == null) {
                f8656a = new C2426a();
            }
            return f8656a;
        }

        @Override // androidx.preference.Preference.InterfaceC2432b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CharSequence mo11391a(EditTextPreference editTextPreference) {
            return TextUtils.isEmpty(editTextPreference.m11386J()) ? editTextPreference.m11416c().getString(AbstractC2446f.f8752a) : editTextPreference.m11386J();
        }
    }

    public EditTextPreference(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2447g.f8801Q, i11, i12);
        int i13 = AbstractC2447g.f8804R;
        if (AbstractC20623i.m65982b(typedArrayObtainStyledAttributes, i13, i13, false)) {
            m11412G(C2426a.m11390b());
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    /* renamed from: H */
    public boolean mo11385H() {
        return TextUtils.isEmpty(this.f8654J) || super.mo11385H();
    }

    /* renamed from: J */
    public String m11386J() {
        return this.f8654J;
    }

    @Override // androidx.preference.Preference
    /* renamed from: z */
    public Object mo11387z(TypedArray typedArray, int i11) {
        return typedArray.getString(i11);
    }

    public EditTextPreference(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public EditTextPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC20623i.m65981a(context, AbstractC2443c.f8743d, R.attr.editTextPreferenceStyle));
    }
}
