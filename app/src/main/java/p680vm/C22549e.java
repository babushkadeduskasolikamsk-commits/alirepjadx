package p680vm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatRatingBar;
import androidx.appcompat.widget.AppCompatTextView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p651um.AbstractC22266d;
import p651um.AbstractC22267e;

/* renamed from: vm.e */
/* loaded from: classes4.dex */
public final class C22549e implements InterfaceC17429a {

    /* renamed from: a */
    public final View f67047a;

    /* renamed from: b */
    public final AppCompatRatingBar f67048b;

    /* renamed from: c */
    public final AppCompatTextView f67049c;

    /* renamed from: d */
    public final View f67050d;

    public C22549e(View view, AppCompatRatingBar appCompatRatingBar, AppCompatTextView appCompatTextView, View view2) {
        this.f67047a = view;
        this.f67048b = appCompatRatingBar;
        this.f67049c = appCompatTextView;
        this.f67050d = view2;
    }

    /* renamed from: a */
    public static C22549e m71898a(View view) {
        View viewM56959a;
        int i11 = AbstractC22266d.f66035N;
        AppCompatRatingBar appCompatRatingBar = (AppCompatRatingBar) AbstractC17430b.m56959a(view, i11);
        if (appCompatRatingBar != null) {
            i11 = AbstractC22266d.f66039R;
            AppCompatTextView appCompatTextView = (AppCompatTextView) AbstractC17430b.m56959a(view, i11);
            if (appCompatTextView != null && (viewM56959a = AbstractC17430b.m56959a(view, (i11 = AbstractC22266d.f66061g0))) != null) {
                return new C22549e(view, appCompatRatingBar, appCompatTextView, viewM56959a);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: b */
    public static C22549e m71899b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(AbstractC22267e.f66095j, viewGroup);
        return m71898a(viewGroup);
    }

    @Override // p321j4.InterfaceC17429a
    public View getRoot() {
        return this.f67047a;
    }
}
