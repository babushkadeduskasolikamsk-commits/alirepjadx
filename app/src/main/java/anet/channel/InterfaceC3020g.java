package anet.channel;

import anet.channel.statist.RequestStatistic;
import java.util.Map;
import p033b5.C3288a;

/* renamed from: anet.channel.g */
/* loaded from: classes3.dex */
public interface InterfaceC3020g {
    void onDataReceive(C3288a c3288a, boolean z11);

    void onFinish(int i11, String str, RequestStatistic requestStatistic);

    void onResponseCode(int i11, Map map);
}
