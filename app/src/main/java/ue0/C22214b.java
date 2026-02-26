package ue0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import p321j4.InterfaceC17429a;
import te0.AbstractC21852b;

/* renamed from: ue0.b */
/* loaded from: classes6.dex */
public final class C22214b implements InterfaceC17429a {

    /* renamed from: a */
    public final CircularProgressIndicator f65911a;

    public C22214b(CircularProgressIndicator circularProgressIndicator) {
        this.f65911a = circularProgressIndicator;
    }

    /* renamed from: a */
    public static C22214b m70854a(View view) {
        if (view != null) {
            return new C22214b((CircularProgressIndicator) view);
        }
        throw new NullPointerException("rootView");
    }

    /* renamed from: c */
    public static C22214b m70855c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC21852b.f64908b, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m70854a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public CircularProgressIndicator getRoot() {
        return this.f65911a;
    }
}
