package p680vm;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p651um.AbstractC22266d;

/* renamed from: vm.k */
/* loaded from: classes4.dex */
public final class C22555k implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f67088a;

    /* renamed from: b */
    public final RemoteImageView f67089b;

    /* renamed from: c */
    public final AppCompatTextView f67090c;

    /* renamed from: d */
    public final AppCompatTextView f67091d;

    public C22555k(ConstraintLayout constraintLayout, RemoteImageView remoteImageView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        this.f67088a = constraintLayout;
        this.f67089b = remoteImageView;
        this.f67090c = appCompatTextView;
        this.f67091d = appCompatTextView2;
    }

    /* renamed from: a */
    public static C22555k m71910a(View view) {
        int i11 = AbstractC22266d.f66022A;
        RemoteImageView remoteImageView = (RemoteImageView) AbstractC17430b.m56959a(view, i11);
        if (remoteImageView != null) {
            i11 = AbstractC22266d.f66065i0;
            AppCompatTextView appCompatTextView = (AppCompatTextView) AbstractC17430b.m56959a(view, i11);
            if (appCompatTextView != null) {
                i11 = AbstractC22266d.f66071l0;
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) AbstractC17430b.m56959a(view, i11);
                if (appCompatTextView2 != null) {
                    return new C22555k((ConstraintLayout) view, remoteImageView, appCompatTextView, appCompatTextView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f67088a;
    }
}
