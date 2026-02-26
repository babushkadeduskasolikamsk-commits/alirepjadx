package p680vm;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p651um.AbstractC22266d;

/* renamed from: vm.b */
/* loaded from: classes4.dex */
public final class C22546b implements InterfaceC17429a {

    /* renamed from: a */
    public final FrameLayout f67031a;

    /* renamed from: b */
    public final AppCompatImageView f67032b;

    /* renamed from: c */
    public final FrameLayout f67033c;

    /* renamed from: d */
    public final CircularProgressView f67034d;

    /* renamed from: e */
    public final ErrorScreenView f67035e;

    public C22546b(FrameLayout frameLayout, AppCompatImageView appCompatImageView, FrameLayout frameLayout2, CircularProgressView circularProgressView, ErrorScreenView errorScreenView) {
        this.f67031a = frameLayout;
        this.f67032b = appCompatImageView;
        this.f67033c = frameLayout2;
        this.f67034d = circularProgressView;
        this.f67035e = errorScreenView;
    }

    /* renamed from: a */
    public static C22546b m71891a(View view) {
        int i11 = AbstractC22266d.f66062h;
        AppCompatImageView appCompatImageView = (AppCompatImageView) AbstractC17430b.m56959a(view, i11);
        if (appCompatImageView != null) {
            FrameLayout frameLayout = (FrameLayout) view;
            i11 = AbstractC22266d.f66076q;
            CircularProgressView circularProgressView = (CircularProgressView) AbstractC17430b.m56959a(view, i11);
            if (circularProgressView != null) {
                i11 = AbstractC22266d.f66082w;
                ErrorScreenView errorScreenView = (ErrorScreenView) AbstractC17430b.m56959a(view, i11);
                if (errorScreenView != null) {
                    return new C22546b(frameLayout, appCompatImageView, frameLayout, circularProgressView, errorScreenView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f67031a;
    }
}
