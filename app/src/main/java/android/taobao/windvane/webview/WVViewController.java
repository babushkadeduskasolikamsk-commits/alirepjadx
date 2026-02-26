package android.taobao.windvane.webview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.taobao.windvane.jsbridge.WVJsBridge;
import android.taobao.windvane.view.AbstractNaviBar;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import p284i0.C15234b;

@Deprecated
/* loaded from: classes3.dex */
public class WVViewController extends LinearLayout {

    /* renamed from: a */
    public WVWebView f1078a;

    /* renamed from: b */
    public Context f1079b;

    /* renamed from: c */
    public boolean f1080c;

    @SuppressLint({"NewApi"})
    public WVViewController(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f1080c = false;
        this.f1079b = context;
    }

    /* renamed from: a */
    public void m1104a() {
        if (this.f1080c) {
            removeAllViews();
            this.f1078a.destroy();
            this.f1078a = null;
        }
        this.f1079b = null;
    }

    /* renamed from: b */
    public void m1105b(ParamsParcelable paramsParcelable) {
        if (this.f1080c) {
            return;
        }
        m1106c(paramsParcelable);
    }

    /* renamed from: c */
    public final void m1106c(ParamsParcelable paramsParcelable) {
        setOrientation(1);
        if (paramsParcelable == null) {
            paramsParcelable = new ParamsParcelable();
        }
        RelativeLayout relativeLayout = new RelativeLayout(this.f1079b);
        WVWebView wVWebView = new WVWebView(this.f1079b);
        this.f1078a = wVWebView;
        relativeLayout.addView(wVWebView, new RelativeLayout.LayoutParams(-1, -1));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        relativeLayout.setLayoutParams(layoutParams);
        addView(relativeLayout);
        m1107d(paramsParcelable);
        this.f1080c = true;
    }

    /* renamed from: d */
    public void m1107d(ParamsParcelable paramsParcelable) {
        if (paramsParcelable.m1100b()) {
            C15234b c15234b = new C15234b(this.f1079b, this.f1078a);
            addView(c15234b);
            this.f1078a.getWvUIModel().m56561i(c15234b);
        }
        if (paramsParcelable.m1101c()) {
            this.f1078a.getWvUIModel().m56553a();
        }
        if (paramsParcelable.m1099a()) {
            return;
        }
        WVJsBridge.getInstance().setEnabled(false);
    }

    public WVWebView getWebview() {
        if (!this.f1080c) {
            m1106c(null);
        }
        return this.f1078a;
    }

    public void setErrorView(View view) {
        if (!this.f1080c) {
            m1106c(null);
        }
        this.f1078a.getWvUIModel().m56559g(view);
    }

    public void setLoadingView(View view) {
        if (!this.f1080c) {
            m1106c(null);
        }
        this.f1078a.getWvUIModel().m56560h(view);
    }

    public void setNaviBar(AbstractNaviBar abstractNaviBar) {
        if (!this.f1080c) {
            m1106c(null);
        }
        addView(abstractNaviBar);
        this.f1078a.getWvUIModel().m56561i(abstractNaviBar);
    }

    public WVViewController(Context context) {
        super(context);
        this.f1080c = false;
        this.f1079b = context;
    }
}
