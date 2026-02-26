package anet.channel.statist;

import anet.channel.status.NetworkStatusHelper;

@Monitor(module = "networkPrefer", monitorPoint = "mtuDetect")
/* loaded from: classes3.dex */
public class MtuDetectStat extends StatObject {

    @Dimension
    public int errCode;

    @Dimension
    public int mtu;

    @Dimension
    public int pingSuccessCount;

    @Dimension
    public int pingTimeoutCount;

    @Dimension
    public String rtt;

    @Dimension
    public String nettype = NetworkStatusHelper.m14279d();

    @Dimension
    public String mnc = NetworkStatusHelper.m14282g();

    @Dimension
    public String bssid = NetworkStatusHelper.m14285j();
}
