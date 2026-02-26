package org.android.spdy;

/* loaded from: classes6.dex */
public class SuperviseConnectInfo {
    static final int tunnelInitValue = -1;
    public int congControlKind;
    public long connLastRdEventIdleTime;
    public long connRecvSize;
    public long connSendSize;
    public int connectTime;
    public int currStrategySeq;
    public int currStrategyStatus;
    public String dcid;
    public int doHandshakeTime;
    public int handshakeTime;
    public int isForceCellular;
    int isQuicTry0RTT;
    public int keepalive_period_second;
    public double lossRate;
    public String mpquicPathInfo;
    public int mpquicStatus;
    public int multiNetStatus;
    public int recvCount;
    public int recvPacketCount;
    int recvPacketMax;
    public double retransmissionRate;
    public int retryTimes;
    public int reused_counter;
    public int rtoCount;
    public String scid;
    public int sendCount;
    public int sendPacketCount;
    public int sessionTicketReused;
    public long srtt;
    public int timeout;
    public int tlpCount;
    public int tunnelConnectTime;
    public String tunnelDcid;
    public double tunnelLossRate;
    public double tunnelRetransmissionRate;
    public String tunnelScid;
    public long tunnelSrtt;
    public int xqc0RttStatus;
    StrategyInfo tunnelInfo = null;
    public double defaultPathSendWeight = 1.0d;
    public double defaultPathRecvWeight = 1.0d;
    public int tunnel0RTTStatus = -1;
    public int tunnelErrorCode = -1;
    public int tunnelDegraded = -1;
    public int tunnelRetryTimes = -1;
    public int tunnelType = 0;

    public StrategyInfo getCurrStrategyInfo() {
        return this.tunnelInfo;
    }
}
