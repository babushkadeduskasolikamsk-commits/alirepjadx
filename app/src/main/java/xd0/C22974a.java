package xd0;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import fusion.p228ds.atom.BadgeView;
import fusion.p228ds.atom.ButtonView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import wd0.AbstractC22735c;

/* renamed from: xd0.a */
/* loaded from: classes3.dex */
public final class C22974a implements InterfaceC17429a {

    /* renamed from: a */
    public final ButtonView f68216a;

    /* renamed from: b */
    public final BadgeView f68217b;

    /* renamed from: c */
    public final ConstraintLayout f68218c;

    /* renamed from: d */
    public final TextView f68219d;

    /* renamed from: e */
    public final ImageView f68220e;

    /* renamed from: f */
    public final ImageView f68221f;

    /* renamed from: g */
    public final TextView f68222g;

    public C22974a(ButtonView buttonView, BadgeView badgeView, ConstraintLayout constraintLayout, TextView textView, ImageView imageView, ImageView imageView2, TextView textView2) {
        this.f68216a = buttonView;
        this.f68217b = badgeView;
        this.f68218c = constraintLayout;
        this.f68219d = textView;
        this.f68220e = imageView;
        this.f68221f = imageView2;
        this.f68222g = textView2;
    }

    /* renamed from: a */
    public static C22974a m72822a(View view) {
        int i11 = AbstractC22735c.f67540a;
        BadgeView badgeView = (BadgeView) AbstractC17430b.m56959a(view, i11);
        if (badgeView != null) {
            i11 = AbstractC22735c.f67543d;
            ConstraintLayout constraintLayout = (ConstraintLayout) AbstractC17430b.m56959a(view, i11);
            if (constraintLayout != null) {
                i11 = AbstractC22735c.f67546g;
                TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                if (textView != null) {
                    i11 = AbstractC22735c.f67548i;
                    ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
                    if (imageView != null) {
                        i11 = AbstractC22735c.f67550k;
                        ImageView imageView2 = (ImageView) AbstractC17430b.m56959a(view, i11);
                        if (imageView2 != null) {
                            i11 = AbstractC22735c.f67553n;
                            TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                            if (textView2 != null) {
                                return new C22974a((ButtonView) view, badgeView, constraintLayout, textView, imageView, imageView2, textView2);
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
    public ButtonView getRoot() {
        return this.f68216a;
    }
}
