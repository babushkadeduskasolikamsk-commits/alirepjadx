package com.p125uc.webview.export;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.webkit.WebSettings;
import com.p125uc.webview.export.annotations.Api;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.utility.Log;
import com.p125uc.webview.export.internal.utility.ReflectionUtil;

@Api
/* loaded from: classes5.dex */
public abstract class WebSettings {
    public static final int COOKIE_TYPE_HYBRID = 4;
    public static final int COOKIE_TYPE_SYSTEM = 1;
    public static final int COOKIE_TYPE_UC = 2;
    public static final int COOKIE_TYPE_UC_ENCRYPT = 3;
    public static final int LOAD_CACHE_ELSE_NETWORK = 1;
    public static final int LOAD_CACHE_ONLY = 3;
    public static final int LOAD_DEFAULT = -1;

    @Deprecated
    public static final int LOAD_NORMAL = 0;
    public static final int LOAD_NO_CACHE = 2;
    public static final int MENU_ITEM_NONE = 0;
    public static final int MENU_ITEM_PROCESS_TEXT = 4;
    public static final int MENU_ITEM_SHARE = 1;
    public static final int MENU_ITEM_WEB_SEARCH = 2;
    public static final int MIXED_CONTENT_ALWAYS_ALLOW = 0;
    public static final int MIXED_CONTENT_COMPATIBILITY_MODE = 2;
    public static final int MIXED_CONTENT_NEVER_ALLOW = 1;
    public android.webkit.WebSettings mSettings = null;

    /* renamed from: a */
    private String f38811a = "";

    @Api
    public enum LayoutAlgorithm {
        NORMAL,
        SINGLE_COLUMN,
        NARROW_COLUMNS,
        TEXT_AUTOSIZING
    }

    @Api
    public enum PluginState {
        ON,
        ON_DEMAND,
        OFF
    }

    @Api
    public enum RenderPriority {
        NORMAL,
        HIGH,
        LOW
    }

    @Api
    public enum TextSize {
        SMALLEST(50),
        SMALLER(75),
        NORMAL(100),
        LARGER(150),
        LARGEST(200);

        public int value;

        TextSize(int i11) {
            this.value = i11;
        }
    }

    @Api
    public enum ZoomDensity {
        FAR(150),
        MEDIUM(100),
        CLOSE(75);


        /* renamed from: a */
        int f38818a;

        ZoomDensity(int i11) {
            this.f38818a = i11;
        }

        public final int getValue() {
            return this.f38818a;
        }
    }

    public static String getDefaultUserAgent(Context context) {
        return SDKFactory.m46939d(context);
    }

    @TargetApi(11)
    public boolean getAllowContentAccess() {
        return this.mSettings.getAllowContentAccess();
    }

    public boolean getAllowFileAccess() {
        return this.mSettings.getAllowFileAccess();
    }

