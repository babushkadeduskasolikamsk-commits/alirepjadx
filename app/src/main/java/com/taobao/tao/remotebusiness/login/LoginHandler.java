package com.taobao.tao.remotebusiness.login;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.tao.remotebusiness.IRequestManager;
import com.taobao.tao.remotebusiness.RequestPoolManager;
import com.taobao.tao.remotebusiness.RequestService;
import java.util.Map;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.intf.Mtop;
import p315j$.util.concurrent.ConcurrentHashMap;
import ya0.AbstractC23171c;

/* loaded from: classes5.dex */
class LoginHandler extends Handler implements onLoginListener {
    private static final String DEFAULT_USERINFO = "DEFAULT";
    public static final int LOGIN_CANCEL = 911103;
    public static final int LOGIN_FAILED = 911102;
    public static final int LOGIN_SUCCESS = 911101;
    public static final int LOGIN_TIMEOUT = 911104;
    private static final String TAG = "mtopsdk.LoginHandler";
    private static HandlerThread handlerThread;
    private static Map<String, LoginHandler> mtopLoginHandlerMap = new ConcurrentHashMap();

    @NonNull
    private Mtop mtopInstance;

    @Nullable
    private String userInfo;

    private LoginHandler(@NonNull Mtop mtop, @Nullable String str, Looper looper) {
        super(looper);
        this.mtopInstance = mtop;
        this.userInfo = str;
    }

    private static String getKey(@NonNull Mtop mtop, @Nullable String str) {
        if (AbstractC23171c.m73456c(str)) {
            str = "DEFAULT";
        }
        return AbstractC23171c.m73454a(mtop.m61606g(), str);
    }

    public static LoginHandler instance(@NonNull Mtop mtop, @Nullable String str) {
        LoginHandler loginHandler;
        Mtop mtopInstance = mtop == null ? Mtop.instance(null) : mtop;
        if (AbstractC23171c.m73456c(str)) {
            str = "DEFAULT";
        }
        String key = getKey(mtop, str);
        LoginHandler loginHandler2 = mtopLoginHandlerMap.get(key);
        if (loginHandler2 != null) {
            return loginHandler2;
        }
        synchronized (LoginHandler.class) {
            try {
                loginHandler = mtopLoginHandlerMap.get(key);
                if (loginHandler == null) {
                    if (handlerThread == null) {
                        HandlerThread handlerThread2 = new HandlerThread(TAG);
                        handlerThread = handlerThread2;
                        handlerThread2.start();
                    }
                    loginHandler = new LoginHandler(mtopInstance, str, handlerThread.getLooper());
                    mtopLoginHandlerMap.put(key, loginHandler);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return loginHandler;
    }

    private void updateXStateSessionInfo(String str) {
        LoginContext loginContext = RemoteLogin.getLoginContext(this.mtopInstance, this.userInfo);
        if (loginContext == null) {
            TBSdkLog.m61546d(TAG, str + " [updateXStateSessionInfo] LoginContext is null.");
            return;
        }
        try {
            if (!AbstractC23171c.m73458e(loginContext.sid) || loginContext.sid.equals(this.mtopInstance.m61608j(this.userInfo))) {
                return;
            }
            this.mtopInstance.m61621w(this.userInfo, loginContext.sid, loginContext.userId);
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.ErrorEnable)) {
                TBSdkLog.m61546d(TAG, str + " [updateXStateSessionInfo] invoked.");
            }
        } catch (Exception e11) {
            TBSdkLog.m61549g(TAG, str + " [updateXStateSessionInfo] error.", e11);
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        String key = getKey(this.mtopInstance, this.userInfo);
        TBSdkLog.LogEnable logEnable = TBSdkLog.LogEnable.ErrorEnable;
        if (TBSdkLog.m61552j(logEnable)) {
            TBSdkLog.m61546d(TAG, key + " [handleMessage]The MtopBusiness LoginHandler receive message .");
        }
        switch (message.what) {
            case LOGIN_SUCCESS /* 911101 */:
                if (TBSdkLog.m61552j(logEnable)) {
                    TBSdkLog.m61546d(TAG, key + " [handleMessage]onReceive: NOTIFY_LOGIN_SUCCESS.");
                }
                updateXStateSessionInfo(key);
                RequestPoolManager.getPool(RequestPoolManager.Type.SESSION).retryAllRequest(this.mtopInstance, this.userInfo);
                removeMessages(LOGIN_TIMEOUT);
                break;
            case LOGIN_FAILED /* 911102 */:
                if (TBSdkLog.m61552j(logEnable)) {
                    TBSdkLog.m61546d(TAG, key + "[handleMessage]onReceive: NOTIFY_LOGIN_FAILED.");
                }
                RequestPoolManager.getPool(RequestPoolManager.Type.SESSION).failAllRequest(this.mtopInstance, this.userInfo, "ANDROID_SYS_LOGIN_FAIL", "登录失败");
                removeMessages(LOGIN_TIMEOUT);
                break;
            case LOGIN_CANCEL /* 911103 */:
                if (TBSdkLog.m61552j(logEnable)) {
                    TBSdkLog.m61546d(TAG, key + "[handleMessage]onReceive: NOTIFY_LOGIN_CANCEL.");
                }
                RequestPoolManager.getPool(RequestPoolManager.Type.SESSION).failAllRequest(this.mtopInstance, this.userInfo, "ANDROID_SYS_LOGIN_CANCEL", "登录被取消");
                removeMessages(LOGIN_TIMEOUT);
                break;
            case LOGIN_TIMEOUT /* 911104 */:
                if (TBSdkLog.m61552j(logEnable)) {
                    TBSdkLog.m61546d(TAG, key + "[handleMessage]onReceive: NOTIFY_LOGIN_TIMEOUT.");
                }
                if (RemoteLogin.isSessionValid(this.mtopInstance, this.userInfo)) {
                    if (TBSdkLog.m61552j(logEnable)) {
                        TBSdkLog.m61546d(TAG, "Session valid, Broadcast may missed!");
                    }
                    updateXStateSessionInfo(key);
                    RequestPoolManager.getPool(RequestPoolManager.Type.SESSION).retryAllRequest(this.mtopInstance, this.userInfo);
                    break;
                }
                break;
        }
        IRequestManager requestManager = RequestService.getRequestManager();
        if (requestManager != null) {
            requestManager.doLoginStatus(message.what, this.mtopInstance);
        }
    }

    @Override // com.taobao.tao.remotebusiness.login.onLoginListener
    public void onLoginCancel() {
        sendEmptyMessage(LOGIN_CANCEL);
    }

    @Override // com.taobao.tao.remotebusiness.login.onLoginListener
    public void onLoginFail() {
        sendEmptyMessage(LOGIN_FAILED);
    }

    @Override // com.taobao.tao.remotebusiness.login.onLoginListener
    public void onLoginSuccess() {
        sendEmptyMessage(LOGIN_SUCCESS);
    }

    @Deprecated
    public static LoginHandler instance() {
        return instance(Mtop.instance(null), null);
    }
}
