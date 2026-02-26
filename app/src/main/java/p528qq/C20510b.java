package p528qq;

import android.R;
import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: qq.b */
/* loaded from: classes4.dex */
public final class C20510b {

    /* renamed from: a */
    public final Activity f60298a;

    /* renamed from: b */
    public final ViewTreeObserver.OnGlobalLayoutListener f60299b;

    /* renamed from: c */
    public final Rect f60300c;

    /* renamed from: d */
    public int f60301d;

    public C20510b(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f60298a = activity;
        this.f60299b = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: qq.a
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                C20510b.m65553g(this.f60297a);
            }
        };
        this.f60300c = new Rect();
    }

    /* renamed from: g */
    public static final void m65553g(C20510b c20510b) {
        c20510b.m65559h();
    }

    /* renamed from: b */
    public final void m65554b() {
        if (m65558f().isAlive()) {
            m65558f().addOnGlobalLayoutListener(this.f60299b);
        }
    }

    /* renamed from: c */
    public final ViewGroup m65555c() {
        View viewFindViewById = this.f60298a.findViewById(R.id.content);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewFindViewById;
    }

    /* renamed from: d */
    public final View m65556d() {
        return m65555c().getChildAt(0);
    }

    /* renamed from: e */
    public final FrameLayout.LayoutParams m65557e() {
        ViewGroup.LayoutParams layoutParams = m65556d().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        return (FrameLayout.LayoutParams) layoutParams;
    }

    /* renamed from: f */
    public final ViewTreeObserver m65558f() {
        return m65556d().getViewTreeObserver();
    }

    /* renamed from: h */
    public final void m65559h() {
        m65555c().getWindowVisibleDisplayFrame(this.f60300c);
        int iHeight = this.f60300c.height();
        if (iHeight != this.f60301d) {
            m65557e().height = iHeight;
            View viewM65556d = m65556d();
            Rect rect = this.f60300c;
            viewM65556d.layout(rect.left, rect.top, rect.right, rect.bottom);
            m65556d().requestLayout();
            this.f60301d = iHeight;
        }
    }

    /* renamed from: i */
    public final void m65560i() {
        if (m65558f().isAlive()) {
            m65558f().removeOnGlobalLayoutListener(this.f60299b);
        }
    }
}
