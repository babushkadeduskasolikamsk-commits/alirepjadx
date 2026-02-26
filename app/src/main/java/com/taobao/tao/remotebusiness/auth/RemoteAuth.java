package com.taobao.tao.remotebusiness.auth;

import androidx.annotation.NonNull;
import com.taobao.tao.remotebusiness.RequestPoolManager;
import dc0.AbstractC14009a;
import java.util.Map;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.intf.Mtop;
import p315j$.util.concurrent.ConcurrentHashMap;
import ya0.AbstractC23171c;

/* loaded from: classes5.dex */
public class RemoteAuth {
    private static final String TAG = "mtopsdk.RemoteAuth";
    private static Map<String, IRemoteAuth> mtopAuthMap = new ConcurrentHashMap();

    public static class AuthHandler implements AuthListener {

        @NonNull
        private AuthParam authParam;

        @NonNull
        private Mtop mtopInstance;

        public AuthHandler(@NonNull Mtop mtop, @NonNull AuthParam authParam) {
            this.mtopInstance = mtop;
            this.authParam = authParam;
        }

        @Override // com.taobao.tao.remotebusiness.auth.AuthListener
        public void onAuthCancel(String str, String str2) {
            String str3 = this.authParam.openAppKey;
            if (str3 == null) {
                str3 = "DEFAULT_AUTH";
            }
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.ErrorEnable)) {
                StringBuilder sb2 = new StringBuilder(64);
                sb2.append("[onAuthCancel] auth cancel,key=");
                sb2.append(AbstractC23171c.m73454a(this.mtopInstance.m61606g(), str3));
                sb2.append(",code=");
                sb2.append(str);
                sb2.append(",msg=");
                sb2.append(str2);
                TBSdkLog.m61546d(RemoteAuth.TAG, sb2.toString());
            }
            RequestPoolManager.getPool(RequestPoolManager.Type.AUTH).failAllRequest(this.mtopInstance, str3, str, str2);
        }

        @Override // com.taobao.tao.remotebusiness.auth.AuthListener
        public void onAuthFail(String str, String str2) {
            String str3 = this.authParam.openAppKey;
            if (str3 == null) {
                str3 = "DEFAULT_AUTH";
            }
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.ErrorEnable)) {
                StringBuilder sb2 = new StringBuilder(64);
                sb2.append("[onAuthFail] auth fail,key=");
                sb2.append(AbstractC23171c.m73454a(this.mtopInstance.m61606g(), str3));
                sb2.append(",code=");
                sb2.append(str);
                sb2.append(",msg=");
                sb2.append(str2);
                TBSdkLog.m61546d(RemoteAuth.TAG, sb2.toString());
            }
            RequestPoolManager.getPool(RequestPoolManager.Type.AUTH).failAllRequest(this.mtopInstance, str3, str, str2);
        }

        @Override // com.taobao.tao.remotebusiness.auth.AuthListener
        public void onAuthSuccess() {
            String str = this.authParam.openAppKey;
            if (str == null) {
                str = "DEFAULT_AUTH";
            }
            String strM73454a = AbstractC23171c.m73454a(this.mtopInstance.m61606g(), str);
            String authToken = RemoteAuth.getAuthToken(this.mtopInstance, this.authParam);
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m61550h(RemoteAuth.TAG, "auth success.authToken=" + authToken + ",key=" + strM73454a);
            }
            AbstractC14009a.m49584j(strM73454a, "accessToken", authToken);
            RequestPoolManager.getPool(RequestPoolManager.Type.AUTH).retryAllRequest(this.mtopInstance, str);
        }
    }

    public static void authorize(@NonNull Mtop mtop, AuthParam authParam) {
        if (authParam == null) {
            TBSdkLog.m61546d(TAG, "[authorize] authParam is null");
            return;
        }
        IRemoteAuth auth = getAuth(mtop);
        if (auth == null) {
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m61550h(TAG, "didn't set IRemoteAuth implement. remoteAuth=null");
                return;
            }
            return;
        }
        IMtopRemoteAuth iMtopRemoteAuth = auth instanceof IMtopRemoteAuth ? (IMtopRemoteAuth) auth : null;
        if (iMtopRemoteAuth != null ? iMtopRemoteAuth.isAuthorizing(authParam) : auth.isAuthorizing()) {
            return;
        }
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m61550h(TAG, "call authorize. " + authParam);
        }
        AuthHandler authHandler = new AuthHandler(mtop, authParam);
        if (iMtopRemoteAuth != null) {
            iMtopRemoteAuth.authorize(authParam, authHandler);
        } else {
            auth.authorize(authParam.bizParam, authParam.apiInfo, authParam.failInfo, authParam.showAuthUI, authHandler);
        }
    }

    private static IRemoteAuth getAuth(@NonNull Mtop mtop) {
        String strM61606g = mtop == null ? "OPEN" : mtop.m61606g();
        IRemoteAuth iRemoteAuth = mtopAuthMap.get(strM61606g);
        if (iRemoteAuth == null) {
            TBSdkLog.m61546d(TAG, strM61606g + " [getAuth]remoteAuthImpl is null");
        }
        return iRemoteAuth;
    }

    public static String getAuthToken(@NonNull Mtop mtop, AuthParam authParam) {
        if (authParam == null) {
            TBSdkLog.m61546d(TAG, "[getAuthToken] authParam is null");
            return null;
        }
        IRemoteAuth auth = getAuth(mtop);
        if (auth != null) {
            IMtopRemoteAuth iMtopRemoteAuth = auth instanceof IMtopRemoteAuth ? (IMtopRemoteAuth) auth : null;
            return iMtopRemoteAuth != null ? iMtopRemoteAuth.getAuthToken(authParam) : auth.getAuthToken();
        }
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m61550h(TAG, "didn't set IRemoteAuth implement. remoteAuth=null");
        }
        return null;
    }

    public static boolean isAuthInfoValid(@NonNull Mtop mtop, AuthParam authParam) {
        if (authParam == null) {
            TBSdkLog.m61546d(TAG, "[isAuthInfoValid] authParam is null");
            return true;
        }
        IRemoteAuth auth = getAuth(mtop);
        if (auth == null) {
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m61550h(TAG, "didn't set IRemoteAuth implement. remoteAuth=null");
            }
            return true;
        }
        IMtopRemoteAuth iMtopRemoteAuth = auth instanceof IMtopRemoteAuth ? (IMtopRemoteAuth) auth : null;
        if (iMtopRemoteAuth != null ? iMtopRemoteAuth.isAuthorizing(authParam) : auth.isAuthorizing()) {
            return false;
        }
        return iMtopRemoteAuth != null ? iMtopRemoteAuth.isAuthInfoValid(authParam) : auth.isAuthInfoValid();
    }

    @Deprecated
    public static void setAuthImpl(IRemoteAuth iRemoteAuth) {
        setAuthImpl(null, iRemoteAuth);
    }

    public static void setAuthImpl(@NonNull Mtop mtop, @NonNull IRemoteAuth iRemoteAuth) {
        if (iRemoteAuth != null) {
            String strM61606g = mtop == null ? "OPEN" : mtop.m61606g();
            mtopAuthMap.put(strM61606g, iRemoteAuth);
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m61550h(TAG, strM61606g + " [setAuthImpl] set remoteAuthImpl=" + iRemoteAuth);
            }
        }
    }
}
