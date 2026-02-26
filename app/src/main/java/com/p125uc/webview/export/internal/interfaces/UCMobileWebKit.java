package com.p125uc.webview.export.internal.interfaces;

import android.location.LocationListener;
import android.webkit.ValueCallback;
import com.p125uc.webview.export.WebResourceResponse;
import com.p125uc.webview.export.annotations.Interface;
import com.p125uc.webview.export.extension.ILocationManager;
import com.p125uc.webview.export.media.MediaPlayerFactory;
import java.util.HashMap;

@Interface
/* loaded from: classes5.dex */
public interface UCMobileWebKit extends InvokeObject {
    public static final int CORE_EVENT_SETWEBCONTENTS_DEBUGGING = 100;
    public static final int CORE_EVENT_START_TCP_DEVTOOLS = 101;

    @Interface
    public interface ReceiveDispatchResponseListener {
        void respond(HashMap<String, String> map);
    }

    void fontDownloadFinished();

    String getCoreBuildSeq();

    String getCoreVersion();

    IWebResourceInternal getWebResources();

    Object notifyCoreEvent(int i11, Object obj);

    Object notifyCoreEvent(int i11, Object obj, ValueCallback<Object> valueCallback);

    void onDestroy();

    void onLowMemory();

    void onOrientationChanged();

    void onPause();

    void onResume();

    void onScreenLock();

    void onScreenUnLock();

    void onTrimMemory(int i11);

    void onWindowSizeChanged();

    @Deprecated
    void preloadResource(String str, int i11, int i12, ValueCallback<WebResourceResponse> valueCallback);

    void removeUserScript(String str);

    void setCDLocationListener(LocationListener locationListener);

    void setLocationManagerUC(ILocationManager iLocationManager);

    void setMediaPlayerFactory(MediaPlayerFactory mediaPlayerFactory);

    void setNetLogger(INetLogger iNetLogger);

    void setNetworkDelegate(INetworkDelegate iNetworkDelegate);

    void setPluginServiceClassPath(String str);

    void setReceiveDispatchResponseListener(ReceiveDispatchResponseListener receiveDispatchResponseListener);

    @Deprecated
    void setSocketParam(String str, Object obj);

    void setThirdNetwork(INetwork iNetwork, INetworkDecider iNetworkDecider);

    void updateBussinessInfo(int i11, int i12, String str, Object obj);

    void updateUserScript(String str, HashMap<String, Object> map);
}
