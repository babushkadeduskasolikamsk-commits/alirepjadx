package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import p541r2.AbstractC20623i;

/* loaded from: classes3.dex */
public class CheckBoxPreference extends TwoStatePreference {

    /* renamed from: I */
    public final C2423a f8641I;

    /* renamed from: androidx.preference.CheckBoxPreference$a */
    public class C2423a implements CompoundButton.OnCheckedChangeListener {
        public C2423a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            if (CheckBoxPreference.this.m11414a(Boolean.valueOf(z11))) {
                CheckBoxPreference.this.m11455K(z11);
            } else {
                compoundButton.setChecked(!z11);
            }
        }
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    @Override // androidx.preference.Preference
    /* renamed from: C */
    public void mo11378C(View view) {
        super.mo11378C(view);
        m11380Q(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: P */
    public final void m11379P(View view) {
        boolean z11 = view instanceof CompoundButton;
        if (z11) {
            ((CompoundButton) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.f8734D);
        }
        if (z11) {
            ((CompoundButton) view).setOnCheckedChangeListener(this.f8641I);
        }
    }

    /* renamed from: Q */
    public final void m11380Q(View view) {
        if (((AccessibilityManager) m11416c().getSystemService("accessibility")).isEnabled()) {
            m11379P(view.findViewById(R.id.checkbox));
            m11459O(view.findViewById(R.id.summary));
        }
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f8641I = new C2423a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2447g.f8882r, i11, i12);
        m11458N(AbstractC20623i.m65995o(typedArrayObtainStyledAttributes, AbstractC2447g.f8900x, AbstractC2447g.f8885s));
        m11457M(AbstractC20623i.m65995o(typedArrayObtainStyledAttributes, AbstractC2447g.f8897w, AbstractC2447g.f8888t));
        m11456L(AbstractC20623i.m65982b(typedArrayObtainStyledAttributes, AbstractC2447g.f8894v, AbstractC2447g.f8891u, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC20623i.m65981a(context, AbstractC2443c.f8740a, R.attr.checkBoxPreferenceStyle));
    }
}
