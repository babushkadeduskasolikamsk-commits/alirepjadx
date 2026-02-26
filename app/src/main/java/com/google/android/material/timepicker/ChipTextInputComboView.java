package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.AbstractC10946e0;
import com.google.android.material.internal.AbstractC10967y;
import com.google.android.material.textfield.TextInputLayout;
import k10.AbstractC17639g;
import k10.AbstractC17641i;

/* loaded from: classes5.dex */
class ChipTextInputComboView extends FrameLayout implements Checkable {

    /* renamed from: a */
    public final Chip f34671a;

    /* renamed from: b */
    public final TextInputLayout f34672b;

    /* renamed from: c */
    public final EditText f34673c;

    /* renamed from: d */
    public TextWatcher f34674d;

    /* renamed from: e */
    public TextView f34675e;

    /* renamed from: com.google.android.material.timepicker.ChipTextInputComboView$b */
    public class C11104b extends AbstractC10967y {
        public C11104b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable)) {
                ChipTextInputComboView.this.f34671a.setText(ChipTextInputComboView.this.m40312c("00"));
                return;
            }
            String strM40312c = ChipTextInputComboView.this.m40312c(editable);
            Chip chip = ChipTextInputComboView.this.f34671a;
            if (TextUtils.isEmpty(strM40312c)) {
                strM40312c = ChipTextInputComboView.this.m40312c("00");
            }
            chip.setText(strM40312c);
        }
    }

    public ChipTextInputComboView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: c */
    public final String m40312c(CharSequence charSequence) {
        return TimeModel.m40349a(getResources(), charSequence);
    }

    /* renamed from: d */
    public final void m40313d() {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f34673c.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f34671a.isChecked();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m40313d();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z11) {
        this.f34671a.setChecked(z11);
        this.f34673c.setVisibility(z11 ? 0 : 4);
        this.f34671a.setVisibility(z11 ? 8 : 0);
        if (isChecked()) {
            AbstractC10946e0.m39131r(this.f34673c, false);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f34671a.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setTag(int i11, Object obj) {
        this.f34671a.setTag(i11, obj);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        this.f34671a.toggle();
    }

    public ChipTextInputComboView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Chip chip = (Chip) layoutInflaterFrom.inflate(AbstractC17641i.f51144r, (ViewGroup) this, false);
        this.f34671a = chip;
        chip.setAccessibilityClassName("android.view.View");
        TextInputLayout textInputLayout = (TextInputLayout) layoutInflaterFrom.inflate(AbstractC17641i.f51145s, (ViewGroup) this, false);
        this.f34672b = textInputLayout;
        EditText editText = textInputLayout.getEditText();
        this.f34673c = editText;
        editText.setVisibility(4);
        C11104b c11104b = new C11104b();
        this.f34674d = c11104b;
        editText.addTextChangedListener(c11104b);
        m40313d();
        addView(chip);
        addView(textInputLayout);
        this.f34675e = (TextView) findViewById(AbstractC17639g.f51095p);
        editText.setId(ViewCompat.m7283p());
        ViewCompat.m7226P0(this.f34675e, editText.getId());
        editText.setSaveEnabled(false);
        editText.setLongClickable(false);
    }
}
