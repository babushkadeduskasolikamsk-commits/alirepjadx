package com.alibaba.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import p628tu.AbstractC21931c;

/* loaded from: classes4.dex */
public class EditTextWithGreyClear extends EditText {

    /* renamed from: a */
    public Drawable f16346a;

    /* renamed from: com.alibaba.widget.EditTextWithGreyClear$a */
    public class C4531a implements TextWatcher {
        public C4531a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            Drawable drawable = charSequence.length() > 0 ? EditTextWithGreyClear.this.f16346a : null;
            if ((charSequence.length() <= 0 || EditTextWithGreyClear.this.getCompoundDrawables()[2] != null) && (charSequence.length() > 0 || EditTextWithGreyClear.this.getCompoundDrawables()[2] == null)) {
                return;
            }
            EditTextWithGreyClear editTextWithGreyClear = EditTextWithGreyClear.this;
            editTextWithGreyClear.setCompoundDrawables(editTextWithGreyClear.getCompoundDrawables()[0], EditTextWithGreyClear.this.getCompoundDrawables()[1], drawable, EditTextWithGreyClear.this.getCompoundDrawables()[3]);
        }
    }

    /* renamed from: com.alibaba.widget.EditTextWithGreyClear$b */
    public class ViewOnFocusChangeListenerC4532b implements View.OnFocusChangeListener {
        public ViewOnFocusChangeListenerC4532b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z11) {
            if (!z11 || ((EditText) view).getText().length() <= 0) {
                EditTextWithGreyClear editTextWithGreyClear = EditTextWithGreyClear.this;
                editTextWithGreyClear.setCompoundDrawables(editTextWithGreyClear.getCompoundDrawables()[0], EditTextWithGreyClear.this.getCompoundDrawables()[1], null, EditTextWithGreyClear.this.getCompoundDrawables()[3]);
            } else {
                Drawable drawable = EditTextWithGreyClear.this.f16346a;
                EditTextWithGreyClear editTextWithGreyClear2 = EditTextWithGreyClear.this;
                editTextWithGreyClear2.setCompoundDrawables(editTextWithGreyClear2.getCompoundDrawables()[0], EditTextWithGreyClear.this.getCompoundDrawables()[1], drawable, EditTextWithGreyClear.this.getCompoundDrawables()[3]);
            }
        }
    }

    public EditTextWithGreyClear(Context context, AttributeSet attributeSet, int i11) throws Resources.NotFoundException {
        super(context, attributeSet, i11);
        m18957b();
    }

    /* renamed from: b */
    public final void m18957b() throws Resources.NotFoundException {
        Drawable drawable = getCompoundDrawables()[2];
        this.f16346a = drawable;
        if (drawable == null) {
            Drawable drawable2 = getResources().getDrawable(AbstractC21931c.f65288a);
            this.f16346a = drawable2;
            if (drawable2 == null) {
                return;
            }
        }
        Drawable drawable3 = this.f16346a;
        drawable3.setBounds(0, 0, drawable3.getIntrinsicWidth(), this.f16346a.getIntrinsicHeight());
        addTextChangedListener(new C4531a());
        setOnFocusChangeListener(new ViewOnFocusChangeListenerC4532b());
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
