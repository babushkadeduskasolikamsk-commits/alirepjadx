package anet.channel.statist;

import p601s5.AbstractC21430c;

@Monitor(module = "networkPrefer", monitorPoint = "NetworkError")
/* loaded from: classes3.dex */
public class ExceptionStatistic extends StatObject {

    @Dimension
    public String bizId;

    @Dimension
    public String errorMsg;

    @Dimension
    public String exceptionStack;

    @Dimension
    public String exceptionType;

    @Dimension
    public String host;

    /* renamed from: ip */
    @Dimension
    public String f11060ip;

    @Dimension
    public boolean isDNS;

    @Dimension
    public boolean isProxy;

    @Dimension
    public boolean isSSL;

    @Dimension
    public String netType;

    @Dimension
    public int port;

    @Dimension
    public String protocolType;

    @Dimension
    public String proxyType;

    @Dimension
    public int resultCode;

    @Dimension
    public String url;

    public ExceptionStatistic() {
    }

    public ExceptionStatistic(int i11, String str, String str2) {
        this.resultCode = i11;
        this.errorMsg = str == null ? AbstractC21430c.m68800b(i11) : str;
        this.exceptionType = str2;
    }

    public ExceptionStatistic(int i11, String str, RequestStatistic requestStatistic, Throwable th2) {
        this.exceptionType = "nw";
        this.resultCode = i11;
        this.errorMsg = str == null ? AbstractC21430c.m68800b(i11) : str;
        this.exceptionStack = th2 != null ? th2.toString() : "";
        if (requestStatistic != null) {
            this.host = requestStatistic.host;
            this.f11060ip = requestStatistic.f11063ip;
            this.port = requestStatistic.port;
            this.isSSL = requestStatistic.isSSL;
            this.isProxy = requestStatistic.isProxy;
            this.proxyType = String.valueOf(requestStatistic.proxyType);
            this.netType = requestStatistic.netType;
            this.isDNS = requestStatistic.isDNS;
            this.protocolType = String.valueOf(requestStatistic.protocolType);
            this.bizId = requestStatistic.bizId;
        }
    }
}
