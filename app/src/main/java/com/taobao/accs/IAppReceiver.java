package com.taobao.accs;

import java.util.Map;

/* loaded from: classes.dex */
public interface IAppReceiver {
    Map<String, String> getAllServices();

    String getService(String str);

    void onBindApp(int i11);

    void onBindUser(String str, int i11);

    void onData(String str, String str2, byte[] bArr);

    void onSendData(String str, int i11);

    void onUnbindApp(int i11);

    void onUnbindUser(int i11);
}
