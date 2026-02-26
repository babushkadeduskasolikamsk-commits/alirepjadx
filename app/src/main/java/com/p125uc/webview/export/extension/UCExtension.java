package com.p125uc.webview.export.extension;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.webkit.ValueCallback;
import com.p125uc.webview.export.annotations.Api;
import com.p125uc.webview.export.internal.interfaces.IUCExtension;
import com.p125uc.webview.export.internal.interfaces.IWebView;
import com.p125uc.webview.export.internal.utility.Log;

@Api
/* loaded from: classes5.dex */
public class UCExtension {
    public static final int CORE_STATUS_CHILD_PROCESS_INFO = 2;
    public static final int CORE_STATUS_PROCESS_MODE = 1;
    public static final int EXTEND_INPUT_TYPE_DIGIT = 16777216;
    public static final int EXTEND_INPUT_TYPE_IDCARD = 33554432;
    public static final int EXTEND_INPUT_TYPE_MASK = -16777216;
    public static final int LAYOUT_STYLE_ADAPT_SCREEN = 2;
    public static final int LAYOUT_STYLE_MOBILE_OPTIMUM = 4;
    public static final int LAYOUT_STYLE_ZOOM_OPTIMUM = 1;
    public static final String MOVE_CURSOR_KEY_NEXT_ENABLE = "next_enable";
    public static final String MOVE_CURSOR_KEY_PREVIOUS_ENABLE = "previous_enable";
    public static final String MOVE_CURSOR_KEY_SUCCEED = "succeed";
    public static final int TYPE_PAGE_STORAGE_ALL = 2;
    public static final int TYPE_PAGE_STORAGE_MHTML = 3;
    public static final int TYPE_PAGE_STORAGE_ONLY_HTML = 0;
    public static final int TYPE_PAGE_STORAGE_TEXT = 1;

    /* renamed from: a */
    private IUCExtension f38965a;

    @Api
    public interface InjectJSProvider {
        public static final int TYPE_HEAD_START = 1;
        public static final int TYPE_HEAD_START_NODES = 16;

        String getJS(int i11);
    }

    @Api
    public interface OnSoftKeyboardListener {
        boolean displaySoftKeyboard(String str, int i11, ValueCallback<String> valueCallback);

        boolean hideSoftKeyboard();

        boolean onFinishComposingText();
    }

    @Api
    public static class TextSelectionClient {
        public boolean needCustomMenu() {
            return false;
        }

        public boolean onSearchClicked(String str) {
            return false;
        }

        public boolean onShareClicked(String str) {
            return false;
        }

        public void onUpdateMenuPosition(Point point, Point point2, Rect rect, Rect rect2) {
        }

        public boolean shouldShowSearchItem() {
            return false;
        }

        public boolean shouldShowShareItem() {
            return false;
        }

        public void showSelectionMenu(boolean z11) {
        }
    }

    public UCExtension(IWebView iWebView) {
        this.f38965a = iWebView.getUCExtension();
    }

    public void getCoreStatus(int i11, ValueCallback<Object> valueCallback) {
        this.f38965a.getCoreStatus(i11, valueCallback);
    }

    public boolean getCurrentPageSnapshot(Rect rect, Rect rect2, Bitmap bitmap, boolean z11, int i11) {
        return this.f38965a.getCurrentPageSnapshot(rect, rect2, bitmap, z11, i11);
    }

    public void getStartupPerformanceStatistics(ValueCallback<String> valueCallback) {
        if (((Boolean) this.f38965a.invoke(26, new Object[]{valueCallback})) != null || valueCallback == null) {
            return;
        }
        valueCallback.onReceiveValue(null);
    }

    public UCSettings getUCSettings() {
        return this.f38965a.getUCSettings();
    }

    @Deprecated
    public boolean ignoreTouchEvent() {
        Log.m47247w("UCExtension", "ignoreTouchEvent Deprecated");
        return false;
    }

    public boolean injectJavascriptNativeCallback(long j11, long j12) {
        Object objInvoke = this.f38965a.invoke(24, new Object[]{Long.valueOf(j11), Long.valueOf(j12)});
        if (objInvoke == null) {
            return false;
        }
        return ((Boolean) objInvoke).booleanValue();
    }

    public boolean isLoadFromCachedPage() {
        Boolean bool = (Boolean) this.f38965a.invoke(4, null);
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public void setClient(UCClient uCClient) {
        this.f38965a.setClient(uCClient);
    }

    public void setInjectJSProvider(InjectJSProvider injectJSProvider, int i11) {
        this.f38965a.setInjectJSProvider(injectJSProvider, i11);
    }

    public void setIsPreRender(boolean z11) {
        this.f38965a.setIsPreRender(z11);
    }

    public void setSoftKeyboardListener(OnSoftKeyboardListener onSoftKeyboardListener) {
        this.f38965a.setSoftKeyboardListener(onSoftKeyboardListener);
    }

    @Deprecated
    public void setTextSelectionClient(TextSelectionClient textSelectionClient) {
        this.f38965a.setTextSelectionClient(textSelectionClient);
    }
}
