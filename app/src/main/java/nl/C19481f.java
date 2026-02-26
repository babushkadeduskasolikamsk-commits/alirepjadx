package nl;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.aliexpress.aer.module.reviews.gallery.p080ui.SwipeBackLayout;
import ml.AbstractC19190b;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;

/* renamed from: nl.f */
/* loaded from: classes4.dex */
public final class C19481f implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f57119a;

    /* renamed from: b */
    public final Group f57120b;

    /* renamed from: c */
    public final ImageView f57121c;

    /* renamed from: d */
    public final View f57122d;

    /* renamed from: e */
    public final C19480e f57123e;

    /* renamed from: f */
    public final ViewPager2 f57124f;

    /* renamed from: g */
    public final SwipeBackLayout f57125g;

    /* renamed from: h */
    public final RecyclerView f57126h;

    /* renamed from: i */
    public final View f57127i;

    public C19481f(ConstraintLayout constraintLayout, Group group, ImageView imageView, View view, C19480e c19480e, ViewPager2 viewPager2, SwipeBackLayout swipeBackLayout, RecyclerView recyclerView, View view2) {
        this.f57119a = constraintLayout;
        this.f57120b = group;
        this.f57121c = imageView;
        this.f57122d = view;
        this.f57123e = c19480e;
        this.f57124f = viewPager2;
        this.f57125g = swipeBackLayout;
        this.f57126h = recyclerView;
        this.f57127i = view2;
    }

    /* renamed from: a */
    public static C19481f m62429a(View view) {
        View viewM56959a;
        View viewM56959a2;
        View viewM56959a3;
        int i11 = AbstractC19190b.f55945e;
        Group group = (Group) AbstractC17430b.m56959a(view, i11);
        if (group != null) {
            i11 = AbstractC19190b.f55946f;
            ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
            if (imageView != null && (viewM56959a = AbstractC17430b.m56959a(view, (i11 = AbstractC19190b.f55947g))) != null && (viewM56959a2 = AbstractC17430b.m56959a(view, (i11 = AbstractC19190b.f55952l))) != null) {
                C19480e c19480eM62427a = C19480e.m62427a(viewM56959a2);
                i11 = AbstractC19190b.f55953m;
                ViewPager2 viewPager2 = (ViewPager2) AbstractC17430b.m56959a(view, i11);
                if (viewPager2 != null) {
                    i11 = AbstractC19190b.f55934A;
                    SwipeBackLayout swipeBackLayout = (SwipeBackLayout) AbstractC17430b.m56959a(view, i11);
                    if (swipeBackLayout != null) {
                        i11 = AbstractC19190b.f55937D;
                        RecyclerView recyclerView = (RecyclerView) AbstractC17430b.m56959a(view, i11);
                        if (recyclerView != null && (viewM56959a3 = AbstractC17430b.m56959a(view, (i11 = AbstractC19190b.f55938E))) != null) {
                            return new C19481f((ConstraintLayout) view, group, imageView, viewM56959a, c19480eM62427a, viewPager2, swipeBackLayout, recyclerView, viewM56959a3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f57119a;
    }
}
