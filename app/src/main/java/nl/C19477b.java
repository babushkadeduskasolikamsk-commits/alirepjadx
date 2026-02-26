package nl;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import ml.AbstractC19190b;
import ml.AbstractC19191c;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;

/* renamed from: nl.b */
/* loaded from: classes4.dex */
public final class C19477b implements InterfaceC17429a {

    /* renamed from: a */
    public final FrameLayout f57100a;

    /* renamed from: b */
    public final CircularProgressView f57101b;

    /* renamed from: c */
    public final ImageView f57102c;

    public C19477b(FrameLayout frameLayout, CircularProgressView circularProgressView, ImageView imageView) {
        this.f57100a = frameLayout;
        this.f57101b = circularProgressView;
        this.f57102c = imageView;
    }

    /* renamed from: a */
    public static C19477b m62418a(View view) {
        int i11 = AbstractC19190b.f55959s;
        CircularProgressView circularProgressView = (CircularProgressView) AbstractC17430b.m56959a(view, i11);
        if (circularProgressView != null) {
            i11 = AbstractC19190b.f55961u;
            ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
            if (imageView != null) {
                return new C19477b((FrameLayout) view, circularProgressView, imageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C19477b m62419c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC19191c.f55967a, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m62418a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f57100a;
    }
}
