package androidx.preference;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.View;
import java.util.List;
import p541r2.AbstractC20623i;

/* loaded from: classes3.dex */
public class Preference implements Comparable<Preference> {

    /* renamed from: A */
    public List f8668A;

    /* renamed from: B */
    public InterfaceC2432b f8669B;

    /* renamed from: C */
    public final View.OnClickListener f8670C;

    /* renamed from: a */
    public Context f8671a;

    /* renamed from: b */
    public int f8672b;

    /* renamed from: c */
    public int f8673c;

    /* renamed from: d */
    public CharSequence f8674d;

    /* renamed from: e */
    public CharSequence f8675e;

    /* renamed from: f */
    public int f8676f;

    /* renamed from: g */
    public String f8677g;

    /* renamed from: h */
    public Intent f8678h;

    /* renamed from: i */
    public String f8679i;

    /* renamed from: j */
    public boolean f8680j;

    /* renamed from: k */
    public boolean f8681k;

    /* renamed from: l */
    public boolean f8682l;

    /* renamed from: m */
    public String f8683m;

    /* renamed from: n */
    public Object f8684n;

    /* renamed from: o */
    public boolean f8685o;

    /* renamed from: p */
    public boolean f8686p;

    /* renamed from: q */
    public boolean f8687q;

    /* renamed from: r */
    public boolean f8688r;

    /* renamed from: s */
    public boolean f8689s;

    /* renamed from: t */
    public boolean f8690t;

    /* renamed from: u */
    public boolean f8691u;

    /* renamed from: v */
    public boolean f8692v;

    /* renamed from: w */
    public boolean f8693w;

    /* renamed from: x */
    public boolean f8694x;

    /* renamed from: y */
    public int f8695y;

    /* renamed from: z */
    public int f8696z;

    public static class BaseSavedState extends AbsSavedState {
        public static final Parcelable.Creator<BaseSavedState> CREATOR = new C2430a();

        /* renamed from: androidx.preference.Preference$BaseSavedState$a */
        public static class C2430a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public BaseSavedState createFromParcel(Parcel parcel) {
                return new BaseSavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public BaseSavedState[] newArray(int i11) {
                return new BaseSavedState[i11];
            }
        }

        public BaseSavedState(Parcel parcel) {
            super(parcel);
        }
    }

