package kn;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.aliexpress.aer.search.image.AbstractC7412e0;
import com.aliexpress.aer.search.image.crop.CropOverlay;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;

/* renamed from: kn.e */
/* loaded from: classes4.dex */
public final class C17805e implements InterfaceC17429a {

    /* renamed from: a */
    public final CoordinatorLayout f53149a;

    /* renamed from: b */
    public final ImageView f53150b;

    /* renamed from: c */
    public final C17807g f53151c;

    /* renamed from: d */
    public final CropOverlay f53152d;

    /* renamed from: e */
    public final ConstraintLayout f53153e;

    /* renamed from: f */
    public final ImageView f53154f;

    public C17805e(CoordinatorLayout coordinatorLayout, ImageView imageView, C17807g c17807g, CropOverlay cropOverlay, ConstraintLayout constraintLayout, ImageView imageView2) {
        this.f53149a = coordinatorLayout;
        this.f53150b = imageView;
        this.f53151c = c17807g;
        this.f53152d = cropOverlay;
        this.f53153e = constraintLayout;
        this.f53154f = imageView2;
    }

    /* renamed from: a */
    public static C17805e m57982a(View view) {
        View viewM56959a;
        int i11 = AbstractC7412e0.f23105b;
        ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
        if (imageView != null && (viewM56959a = AbstractC17430b.m56959a(view, (i11 = AbstractC7412e0.f23106c))) != null) {
            C17807g c17807gM57987a = C17807g.m57987a(viewM56959a);
            i11 = AbstractC7412e0.f23113j;
            CropOverlay cropOverlay = (CropOverlay) AbstractC17430b.m56959a(view, i11);
            if (cropOverlay != null) {
                i11 = AbstractC7412e0.f23124u;
                ConstraintLayout constraintLayout = (ConstraintLayout) AbstractC17430b.m56959a(view, i11);
                if (constraintLayout != null) {
                    i11 = AbstractC7412e0.f23125v;
                    ImageView imageView2 = (ImageView) AbstractC17430b.m56959a(view, i11);
                    if (imageView2 != null) {
                        return new C17805e((CoordinatorLayout) view, imageView, c17807gM57987a, cropOverlay, constraintLayout, imageView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public CoordinatorLayout getRoot() {
        return this.f53149a;
    }
}
