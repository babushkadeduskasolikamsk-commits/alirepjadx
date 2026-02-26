package com.alibaba.felin.optional.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import com.alibaba.felin.optional.dialog.MaterialDialog;

/* renamed from: com.alibaba.felin.optional.dialog.a */
/* loaded from: classes4.dex */
public class C4426a {

    /* renamed from: a */
    public final MaterialDialog.C4417d f15558a;

    /* renamed from: b */
    public Dialog f15559b;

    /* renamed from: c */
    public DialogInterface.OnClickListener f15560c;

    /* renamed from: d */
    public DialogInterface.OnClickListener f15561d;

    /* renamed from: e */
    public DialogInterface.OnClickListener f15562e;

    /* renamed from: f */
    public DialogInterface.OnClickListener f15563f;

    /* renamed from: com.alibaba.felin.optional.dialog.a$a */
    public class a implements MaterialDialog.InterfaceC4419f {
        public a() {
        }

        @Override // com.alibaba.felin.optional.dialog.MaterialDialog.InterfaceC4419f
        /* renamed from: a */
        public void mo18529a(MaterialDialog materialDialog, View view, int i11, CharSequence charSequence) {
            C4426a.this.f15563f.onClick(materialDialog, i11);
        }
    }

    /* renamed from: com.alibaba.felin.optional.dialog.a$b */
    public class b extends MaterialDialog.AbstractC4418e {
        public b() {
        }

        @Override // com.alibaba.felin.optional.dialog.MaterialDialog.AbstractC4418e
        /* renamed from: a */
        public void mo18526a(MaterialDialog materialDialog) {
            if (C4426a.this.f15560c != null) {
                C4426a.this.f15560c.onClick(materialDialog, -2);
            }
        }

        @Override // com.alibaba.felin.optional.dialog.MaterialDialog.AbstractC4418e
        /* renamed from: b */
        public void mo18527b(MaterialDialog materialDialog) {
            if (C4426a.this.f15562e != null) {
                C4426a.this.f15562e.onClick(materialDialog, -3);
            }
        }

        @Override // com.alibaba.felin.optional.dialog.MaterialDialog.AbstractC4418e
        /* renamed from: c */
        public void mo18528c(MaterialDialog materialDialog) {
            if (C4426a.this.f15561d != null) {
                C4426a.this.f15561d.onClick(materialDialog, -1);
            }
        }
    }

    public C4426a(Context context) {
        this.f15558a = new MaterialDialog.C4417d(context);
    }

    /* renamed from: e */
    public final void m18539e() {
        if (this.f15561d == null && this.f15560c == null) {
            return;
        }
        this.f15558a.m18506c(new b());
    }

    /* renamed from: f */
    public final void m18540f() {
        if (this.f15563f != null) {
            this.f15558a.m18516m(new a());
        }
    }

    /* renamed from: g */
    public Dialog m18541g() {
        m18539e();
        m18540f();
        return this.f15558a.m18505b();
    }

    /* renamed from: h */
    public void m18542h() {
        Dialog dialog = this.f15559b;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    /* renamed from: i */
    public C4426a m18543i(boolean z11) {
        this.f15558a.m18507d(z11);
        return this;
    }

    /* renamed from: j */
    public C4426a m18544j(CharSequence charSequence) {
        this.f15558a.m18510g(charSequence);
        return this;
    }

    /* renamed from: k */
    public C4426a m18545k(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        this.f15558a.m18520q(charSequence);
        this.f15560c = onClickListener;
        return this;
    }

    /* renamed from: l */
    public C4426a m18546l(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        this.f15558a.m18522s(charSequence);
        this.f15561d = onClickListener;
        return this;
    }

    /* renamed from: m */
    public C4426a m18547m(CharSequence charSequence) {
        this.f15558a.m18525v(charSequence);
        return this;
    }

    /* renamed from: n */
    public Dialog m18548n() {
        Dialog dialogM18541g = m18541g();
        this.f15559b = dialogM18541g;
        dialogM18541g.show();
        return this.f15559b;
    }
}
