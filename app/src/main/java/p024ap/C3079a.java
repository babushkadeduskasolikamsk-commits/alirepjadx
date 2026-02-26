package p024ap;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.aliexpress.app.AbstractC7770l;
import com.aliexpress.app.AbstractC7771m;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;

/* renamed from: ap.a */
/* loaded from: classes4.dex */
public final class C3079a implements InterfaceC17429a {

    /* renamed from: a */
    public final FrameLayout f11227a;

    /* renamed from: b */
    public final TextView f11228b;

    public C3079a(FrameLayout frameLayout, TextView textView) {
        this.f11227a = frameLayout;
        this.f11228b = textView;
    }

    /* renamed from: a */
    public static C3079a m14443a(View view) {
        int i11 = AbstractC7770l.f23854a;
        TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
        if (textView != null) {
            return new C3079a((FrameLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C3079a m14444c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC7771m.f23860a, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m14443a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f11227a;
    }
}
