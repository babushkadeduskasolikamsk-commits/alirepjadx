package anet.channel.statist;

import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.AbstractC3054j;
import anet.channel.strategy.ConnProtocol;

@Monitor(module = "networkPrefer", monitorPoint = "horseRace")
/* loaded from: classes3.dex */
public class HorseRaceStat extends StatObject {

    @Dimension
    public volatile int connErrorCode;

    @Measure
    public volatile long connTime;

    @Dimension
    public volatile String host;

    /* renamed from: ip */
    @Dimension
    public volatile String f11061ip;

    @Dimension
    public volatile String localIP;

    @Dimension
    public volatile String path;

    @Dimension
    public volatile int pingSuccessCount;

    @Dimension
    public volatile int pingTimeoutCount;

    @Dimension
    public volatile int port;

    @Dimension
    public volatile String protocol;

    @Dimension
    public volatile int reqErrorCode;

    @Measure
    public volatile long reqTime;

    @Dimension
    public volatile int connRet = 0;

    @Dimension
    public volatile int reqRet = 0;

    @Dimension
    public volatile String nettype = NetworkStatusHelper.m14279d();

    @Dimension
    public volatile String mnc = NetworkStatusHelper.m14282g();

    @Dimension
    public volatile String bssid = NetworkStatusHelper.m14285j();

    public HorseRaceStat(String str, AbstractC3054j.e eVar) {
        this.host = str;
        this.f11061ip = eVar.f11160a;
        this.port = eVar.f11161b.f11130a;
        this.protocol = ConnProtocol.valueOf(eVar.f11161b).name;
        this.path = eVar.f11162c;
    }
}