    public boolean getAllowFileAccessFromFileURLs() {
        Boolean bool = (Boolean) ReflectionUtil.invokeNoThrow(this.mSettings, "getAllowFileAccessFromFileURLs");
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public boolean getAllowUniversalAccessFromFileURLs() {
        Boolean bool = (Boolean) ReflectionUtil.invokeNoThrow(this.mSettings, "getAllowUniversalAccessFromFileURLs");
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public synchronized boolean getBlockNetworkImage() {
        return this.mSettings.getBlockNetworkImage();
    }

    public synchronized boolean getBlockNetworkLoads() {
        return this.mSettings.getBlockNetworkLoads();
    }

    public boolean getBuiltInZoomControls() {
        return this.mSettings.getBuiltInZoomControls();
    }

    public int getCacheMode() {
        return this.mSettings.getCacheMode();
    }

    public synchronized String getCursiveFontFamily() {
        return this.mSettings.getCursiveFontFamily();
    }

    public synchronized boolean getDatabaseEnabled() {
        return this.mSettings.getDatabaseEnabled();
    }

    public synchronized int getDefaultFixedFontSize() {
        return this.mSettings.getDefaultFixedFontSize();
    }

    public synchronized int getDefaultFontSize() {
        return this.mSettings.getDefaultFontSize();
    }

    public synchronized String getDefaultTextEncodingName() {
        return this.mSettings.getDefaultTextEncodingName();
    }

    @TargetApi(24)
    public int getDisabledActionModeMenuItems() {
        Integer num;
        if (Build.VERSION.SDK_INT < 24 || (num = (Integer) ReflectionUtil.invokeNoThrow(this.mSettings, "getDisabledActionModeMenuItems")) == null) {
            return 0;
        }
        return num.intValue();
    }

    @TargetApi(11)
    public boolean getDisplayZoomControls() {
        return this.mSettings.getDisplayZoomControls();
    }

    public synchronized boolean getDomStorageEnabled() {
        return this.mSettings.getDomStorageEnabled();
    }

    public synchronized String getFantasyFontFamily() {
        return this.mSettings.getFantasyFontFamily();
    }

    public synchronized String getFixedFontFamily() {
        return this.mSettings.getFixedFontFamily();
    }

    public synchronized boolean getJavaScriptCanOpenWindowsAutomatically() {
        return this.mSettings.getJavaScriptCanOpenWindowsAutomatically();
    }

    public synchronized boolean getJavaScriptEnabled() {
        return this.mSettings.getJavaScriptEnabled();
    }

    public synchronized LayoutAlgorithm getLayoutAlgorithm() {
        return LayoutAlgorithm.valueOf(this.mSettings.getLayoutAlgorithm().name());
    }

    public boolean getLoadWithOverviewMode() {
        return this.mSettings.getLoadWithOverviewMode();
    }

    public synchronized boolean getLoadsImagesAutomatically() {
        return this.mSettings.getLoadsImagesAutomatically();
    }

    public boolean getMediaPlaybackRequiresUserGesture() {
        Boolean bool = (Boolean) ReflectionUtil.invokeNoThrow(this.mSettings, "getMediaPlaybackRequiresUserGesture");
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public synchronized int getMinimumFontSize() {
        return this.mSettings.getMinimumFontSize();
    }

    public synchronized int getMinimumLogicalFontSize() {
        return this.mSettings.getMinimumLogicalFontSize();
    }

    public int getMixedContentMode() {
        Integer num = (Integer) ReflectionUtil.invokeNoThrow(this.mSettings, "getMixedContentMode");
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    @TargetApi(23)
    public boolean getOffscreenPreRaster() {
        Boolean bool;
        if (Build.VERSION.SDK_INT < 23 || (bool = (Boolean) ReflectionUtil.invokeNoThrow(this.mSettings, "getOffscreenPreRaster")) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public synchronized String getPreCacheScope() {
        return this.f38811a;
    }

    public synchronized String getSansSerifFontFamily() {
        return this.mSettings.getSansSerifFontFamily();
    }

    public boolean getSaveFormData() {
        return this.mSettings.getSaveFormData();
    }

    @Deprecated
    public boolean getSavePassword() {
        Boolean bool = (Boolean) ReflectionUtil.invokeNoThrow(this.mSettings, "getSavePassword");
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public synchronized String getSerifFontFamily() {
        return this.mSettings.getSerifFontFamily();
    }

    public synchronized String getStandardFontFamily() {
        return this.mSettings.getStandardFontFamily();
    }

    @TargetApi(14)
    public synchronized int getTextZoom() {
        return this.mSettings.getTextZoom();
    }

    @Deprecated
    public boolean getUseWebViewBackgroundForOverscrollBackground() {
        Boolean bool = (Boolean) ReflectionUtil.invokeNoThrow(this.mSettings, "getUseWebViewBackgroundForOverscrollBackground");
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public synchronized boolean getUseWideViewPort() {
        return this.mSettings.getUseWideViewPort();
    }

    public synchronized String getUserAgentString() {
        return this.mSettings.getUserAgentString();
    }

    @TargetApi(11)
    public void setAllowContentAccess(boolean z11) {
        this.mSettings.setAllowContentAccess(z11);
    }

    public void setAllowFileAccess(boolean z11) {
        this.mSettings.setAllowFileAccess(z11);
    }

    public void setAllowFileAccessFromFileURLs(boolean z11) {
        ReflectionUtil.invokeNoThrow(this.mSettings, "setAllowFileAccessFromFileURLs", new Class[]{Boolean.TYPE}, new Object[]{Boolean.valueOf(z11)});
    }

    public void setAllowUniversalAccessFromFileURLs(boolean z11) {
        ReflectionUtil.invokeNoThrow(this.mSettings, "setAllowUniversalAccessFromFileURLs", new Class[]{Boolean.TYPE}, new Object[]{Boolean.valueOf(z11)});
    }

    public synchronized void setAppCacheEnabled(boolean z11) {
        this.mSettings.setAppCacheEnabled(z11);
    }

    @Deprecated
    public synchronized void setAppCacheMaxSize(long j11) {
        Log.m47247w("WebSettings", "setAppCacheMaxSize Deprecated");
    }

    public synchronized void setAppCachePath(String str) {
        this.mSettings.setAppCachePath(str);
    }

    public synchronized void setBlockNetworkImage(boolean z11) {
        this.mSettings.setBlockNetworkImage(z11);
    }

    public synchronized void setBlockNetworkLoads(boolean z11) {
        this.mSettings.setBlockNetworkLoads(z11);
    }

    public void setBuiltInZoomControls(boolean z11) {
        this.mSettings.setBuiltInZoomControls(z11);
    }

    public void setCacheMode(int i11) {
        this.mSettings.setCacheMode(i11);
    }

    public synchronized void setCursiveFontFamily(String str) {
        this.mSettings.setCursiveFontFamily(str);
    }

    public synchronized void setDatabaseEnabled(boolean z11) {
        this.mSettings.setDatabaseEnabled(z11);
    }

    public synchronized void setDatabasePath(String str) {
        ReflectionUtil.invokeNoThrow(this.mSettings, "setDatabasePath", new Class[]{String.class}, new Object[]{str});
    }

    public synchronized void setDefaultFixedFontSize(int i11) {
        this.mSettings.setDefaultFixedFontSize(i11);
    }

    public synchronized void setDefaultFontSize(int i11) {
        this.mSettings.setDefaultFontSize(i11);
    }

    public synchronized void setDefaultTextEncodingName(String str) {
        this.mSettings.setDefaultTextEncodingName(str);
    }

    @TargetApi(24)
    public void setDisabledActionModeMenuItems(int i11) {
        if (Build.VERSION.SDK_INT >= 24) {
            ReflectionUtil.invokeNoThrow(this.mSettings, "setDisabledActionModeMenuItems", new Class[]{Integer.TYPE}, new Object[]{Integer.valueOf(i11)});
        }
    }

    @TargetApi(11)
    public void setDisplayZoomControls(boolean z11) {
        this.mSettings.setDisplayZoomControls(z11);
    }

    public synchronized void setDomStorageEnabled(boolean z11) {
        this.mSettings.setDomStorageEnabled(z11);
    }

    public synchronized void setFantasyFontFamily(String str) {
        this.mSettings.setFantasyFontFamily(str);
    }

    public synchronized void setFixedFontFamily(String str) {
        this.mSettings.setFixedFontFamily(str);
    }

    public synchronized void setGeolocationDatabasePath(String str) {
        this.mSettings.setGeolocationDatabasePath(str);
    }

    public synchronized void setGeolocationEnabled(boolean z11) {
        this.mSettings.setGeolocationEnabled(z11);
    }

    public void setHighPriWpkBid(String str) {
        ReflectionUtil.invokeNoThrow(this.mSettings, "setHighPriWpkBid", new Class[]{String.class}, new Object[]{str});
    }

    public synchronized void setJavaScriptCanOpenWindowsAutomatically(boolean z11) {
        this.mSettings.setJavaScriptCanOpenWindowsAutomatically(z11);
    }

    public synchronized void setJavaScriptEnabled(boolean z11) {
        this.mSettings.setJavaScriptEnabled(z11);
    }

    public synchronized void setLayoutAlgorithm(LayoutAlgorithm layoutAlgorithm) {
        this.mSettings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.valueOf(layoutAlgorithm.name()));
    }

    public void setLoadWithOverviewMode(boolean z11) {
        this.mSettings.setLoadWithOverviewMode(z11);
    }

    public synchronized void setLoadsImagesAutomatically(boolean z11) {
        this.mSettings.setLoadsImagesAutomatically(z11);
    }

    public void setLowPriWpkBid(String str) {
        ReflectionUtil.invokeNoThrow(this.mSettings, "setLowPriWpkBid", new Class[]{String.class}, new Object[]{str});
    }

    public void setMediaPlaybackRequiresUserGesture(boolean z11) {
        ReflectionUtil.invokeNoThrow(this.mSettings, "setMediaPlaybackRequiresUserGesture", new Class[]{Boolean.TYPE}, new Object[]{Boolean.valueOf(z11)});
    }

    public synchronized void setMinimumFontSize(int i11) {
        this.mSettings.setMinimumFontSize(i11);
    }

    public synchronized void setMinimumLogicalFontSize(int i11) {
        this.mSettings.setMinimumLogicalFontSize(i11);
    }

    public void setMixedContentMode(int i11) {
        ReflectionUtil.invokeNoThrow(this.mSettings, "setMixedContentMode", new Class[]{Integer.TYPE}, new Object[]{Integer.valueOf(i11)});
    }

    public void setNeedInitialFocus(boolean z11) {
        this.mSettings.setNeedInitialFocus(z11);
    }

    @TargetApi(23)
    public void setOffscreenPreRaster(boolean z11) {
        if (Build.VERSION.SDK_INT >= 23) {
            ReflectionUtil.invokeNoThrow(this.mSettings, "setOffscreenPreRaster", new Class[]{Boolean.TYPE}, new Object[]{Boolean.valueOf(z11)});
        }
    }

    public synchronized void setPreCacheScope(String str) {
        this.f38811a = str;
    }

    @Deprecated
    public synchronized void setRenderPriority(RenderPriority renderPriority) {
        Log.m47247w("WebSettings", "setRenderPriority Deprecated");
    }

    public synchronized void setSansSerifFontFamily(String str) {
        this.mSettings.setSansSerifFontFamily(str);
    }

    public void setSaveFormData(boolean z11) {
        this.mSettings.setSaveFormData(z11);
    }

    @Deprecated
    public void setSavePassword(boolean z11) {
        ReflectionUtil.invokeNoThrow(this.mSettings, "setSavePassword", new Class[]{Boolean.class}, new Object[]{Boolean.valueOf(z11)});
    }

    public synchronized void setSerifFontFamily(String str) {
        this.mSettings.setSerifFontFamily(str);
    }

    public synchronized void setStandardFontFamily(String str) {
        this.mSettings.setStandardFontFamily(str);
    }

    public synchronized void setSupportMultipleWindows(boolean z11) {
        this.mSettings.setSupportMultipleWindows(z11);
    }

    public void setSupportZoom(boolean z11) {
        this.mSettings.setSupportZoom(z11);
    }

    @TargetApi(14)
    public synchronized void setTextZoom(int i11) {
    }

    @Deprecated
    public void setUseWebViewBackgroundForOverscrollBackground(boolean z11) {
        ReflectionUtil.invokeNoThrow(this.mSettings, "setUseWebViewBackgroundForOverscrollBackground", new Class[]{Boolean.TYPE}, new Object[]{Boolean.valueOf(z11)});
    }

    public synchronized void setUseWideViewPort(boolean z11) {
        this.mSettings.setUseWideViewPort(z11);
    }

    public synchronized void setUserAgentString(String str) {
        this.mSettings.setUserAgentString(str);
    }

    public synchronized boolean supportMultipleWindows() {
        return this.mSettings.supportMultipleWindows();
    }

    public boolean supportZoom() {
        return this.mSettings.supportZoom();
    }
}
