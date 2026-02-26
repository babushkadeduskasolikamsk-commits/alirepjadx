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
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import p620t9.AbstractC21813f;

/* loaded from: classes4.dex */
public class AutoCompleteTextViewWithClear extends AppCompatAutoCompleteTextView {

    /* renamed from: e */
    public Drawable f14661e;

    /* renamed from: com.alibaba.felin.core.edit.AutoCompleteTextViewWithClear$a */
    public class C4280a implements TextWatcher {
        public C4280a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            Drawable drawable = charSequence.length() > 0 ? AutoCompleteTextViewWithClear.this.f14661e : null;
            if ((charSequence.length() <= 0 || AutoCompleteTextViewWithClear.this.getCompoundDrawables()[2] != null) && (charSequence.length() > 0 || AutoCompleteTextViewWithClear.this.getCompoundDrawables()[2] == null)) {
                return;
            }
            AutoCompleteTextViewWithClear autoCompleteTextViewWithClear = AutoCompleteTextViewWithClear.this;
            autoCompleteTextViewWithClear.setCompoundDrawables(autoCompleteTextViewWithClear.getCompoundDrawables()[0], AutoCompleteTextViewWithClear.this.getCompoundDrawables()[1], drawable, AutoCompleteTextViewWithClear.this.getCompoundDrawables()[3]);
        }
    }

    /* renamed from: com.alibaba.felin.core.edit.AutoCompleteTextViewWithClear$b */
    public class ViewOnFocusChangeListenerC4281b implements View.OnFocusChangeListener {
        public ViewOnFocusChangeListenerC4281b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z11) {
            if (!z11 || ((EditText) view).getText().length() <= 0) {
                AutoCompleteTextViewWithClear autoCompleteTextViewWithClear = AutoCompleteTextViewWithClear.this;
                autoCompleteTextViewWithClear.setCompoundDrawables(autoCompleteTextViewWithClear.getCompoundDrawables()[0], AutoCompleteTextViewWithClear.this.getCompoundDrawables()[1], null, AutoCompleteTextViewWithClear.this.getCompoundDrawables()[3]);
            } else {
                AutoCompleteTextViewWithClear autoCompleteTextViewWithClear2 = AutoCompleteTextViewWithClear.this;
                autoCompleteTextViewWithClear2.setCompoundDrawables(autoCompleteTextViewWithClear2.getCompoundDrawables()[0], AutoCompleteTextViewWithClear.this.getCompoundDrawables()[1], autoCompleteTextViewWithClear2.f14661e, AutoCompleteTextViewWithClear.this.getCompoundDrawables()[3]);
            }
        }
    }

    public AutoCompleteTextViewWithClear(Context context, AttributeSet attributeSet, int i11) throws Resources.NotFoundException {
        super(context, attributeSet, i11);
        m18082b();
    }

    /* renamed from: b */
    public void m18082b() throws Resources.NotFoundException {
        Drawable drawable = getCompoundDrawables()[2];
        this.f14661e = drawable;
        if (drawable == null) {
            Drawable drawable2 = getResources().getDrawable(AbstractC21813f.f64384l);
            this.f14661e = drawable2;
            if (drawable2 == null) {
                return;
            }
        }
        Drawable drawable3 = this.f14661e;
        drawable3.setBounds(0, 0, drawable3.getIntrinsicWidth(), this.f14661e.getIntrinsicHeight());
        addTextChangedListener(new C4280a());
        setOnFocusChangeListener(new ViewOnFocusChangeListenerC4281b());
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
