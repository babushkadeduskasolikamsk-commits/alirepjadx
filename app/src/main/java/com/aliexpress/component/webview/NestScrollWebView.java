package com.aliexpress.component.webview;

import android.R;
import android.content.Context;
import android.taobao.windvane.webview.WVWebView;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.core.view.AbstractC1694o;
import androidx.core.view.C1698q;
import androidx.core.view.InterfaceC1696p;
import java.util.Map;

/* loaded from: classes4.dex */
public class NestScrollWebView extends WVWebView implements InterfaceC1696p {

    /* renamed from: D */
    public int f24364D;

    /* renamed from: E */
    public final int[] f24365E;

    /* renamed from: F */
    public final int[] f24366F;

    /* renamed from: G */
    public int f24367G;

    /* renamed from: H */
    public C1698q f24368H;

    /* renamed from: com.aliexpress.component.webview.NestScrollWebView$a */
    public interface InterfaceC7913a {
    }

    public NestScrollWebView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.webViewStyle);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f11, float f12, boolean z11) {
        return this.f24368H.m7678a(f11, f12, z11);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f11, float f12) {
        return this.f24368H.m7679b(f11, f12);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i11, int i12, int[] iArr, int[] iArr2) {
        return this.f24368H.m7680c(i11, i12, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i11, int i12, int i13, int i14, int[] iArr) {
        return this.f24368H.m7683f(i11, i12, i13, i14, iArr);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.f24368H.m7687j();
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f24368H.m7689l();
    }

    @Override // android.taobao.windvane.webview.WVWebView, android.webkit.WebView, p317j0.InterfaceC17370c
    public void loadUrl(String str) {
        super.loadUrl(str);
    }

    @Override // android.taobao.windvane.webview.WVWebView, android.webkit.WebView, android.view.View
    public void onScrollChanged(int i11, int i12, int i13, int i14) {
        super.onScrollChanged(i11, i12, i13, i14);
    }

    @Override // android.taobao.windvane.webview.WVWebView, android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int iM7671c = AbstractC1694o.m7671c(motionEventObtain);
        if (iM7671c == 0) {
            this.f24367G = 0;
        }
        int y11 = (int) motionEventObtain.getY();
        motionEventObtain.offsetLocation(0.0f, this.f24367G);
        if (iM7671c == 0) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEventObtain);
            this.f24364D = y11;
            startNestedScroll(2);
            return zOnTouchEvent;
        }
        if (iM7671c != 1) {
            if (iM7671c == 2) {
                int i11 = this.f24364D - y11;
                if (dispatchNestedPreScroll(0, i11, this.f24366F, this.f24365E)) {
                    i11 -= this.f24366F[1];
                    int i12 = this.f24365E[1];
                    this.f24364D = y11 - i12;
                    motionEventObtain.offsetLocation(0.0f, i12);
                    this.f24367G += this.f24365E[1];
                }
                int scrollY = getScrollY();
                int iMax = Math.max(0, scrollY + i11) - scrollY;
                if (dispatchNestedScroll(0, iMax, 0, i11 - iMax, this.f24365E)) {
                    int i13 = this.f24364D;
                    int i14 = this.f24365E[1];
                    this.f24364D = i13 - i14;
                    motionEventObtain.offsetLocation(0.0f, i14);
                    this.f24367G += this.f24365E[1];
                }
                boolean zOnTouchEvent2 = super.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
                return zOnTouchEvent2;
            }
            if (iM7671c != 3) {
                return false;
            }
        }
        boolean zOnTouchEvent3 = super.onTouchEvent(motionEventObtain);
        stopNestedScroll();
        return zOnTouchEvent3;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z11) {
        this.f24368H.m7690m(z11);
    }

    public void setOnScrollListener(InterfaceC7913a interfaceC7913a) {
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i11) {
        return this.f24368H.m7692o(i11);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.f24368H.m7694q();
    }

    public NestScrollWebView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f24365E = new int[2];
        this.f24366F = new int[2];
        this.f24368H = new C1698q(this);
        setNestedScrollingEnabled(true);
    }

    @Override // android.taobao.windvane.webview.WVWebView, android.webkit.WebView
    public void loadUrl(String str, Map map) {
        super.loadUrl(str, map);
    }
}
