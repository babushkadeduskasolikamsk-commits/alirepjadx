package com.taobao.tao.remotebusiness.login;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.alibaba.fastjson.JSON;
import com.taobao.process.interaction.utils.MonitorContants;
import dc0.AbstractC14009a;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.AbstractC19213c;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.util.AbstractC19230d;
import vb0.InterfaceC22479b;
import ya0.AbstractC23169a;

/* loaded from: classes.dex */
public abstract class AbsRemoteLogin implements IRemoteLogin {
    private static final String MTOP_API_REFERENCE = "apiReferer";
    private static final String STATS_MODULE_MTOPRB = "mtoprb";
    private static final String STATS_MONITOR_POINT_SESSION_INVALID = "SessionInvalid";
    private static final String TAG = "mtopsdk.AbsRemoteLogin";
    static Context mContext;
    private Method checkSessionValidMethod;
    private Method getNickMethod;
    private Method getSidMethod;
    private Method getUserIdMethod;
    private Method isLoginingMethod;
    private Class<?> loginBroadcastHelperCls;
    private Class<?> loginCls;
    private Method loginMethod;
    private Class<?> loginStatusCls;
    private Mtop mtopInstance;
    private Method registerReceiverMethod;
    private static ThreadLocal<SessionInvalidEvent> threadLocal = new ThreadLocal<>();
    private static volatile AtomicBoolean isRegistered = new AtomicBoolean(false);
    private LoginContext loginContext = new LoginContext();
    protected BroadcastReceiver receiver = null;

    public AbsRemoteLogin(Context context, Mtop mtop) throws NoSuchMethodException, ClassNotFoundException {
        try {
            this.loginCls = Class.forName("com.taobao.login4android.api.Login");
        } catch (ClassNotFoundException unused) {
            this.loginCls = Class.forName("com.taobao.login4android.Login");
        }
        this.loginMethod = this.loginCls.getDeclaredMethod("login", Boolean.TYPE, Bundle.class);
        this.checkSessionValidMethod = this.loginCls.getDeclaredMethod("checkSessionValid", null);
        this.getSidMethod = this.loginCls.getDeclaredMethod("getSid", null);
        this.getUserIdMethod = this.loginCls.getDeclaredMethod("getUserId", null);
        this.getNickMethod = this.loginCls.getDeclaredMethod("getNick", null);
        Class<?> cls = Class.forName("com.taobao.login4android.constants.LoginStatus");
        this.loginStatusCls = cls;
        this.isLoginingMethod = cls.getDeclaredMethod("isLogining", null);
        Class<?> cls2 = Class.forName("com.taobao.login4android.broadcast.LoginBroadcastHelper");
        this.loginBroadcastHelperCls = cls2;
        this.registerReceiverMethod = cls2.getMethod("registerLoginReceiver", Context.class, BroadcastReceiver.class);
        if (mtop != null && this.mtopInstance == null) {
            this.mtopInstance = mtop;
        }
        if (context != null && mContext == null) {
            mContext = context;
        }
        registerReceiver();
        TBSdkLog.m61546d(TAG, "register login event receiver");
    }

    private <T> T invokeMethod(Method method, Object... objArr) {
        if (method == null) {
            return null;
        }
        try {
            return (T) method.invoke(this.loginCls, objArr);
        } catch (Exception e11) {
            TBSdkLog.m61549g(TAG, "[invokeMethod]invokeMethod error,method:" + method + ",args:" + objArr, e11);
            return null;
        }
    }

