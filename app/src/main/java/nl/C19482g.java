package nl;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.aliexpress.component.media.video.AEVideoPlayerView;
import ml.AbstractC19190b;
import ml.AbstractC19191c;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;

/* renamed from: nl.g */
/* loaded from: classes4.dex */
public final class C19482g implements InterfaceC17429a {

    /* renamed from: a */
    public final FrameLayout f57128a;

    /* renamed from: b */
    public final AEVideoPlayerView f57129b;

    public C19482g(FrameLayout frameLayout, AEVideoPlayerView aEVideoPlayerView) {
        this.f57128a = frameLayout;
        this.f57129b = aEVideoPlayerView;
    }

    /* renamed from: a */
    public static C19482g m62431a(View view) {
        int i11 = AbstractC19190b.f55939F;
        AEVideoPlayerView aEVideoPlayerView = (AEVideoPlayerView) AbstractC17430b.m56959a(view, i11);
        if (aEVideoPlayerView != null) {
            return new C19482g((FrameLayout) view, aEVideoPlayerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C19482g m62432c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC19191c.f55972f, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m62431a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f57128a;
    }
}
