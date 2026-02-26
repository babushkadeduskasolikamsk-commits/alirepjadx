package anet.channel.statist;

import anet.channel.AbstractC3018e;
import anet.channel.status.NetworkStatusHelper;

@Monitor(module = "networkPrefer", monitorPoint = "amdc")
/* loaded from: classes3.dex */
public class AmdcStatistic extends StatObject {

    @Dimension
    public String errorCode;

    @Dimension
    public String errorMsg;

    @Dimension
    public String host;

    @Dimension
    public int retryTimes;

    @Dimension
    public String trace;

    @Dimension
    public String url;

    @Dimension
    public String netType = NetworkStatusHelper.m14283h().toString();

    @Dimension
    public String proxyType = NetworkStatusHelper.m14280e();

    @Dimension
    public String ttid = AbstractC3018e.m14182f();
}
