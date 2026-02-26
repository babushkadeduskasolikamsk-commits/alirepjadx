package p557rj;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.aliexpress.aer.kernel.design.loyalty.LoyaltyBadgeView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p365kj.AbstractC17782f;
import p365kj.AbstractC17783g;

/* renamed from: rj.n */
/* loaded from: classes4.dex */
public final class C20838n implements InterfaceC17429a {

    /* renamed from: a */
    public final View f61669a;

    /* renamed from: b */
    public final TextView f61670b;

    /* renamed from: c */
    public final RemoteImageView f61671c;

    /* renamed from: d */
    public final RemoteImageView f61672d;

    /* renamed from: e */
    public final FrameLayout f61673e;

    /* renamed from: f */
    public final ImageView f61674f;

    /* renamed from: g */
    public final LoyaltyBadgeView f61675g;

    public C20838n(View view, TextView textView, RemoteImageView remoteImageView, RemoteImageView remoteImageView2, FrameLayout frameLayout, ImageView imageView, LoyaltyBadgeView loyaltyBadgeView) {
        this.f61669a = view;
        this.f61670b = textView;
        this.f61671c = remoteImageView;
        this.f61672d = remoteImageView2;
        this.f61673e = frameLayout;
        this.f61674f = imageView;
        this.f61675g = loyaltyBadgeView;
    }

    /* renamed from: a */
    public static C20838n m66716a(View view) {
        int i11 = AbstractC17782f.f52893b;
        TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
        if (textView != null) {
            i11 = AbstractC17782f.f52907i;
            RemoteImageView remoteImageView = (RemoteImageView) AbstractC17430b.m56959a(view, i11);
            if (remoteImageView != null) {
                i11 = AbstractC17782f.f52918n0;
                RemoteImageView remoteImageView2 = (RemoteImageView) AbstractC17430b.m56959a(view, i11);
                if (remoteImageView2 != null) {
                    i11 = AbstractC17782f.f52920o0;
                    FrameLayout frameLayout = (FrameLayout) AbstractC17430b.m56959a(view, i11);
                    if (frameLayout != null) {
                        i11 = AbstractC17782f.f52922p0;
                        ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
                        if (imageView != null) {
                            i11 = AbstractC17782f.f52878N0;
                            LoyaltyBadgeView loyaltyBadgeView = (LoyaltyBadgeView) AbstractC17430b.m56959a(view, i11);
                            if (loyaltyBadgeView != null) {
                                return new C20838n(view, textView, remoteImageView, remoteImageView2, frameLayout, imageView, loyaltyBadgeView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: b */
    public static C20838n m66717b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(AbstractC17783g.f52973z, viewGroup);
        return m66716a(viewGroup);
    }

    @Override // p321j4.InterfaceC17429a
    public View getRoot() {
        return this.f61669a;
    }
}
