package anet.channel.statist;

import anet.channel.status.NetworkStatusHelper;

@Monitor(module = "networkPrefer", monitorPoint = "policyVersion")
/* loaded from: classes3.dex */
public class PolicyVersionStat extends StatObject {

    @Dimension
    public String host;

    @Dimension
    public int reportType;

    @Dimension
    public int version;

    @Dimension
    public String netType = NetworkStatusHelper.m14279d();

    @Dimension
    public String mnc = NetworkStatusHelper.m14282g();

    public PolicyVersionStat(String str, int i11) {
        this.host = str;
        this.version = i11;
    }
}
