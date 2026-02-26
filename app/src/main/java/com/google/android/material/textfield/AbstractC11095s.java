package com.google.android.material.textfield;

import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import p007a3.AbstractC0081b;
import p007a3.C0105y;

/* renamed from: com.google.android.material.textfield.s */
/* loaded from: classes5.dex */
public abstract class AbstractC11095s {

    /* renamed from: a */
    public final TextInputLayout f34618a;

    /* renamed from: b */
    public final C11094r f34619b;

    /* renamed from: c */
    public final Context f34620c;

    /* renamed from: d */
    public final CheckableImageButton f34621d;

    public AbstractC11095s(C11094r c11094r) {
        this.f34618a = c11094r.f34588a;
        this.f34619b = c11094r;
        this.f34620c = c11094r.getContext();
        this.f34621d = c11094r.m40195r();
    }

    /* renamed from: a */
    public void mo40091a(Editable editable) {
    }

    /* renamed from: b */
    public void mo40215b(CharSequence charSequence, int i11, int i12, int i13) {
    }

    /* renamed from: c */
    public int mo40092c() {
        return 0;
    }

    /* renamed from: d */
    public int mo40093d() {
        return 0;
    }

    /* renamed from: e */
    public View.OnFocusChangeListener mo40094e() {
        return null;
    }

    /* renamed from: f */
    public View.OnClickListener mo40095f() {
        return null;
    }

    /* renamed from: g */
    public View.OnFocusChangeListener mo40096g() {
        return null;
    }

    /* renamed from: h */
    public AbstractC0081b.b mo40125h() {
        return null;
    }

    /* renamed from: i */
    public boolean mo40126i(int i11) {
        return true;
    }

    /* renamed from: j */
    public boolean mo40127j() {
        return false;
    }

    /* renamed from: k */
    public boolean mo40128k() {
        return false;
    }

    /* renamed from: l */
    public boolean mo40129l() {
        return false;
    }

    /* renamed from: m */
    public boolean mo40130m() {
        return false;
    }

    /* renamed from: n */
    public void mo40097n(EditText editText) {
    }

    /* renamed from: p */
    public void mo40132p(View view, AccessibilityEvent accessibilityEvent) {
    }

    /* renamed from: q */
    public void mo40098q(boolean z11) {
    }

    /* renamed from: r */
    public final void m40216r() {
        this.f34619b.m40152L(false);
    }

    /* renamed from: s */
    public void mo40099s() {
    }

    /* renamed from: t */
    public boolean mo40133t() {
        return false;
    }

    /* renamed from: u */
    public void mo40100u() {
    }

    /* renamed from: o */
    public void mo40131o(View view, C0105y c0105y) {
    }
}
