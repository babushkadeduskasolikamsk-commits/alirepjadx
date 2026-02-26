package com.taobao.tao.log.monitor;

/* loaded from: classes.dex */
public interface TLogMonitor {
    void stageError(String str, String str2, String str3);

    void stageError(String str, String str2, Throwable th2);

    void stageInfo(String str, String str2, String str3);
}
