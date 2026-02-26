package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.Switch;
import p541r2.AbstractC20623i;

/* loaded from: classes3.dex */
public class SwitchPreference extends TwoStatePreference {

    /* renamed from: I */
    public final C2438a f8726I;

    /* renamed from: J */
    public CharSequence f8727J;

    /* renamed from: K */
    public CharSequence f8728K;

    /* renamed from: androidx.preference.SwitchPreference$a */
    public class C2438a implements CompoundButton.OnCheckedChangeListener {
        public C2438a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            if (SwitchPreference.this.m11414a(Boolean.valueOf(z11))) {
                SwitchPreference.this.m11455K(z11);
            } else {
                compoundButton.setChecked(!z11);
            }
        }
    }

    public SwitchPreference(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f8726I = new C2438a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2447g.f8908z1, i11, i12);
        m11458N(AbstractC20623i.m65995o(typedArrayObtainStyledAttributes, AbstractC2447g.f8776H1, AbstractC2447g.f8755A1));
        m11457M(AbstractC20623i.m65995o(typedArrayObtainStyledAttributes, AbstractC2447g.f8773G1, AbstractC2447g.f8758B1));
        m11448Q(AbstractC20623i.m65995o(typedArrayObtainStyledAttributes, AbstractC2447g.f8782J1, AbstractC2447g.f8764D1));
        m11447P(AbstractC20623i.m65995o(typedArrayObtainStyledAttributes, AbstractC2447g.f8779I1, AbstractC2447g.f8767E1));
        m11456L(AbstractC20623i.m65982b(typedArrayObtainStyledAttributes, AbstractC2447g.f8770F1, AbstractC2447g.f8761C1, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: S */
    private void m11446S(View view) {
        if (((AccessibilityManager) m11416c().getSystemService("accessibility")).isEnabled()) {
            m11449R(view.findViewById(R.id.switch_widget));
            m11459O(view.findViewById(R.id.summary));
        }
    }

    @Override // androidx.preference.Preference
    /* renamed from: C */
    public void mo11378C(View view) {
        super.mo11378C(view);
        m11446S(view);
    }

    /* renamed from: P */
    public void m11447P(CharSequence charSequence) {
        this.f8728K = charSequence;
        mo11384v();
    }

    /* renamed from: Q */
    public void m11448Q(CharSequence charSequence) {
        this.f8727J = charSequence;
        mo11384v();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: R */
    public final void m11449R(View view) {
        boolean z11 = view instanceof Switch;
        if (z11) {
            ((Switch) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.f8734D);
        }
        if (z11) {
            Switch r42 = (Switch) view;
            r42.setTextOn(this.f8727J);
            r42.setTextOff(this.f8728K);
            r42.setOnCheckedChangeListener(this.f8726I);
        }
    }

    public SwitchPreference(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public SwitchPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC20623i.m65981a(context, AbstractC2443c.f8749j, R.attr.switchPreferenceStyle));
    }
}
