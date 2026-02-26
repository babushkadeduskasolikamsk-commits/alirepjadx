package com.p118ta.utdid2.device;

/* loaded from: classes.dex */
public class Device {
    private String imei = "";
    private String imsi = "";
    private String deviceId = "";
    private String utdid = "";
    private long mCreateTimestamp = 0;
    private long mCheckSum = 0;

    public long getCheckSum() {
        return this.mCheckSum;
    }

    public long getCreateTimestamp() {
        return this.mCreateTimestamp;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getImei() {
        return this.imei;
    }

    public String getImsi() {
        return this.imsi;
    }

    public String getUtdid() {
        return this.utdid;
    }

    public void setCheckSum(long j11) {
        this.mCheckSum = j11;
    }

    public void setCreateTimestamp(long j11) {
        this.mCreateTimestamp = j11;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setImei(String str) {
        this.imei = str;
    }

    public void setImsi(String str) {
        this.imsi = str;
    }

    public void setUtdid(String str) {
        this.utdid = str;
    }
}
