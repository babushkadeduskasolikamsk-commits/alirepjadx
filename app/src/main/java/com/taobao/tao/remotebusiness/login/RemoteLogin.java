package com.taobao.tao.remotebusiness.login;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.intf.Mtop;
import nb0.C19421d;
import p315j$.util.concurrent.ConcurrentHashMap;
import ya0.AbstractC23171c;

/* loaded from: classes.dex */
public class RemoteLogin {
    private static final String DEFAULT_USERINFO = "DEFAULT";
    public static final String TAG = "mtopsdk.RemoteLogin";
    private static Map<String, IRemoteLogin> mtopLoginMap = new ConcurrentHashMap();

    public static IRemoteLogin getLogin(Mtop mtop) {
        IRemoteLogin defaultLoginImpl;
        String strM61606g = mtop == null ? "INNER" : mtop.m61606g();
        IRemoteLogin iRemoteLogin = mtopLoginMap.get(strM61606g);
        if (iRemoteLogin != null) {
            return iRemoteLogin;
        }
        synchronized (RemoteLogin.class) {
            try {
                defaultLoginImpl = mtopLoginMap.get(strM61606g);
                if (defaultLoginImpl == null) {
                    defaultLoginImpl = DefaultLoginImpl.getDefaultLoginImpl(mtop == null ? null : mtop.m61607h().f56980e);
                    if (defaultLoginImpl == null) {
                        TBSdkLog.m61546d(TAG, strM61606g + " [getLogin]loginImpl is null");
                        throw new LoginNotImplementException(strM61606g + " [getLogin] Login Not Implement!");
                    }
                    mtopLoginMap.put(strM61606g, defaultLoginImpl);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return defaultLoginImpl;
    }

    public static LoginContext getLoginContext(@NonNull Mtop mtop, @Nullable String str) {
        IRemoteLogin login = getLogin(mtop);
        if (!(login instanceof MultiAccountRemoteLogin)) {
            return login.getLoginContext();
        }
        if ("DEFAULT".equals(str)) {
            str = null;
        }
        return ((MultiAccountRemoteLogin) login).getLoginContext(str);
    }

    public static boolean isSessionValid(@NonNull Mtop mtop, @Nullable String str) {
        IRemoteLogin login = getLogin(mtop);
        MultiAccountRemoteLogin multiAccountRemoteLogin = login instanceof MultiAccountRemoteLogin ? (MultiAccountRemoteLogin) login : null;
        if ("DEFAULT".equals(str)) {
            str = null;
        }
        if (multiAccountRemoteLogin != null ? multiAccountRemoteLogin.isLogining(str) : login.isLogining()) {
            return false;
        }
        return multiAccountRemoteLogin != null ? multiAccountRemoteLogin.isSessionValid(str) : login.isSessionValid();
    }

    public static void login(@NonNull Mtop mtop, @Nullable String str, boolean z11, Object obj) {
        IRemoteLogin login = getLogin(mtop);
        String strM73454a = AbstractC23171c.m73454a(mtop == null ? "INNER" : mtop.m61606g(), AbstractC23171c.m73456c(str) ? "DEFAULT" : str);
        MultiAccountRemoteLogin multiAccountRemoteLogin = login instanceof MultiAccountRemoteLogin ? (MultiAccountRemoteLogin) login : null;
        String str2 = "DEFAULT".equals(str) ? null : str;
        boolean zIsLogining = multiAccountRemoteLogin != null ? multiAccountRemoteLogin.isLogining(str2) : login.isLogining();
        if (C19421d.m62241o().m62251b() && zIsLogining) {
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.ErrorEnable)) {
                TBSdkLog.m61546d(TAG, strM73454a + " [login] loginsdk is logining");
                return;
            }
            return;
        }
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.ErrorEnable)) {
            TBSdkLog.m61546d(TAG, strM73454a + " [login]call login");
        }
        if (obj != null && (login instanceof DefaultLoginImpl)) {
            ((DefaultLoginImpl) login).setSessionInvalid(obj);
        }
        LoginHandler loginHandlerInstance = LoginHandler.instance(mtop, str);
        if (multiAccountRemoteLogin != null) {
            multiAccountRemoteLogin.login(str2, loginHandlerInstance, z11);
        } else {
            login.login(loginHandlerInstance, z11);
        }
        loginHandlerInstance.sendEmptyMessageDelayed(LoginHandler.LOGIN_TIMEOUT, 20000L);
    }

    public static void setLoginImpl(@NonNull Mtop mtop, @NonNull IRemoteLogin iRemoteLogin) {
        String strM61606g;
        if (iRemoteLogin != null) {
            synchronized (RemoteLogin.class) {
                if (mtop == null) {
                    strM61606g = "INNER";
                } else {
                    try {
                        strM61606g = mtop.m61606g();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                mtopLoginMap.put(strM61606g, iRemoteLogin);
                if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m61550h(TAG, strM61606g + " [setLoginImpl] set loginImpl=" + iRemoteLogin);
                }
            }
        }
    }

    public static void setSessionInvalid(@NonNull Mtop mtop, Bundle bundle) {
        IRemoteLogin login = getLogin(mtop);
        if (login instanceof IRemoteLoginAdapter) {
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m61550h(TAG, (mtop == null ? "INNER" : mtop.m61606g()) + " [setSessionInvalid] bundle=" + bundle);
            }
            ((IRemoteLoginAdapter) login).setSessionInvalid(bundle);
        }
    }

    @Deprecated
    public static LoginContext getLoginContext() {
        return getLoginContext(null, null);
    }

    @Deprecated
    public static boolean isSessionValid() {
        return isSessionValid(null, null);
    }

    @Deprecated
    public static void setLoginImpl(IRemoteLogin iRemoteLogin) {
        setLoginImpl(null, iRemoteLogin);
    }

    @Deprecated
    public static IRemoteLogin getLogin() {
        return getLogin(null);
    }

    @Deprecated
    public static void login(boolean z11) {
        login(null, null, z11, null);
    }

    @Deprecated
    public static void login(boolean z11, Object obj) {
        login(null, null, z11, obj);
    }
}
