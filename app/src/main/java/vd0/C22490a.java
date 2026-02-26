package vd0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import ud0.AbstractC22208a;
import ud0.AbstractC22209b;

/* renamed from: vd0.a */
/* loaded from: classes6.dex */
public final class C22490a implements InterfaceC17429a {

    /* renamed from: a */
    public final View f66815a;

    /* renamed from: b */
    public final CircularProgressIndicator f66816b;

    public C22490a(View view, CircularProgressIndicator circularProgressIndicator) {
        this.f66815a = view;
        this.f66816b = circularProgressIndicator;
    }

    /* renamed from: a */
    public static C22490a m71775a(View view) {
        int i11 = AbstractC22208a.f65905a;
        CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) AbstractC17430b.m56959a(view, i11);
        if (circularProgressIndicator != null) {
            return new C22490a(view, circularProgressIndicator);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: b */
    public static C22490a m71776b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(AbstractC22209b.f65907a, viewGroup);
        return m71775a(viewGroup);
    }

    @Override // p321j4.InterfaceC17429a
    public View getRoot() {
        return this.f66815a;
    }
}