    /* renamed from: androidx.preference.Preference$a */
    public class ViewOnClickListenerC2431a implements View.OnClickListener {
        public ViewOnClickListenerC2431a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Preference.this.mo11378C(view);
        }
    }

    /* renamed from: androidx.preference.Preference$b */
    public interface InterfaceC2432b {
        /* renamed from: a */
        CharSequence mo11391a(Preference preference);
    }

    public Preference(Context context, AttributeSet attributeSet, int i11, int i12) {
        this.f8672b = Integer.MAX_VALUE;
        this.f8673c = 0;
        this.f8680j = true;
        this.f8681k = true;
        this.f8682l = true;
        this.f8685o = true;
        this.f8686p = true;
        this.f8687q = true;
        this.f8688r = true;
        this.f8689s = true;
        this.f8691u = true;
        this.f8694x = true;
        this.f8695y = AbstractC2445e.f8751a;
        this.f8670C = new ViewOnClickListenerC2431a();
        this.f8671a = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2447g.f8883r0, i11, i12);
        this.f8676f = AbstractC20623i.m65994n(typedArrayObtainStyledAttributes, AbstractC2447g.f8799P0, AbstractC2447g.f8886s0, 0);
        this.f8677g = AbstractC20623i.m65995o(typedArrayObtainStyledAttributes, AbstractC2447g.f8808S0, AbstractC2447g.f8904y0);
        this.f8674d = AbstractC20623i.m65996p(typedArrayObtainStyledAttributes, AbstractC2447g.f8833a1, AbstractC2447g.f8898w0);
        this.f8675e = AbstractC20623i.m65996p(typedArrayObtainStyledAttributes, AbstractC2447g.f8829Z0, AbstractC2447g.f8907z0);
        this.f8672b = AbstractC20623i.m65984d(typedArrayObtainStyledAttributes, AbstractC2447g.f8814U0, AbstractC2447g.f8754A0, Integer.MAX_VALUE);
        this.f8679i = AbstractC20623i.m65995o(typedArrayObtainStyledAttributes, AbstractC2447g.f8796O0, AbstractC2447g.f8769F0);
        this.f8695y = AbstractC20623i.m65994n(typedArrayObtainStyledAttributes, AbstractC2447g.f8811T0, AbstractC2447g.f8895v0, AbstractC2445e.f8751a);
        this.f8696z = AbstractC20623i.m65994n(typedArrayObtainStyledAttributes, AbstractC2447g.f8836b1, AbstractC2447g.f8757B0, 0);
        this.f8680j = AbstractC20623i.m65982b(typedArrayObtainStyledAttributes, AbstractC2447g.f8793N0, AbstractC2447g.f8892u0, true);
        this.f8681k = AbstractC20623i.m65982b(typedArrayObtainStyledAttributes, AbstractC2447g.f8820W0, AbstractC2447g.f8901x0, true);
        this.f8682l = AbstractC20623i.m65982b(typedArrayObtainStyledAttributes, AbstractC2447g.f8817V0, AbstractC2447g.f8889t0, true);
        this.f8683m = AbstractC20623i.m65995o(typedArrayObtainStyledAttributes, AbstractC2447g.f8787L0, AbstractC2447g.f8760C0);
        int i13 = AbstractC2447g.f8778I0;
        this.f8688r = AbstractC20623i.m65982b(typedArrayObtainStyledAttributes, i13, i13, this.f8681k);
        int i14 = AbstractC2447g.f8781J0;
        this.f8689s = AbstractC20623i.m65982b(typedArrayObtainStyledAttributes, i14, i14, this.f8681k);
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC2447g.f8784K0)) {
            this.f8684n = mo11387z(typedArrayObtainStyledAttributes, AbstractC2447g.f8784K0);
        } else if (typedArrayObtainStyledAttributes.hasValue(AbstractC2447g.f8763D0)) {
            this.f8684n = mo11387z(typedArrayObtainStyledAttributes, AbstractC2447g.f8763D0);
        }
        this.f8694x = AbstractC20623i.m65982b(typedArrayObtainStyledAttributes, AbstractC2447g.f8823X0, AbstractC2447g.f8766E0, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(AbstractC2447g.f8826Y0);
        this.f8690t = zHasValue;
        if (zHasValue) {
            this.f8691u = AbstractC20623i.m65982b(typedArrayObtainStyledAttributes, AbstractC2447g.f8826Y0, AbstractC2447g.f8772G0, true);
        }
        this.f8692v = AbstractC20623i.m65982b(typedArrayObtainStyledAttributes, AbstractC2447g.f8802Q0, AbstractC2447g.f8775H0, false);
        int i15 = AbstractC2447g.f8805R0;
        this.f8687q = AbstractC20623i.m65982b(typedArrayObtainStyledAttributes, i15, i15, true);
        int i16 = AbstractC2447g.f8790M0;
        this.f8693w = AbstractC20623i.m65982b(typedArrayObtainStyledAttributes, i16, i16, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: A */
    public void m11407A(Preference preference, boolean z11) {
        if (this.f8686p == z11) {
            this.f8686p = !z11;
            mo11430w(mo11385H());
            mo11384v();
        }
    }

    /* renamed from: B */
    public void m11408B() {
        if (mo11428t() && m11429u()) {
            mo11381x();
            m11424o();
            if (this.f8678h != null) {
                m11416c().startActivity(this.f8678h);
            }
        }
    }

    /* renamed from: C */
    public void mo11378C(View view) {
        m11408B();
    }

    /* renamed from: D */
    public boolean m11409D(boolean z11) {
        if (!m11413I()) {
            return false;
        }
        if (z11 == m11420k(!z11)) {
            return true;
        }
        m11423n();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    /* renamed from: E */
    public boolean m11410E(int i11) {
        if (!m11413I()) {
            return false;
        }
        if (i11 == m11421l(~i11)) {
            return true;
        }
        m11423n();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    /* renamed from: F */
    public boolean m11411F(String str) {
        if (!m11413I()) {
            return false;
        }
        Object obj = null;
        if (TextUtils.equals(str, m11422m(null))) {
            return true;
        }
        m11423n();
        obj.getClass();
        throw null;
    }

    /* renamed from: G */
    public final void m11412G(InterfaceC2432b interfaceC2432b) {
        this.f8669B = interfaceC2432b;
        mo11384v();
    }

    /* renamed from: H */
    public boolean mo11385H() {
        return !mo11428t();
    }

    /* renamed from: I */
    public boolean m11413I() {
        return false;
    }

    /* renamed from: a */
    public boolean m11414a(Object obj) {
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(Preference preference) {
        int i11 = this.f8672b;
        int i12 = preference.f8672b;
        if (i11 != i12) {
            return i11 - i12;
        }
        CharSequence charSequence = this.f8674d;
        CharSequence charSequence2 = preference.f8674d;
        if (charSequence == charSequence2) {
            return 0;
        }
        if (charSequence == null) {
            return 1;
        }
        if (charSequence2 == null) {
            return -1;
        }
        return charSequence.toString().compareToIgnoreCase(preference.f8674d.toString());
    }

    /* renamed from: c */
    public Context m11416c() {
        return this.f8671a;
    }

    /* renamed from: e */
    public StringBuilder m11417e() {
        StringBuilder sb2 = new StringBuilder();
        CharSequence charSequenceM11426r = m11426r();
        if (!TextUtils.isEmpty(charSequenceM11426r)) {
            sb2.append(charSequenceM11426r);
            sb2.append(' ');
        }
        CharSequence charSequenceMo11400p = mo11400p();
        if (!TextUtils.isEmpty(charSequenceMo11400p)) {
            sb2.append(charSequenceMo11400p);
            sb2.append(' ');
        }
        if (sb2.length() > 0) {
            sb2.setLength(sb2.length() - 1);
        }
        return sb2;
    }

    /* renamed from: i */
    public String m11418i() {
        return this.f8679i;
    }

    /* renamed from: j */
    public Intent m11419j() {
        return this.f8678h;
    }

    /* renamed from: k */
    public boolean m11420k(boolean z11) {
        if (!m11413I()) {
            return z11;
        }
        m11423n();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    /* renamed from: l */
    public int m11421l(int i11) {
        if (!m11413I()) {
            return i11;
        }
        m11423n();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    /* renamed from: m */
    public String m11422m(String str) {
        if (!m11413I()) {
            return str;
        }
        m11423n();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    /* renamed from: n */
    public AbstractC2441a m11423n() {
        return null;
    }

    /* renamed from: o */
    public AbstractC2442b m11424o() {
        return null;
    }

    /* renamed from: p */
    public CharSequence mo11400p() {
        return m11425q() != null ? m11425q().mo11391a(this) : this.f8675e;
    }

    /* renamed from: q */
    public final InterfaceC2432b m11425q() {
        return this.f8669B;
    }

    /* renamed from: r */
    public CharSequence m11426r() {
        return this.f8674d;
    }

    /* renamed from: s */
    public boolean m11427s() {
        return !TextUtils.isEmpty(this.f8677g);
    }

    /* renamed from: t */
    public boolean mo11428t() {
        return this.f8680j && this.f8685o && this.f8686p;
    }

    public String toString() {
        return m11417e().toString();
    }

    /* renamed from: u */
    public boolean m11429u() {
        return this.f8681k;
    }

    /* renamed from: v */
    public void mo11384v() {
    }

    /* renamed from: w */
    public void mo11430w(boolean z11) {
        List list = this.f8668A;
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((Preference) list.get(i11)).m11431y(this, z11);
        }
    }

    /* renamed from: x */
    public void mo11381x() {
    }

    /* renamed from: y */
    public void m11431y(Preference preference, boolean z11) {
        if (this.f8685o == z11) {
            this.f8685o = !z11;
            mo11430w(mo11385H());
            mo11384v();
        }
    }

    /* renamed from: z */
    public Object mo11387z(TypedArray typedArray, int i11) {
        return null;
    }

    public Preference(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public Preference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC20623i.m65981a(context, AbstractC2443c.f8746g, R.attr.preferenceStyle));
    }
}
