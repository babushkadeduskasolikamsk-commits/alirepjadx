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
public class EditTextWithClear extends AppCompatEditText {

    /* renamed from: g */
    public Drawable f14667g;

    /* renamed from: com.alibaba.felin.core.edit.EditTextWithClear$a */
    public class C4284a implements TextWatcher {
        public C4284a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            Drawable drawable = charSequence.length() > 0 ? EditTextWithClear.this.f14667g : null;
            if ((charSequence.length() <= 0 || EditTextWithClear.this.getCompoundDrawables()[2] != null) && (charSequence.length() > 0 || EditTextWithClear.this.getCompoundDrawables()[2] == null)) {
                return;
            }
            EditTextWithClear editTextWithClear = EditTextWithClear.this;
            editTextWithClear.setCompoundDrawables(editTextWithClear.getCompoundDrawables()[0], EditTextWithClear.this.getCompoundDrawables()[1], drawable, EditTextWithClear.this.getCompoundDrawables()[3]);
        }
    }

    /* renamed from: com.alibaba.felin.core.edit.EditTextWithClear$b */
    public class ViewOnFocusChangeListenerC4285b implements View.OnFocusChangeListener {
        public ViewOnFocusChangeListenerC4285b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z11) {
            if (!z11 || ((EditText) view).getText().length() <= 0) {
                EditTextWithClear editTextWithClear = EditTextWithClear.this;
                editTextWithClear.setCompoundDrawables(editTextWithClear.getCompoundDrawables()[0], EditTextWithClear.this.getCompoundDrawables()[1], null, EditTextWithClear.this.getCompoundDrawables()[3]);
            } else {
                EditTextWithClear editTextWithClear2 = EditTextWithClear.this;
                editTextWithClear2.setCompoundDrawables(editTextWithClear2.getCompoundDrawables()[0], EditTextWithClear.this.getCompoundDrawables()[1], editTextWithClear2.f14667g, EditTextWithClear.this.getCompoundDrawables()[3]);
            }
        }
    }

    public EditTextWithClear(Context context, AttributeSet attributeSet, int i11) throws Resources.NotFoundException {
        super(context, attributeSet, i11);
        m18084e();
    }

    /* renamed from: e */
    public void m18084e() throws Resources.NotFoundException {
        Drawable drawable = getCompoundDrawables()[2];
        this.f14667g = drawable;
        if (drawable == null) {
            Drawable drawable2 = getResources().getDrawable(AbstractC21813f.f64384l);
            this.f14667g = drawable2;
            if (drawable2 == null) {
                return;
            }
        }
        Drawable drawable3 = this.f14667g;
        drawable3.setBounds(0, 0, drawable3.getIntrinsicWidth(), this.f14667g.getIntrinsicHeight());
        addTextChangedListener(new C4284a());
        setOnFocusChangeListener(new ViewOnFocusChangeListenerC4285b());
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && getCompoundDrawables()[2] != null && motionEvent.getX() > getWidth() - getTotalPaddingRight() && motionEvent.getX() < getWidth() - getPaddingRight()) {
            setText("");
        }
        try {
            return super.onTouchEvent(motionEvent);
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }
}
