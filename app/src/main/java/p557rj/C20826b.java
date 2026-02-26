package p557rj;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p365kj.AbstractC17782f;
import p365kj.AbstractC17783g;

/* renamed from: rj.b */
/* loaded from: classes4.dex */
public final class C20826b implements InterfaceC17429a {

    /* renamed from: a */
    public final LinearLayout f61607a;

    /* renamed from: b */
    public final LinearLayout f61608b;

    /* renamed from: c */
    public final RemoteImageView f61609c;

    /* renamed from: d */
    public final TextView f61610d;

    /* renamed from: e */
    public final TextView f61611e;

    public C20826b(LinearLayout linearLayout, LinearLayout linearLayout2, RemoteImageView remoteImageView, TextView textView, TextView textView2) {
        this.f61607a = linearLayout;
        this.f61608b = linearLayout2;
        this.f61609c = remoteImageView;
        this.f61610d = textView;
        this.f61611e = textView2;
    }

    /* renamed from: a */
    public static C20826b m66687a(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i11 = AbstractC17782f.f52883S;
        RemoteImageView remoteImageView = (RemoteImageView) AbstractC17430b.m56959a(view, i11);
        if (remoteImageView != null) {
            i11 = AbstractC17782f.f52896c0;
            TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
            if (textView != null) {
                i11 = AbstractC17782f.f52938x0;
                TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                if (textView2 != null) {
                    return new C20826b(linearLayout, linearLayout, remoteImageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C20826b m66688c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC17783g.f52957j, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m66687a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f61607a;
    }
}
