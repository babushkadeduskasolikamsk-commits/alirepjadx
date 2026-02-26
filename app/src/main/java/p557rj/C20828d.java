package p557rj;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p365kj.AbstractC17782f;
import p365kj.AbstractC17783g;

/* renamed from: rj.d */
/* loaded from: classes4.dex */
public final class C20828d implements InterfaceC17429a {

    /* renamed from: a */
    public final View f61618a;

    /* renamed from: b */
    public final LinearLayout f61619b;

    /* renamed from: c */
    public final TextView f61620c;

    /* renamed from: d */
    public final RemoteImageView f61621d;

    /* renamed from: e */
    public final TextView f61622e;

    /* renamed from: f */
    public final ProgressBar f61623f;

    /* renamed from: g */
    public final RemoteImageView f61624g;

    public C20828d(View view, LinearLayout linearLayout, TextView textView, RemoteImageView remoteImageView, TextView textView2, ProgressBar progressBar, RemoteImageView remoteImageView2) {
        this.f61618a = view;
        this.f61619b = linearLayout;
        this.f61620c = textView;
        this.f61621d = remoteImageView;
        this.f61622e = textView2;
        this.f61623f = progressBar;
        this.f61624g = remoteImageView2;
    }

    /* renamed from: a */
    public static C20828d m66692a(View view) {
        int i11 = AbstractC17782f.f52927s;
        LinearLayout linearLayout = (LinearLayout) AbstractC17430b.m56959a(view, i11);
        if (linearLayout != null) {
            i11 = AbstractC17782f.f52933v;
            TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
            if (textView != null) {
                i11 = AbstractC17782f.f52892a0;
                RemoteImageView remoteImageView = (RemoteImageView) AbstractC17430b.m56959a(view, i11);
                if (remoteImageView != null) {
                    i11 = AbstractC17782f.f52902f0;
                    TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                    if (textView2 != null) {
                        i11 = AbstractC17782f.f52926r0;
                        ProgressBar progressBar = (ProgressBar) AbstractC17430b.m56959a(view, i11);
                        if (progressBar != null) {
                            i11 = AbstractC17782f.f52934v0;
                            RemoteImageView remoteImageView2 = (RemoteImageView) AbstractC17430b.m56959a(view, i11);
                            if (remoteImageView2 != null) {
                                return new C20828d(view, linearLayout, textView, remoteImageView, textView2, progressBar, remoteImageView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: b */
    public static C20828d m66693b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(AbstractC17783g.f52959l, viewGroup);
        return m66692a(viewGroup);
    }

    @Override // p321j4.InterfaceC17429a
    public View getRoot() {
        return this.f61618a;
    }
}
