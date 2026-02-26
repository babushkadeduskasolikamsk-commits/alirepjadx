package kn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentContainerView;
import com.aliexpress.aer.search.image.AbstractC7412e0;
import com.aliexpress.aer.search.image.AbstractC7414f0;
import com.aliexpress.aer.search.image.crop.CropOverlay;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;

/* renamed from: kn.f */
/* loaded from: classes4.dex */
public final class C17806f implements InterfaceC17429a {

    /* renamed from: a */
    public final CoordinatorLayout f53155a;

    /* renamed from: b */
    public final ImageView f53156b;

    /* renamed from: c */
    public final C17807g f53157c;

    /* renamed from: d */
    public final CropOverlay f53158d;

    /* renamed from: e */
    public final FrameLayout f53159e;

    /* renamed from: f */
    public final FragmentContainerView f53160f;

    /* renamed from: g */
    public final ConstraintLayout f53161g;

    /* renamed from: h */
    public final ImageView f53162h;

    public C17806f(CoordinatorLayout coordinatorLayout, ImageView imageView, C17807g c17807g, CropOverlay cropOverlay, FrameLayout frameLayout, FragmentContainerView fragmentContainerView, ConstraintLayout constraintLayout, ImageView imageView2) {
        this.f53155a = coordinatorLayout;
        this.f53156b = imageView;
        this.f53157c = c17807g;
        this.f53158d = cropOverlay;
        this.f53159e = frameLayout;
        this.f53160f = fragmentContainerView;
        this.f53161g = constraintLayout;
        this.f53162h = imageView2;
    }

    /* renamed from: a */
    public static C17806f m57984a(View view) {
        View viewM56959a;
        int i11 = AbstractC7412e0.f23105b;
        ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
        if (imageView != null && (viewM56959a = AbstractC17430b.m56959a(view, (i11 = AbstractC7412e0.f23106c))) != null) {
            C17807g c17807gM57987a = C17807g.m57987a(viewM56959a);
            i11 = AbstractC7412e0.f23113j;
            CropOverlay cropOverlay = (CropOverlay) AbstractC17430b.m56959a(view, i11);
            if (cropOverlay != null) {
                i11 = AbstractC7412e0.f23115l;
                FrameLayout frameLayout = (FrameLayout) AbstractC17430b.m56959a(view, i11);
                if (frameLayout != null) {
                    i11 = AbstractC7412e0.f23116m;
                    FragmentContainerView fragmentContainerView = (FragmentContainerView) AbstractC17430b.m56959a(view, i11);
                    if (fragmentContainerView != null) {
                        i11 = AbstractC7412e0.f23124u;
                        ConstraintLayout constraintLayout = (ConstraintLayout) AbstractC17430b.m56959a(view, i11);
                        if (constraintLayout != null) {
                            i11 = AbstractC7412e0.f23125v;
                            ImageView imageView2 = (ImageView) AbstractC17430b.m56959a(view, i11);
                            if (imageView2 != null) {
                                return new C17806f((CoordinatorLayout) view, imageView, c17807gM57987a, cropOverlay, frameLayout, fragmentContainerView, constraintLayout, imageView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C17806f m57985c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC7414f0.f23137g, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m57984a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public CoordinatorLayout getRoot() {
        return this.f53155a;
    }
}
