package com.taobao.tao.log;

import java.util.Map;

/* loaded from: classes.dex */
public interface ITLogController {
    boolean checkLogLength(String str);

    String compress(String str);

    void destroyLog(boolean z11);

    byte[] ecrypted(byte[] bArr);

    byte[] ecrypted(byte[] bArr, int i11, int i12);

    LogLevel getLogLevel(String str);

    boolean isFilter(LogLevel logLevel, String str);

    boolean isOpenLog();

    void openLog(boolean z11);

    void setEndTime(long j11);

    void setLogLevel(String str);

    void setModuleFilter(Map<String, LogLevel> map);
}
