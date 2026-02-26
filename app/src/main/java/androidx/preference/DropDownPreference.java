package androidx.preference;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

/* loaded from: classes3.dex */
public class DropDownPreference extends ListPreference {

    /* renamed from: O */
    public final Context f8649O;

    /* renamed from: P */
    public final ArrayAdapter f8650P;

    /* renamed from: Q */
    public Spinner f8651Q;

    /* renamed from: R */
    public final AdapterView.OnItemSelectedListener f8652R;

    /* renamed from: androidx.preference.DropDownPreference$a */
    public class C2424a implements AdapterView.OnItemSelectedListener {
        public C2424a() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i11, long j11) {
            if (i11 >= 0) {
                String string = DropDownPreference.this.m11396M()[i11].toString();
                if (string.equals(DropDownPreference.this.m11397N()) || !DropDownPreference.this.m11414a(string)) {
                    return;
                }
                DropDownPreference.this.m11399P(string);
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    public DropDownPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC2443c.f8742c);
    }

    /* renamed from: Q */
    public ArrayAdapter m11382Q() {
        return new ArrayAdapter(this.f8649O, R.layout.simple_spinner_dropdown_item);
    }

    /* renamed from: R */
    public final void m11383R() {
        this.f8650P.clear();
        if (m11394K() != null) {
            for (CharSequence charSequence : m11394K()) {
                this.f8650P.add(charSequence.toString());
            }
        }
    }

    @Override // androidx.preference.Preference
    /* renamed from: v */
    public void mo11384v() {
        super.mo11384v();
        ArrayAdapter arrayAdapter = this.f8650P;
        if (arrayAdapter != null) {
            arrayAdapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.preference.DialogPreference, androidx.preference.Preference
    /* renamed from: x */
    public void mo11381x() {
        this.f8651Q.performClick();
    }

    public DropDownPreference(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public DropDownPreference(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f8652R = new C2424a();
        this.f8649O = context;
        this.f8650P = m11382Q();
        m11383R();
    }
}
