package org.android.spdy;

import com.taobao.accs.common.Constants;

/* loaded from: classes6.dex */
public class StrategyInfo {
    private int seq;
    private StrategyStatus status;
    private String tunnelHost;
    private int tunnelPort;

    public enum StrategyStatus {
        UNUSED(0),
        SUCCESS(1),
        FAIL(2);

        private int strategyStatus;

        StrategyStatus(int i11) {
            this.strategyStatus = i11;
        }

        public int getStrategyStatusInt() {
            return this.strategyStatus;
        }

        public void setStrategyStatus(int i11) {
            this.strategyStatus = i11;
        }

        public static StrategyStatus valueOf(int i11) {
            return i11 != 1 ? i11 != 2 ? UNUSED : FAIL : SUCCESS;
        }
    }

    public StrategyInfo(String str, int i11, int i12) {
        this.status = StrategyStatus.UNUSED;
        this.tunnelPort = Constants.PORT;
        this.tunnelHost = str;
        if (i11 > 0) {
            this.tunnelPort = i11;
        }
        this.seq = i12 < 0 ? -i12 : i12;
    }

    public String getTunnelStrategyHost() {
        return this.tunnelHost;
    }

    public int getTunnelStrategyPort() {
        return this.tunnelPort;
    }

    public int getTunnelStrategySeq() {
        return this.seq;
    }

    public StrategyStatus getTunnelStrategyStatus() {
        return this.status;
    }

    public String infoToString() {
        return this.tunnelHost + "_" + this.tunnelPort + "_" + this.seq;
    }

    public void setStrategyStatus(int i11) {
        this.status.setStrategyStatus(i11);
    }

    public StrategyInfo(StrategyInfo strategyInfo) {
        this.status = StrategyStatus.UNUSED;
        this.tunnelPort = Constants.PORT;
        if (strategyInfo != null) {
            this.tunnelHost = strategyInfo.tunnelHost;
            this.tunnelPort = strategyInfo.tunnelPort;
            this.seq = strategyInfo.seq;
            this.status = strategyInfo.status;
        }
    }
}
