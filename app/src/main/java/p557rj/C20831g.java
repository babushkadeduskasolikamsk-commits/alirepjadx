package p557rj;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.aliexpress.aer.kernel.design.filters.FilterAreaLayout;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p365kj.AbstractC17782f;
import p365kj.AbstractC17783g;

/* renamed from: rj.g */
/* loaded from: classes4.dex */
public final class C20831g implements InterfaceC17429a {

    /* renamed from: a */
    public final View f61634a;

    /* renamed from: b */
    public final FilterAreaLayout f61635b;

    /* renamed from: c */
    public final TextView f61636c;

    public C20831g(View view, FilterAreaLayout filterAreaLayout, TextView textView) {
        this.f61634a = view;
        this.f61635b = filterAreaLayout;
        this.f61636c = textView;
    }

    /* renamed from: a */
    public static C20831g m66699a(View view) {
        int i11 = AbstractC17782f.f52865H;
        FilterAreaLayout filterAreaLayout = (FilterAreaLayout) AbstractC17430b.m56959a(view, i11);
        if (filterAreaLayout != null) {
            i11 = AbstractC17782f.f52879O;
            TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
            if (textView != null) {
                return new C20831g(view, filterAreaLayout, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: b */
    public static C20831g m66700b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(AbstractC17783g.f52962o, viewGroup);
        return m66699a(viewGroup);
    }

    @Override // p321j4.InterfaceC17429a
    public View getRoot() {
        return this.f61634a;
    }
}
