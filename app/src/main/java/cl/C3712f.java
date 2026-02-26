package cl;

import android.R;
import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: cl.f */
/* loaded from: classes4.dex */
public final class C3712f {

    /* renamed from: a */
    public final Function1 f12641a;

    /* renamed from: b */
    public a f12642b;

    /* renamed from: cl.f$a */
    public static final class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: c */
        public static final C23532a f12643c = new C23532a(null);

        /* renamed from: a */
        public final Activity f12644a;

        /* renamed from: b */
        public final Function1 f12645b;

        /* renamed from: cl.f$a$a, reason: collision with other inner class name */
        public static final class C23532a {
            public /* synthetic */ C23532a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final View m16029a(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                View childAt = m16030b(activity).getChildAt(0);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                return childAt;
            }

            /* renamed from: b */
            public final ViewGroup m16030b(Activity activity) {
                View viewFindViewById = activity.findViewById(R.id.content);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                return (ViewGroup) viewFindViewById;
            }

            /* renamed from: c */
            public final boolean m16031c(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Rect rect = new Rect();
                View viewM16029a = m16029a(activity);
                viewM16029a.getWindowVisibleDisplayFrame(rect);
                int[] iArr = new int[2];
                m16030b(activity).getLocationOnScreen(iArr);
                int height = viewM16029a.getRootView().getHeight();
                return ((double) ((height - rect.height()) - iArr[1])) > ((double) height) * 0.15d;
            }

            public C23532a() {
            }
        }

        public a(Activity activity, Function1 onKeyBoardListener) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(onKeyBoardListener, "onKeyBoardListener");
            this.f12644a = activity;
            this.f12645b = onKeyBoardListener;
        }

        /* renamed from: a */
        public final Activity m16028a() {
            return this.f12644a;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.f12645b.invoke(Boolean.valueOf(f12643c.m16031c(this.f12644a)));
        }
    }

    public C3712f(Function1 onKeyBoardListener) {
        Intrinsics.checkNotNullParameter(onKeyBoardListener, "onKeyBoardListener");
        this.f12641a = onKeyBoardListener;
    }

    /* renamed from: a */
    public final void m16025a(Activity activity, View rootView) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        if (this.f12642b != null) {
            m16027c();
        }
        this.f12642b = new a(activity, this.f12641a);
        a.f12643c.m16029a(activity).getViewTreeObserver().addOnGlobalLayoutListener(this.f12642b);
    }

    /* renamed from: b */
    public final void m16026b(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FragmentActivity fragmentActivityM9576d2 = fragment.m9576d2();
        View viewM9549S2 = fragment.m9549S2();
        if (fragmentActivityM9576d2 == null || viewM9549S2 == null) {
            return;
        }
        m16025a(fragmentActivityM9576d2, viewM9549S2);
    }

    /* renamed from: c */
    public final void m16027c() {
        ViewTreeObserver viewTreeObserver;
        a aVar = this.f12642b;
        if (aVar == null || (viewTreeObserver = a.f12643c.m16029a(aVar.m16028a()).getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.removeOnGlobalLayoutListener(aVar);
    }
}
