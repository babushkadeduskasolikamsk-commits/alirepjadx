package android.taobao.windvane.jsbridge;

import android.content.Context;
import android.content.Intent;
import android.taobao.windvane.webview.WVWebView;
import p235g0.AbstractC14671l;
import p317j0.InterfaceC17370c;

/* loaded from: classes.dex */
public abstract class WVApiPlugin {
    public static final int REQUEST_MULTI_PICK_PHOTO = 4003;
    public static final int REQUEST_PICK_PHONE = 4003;
    public static final int REQUEST_PICK_PHOTO = 4002;
    public static final int REQUEST_TAKE_PHOTO = 4001;
    protected boolean isAlive = true;
    protected Context mContext;
    protected InterfaceC17370c mWebView;
    protected Object paramObj;

    public abstract boolean execute(String str, String str2, WVCallBackContext wVCallBackContext);

    public boolean executeSafe(String str, String str2, WVCallBackContext wVCallBackContext) {
        try {
            return execute(str, str2, wVCallBackContext);
        } catch (Exception e11) {
            AbstractC14671l.m51722d("WVJsBridge", e11.getMessage());
            return false;
        }
    }

    public void initialize(Context context, InterfaceC17370c interfaceC17370c) {
        this.mContext = context;
        this.mWebView = interfaceC17370c;
    }

    public void onActivityResult(int i11, int i12, Intent intent) {
    }

    public void onDestroy() {
        this.isAlive = false;
    }

    public void onPause() {
        this.isAlive = false;
    }

    public void onResume() {
        this.isAlive = true;
    }

    public void onScrollChanged(int i11, int i12, int i13, int i14) {
    }

    @Deprecated
    public void initialize(Context context, WVWebView wVWebView) {
        initialize(context, wVWebView, null);
    }

    @Deprecated
    public void initialize(Context context, InterfaceC17370c interfaceC17370c, Object obj) {
        initialize(context, interfaceC17370c);
    }

    public void initialize(Context context, InterfaceC17370c interfaceC17370c, Object obj, String str) {
        this.paramObj = obj;
        initialize(context, interfaceC17370c, obj);
    }
}
