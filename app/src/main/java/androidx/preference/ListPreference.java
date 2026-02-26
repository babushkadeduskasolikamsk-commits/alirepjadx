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
public class ListPreference extends DialogPreference {

    /* renamed from: J */
    public CharSequence[] f8657J;

    /* renamed from: K */
    public CharSequence[] f8658K;

    /* renamed from: L */
    public String f8659L;

    /* renamed from: M */
    public String f8660M;

    /* renamed from: N */
    public boolean f8661N;

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C2427a();

        /* renamed from: a */
        public String f8662a;

        /* renamed from: androidx.preference.ListPreference$SavedState$a */
        public static class C2427a implements Parcelable.Creator {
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
            this.f8662a = parcel.readString();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeString(this.f8662a);
        }
    }

    /* renamed from: androidx.preference.ListPreference$a */
    public static final class C2428a implements Preference.InterfaceC2432b {

        /* renamed from: a */
        public static C2428a f8663a;

        /* renamed from: b */
        public static C2428a m11403b() {
            if (f8663a == null) {
                f8663a = new C2428a();
            }
            return f8663a;
        }

        @Override // androidx.preference.Preference.InterfaceC2432b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CharSequence mo11391a(ListPreference listPreference) {
            return TextUtils.isEmpty(listPreference.m11395L()) ? listPreference.m11416c().getString(AbstractC2446f.f8752a) : listPreference.m11395L();
        }
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2447g.f8835b0, i11, i12);
        this.f8657J = AbstractC20623i.m65997q(typedArrayObtainStyledAttributes, AbstractC2447g.f8844e0, AbstractC2447g.f8838c0);
        this.f8658K = AbstractC20623i.m65997q(typedArrayObtainStyledAttributes, AbstractC2447g.f8847f0, AbstractC2447g.f8841d0);
        int i13 = AbstractC2447g.f8850g0;
        if (AbstractC20623i.m65982b(typedArrayObtainStyledAttributes, i13, i13, false)) {
            m11412G(C2428a.m11403b());
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC2447g.f8883r0, i11, i12);
        this.f8660M = AbstractC20623i.m65995o(typedArrayObtainStyledAttributes2, AbstractC2447g.f8829Z0, AbstractC2447g.f8907z0);
        typedArrayObtainStyledAttributes2.recycle();
    }

    /* renamed from: J */
    public int m11393J(String str) {
        CharSequence[] charSequenceArr;
        if (str == null || (charSequenceArr = this.f8658K) == null) {
            return -1;
        }
        for (int length = charSequenceArr.length - 1; length >= 0; length--) {
            if (this.f8658K[length].equals(str)) {
                return length;
            }
        }
        return -1;
    }

    /* renamed from: K */
    public CharSequence[] m11394K() {
        return this.f8657J;
    }

    /* renamed from: L */
    public CharSequence m11395L() {
        CharSequence[] charSequenceArr;
        int iM11398O = m11398O();
        if (iM11398O < 0 || (charSequenceArr = this.f8657J) == null) {
            return null;
        }
        return charSequenceArr[iM11398O];
    }

    /* renamed from: M */
    public CharSequence[] m11396M() {
        return this.f8658K;
    }

    /* renamed from: N */
    public String m11397N() {
        return this.f8659L;
    }

    /* renamed from: O */
    public final int m11398O() {
        return m11393J(this.f8659L);
    }

    /* renamed from: P */
    public void m11399P(String str) {
        boolean zEquals = TextUtils.equals(this.f8659L, str);
        if (zEquals && this.f8661N) {
            return;
        }
        this.f8659L = str;
        this.f8661N = true;
        m11411F(str);
        if (zEquals) {
            return;
        }
        mo11384v();
    }

    @Override // androidx.preference.Preference
    /* renamed from: p */
    public CharSequence mo11400p() {
        if (m11425q() != null) {
            return m11425q().mo11391a(this);
        }
        CharSequence charSequenceM11395L = m11395L();
        CharSequence charSequenceMo11400p = super.mo11400p();
        String str = this.f8660M;
        if (str != null) {
            if (charSequenceM11395L == null) {
                charSequenceM11395L = "";
            }
            String str2 = String.format(str, charSequenceM11395L);
            if (!TextUtils.equals(str2, charSequenceMo11400p)) {
                return str2;
            }
        }
        return charSequenceMo11400p;
    }

    @Override // androidx.preference.Preference
    /* renamed from: z */
    public Object mo11387z(TypedArray typedArray, int i11) {
        return typedArray.getString(i11);
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public ListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC20623i.m65981a(context, AbstractC2443c.f8741b, R.attr.dialogPreferenceStyle));
    }
}
