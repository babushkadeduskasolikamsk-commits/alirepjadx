package kn;

import android.view.View;
import android.widget.ImageView;
import androidx.camera.view.PreviewView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentContainerView;
import com.aliexpress.aer.search.image.AbstractC7412e0;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;

/* renamed from: kn.c */
/* loaded from: classes4.dex */
public final class C17803c implements InterfaceC17429a {

    /* renamed from: a */
    public final CoordinatorLayout f53132a;

    /* renamed from: b */
    public final View f53133b;

    /* renamed from: c */
    public final ImageView f53134c;

    /* renamed from: d */
    public final FragmentContainerView f53135d;

    /* renamed from: e */
    public final PreviewView f53136e;

    /* renamed from: f */
    public final ImageView f53137f;

    /* renamed from: g */
    public final CoordinatorLayout f53138g;

    /* renamed from: h */
    public final C17804d f53139h;

    /* renamed from: i */
    public final ImageView f53140i;

    /* renamed from: j */
    public final ImageView f53141j;

    /* renamed from: k */
    public final View f53142k;

    public C17803c(CoordinatorLayout coordinatorLayout, View view, ImageView imageView, FragmentContainerView fragmentContainerView, PreviewView previewView, ImageView imageView2, CoordinatorLayout coordinatorLayout2, C17804d c17804d, ImageView imageView3, ImageView imageView4, View view2) {
        this.f53132a = coordinatorLayout;
        this.f53133b = view;
        this.f53134c = imageView;
        this.f53135d = fragmentContainerView;
        this.f53136e = previewView;
        this.f53137f = imageView2;
        this.f53138g = coordinatorLayout2;
        this.f53139h = c17804d;
        this.f53140i = imageView3;
        this.f53141j = imageView4;
        this.f53142k = view2;
    }

    /* renamed from: a */
    public static C17803c m57978a(View view) {
        View viewM56959a;
        int i11 = AbstractC7412e0.f23104a;
        View viewM56959a2 = AbstractC17430b.m56959a(view, i11);
        if (viewM56959a2 != null) {
            i11 = AbstractC7412e0.f23105b;
            ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
            if (imageView != null) {
                i11 = AbstractC7412e0.f23106c;
                FragmentContainerView fragmentContainerView = (FragmentContainerView) AbstractC17430b.m56959a(view, i11);
                if (fragmentContainerView != null) {
                    i11 = AbstractC7412e0.f23108e;
                    PreviewView previewView = (PreviewView) AbstractC17430b.m56959a(view, i11);
                    if (previewView != null) {
                        i11 = AbstractC7412e0.f23109f;
                        ImageView imageView2 = (ImageView) AbstractC17430b.m56959a(view, i11);
                        if (imageView2 != null) {
                            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view;
                            i11 = AbstractC7412e0.f23120q;
                            View viewM56959a3 = AbstractC17430b.m56959a(view, i11);
                            if (viewM56959a3 != null) {
                                C17804d c17804dM57980a = C17804d.m57980a(viewM56959a3);
                                i11 = AbstractC7412e0.f23122s;
                                ImageView imageView3 = (ImageView) AbstractC17430b.m56959a(view, i11);
                                if (imageView3 != null) {
                                    i11 = AbstractC7412e0.f23123t;
                                    ImageView imageView4 = (ImageView) AbstractC17430b.m56959a(view, i11);
                                    if (imageView4 != null && (viewM56959a = AbstractC17430b.m56959a(view, (i11 = AbstractC7412e0.f23103D))) != null) {
                                        return new C17803c(coordinatorLayout, viewM56959a2, imageView, fragmentContainerView, previewView, imageView2, coordinatorLayout, c17804dM57980a, imageView3, imageView4, viewM56959a);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public CoordinatorLayout getRoot() {
        return this.f53132a;
    }
}
