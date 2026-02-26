package com.taobao.accs.base;

import com.taobao.accs.base.TaoBaseService;

/* loaded from: classes.dex */
public interface AccsDataListener {
    void onAntiBrush(boolean z11, TaoBaseService.ExtraInfo extraInfo);

    void onBind(String str, int i11, TaoBaseService.ExtraInfo extraInfo);

    void onConnected(TaoBaseService.ConnectInfo connectInfo);

    void onData(String str, String str2, String str3, byte[] bArr, TaoBaseService.ExtraInfo extraInfo);

    void onDisconnected(TaoBaseService.ConnectInfo connectInfo);

    void onResponse(String str, String str2, int i11, byte[] bArr, TaoBaseService.ExtraInfo extraInfo);

    void onSendData(String str, String str2, int i11, TaoBaseService.ExtraInfo extraInfo);

    void onUnbind(String str, int i11, TaoBaseService.ExtraInfo extraInfo);
}
