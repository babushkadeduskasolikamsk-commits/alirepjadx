package nl;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import com.aliexpress.aer.module.reviews.gallery.p080ui.zoom.ZoomImageView;
import ml.AbstractC19190b;
import ml.AbstractC19191c;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;

/* renamed from: nl.d */
/* loaded from: classes4.dex */
public final class C19479d implements InterfaceC17429a {

    /* renamed from: a */
    public final FrameLayout f57108a;

    /* renamed from: b */
    public final CircularProgressView f57109b;

    /* renamed from: c */
    public final ImageView f57110c;

    /* renamed from: d */
    public final ZoomImageView f57111d;

    public C19479d(FrameLayout frameLayout, CircularProgressView circularProgressView, ImageView imageView, ZoomImageView zoomImageView) {
        this.f57108a = frameLayout;
        this.f57109b = circularProgressView;
        this.f57110c = imageView;
        this.f57111d = zoomImageView;
    }

    /* renamed from: a */
    public static C19479d m62424a(View view) {
        int i11 = AbstractC19190b.f55959s;
        CircularProgressView circularProgressView = (CircularProgressView) AbstractC17430b.m56959a(view, i11);
        if (circularProgressView != null) {
            i11 = AbstractC19190b.f55961u;
            ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
            if (imageView != null) {
                i11 = AbstractC19190b.f55940G;
                ZoomImageView zoomImageView = (ZoomImageView) AbstractC17430b.m56959a(view, i11);
                if (zoomImageView != null) {
                    return new C19479d((FrameLayout) view, circularProgressView, imageView, zoomImageView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C19479d m62425c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC19191c.f55969c, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m62424a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f57108a;
    }
}
