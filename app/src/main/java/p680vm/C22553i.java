package p680vm;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p651um.AbstractC22266d;

/* renamed from: vm.i */
/* loaded from: classes4.dex */
public final class C22553i implements InterfaceC17429a {

    /* renamed from: a */
    public final FrameLayout f67077a;

    /* renamed from: b */
    public final AppCompatImageView f67078b;

    /* renamed from: c */
    public final ErrorScreenView f67079c;

    /* renamed from: d */
    public final FrameLayout f67080d;

    /* renamed from: e */
    public final CircularProgressView f67081e;

    public C22553i(FrameLayout frameLayout, AppCompatImageView appCompatImageView, ErrorScreenView errorScreenView, FrameLayout frameLayout2, CircularProgressView circularProgressView) {
        this.f67077a = frameLayout;
        this.f67078b = appCompatImageView;
        this.f67079c = errorScreenView;
        this.f67080d = frameLayout2;
        this.f67081e = circularProgressView;
    }

    /* renamed from: a */
    public static C22553i m71906a(View view) {
        int i11 = AbstractC22266d.f66062h;
        AppCompatImageView appCompatImageView = (AppCompatImageView) AbstractC17430b.m56959a(view, i11);
        if (appCompatImageView != null) {
            i11 = AbstractC22266d.f66082w;
            ErrorScreenView errorScreenView = (ErrorScreenView) AbstractC17430b.m56959a(view, i11);
            if (errorScreenView != null) {
                FrameLayout frameLayout = (FrameLayout) view;
                i11 = AbstractC22266d.f66037P;
                CircularProgressView circularProgressView = (CircularProgressView) AbstractC17430b.m56959a(view, i11);
                if (circularProgressView != null) {
                    return new C22553i(frameLayout, appCompatImageView, errorScreenView, frameLayout, circularProgressView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f67077a;
    }
}
