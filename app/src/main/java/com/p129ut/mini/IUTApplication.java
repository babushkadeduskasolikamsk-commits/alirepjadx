package com.p129ut.mini;

import com.p129ut.mini.core.sign.IUTRequestAuthentication;
import com.p129ut.mini.crashhandler.IUTCrashCaughtListner;

/* loaded from: classes.dex */
public interface IUTApplication {
    String getUTAppVersion();

    String getUTChannel();

    IUTCrashCaughtListner getUTCrashCraughtListener();

    IUTRequestAuthentication getUTRequestAuthInstance();

    boolean isAliyunOsSystem();

    boolean isUTCrashHandlerDisable();

    boolean isUTLogEnable();
}
