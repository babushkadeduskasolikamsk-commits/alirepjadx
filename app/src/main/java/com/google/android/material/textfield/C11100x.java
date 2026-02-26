package com.google.android.material.textfield;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import k10.AbstractC17638f;
import k10.AbstractC17643k;

/* renamed from: com.google.android.material.textfield.x */
/* loaded from: classes5.dex */
public class C11100x extends AbstractC11095s {

    /* renamed from: e */
    public int f34657e;

    /* renamed from: f */
    public EditText f34658f;

    /* renamed from: g */
    public final View.OnClickListener f34659g;

    public C11100x(C11094r c11094r, int i11) {
        super(c11094r);
        this.f34657e = AbstractC17638f.f51026a;
        this.f34659g = new View.OnClickListener() { // from class: com.google.android.material.textfield.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C11100x.m40272v(this.f34656a, view);
            }
        };
        if (i11 != 0) {
            this.f34657e = i11;
        }
    }

    /* renamed from: v */
    public static /* synthetic */ void m40272v(C11100x c11100x, View view) {
        EditText editText = c11100x.f34658f;
        if (editText == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (c11100x.m40274w()) {
            c11100x.f34658f.setTransformationMethod(null);
        } else {
            c11100x.f34658f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        if (selectionEnd >= 0) {
            c11100x.f34658f.setSelection(selectionEnd);
        }
        c11100x.m40216r();
    }

    /* renamed from: x */
    public static boolean m40273x(EditText editText) {
        if (editText != null) {
            return editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224;
        }
        return false;
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: b */
    public void mo40215b(CharSequence charSequence, int i11, int i12, int i13) {
        m40216r();
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: c */
    public int mo40092c() {
        return AbstractC17643k.f51177X;
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: d */
    public int mo40093d() {
        return this.f34657e;
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: f */
    public View.OnClickListener mo40095f() {
        return this.f34659g;
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: l */
    public boolean mo40129l() {
        return true;
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: m */
    public boolean mo40130m() {
        return !m40274w();
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: n */
    public void mo40097n(EditText editText) {
        this.f34658f = editText;
        m40216r();
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: s */
    public void mo40099s() {
        if (m40273x(this.f34658f)) {
            this.f34658f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    @Override // com.google.android.material.textfield.AbstractC11095s
    /* renamed from: u */
    public void mo40100u() {
        EditText editText = this.f34658f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    /* renamed from: w */
    public final boolean m40274w() {
        EditText editText = this.f34658f;
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }
}
