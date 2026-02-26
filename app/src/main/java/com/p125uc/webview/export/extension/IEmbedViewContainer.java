package com.p125uc.webview.export.extension;

import android.view.Surface;
import android.webkit.ValueCallback;
import com.p125uc.webview.export.annotations.Interface;

@Interface
/* loaded from: classes5.dex */
public interface IEmbedViewContainer {

    @Interface
    /* loaded from: classes.dex */
    public interface OnParamChangedListener {
        void onParamChanged(String[] strArr, String[] strArr2);
    }

    @Interface
    /* loaded from: classes.dex */
    public interface OnStateChangedListener {
        void onAttachedToWebView();

        void onDestroy();

        void onDetachedFromWebView();
    }

    @Interface
    /* loaded from: classes.dex */
    public interface OnVisibilityChangedListener {
        void onVisibilityChanged(int i11);
    }

    @Interface
    public interface SurfaceListener {
        void onSurfaceAvailable(Surface surface, int i11, int i12, ValueCallback<Integer> valueCallback);

        boolean onSurfaceDestroyed(Surface surface);

        void onSurfaceSizeChanged(Surface surface, int i11, int i12);
    }

    void changeViewSize(int i11, int i12);

    void notifyEnterFullScreen();

    void notifyExitFullScreen();

    void sendViewData(String str);

    void setOnParamChangedListener(OnParamChangedListener onParamChangedListener);

    void setOnStateChangedListener(OnStateChangedListener onStateChangedListener);

    void setOnVisibilityChangedListener(OnVisibilityChangedListener onVisibilityChangedListener);

    void setPosterUrl(String str);

    void setSurfaceListener(SurfaceListener surfaceListener);
}
