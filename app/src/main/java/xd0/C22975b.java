package xd0;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import fusion.p228ds.atom.laimonFresh.LFButtonView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import wd0.AbstractC22735c;

/* renamed from: xd0.b */
/* loaded from: classes6.dex */
public final class C22975b implements InterfaceC17429a {

    /* renamed from: a */
    public final LFButtonView f68223a;

    /* renamed from: b */
    public final AppCompatTextView f68224b;

    /* renamed from: c */
    public final AppCompatTextView f68225c;

    /* renamed from: d */
    public final ConstraintLayout f68226d;

    /* renamed from: e */
    public final TextView f68227e;

    /* renamed from: f */
    public final ImageView f68228f;

    /* renamed from: g */
    public final ImageView f68229g;

    /* renamed from: h */
    public final ImageView f68230h;

    /* renamed from: i */
    public final LFButtonView f68231i;

    /* renamed from: j */
    public final TextView f68232j;

    /* renamed from: k */
    public final LinearLayoutCompat f68233k;

    public C22975b(LFButtonView lFButtonView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, ConstraintLayout constraintLayout, TextView textView, ImageView imageView, ImageView imageView2, ImageView imageView3, LFButtonView lFButtonView2, TextView textView2, LinearLayoutCompat linearLayoutCompat) {
        this.f68223a = lFButtonView;
        this.f68224b = appCompatTextView;
        this.f68225c = appCompatTextView2;
        this.f68226d = constraintLayout;
        this.f68227e = textView;
        this.f68228f = imageView;
        this.f68229g = imageView2;
        this.f68230h = imageView3;
        this.f68231i = lFButtonView2;
        this.f68232j = textView2;
        this.f68233k = linearLayoutCompat;
    }

    /* renamed from: a */
    public static C22975b m72824a(View view) {
        int i11 = AbstractC22735c.f67542c;
        AppCompatTextView appCompatTextView = (AppCompatTextView) AbstractC17430b.m56959a(view, i11);
        if (appCompatTextView != null) {
            i11 = AbstractC22735c.f67541b;
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) AbstractC17430b.m56959a(view, i11);
            if (appCompatTextView2 != null) {
                i11 = AbstractC22735c.f67544e;
                ConstraintLayout constraintLayout = (ConstraintLayout) AbstractC17430b.m56959a(view, i11);
                if (constraintLayout != null) {
                    i11 = AbstractC22735c.f67546g;
                    TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                    if (textView != null) {
                        i11 = AbstractC22735c.f67549j;
                        ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
                        if (imageView != null) {
                            i11 = AbstractC22735c.f67550k;
                            ImageView imageView2 = (ImageView) AbstractC17430b.m56959a(view, i11);
                            if (imageView2 != null) {
                                i11 = AbstractC22735c.f67552m;
                                ImageView imageView3 = (ImageView) AbstractC17430b.m56959a(view, i11);
                                if (imageView3 != null) {
                                    LFButtonView lFButtonView = (LFButtonView) view;
                                    i11 = AbstractC22735c.f67553n;
                                    TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                                    if (textView2 != null) {
                                        i11 = AbstractC22735c.f67554o;
                                        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) AbstractC17430b.m56959a(view, i11);
                                        if (linearLayoutCompat != null) {
                                            return new C22975b(lFButtonView, appCompatTextView, appCompatTextView2, constraintLayout, textView, imageView, imageView2, imageView3, lFButtonView, textView2, linearLayoutCompat);
                                        }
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
    public LFButtonView getRoot() {
        return this.f68223a;
    }
}
