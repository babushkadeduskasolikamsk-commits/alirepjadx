package anet.channel.statist;

import anet.channel.status.NetworkStatusHelper;

@Monitor(module = "networkPrefer", monitorPoint = "nettype")
/* loaded from: classes.dex */
public class NetTypeStat extends StatObject {

    @Dimension
    public int ipStackType;

    @Dimension
    public int lastIpStackType;

    @Dimension
    public String nat64Prefix;

    @Dimension
    public String carrierName = NetworkStatusHelper.m14278c();

    @Dimension
    public String mnc = NetworkStatusHelper.m14282g();

    @Dimension
    public String netType = NetworkStatusHelper.m14283h().getType();
}
