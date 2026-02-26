package kn;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.aliexpress.aer.search.image.AbstractC7412e0;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;

/* renamed from: kn.b */
/* loaded from: classes4.dex */
public final class C17802b implements InterfaceC17429a {

    /* renamed from: a */
    public final LinearLayout f53125a;

    /* renamed from: b */
    public final ImageView f53126b;

    /* renamed from: c */
    public final LinearLayout f53127c;

    /* renamed from: d */
    public final View f53128d;

    /* renamed from: e */
    public final FrameLayout f53129e;

    /* renamed from: f */
    public final FrameLayout f53130f;

    /* renamed from: g */
    public final RecyclerView f53131g;

    public C17802b(LinearLayout linearLayout, ImageView imageView, LinearLayout linearLayout2, View view, FrameLayout frameLayout, FrameLayout frameLayout2, RecyclerView recyclerView) {
        this.f53125a = linearLayout;
        this.f53126b = imageView;
        this.f53127c = linearLayout2;
        this.f53128d = view;
        this.f53129e = frameLayout;
        this.f53130f = frameLayout2;
        this.f53131g = recyclerView;
    }

    /* renamed from: a */
    public static C17802b m57976a(View view) {
        int i11 = AbstractC7412e0.f23110g;
        ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
        if (imageView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i11 = AbstractC7412e0.f23118o;
            View viewM56959a = AbstractC17430b.m56959a(view, i11);
            if (viewM56959a != null) {
                i11 = AbstractC7412e0.f23127x;
                FrameLayout frameLayout = (FrameLayout) AbstractC17430b.m56959a(view, i11);
                if (frameLayout != null) {
                    i11 = AbstractC7412e0.f23128y;
                    FrameLayout frameLayout2 = (FrameLayout) AbstractC17430b.m56959a(view, i11);
                    if (frameLayout2 != null) {
                        i11 = AbstractC7412e0.f23129z;
                        RecyclerView recyclerView = (RecyclerView) AbstractC17430b.m56959a(view, i11);
                        if (recyclerView != null) {
                            return new C17802b(linearLayout, imageView, linearLayout, viewM56959a, frameLayout, frameLayout2, recyclerView);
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
        return this.f53125a;
    }
}
