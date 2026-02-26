package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;

/* renamed from: androidx.core.view.t */
/* loaded from: classes.dex */
public class C1704t {

    /* renamed from: a */
    public int f6425a;

    /* renamed from: b */
    public int f6426b;

    public C1704t(ViewGroup viewGroup) {
    }

    /* renamed from: a */
    public int m7699a() {
        return this.f6425a | this.f6426b;
    }

    /* renamed from: b */
    public void m7700b(View view, View view2, int i11) {
        m7701c(view, view2, i11, 0);
    }

    /* renamed from: c */
    public void m7701c(View view, View view2, int i11, int i12) {
        if (i12 == 1) {
            this.f6426b = i11;
        } else {
            this.f6425a = i11;
        }
    }

    /* renamed from: d */
    public void m7702d(View view) {
        m7703e(view, 0);
    }

    /* renamed from: e */
    public void m7703e(View view, int i11) {
        if (i11 == 1) {
            this.f6426b = 0;
        } else {
            this.f6425a = 0;
        }
    }
}
