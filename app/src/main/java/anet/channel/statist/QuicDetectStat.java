package anet.channel.statist;

import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.InterfaceC3046b;

@Monitor(module = "networkPrefer", monitorPoint = "quic_detect")
/* loaded from: classes3.dex */
public class QuicDetectStat extends StatObject {

    @Dimension
    public String host;

    /* renamed from: ip */
    @Dimension
    public String f11062ip;

    @Dimension
    public volatile String netType;

    @Dimension
    public String protocol;

    @Dimension
    public int ret;

    public QuicDetectStat(String str, InterfaceC3046b interfaceC3046b) {
        this.host = str;
        if (interfaceC3046b != null) {
            this.f11062ip = interfaceC3046b.getIp();
            this.protocol = interfaceC3046b.getProtocol().protocol;
        }
        this.netType = NetworkStatusHelper.m14279d();
    }
}
