package kn;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentContainerView;
import com.aliexpress.aer.search.image.AbstractC7412e0;
import com.aliexpress.aer.search.image.widget.ImageCropVariants;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;

/* renamed from: kn.g */
/* loaded from: classes4.dex */
public final class C17807g implements InterfaceC17429a {

    /* renamed from: a */
    public final LinearLayout f53163a;

    /* renamed from: b */
    public final ImageView f53164b;

    /* renamed from: c */
    public final FragmentContainerView f53165c;

    /* renamed from: d */
    public final ImageCropVariants f53166d;

    /* renamed from: e */
    public final CircularProgressIndicator f53167e;

    /* renamed from: f */
    public final TextView f53168f;

    public C17807g(LinearLayout linearLayout, ImageView imageView, FragmentContainerView fragmentContainerView, ImageCropVariants imageCropVariants, CircularProgressIndicator circularProgressIndicator, TextView textView) {
        this.f53163a = linearLayout;
        this.f53164b = imageView;
        this.f53165c = fragmentContainerView;
        this.f53166d = imageCropVariants;
        this.f53167e = circularProgressIndicator;
        this.f53168f = textView;
    }

    /* renamed from: a */
    public static C17807g m57987a(View view) {
        int i11 = AbstractC7412e0.f23110g;
        ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
        if (imageView != null) {
            i11 = AbstractC7412e0.f23112i;
            FragmentContainerView fragmentContainerView = (FragmentContainerView) AbstractC17430b.m56959a(view, i11);
            if (fragmentContainerView != null) {
                i11 = AbstractC7412e0.f23114k;
                ImageCropVariants imageCropVariants = (ImageCropVariants) AbstractC17430b.m56959a(view, i11);
                if (imageCropVariants != null) {
                    i11 = AbstractC7412e0.f23126w;
                    CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) AbstractC17430b.m56959a(view, i11);
                    if (circularProgressIndicator != null) {
                        i11 = AbstractC7412e0.f23101B;
                        TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                        if (textView != null) {
                            return new C17807g((LinearLayout) view, imageView, fragmentContainerView, imageCropVariants, circularProgressIndicator, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f53163a;
    }
}
