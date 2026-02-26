package com.taobao.accs;

/* loaded from: classes5.dex */
public interface IServiceReceiver {
    void onBind(String str, int i11);

    void onData(String str, String str2, String str3, byte[] bArr);

    void onResponse(String str, String str2, int i11, byte[] bArr);

    void onSendData(String str, String str2, int i11);

    void onUnbind(String str, int i11);
}
