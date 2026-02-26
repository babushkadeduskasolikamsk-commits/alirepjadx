package u60;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.core.content.res.AbstractC1576a;
import androidx.recyclerview.widget.RecyclerView;
import androidx.transition.AbstractC2835e;
import androidx.transition.C2831a;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: u60.d */
/* loaded from: classes4.dex */
public abstract class AbstractC22049d {

    /* renamed from: a */
    public static final RecyclerView.InterfaceC2574p f65539a = new a();

    /* renamed from: a */
    public static final void m70293a(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
    }

    /* renamed from: b */
    public static final int m70294b(View view, int i11) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return AbstractC1576a.m7002d(view.getResources(), i11, view.getContext().getTheme());
    }

    /* renamed from: c */
    public static final Drawable m70295c(Context context, int i11) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return AbstractC1576a.m7004f(context.getResources(), i11, context.getTheme());
    }

    /* renamed from: d */
    public static final Drawable m70296d(View view, int i11) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return AbstractC1576a.m7004f(view.getResources(), i11, view.getContext().getTheme());
    }

    /* renamed from: e */
    public static final float m70297e(Context context, int i11) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return context.getResources().getDimension(i11);
    }

    /* renamed from: f */
    public static final int m70298f(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "<this>");
        return resources.getConfiguration().uiMode & 48;
    }

    /* renamed from: g */
    public static final void m70299g(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(8);
    }

    /* renamed from: h */
    public static final boolean m70300h(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "<this>");
        return m70298f(resources) == 32;
    }

    /* renamed from: i */
    public static final void m70301i(ViewGroup viewGroup, Long l11) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        C2831a c2831a = new C2831a();
        if (l11 != null) {
            c2831a.mo13297Y(l11.longValue());
        }
        AbstractC2835e.m13362b(viewGroup, c2831a);
    }

    /* renamed from: j */
    public static final void m70302j(TextView textView, int i11, int i12, int i13, int i14) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setCompoundDrawablesWithIntrinsicBounds(i11, i12, i13, i14);
    }

    /* renamed from: k */
    public static /* synthetic */ void m70303k(TextView textView, int i11, int i12, int i13, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i11 = 0;
        }
        if ((i15 & 2) != 0) {
            i12 = 0;
        }
        if ((i15 & 4) != 0) {
            i13 = 0;
        }
        if ((i15 & 8) != 0) {
            i14 = 0;
        }
        m70302j(textView, i11, i12, i13, i14);
    }

    /* renamed from: l */
    public static final void m70304l(View view, boolean z11) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setClickable(!z11);
        view.setEnabled(!z11);
        if (view instanceof EditText) {
            return;
        }
        view.setAlpha(z11 ? 0.4f : 1.0f);
    }

    /* renamed from: m */
    public static final void m70305m(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(0);
    }

    /* renamed from: u60.d$a */
    public static final class a implements RecyclerView.InterfaceC2574p {
        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC2574p
        /* renamed from: a */
        public void mo11992a(RecyclerView rv2, MotionEvent e11) {
            Intrinsics.checkNotNullParameter(rv2, "rv");
            Intrinsics.checkNotNullParameter(e11, "e");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC2574p
        /* renamed from: b */
        public boolean mo11993b(RecyclerView rv2, MotionEvent e11) {
            Intrinsics.checkNotNullParameter(rv2, "rv");
            Intrinsics.checkNotNullParameter(e11, "e");
            return true;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC2574p
        /* renamed from: c */
        public void mo11994c(boolean z11) {
        }
    }
}
