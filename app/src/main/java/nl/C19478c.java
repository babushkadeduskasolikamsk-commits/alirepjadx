package nl;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import ml.AbstractC19190b;
import ml.AbstractC19191c;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;

/* renamed from: nl.c */
/* loaded from: classes4.dex */
public final class C19478c implements InterfaceC17429a {

    /* renamed from: a */
    public final FrameLayout f57103a;

    /* renamed from: b */
    public final CircularProgressView f57104b;

    /* renamed from: c */
    public final ImageView f57105c;

    /* renamed from: d */
    public final RemoteImageView f57106d;

    /* renamed from: e */
    public final View f57107e;

    public C19478c(FrameLayout frameLayout, CircularProgressView circularProgressView, ImageView imageView, RemoteImageView remoteImageView, View view) {
        this.f57103a = frameLayout;
        this.f57104b = circularProgressView;
        this.f57105c = imageView;
        this.f57106d = remoteImageView;
        this.f57107e = view;
    }

    /* renamed from: a */
    public static C19478c m62421a(View view) {
        View viewM56959a;
        int i11 = AbstractC19190b.f55959s;
        CircularProgressView circularProgressView = (CircularProgressView) AbstractC17430b.m56959a(view, i11);
        if (circularProgressView != null) {
            i11 = AbstractC19190b.f55961u;
            ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
            if (imageView != null) {
                i11 = AbstractC19190b.f55935B;
                RemoteImageView remoteImageView = (RemoteImageView) AbstractC17430b.m56959a(view, i11);
                if (remoteImageView != null && (viewM56959a = AbstractC17430b.m56959a(view, (i11 = AbstractC19190b.f55936C))) != null) {
                    return new C19478c((FrameLayout) view, circularProgressView, imageView, remoteImageView, viewM56959a);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C19478c m62422c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC19191c.f55968b, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m62421a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f57103a;
    }
}