    private void registerReceiver() {
        if (this.receiver == null) {
            if (mContext == null) {
                TBSdkLog.m61546d(TAG, "[registerReceiver]Context is null, register receiver fail.");
                return;
            }
            synchronized (DefaultLoginImpl.class) {
                try {
                    if (this.receiver == null) {
                        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.taobao.tao.remotebusiness.login.AbsRemoteLogin.1
                            @Override // android.content.BroadcastReceiver
                            public void onReceive(Context context, Intent intent) {
                                if (intent == null) {
                                    return;
                                }
                                String action = intent.getAction();
                                if (TBSdkLog.m61552j(TBSdkLog.LogEnable.ErrorEnable)) {
                                    TBSdkLog.m61546d(AbsRemoteLogin.TAG, "[onReceive]Login Broadcast Received. action=" + action);
                                }
                                action.getClass();
                                switch (action) {
                                    case "NOTIFY_LOGIN_CANCEL":
                                        LoginHandler.instance(AbsRemoteLogin.this.mtopInstance == null ? Mtop.instance(null) : AbsRemoteLogin.this.mtopInstance, null).onLoginCancel();
                                        break;
                                    case "NOTIFY_LOGIN_FAILED":
                                        LoginHandler.instance(AbsRemoteLogin.this.mtopInstance == null ? Mtop.instance(null) : AbsRemoteLogin.this.mtopInstance, null).onLoginFail();
                                        break;
                                    case "NOTIFY_LOGIN_SUCCESS":
                                        LoginHandler.instance(AbsRemoteLogin.this.mtopInstance == null ? Mtop.instance(null) : AbsRemoteLogin.this.mtopInstance, null).onLoginSuccess();
                                        break;
                                }
                            }
                        };
                        this.receiver = broadcastReceiver;
                        invokeMethod(this.registerReceiverMethod, mContext, broadcastReceiver);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // com.taobao.tao.remotebusiness.login.IRemoteLogin
    public LoginContext getLoginContext() {
        this.loginContext.sid = (String) invokeMethod(this.getSidMethod, new Object[0]);
        this.loginContext.userId = (String) invokeMethod(this.getUserIdMethod, new Object[0]);
        this.loginContext.nickname = (String) invokeMethod(this.getNickMethod, new Object[0]);
        return this.loginContext;
    }

    @Override // com.taobao.tao.remotebusiness.login.IRemoteLogin
    public boolean isLogining() {
        Boolean bool = (Boolean) invokeMethod(this.isLoginingMethod, new Object[0]);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // com.taobao.tao.remotebusiness.login.IRemoteLogin
    public boolean isSessionValid() {
        Boolean bool = (Boolean) invokeMethod(this.checkSessionValidMethod, new Object[0]);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // com.taobao.tao.remotebusiness.login.IRemoteLogin
    public void login(onLoginListener onloginlistener, boolean z11) {
        Bundle bundle;
        TBSdkLog.LogEnable logEnable = TBSdkLog.LogEnable.ErrorEnable;
        if (TBSdkLog.m61552j(logEnable)) {
            TBSdkLog.m61546d(TAG, "[login]call login,showLoginUI:" + z11 + " , listener:" + onloginlistener);
        }
        final SessionInvalidEvent sessionInvalidEvent = threadLocal.get();
        Bundle bundle2 = null;
        try {
            if (sessionInvalidEvent != null) {
                try {
                    bundle = new Bundle();
                } catch (Exception e11) {
                    e = e11;
                }
                try {
                    String jSONString = sessionInvalidEvent.toJSONString();
                    if (TBSdkLog.m61552j(logEnable)) {
                        TBSdkLog.m61546d(TAG, "[login]apiRefer=" + jSONString);
                    }
                    bundle.putString(MTOP_API_REFERENCE, jSONString);
                    final InterfaceC22479b interfaceC22479b = Mtop.instance(mContext).m61607h().f56998w;
                    if (interfaceC22479b == null) {
                        threadLocal.remove();
                        return;
                    } else {
                        AbstractC19230d.m61686e(new Runnable() { // from class: com.taobao.tao.remotebusiness.login.AbsRemoteLogin.2
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    if (AbsRemoteLogin.isRegistered.compareAndSet(false, true)) {
                                        HashSet hashSet = new HashSet();
                                        hashSet.add("long_nick");
                                        hashSet.add(MonitorContants.MonitorConstantsCallName);
                                        hashSet.add("apiV");
                                        hashSet.add("msgCode");
                                        hashSet.add("S_STATUS");
                                        hashSet.add("processName");
                                        hashSet.add("appBackGround");
                                        InterfaceC22479b interfaceC22479b2 = interfaceC22479b;
                                        if (interfaceC22479b2 != null) {
                                            interfaceC22479b2.mo71757b(AbsRemoteLogin.STATS_MODULE_MTOPRB, AbsRemoteLogin.STATS_MONITOR_POINT_SESSION_INVALID, hashSet, null, false);
                                        }
                                        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.ErrorEnable)) {
                                            TBSdkLog.m61546d(AbsRemoteLogin.TAG, "onRegister called. module=mtoprb,monitorPoint=SessionInvalid");
                                        }
                                    }
                                    HashMap map = new HashMap();
                                    map.put("long_nick", sessionInvalidEvent.long_nick);
                                    map.put(MonitorContants.MonitorConstantsCallName, sessionInvalidEvent.apiName);
                                    map.put("apiV", sessionInvalidEvent.f38573v);
                                    map.put("msgCode", sessionInvalidEvent.msgCode);
                                    map.put("S_STATUS", sessionInvalidEvent.S_STATUS);
                                    map.put("processName", sessionInvalidEvent.processName);
                                    map.put("appBackGround", sessionInvalidEvent.appBackGround ? "1" : "0");
                                    InterfaceC22479b interfaceC22479b3 = interfaceC22479b;
                                    if (interfaceC22479b3 != null) {
                                        interfaceC22479b3.mo71756a(AbsRemoteLogin.STATS_MODULE_MTOPRB, AbsRemoteLogin.STATS_MONITOR_POINT_SESSION_INVALID, map, null);
                                    }
                                } catch (Exception e12) {
                                    TBSdkLog.m61549g(AbsRemoteLogin.TAG, "upload  SessionInvalid Stats error.", e12);
                                }
                            }
                        });
                        threadLocal.remove();
                        bundle2 = bundle;
                    }
                } catch (Exception e12) {
                    e = e12;
                    bundle2 = bundle;
                    TBSdkLog.m61549g(TAG, "[login]  login extra bundle error.", e);
                    threadLocal.remove();
                    registerReceiver();
                    invokeMethod(this.loginMethod, Boolean.valueOf(z11), bundle2);
                }
            }
            registerReceiver();
            invokeMethod(this.loginMethod, Boolean.valueOf(z11), bundle2);
        } catch (Throwable th2) {
            threadLocal.remove();
            throw th2;
        }
    }

    public void setSessionInvalid(Object obj) {
        if (obj instanceof MtopResponse) {
            threadLocal.set(new SessionInvalidEvent((MtopResponse) obj, (String) invokeMethod(this.getNickMethod, new Object[0])));
        } else if (obj instanceof MtopRequest) {
            threadLocal.set(new SessionInvalidEvent((MtopRequest) obj));
        }
    }

    /* loaded from: classes5.dex */
    public static class SessionInvalidEvent {
        private static final String HEADER_KEY = "S";
        public String S_STATUS;
        public String apiName;
        public boolean appBackGround;
        public String eventName;
        public String long_nick;
        public String msgCode;
        public String processName;

        /* renamed from: v */
        public String f38573v;

        public SessionInvalidEvent(MtopResponse mtopResponse, String str) {
            this.eventName = "SESSION_INVALID";
            this.long_nick = str;
            this.apiName = mtopResponse.getApi();
            this.f38573v = mtopResponse.getV();
            this.msgCode = mtopResponse.getRetCode();
            this.S_STATUS = AbstractC23169a.m73452b(mtopResponse.getHeaderFields(), HEADER_KEY);
            this.processName = AbstractC19213c.m61573f(AbsRemoteLogin.mContext);
            this.appBackGround = AbstractC14009a.m49581g();
        }

        public String toJSONString() {
            return JSON.toJSONString(this);
        }

        public SessionInvalidEvent(MtopRequest mtopRequest) {
            this.apiName = mtopRequest.getApiName();
            this.f38573v = mtopRequest.getVersion();
            this.processName = AbstractC19213c.m61573f(AbsRemoteLogin.mContext);
            this.appBackGround = AbstractC14009a.m49581g();
        }
    }
}
