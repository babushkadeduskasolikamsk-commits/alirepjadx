package p557rj;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p365kj.AbstractC17782f;
import p365kj.AbstractC17783g;

/* renamed from: rj.i */
/* loaded from: classes4.dex */
public final class C20833i implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f61643a;

    /* renamed from: b */
    public final RemoteImageView f61644b;

    /* renamed from: c */
    public final TextView f61645c;

    public C20833i(ConstraintLayout constraintLayout, RemoteImageView remoteImageView, TextView textView) {
        this.f61643a = constraintLayout;
        this.f61644b = remoteImageView;
        this.f61645c = textView;
    }

    /* renamed from: a */
    public static C20833i m66703a(View view) {
        int i11 = AbstractC17782f.f52901f;
        RemoteImageView remoteImageView = (RemoteImageView) AbstractC17430b.m56959a(view, i11);
        if (remoteImageView != null) {
            i11 = AbstractC17782f.f52903g;
            TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
            if (textView != null) {
                return new C20833i((ConstraintLayout) view, remoteImageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C20833i m66704c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC17783g.f52964q, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m66703a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f61643a;
    }
}
