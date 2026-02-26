package p024ap;

import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentContainerView;
import com.aliexpress.app.AbstractC7770l;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;

/* renamed from: ap.b */
/* loaded from: classes4.dex */
public final class C3080b implements InterfaceC17429a {

    /* renamed from: a */
    public final CoordinatorLayout f11229a;

    /* renamed from: b */
    public final View f11230b;

    /* renamed from: c */
    public final FrameLayout f11231c;

    /* renamed from: d */
    public final ConstraintLayout f11232d;

    /* renamed from: e */
    public final BottomNavigationView f11233e;

    /* renamed from: f */
    public final FragmentContainerView f11234f;

    public C3080b(CoordinatorLayout coordinatorLayout, View view, FrameLayout frameLayout, ConstraintLayout constraintLayout, BottomNavigationView bottomNavigationView, FragmentContainerView fragmentContainerView) {
        this.f11229a = coordinatorLayout;
        this.f11230b = view;
        this.f11231c = frameLayout;
        this.f11232d = constraintLayout;
        this.f11233e = bottomNavigationView;
        this.f11234f = fragmentContainerView;
    }

    /* renamed from: a */
    public static C3080b m14446a(View view) {
        int i11 = AbstractC7770l.f23855b;
        View viewM56959a = AbstractC17430b.m56959a(view, i11);
        if (viewM56959a != null) {
            i11 = AbstractC7770l.f23856c;
            FrameLayout frameLayout = (FrameLayout) AbstractC17430b.m56959a(view, i11);
            if (frameLayout != null) {
                i11 = AbstractC7770l.f23857d;
                ConstraintLayout constraintLayout = (ConstraintLayout) AbstractC17430b.m56959a(view, i11);
                if (constraintLayout != null) {
                    i11 = AbstractC7770l.f23858e;
                    BottomNavigationView bottomNavigationView = (BottomNavigationView) AbstractC17430b.m56959a(view, i11);
                    if (bottomNavigationView != null) {
                        i11 = AbstractC7770l.f23859f;
                        FragmentContainerView fragmentContainerView = (FragmentContainerView) AbstractC17430b.m56959a(view, i11);
                        if (fragmentContainerView != null) {
                            return new C3080b((CoordinatorLayout) view, viewM56959a, frameLayout, constraintLayout, bottomNavigationView, fragmentContainerView);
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
        return this.f11229a;
    }
}
