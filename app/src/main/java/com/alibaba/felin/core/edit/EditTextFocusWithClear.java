package com.alibaba.felin.core.edit;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.widget.AppCompatEditText;
import p620t9.AbstractC21813f;

/* loaded from: classes4.dex */
public class EditTextFocusWithClear extends AppCompatEditText {

    /* renamed from: g */
    public Drawable f14664g;

    /* renamed from: com.alibaba.felin.core.edit.EditTextFocusWithClear$a */
    public class C4282a implements TextWatcher {
        public C4282a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            Drawable drawable = EditTextFocusWithClear.this.hasFocus() ? charSequence.length() > 0 ? EditTextFocusWithClear.this.f14664g : null : null;
            if ((charSequence.length() <= 0 || EditTextFocusWithClear.this.getCompoundDrawables()[2] != null) && (charSequence.length() > 0 || EditTextFocusWithClear.this.getCompoundDrawables()[2] == null)) {
                return;
            }
            EditTextFocusWithClear editTextFocusWithClear = EditTextFocusWithClear.this;
            editTextFocusWithClear.setCompoundDrawables(editTextFocusWithClear.getCompoundDrawables()[0], EditTextFocusWithClear.this.getCompoundDrawables()[1], drawable, EditTextFocusWithClear.this.getCompoundDrawables()[3]);
        }
    }

    /* renamed from: com.alibaba.felin.core.edit.EditTextFocusWithClear$b */
    public class ViewOnFocusChangeListenerC4283b implements View.OnFocusChangeListener {
        public ViewOnFocusChangeListenerC4283b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z11) {
            if (!z11 || ((EditText) view).getText().length() <= 0) {
                EditTextFocusWithClear editTextFocusWithClear = EditTextFocusWithClear.this;
                editTextFocusWithClear.setCompoundDrawables(editTextFocusWithClear.getCompoundDrawables()[0], EditTextFocusWithClear.this.getCompoundDrawables()[1], null, EditTextFocusWithClear.this.getCompoundDrawables()[3]);
            } else {
                EditTextFocusWithClear editTextFocusWithClear2 = EditTextFocusWithClear.this;
                editTextFocusWithClear2.setCompoundDrawables(editTextFocusWithClear2.getCompoundDrawables()[0], EditTextFocusWithClear.this.getCompoundDrawables()[1], editTextFocusWithClear2.f14664g, EditTextFocusWithClear.this.getCompoundDrawables()[3]);
            }
        }
    }

    public EditTextFocusWithClear(Context context, AttributeSet attributeSet, int i11) throws Resources.NotFoundException {
        super(context, attributeSet, i11);
        m18083e();
    }

    /* renamed from: e */
    public void m18083e() throws Resources.NotFoundException {
        Drawable drawable = getCompoundDrawables()[2];
        this.f14664g = drawable;
        if (drawable == null) {
            Drawable drawable2 = getResources().getDrawable(AbstractC21813f.f64384l);
            this.f14664g = drawable2;
            if (drawable2 == null) {
                return;
            }
        }
        Drawable drawable3 = this.f14664g;
        drawable3.setBounds(0, 0, drawable3.getIntrinsicWidth(), this.f14664g.getIntrinsicHeight());
        addTextChangedListener(new C4282a());
        setOnFocusChangeListener(new ViewOnFocusChangeListenerC4283b());
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && getCompoundDrawables()[2] != null && motionEvent.getX() > getWidth() - getTotalPaddingRight() && motionEvent.getX() < getWidth() - getPaddingRight()) {
            setText("");
        }
        try {
            return super.onTouchEvent(motionEvent);
        } catch (Exception unused) {
            return false;
        }
    }
}
