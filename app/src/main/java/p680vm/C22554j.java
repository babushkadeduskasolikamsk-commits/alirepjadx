package p680vm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p651um.AbstractC22266d;
import p651um.AbstractC22267e;

/* renamed from: vm.j */
/* loaded from: classes4.dex */
public final class C22554j implements InterfaceC17429a {

    /* renamed from: a */
    public final View f67082a;

    /* renamed from: b */
    public final View f67083b;

    /* renamed from: c */
    public final RemoteImageView f67084c;

    /* renamed from: d */
    public final AppCompatImageView f67085d;

    /* renamed from: e */
    public final AppCompatImageView f67086e;

    /* renamed from: f */
    public final CircularProgressView f67087f;

    public C22554j(View view, View view2, RemoteImageView remoteImageView, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, CircularProgressView circularProgressView) {
        this.f67082a = view;
        this.f67083b = view2;
        this.f67084c = remoteImageView;
        this.f67085d = appCompatImageView;
        this.f67086e = appCompatImageView2;
        this.f67087f = circularProgressView;
    }

    /* renamed from: a */
    public static C22554j m71908a(View view) {
        int i11 = AbstractC22266d.f66029H;
        View viewM56959a = AbstractC17430b.m56959a(view, i11);
        if (viewM56959a != null) {
            i11 = AbstractC22266d.f66031J;
            RemoteImageView remoteImageView = (RemoteImageView) AbstractC17430b.m56959a(view, i11);
            if (remoteImageView != null) {
                i11 = AbstractC22266d.f66046Y;
                AppCompatImageView appCompatImageView = (AppCompatImageView) AbstractC17430b.m56959a(view, i11);
                if (appCompatImageView != null) {
                    i11 = AbstractC22266d.f66047Z;
                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) AbstractC17430b.m56959a(view, i11);
                    if (appCompatImageView2 != null) {
                        i11 = AbstractC22266d.f66049a0;
                        CircularProgressView circularProgressView = (CircularProgressView) AbstractC17430b.m56959a(view, i11);
                        if (circularProgressView != null) {
                            return new C22554j(view, viewM56959a, remoteImageView, appCompatImageView, appCompatImageView2, circularProgressView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: b */
    public static C22554j m71909b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(AbstractC22267e.f66097l, viewGroup);
        return m71908a(viewGroup);
    }

    @Override // p321j4.InterfaceC17429a
    public View getRoot() {
        return this.f67082a;
    }
}
