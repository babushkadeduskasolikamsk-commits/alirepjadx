package anet.channel.statist;

import anet.channel.AbstractC3021h;
import anet.channel.status.NetworkStatusHelper;
import org.json.JSONException;
import org.json.JSONObject;

@Monitor(module = "networkPrefer", monitorPoint = "conn_stat")
/* loaded from: classes.dex */
public class SessionConnStat extends StatObject {

    @Dimension
    public String errorCode;

    @Dimension
    public String errorMsg;

    @Dimension
    public StringBuilder errorTrace;

    @Dimension
    public JSONObject extra;

    @Dimension
    public String host;

    /* renamed from: ip */
    @Dimension
    public String f11064ip;

    @Dimension
    public int port;

    @Dimension
    public String protocolType;

    @Dimension
    public int ret;

    @Dimension
    public String unit;

    @Dimension
    public int ipRefer = 0;

    @Dimension
    public int ipType = 1;

    @Dimension
    public double lng = 90000.0d;

    @Dimension
    public double lat = 90000.0d;

    @Dimension
    public float accuracy = -1.0f;

    @Dimension
    public int isProxy = 0;

    @Measure(max = 60000.0d)
    public long totalTime = 0;

    @Measure(max = 60000.0d)
    public long authTime = 0;
    public volatile boolean isCommited = false;
    public volatile long start = 0;
    public volatile long startConnect = 0;

    @Dimension
    public String netType = NetworkStatusHelper.m14279d();

    @Dimension
    public String bssid = NetworkStatusHelper.m14285j();

    @Dimension
    public int roaming = NetworkStatusHelper.m14290o() ? 1 : 0;

    @Dimension
    public String mnc = NetworkStatusHelper.m14282g();

    @Dimension
    public int retryTimes = -1;

    public void appendErrorTrace(int i11) {
        if (this.errorTrace == null) {
            this.errorTrace = new StringBuilder();
        }
        if (this.errorTrace.length() > 0) {
            this.errorTrace.append(",");
        }
        StringBuilder sb2 = this.errorTrace;
        sb2.append(i11);
        sb2.append("=");
        sb2.append(System.currentTimeMillis() - this.startConnect);
    }

    @Override // anet.channel.statist.StatObject
    public boolean beforeCommit() {
        if (this.isCommited) {
            return false;
        }
        this.isCommited = true;
        return true;
    }

    public void putExtra(String str, Object obj) throws JSONException {
        try {
            if (this.extra == null) {
                this.extra = new JSONObject();
            }
            this.extra.put(str, obj);
        } catch (JSONException unused) {
        }
    }

    public void syncValueFromSession(AbstractC3021h abstractC3021h) {
        SessionStatistic sessionStatistic = abstractC3021h.mSessionStat;
        this.f11064ip = sessionStatistic.f11065ip;
        this.port = sessionStatistic.port;
        this.ipRefer = sessionStatistic.ipRefer;
        this.ipType = sessionStatistic.ipType;
        this.protocolType = sessionStatistic.conntype;
        this.host = sessionStatistic.host;
        this.isProxy = sessionStatistic.isProxy;
        this.authTime = sessionStatistic.authTime;
        String unit = abstractC3021h.getUnit();
        this.unit = unit;
        if (unit == null && this.ipRefer == 1) {
            this.unit = "LocalDNS";
        }
    }
}
