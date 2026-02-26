package p678vk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import tk.AbstractC21887d;
import tk.AbstractC21888e;

/* renamed from: vk.l */
/* loaded from: classes4.dex */
public final class C22530l implements InterfaceC17429a {

    /* renamed from: a */
    public final View f66995a;

    /* renamed from: b */
    public final LinearLayout f66996b;

    /* renamed from: c */
    public final CircularProgressView f66997c;

    /* renamed from: d */
    public final TextView f66998d;

    public C22530l(View view, LinearLayout linearLayout, CircularProgressView circularProgressView, TextView textView) {
        this.f66995a = view;
        this.f66996b = linearLayout;
        this.f66997c = circularProgressView;
        this.f66998d = textView;
    }

    /* renamed from: a */
    public static C22530l m71860a(View view) {
        int i11 = AbstractC21887d.f65099a;
        LinearLayout linearLayout = (LinearLayout) AbstractC17430b.m56959a(view, i11);
        if (linearLayout != null) {
            i11 = AbstractC21887d.f65082J;
            CircularProgressView circularProgressView = (CircularProgressView) AbstractC17430b.m56959a(view, i11);
            if (circularProgressView != null) {
                i11 = AbstractC21887d.f65098Z;
                TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                if (textView != null) {
                    return new C22530l(view, linearLayout, circularProgressView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: b */
    public static C22530l m71861b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(AbstractC21888e.f65143n, viewGroup);
        return m71860a(viewGroup);
    }

    @Override // p321j4.InterfaceC17429a
    public View getRoot() {
        return this.f66995a;
    }
}
