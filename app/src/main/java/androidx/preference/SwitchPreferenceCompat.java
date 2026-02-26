package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import p541r2.AbstractC20623i;

/* loaded from: classes3.dex */
public class SwitchPreferenceCompat extends TwoStatePreference {

    /* renamed from: I */
    public final C2439a f8730I;

    /* renamed from: J */
    public CharSequence f8731J;

    /* renamed from: K */
    public CharSequence f8732K;

    /* renamed from: androidx.preference.SwitchPreferenceCompat$a */
    public class C2439a implements CompoundButton.OnCheckedChangeListener {
        public C2439a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            if (SwitchPreferenceCompat.this.m11414a(Boolean.valueOf(z11))) {
                SwitchPreferenceCompat.this.m11455K(z11);
            } else {
                compoundButton.setChecked(!z11);
            }
        }
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f8730I = new C2439a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2447g.f8785K1, i11, i12);
        m11458N(AbstractC20623i.m65995o(typedArrayObtainStyledAttributes, AbstractC2447g.f8809S1, AbstractC2447g.f8788L1));
        m11457M(AbstractC20623i.m65995o(typedArrayObtainStyledAttributes, AbstractC2447g.f8806R1, AbstractC2447g.f8791M1));
        m11453Q(AbstractC20623i.m65995o(typedArrayObtainStyledAttributes, AbstractC2447g.f8815U1, AbstractC2447g.f8797O1));
        m11452P(AbstractC20623i.m65995o(typedArrayObtainStyledAttributes, AbstractC2447g.f8812T1, AbstractC2447g.f8800P1));
        m11456L(AbstractC20623i.m65982b(typedArrayObtainStyledAttributes, AbstractC2447g.f8803Q1, AbstractC2447g.f8794N1, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: R */
    private void m11450R(View view) throws Resources.NotFoundException {
        boolean z11 = view instanceof SwitchCompat;
        if (z11) {
            ((SwitchCompat) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.f8734D);
        }
        if (z11) {
            SwitchCompat switchCompat = (SwitchCompat) view;
            switchCompat.setTextOn(this.f8731J);
            switchCompat.setTextOff(this.f8732K);
            switchCompat.setOnCheckedChangeListener(this.f8730I);
        }
    }

    /* renamed from: S */
    private void m11451S(View view) throws Resources.NotFoundException {
        if (((AccessibilityManager) m11416c().getSystemService("accessibility")).isEnabled()) {
            m11450R(view.findViewById(AbstractC2444d.f8750a));
            m11459O(view.findViewById(R.id.summary));
        }
    }

    @Override // androidx.preference.Preference
    /* renamed from: C */
    public void mo11378C(View view) throws Resources.NotFoundException {
        super.mo11378C(view);
        m11451S(view);
    }

    /* renamed from: P */
    public void m11452P(CharSequence charSequence) {
        this.f8732K = charSequence;
        mo11384v();
    }

    /* renamed from: Q */
    public void m11453Q(CharSequence charSequence) {
        this.f8731J = charSequence;
        mo11384v();
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC2443c.f8748i);
    }
}
