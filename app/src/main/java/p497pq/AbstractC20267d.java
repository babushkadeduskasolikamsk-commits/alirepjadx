package p497pq;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import com.p125uc.webview.export.WebChromeClient;
import p510q7.AbstractC20392d;
import p510q7.InterfaceC20390b;

/* renamed from: pq.d */
/* loaded from: classes4.dex */
public abstract class AbstractC20267d extends AbstractC20392d {

    /* renamed from: i */
    public Activity f59626i;

    /* renamed from: j */
    public View f59627j;

    /* renamed from: k */
    public WebChromeClient.CustomViewCallback f59628k;

    /* renamed from: l */
    public int f59629l;

    /* renamed from: m */
    public int f59630m;

    public AbstractC20267d(InterfaceC20390b interfaceC20390b, Activity activity) {
        super(interfaceC20390b);
        this.f59626i = activity;
    }

    /* renamed from: c */
    public final /* synthetic */ void m64872c(int i11) {
        m64873d();
    }

    /* renamed from: d */
    public final void m64873d() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f59627j.getLayoutParams();
        layoutParams.bottomMargin = 0;
        layoutParams.topMargin = 0;
        layoutParams.leftMargin = 0;
        layoutParams.rightMargin = 0;
        layoutParams.height = -1;
        layoutParams.width = -1;
        this.f59627j.setLayoutParams(layoutParams);
        this.f59626i.getWindow().getDecorView().setSystemUiVisibility(3846);
    }

    @Override // com.p125uc.webview.export.WebChromeClient
    public void onHideCustomView() {
        Activity activity = this.f59626i;
        if (activity == null) {
            super.onHideCustomView();
            return;
        }
        ((FrameLayout) activity.getWindow().getDecorView()).removeView(this.f59627j);
        this.f59627j = null;
        this.f59626i.getWindow().getDecorView().setSystemUiVisibility(this.f59630m);
        this.f59626i.setRequestedOrientation(this.f59629l);
        this.f59628k.onCustomViewHidden();
        this.f59628k = null;
        this.f59626i.setRequestedOrientation(2);
    }

    @Override // com.p125uc.webview.export.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        if (view == null && this.f59626i == null) {
            super.onShowCustomView(view, customViewCallback);
            return;
        }
        this.f59627j = view;
        this.f59630m = this.f59626i.getWindow().getDecorView().getSystemUiVisibility();
        this.f59629l = this.f59626i.getRequestedOrientation();
        this.f59628k = customViewCallback;
        ((FrameLayout) this.f59626i.getWindow().getDecorView()).addView(this.f59627j, new FrameLayout.LayoutParams(-1, -1));
        this.f59626i.getWindow().getDecorView().setSystemUiVisibility(3846);
        this.f59626i.setRequestedOrientation(2);
        this.f59627j.setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: pq.c
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public final void onSystemUiVisibilityChange(int i11) {
                this.f59625a.m64872c(i11);
            }
        });
    }
}
