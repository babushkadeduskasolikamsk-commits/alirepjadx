package org.android.spdy;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Collections;
import uc0.AbstractC22204c;

/* loaded from: classes3.dex */
public class SessionInfo {
    private static final int INVALID_PUBLIC_SEQNUM = -1;
    private final String domain;
    private final String host;
    private final int mode;
    private final int port;
    private final String proxyHost;
    private final int proxyPort;
    private int recvRateBps;
    private final SessionCb sessionCb;
    private SessionCustomExtraCb sessionCustomExtraCb;
    private final Object sessionUserData;
    private int setMSS;
    private int tunnelRetryTimes;
    private String certHost = null;
    private boolean tryForceCellular = false;
    private ArrayList<StrategyInfo> tunnelInfoArrayList = null;
    private String tunnelInfo = null;
    private final String tunnelDomain = "test.xquic.com";
    private final String tunnelDatagramDomain = "tunnel.datagram.com";
    private boolean multiPathCompensateEnable = false;
    private boolean multiPathParallelAddSpeedEnable = false;
    private int pubkey_seqnum = -1;
    private int connTimeoutMs = -1;
    private int cong_control = 0;
    private int xqc_pacing = 0;

    public SessionInfo(String str, int i11, String str2, String str3, int i12, Object obj, SessionCb sessionCb, int i13) {
        this.host = str;
        this.port = i11;
        this.domain = str2;
        this.proxyHost = str3;
        this.proxyPort = i12;
        this.sessionUserData = obj;
        this.sessionCb = sessionCb;
        this.mode = i13;
    }

    public String getAuthority() {
        if (this.proxyHost == null || this.proxyPort == 0) {
            return this.host + StringUtils.PROCESS_POSTFIX_DELIMITER + this.port;
        }
        return this.host + StringUtils.PROCESS_POSTFIX_DELIMITER + this.port + "/" + this.proxyHost + StringUtils.PROCESS_POSTFIX_DELIMITER + this.proxyPort;
    }

    public String getCertHost() {
        if (this.pubkey_seqnum != -1) {
            return null;
        }
        return this.certHost;
    }

    public int getConnectionTimeoutMs() {
        return this.connTimeoutMs;
    }

    public String getDomain() {
        return this.domain;
    }

    public int getMode() {
        return this.mode;
    }

    public int getMss() {
        return this.setMSS;
    }

    public boolean getMultiPathCompensateEnable() {
        return this.multiPathCompensateEnable;
    }

    public boolean getMultiPathParallelAddSpeedEnable() {
        return this.multiPathParallelAddSpeedEnable;
    }

    public int getPubKeySeqNum() {
        return this.pubkey_seqnum;
    }

    public int getRecvRateBps() {
        return this.recvRateBps;
    }

    public SessionCb getSessionCb() {
        return this.sessionCb;
    }

    public SessionCustomExtraCb getSessionCustomExtraCb() {
        return this.sessionCustomExtraCb;
    }

    public Object getSessonUserData() {
        return this.sessionUserData;
    }

    public String getTunnelDomain() {
        return (AbstractC22204c.m70769M() && AbstractC22204c.m70768L()) ? "tunnel.datagram.com" : "test.xquic.com";
    }

    public ArrayList<StrategyInfo> getTunnelStrategyList() {
        return this.tunnelInfoArrayList;
    }

    public int getXquicCongControl() {
        return this.cong_control;
    }

    public int getXquicPacing() {
        return this.xqc_pacing;
    }

    public boolean isTryForceCellular() {
        return this.tryForceCellular;
    }

    public void setCertHost(String str) {
        this.certHost = str;
    }

    public void setConnectionTimeoutMs(int i11) {
        this.connTimeoutMs = i11;
    }

    public void setMss(int i11) {
        if (i11 > 0) {
            this.setMSS = i11;
        }
    }

    public SessionInfo setMultiPathCompensateEnable(boolean z11) {
        this.multiPathCompensateEnable = z11;
        return this;
    }

    public SessionInfo setMultiPathParallelAddSpeedEnable(boolean z11) {
        this.multiPathParallelAddSpeedEnable = z11;
        return this;
    }

    public void setPubKeySeqNum(int i11) {
        this.pubkey_seqnum = i11;
    }

    public void setRecvRateBps(int i11) {
        this.recvRateBps = i11;
    }

    public SessionInfo setSessionCustomExtraCb(SessionCustomExtraCb sessionCustomExtraCb) {
        if (sessionCustomExtraCb != null) {
            this.sessionCustomExtraCb = sessionCustomExtraCb;
        }
        return this;
    }

    public SessionInfo setTryForceCellular(boolean z11) {
        this.tryForceCellular = z11;
        return this;
    }

    public void setTunnelInfos(ArrayList<StrategyInfo> arrayList) {
        if (arrayList == null || arrayList == Collections.EMPTY_LIST) {
            return;
        }
        this.tunnelInfoArrayList = new ArrayList<>(arrayList);
    }

    public void setXquicCongControl(int i11) {
        this.cong_control = i11;
    }

    @Deprecated
    public void setXquicLossDetect(boolean z11) {
    }

    public void setXquicPacing(int i11) {
        this.xqc_pacing = i11;
    }
}
