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

/* renamed from: rj.k */
/* loaded from: classes4.dex */
public final class C20835k implements InterfaceC17429a {

    /* renamed from: a */
    public final LinearLayout f61650a;

    /* renamed from: b */
    public final RemoteImageView f61651b;

    /* renamed from: c */
    public final LinearLayout f61652c;

    /* renamed from: d */
    public final TextView f61653d;

    public C20835k(LinearLayout linearLayout, RemoteImageView remoteImageView, LinearLayout linearLayout2, TextView textView) {
        this.f61650a = linearLayout;
        this.f61651b = remoteImageView;
        this.f61652c = linearLayout2;
        this.f61653d = textView;
    }

    /* renamed from: a */
    public static C20835k m66709a(View view) {
        int i11 = AbstractC17782f.f52898d0;
        RemoteImageView remoteImageView = (RemoteImageView) AbstractC17430b.m56959a(view, i11);
        if (remoteImageView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            int i12 = AbstractC17782f.f52900e0;
            TextView textView = (TextView) AbstractC17430b.m56959a(view, i12);
            if (textView != null) {
                return new C20835k(linearLayout, remoteImageView, linearLayout, textView);
            }
            i11 = i12;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C20835k m66710c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC17783g.f52969v, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m66709a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f61650a;
    }
}
