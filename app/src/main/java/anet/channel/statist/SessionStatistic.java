package anet.channel.statist;

import anet.channel.strategy.InterfaceC3046b;
import org.json.JSONObject;
import p178e5.C14151a;
import p424n5.C19388a;

@Monitor(module = "networkPrefer", monitorPoint = "session")
/* loaded from: classes.dex */
public class SessionStatistic extends StatObject {
    public static int maxRetryTime;

    @Measure
    public long ackTime;

    @Measure(max = 15000.0d)
    public long authTime;

    @Measure
    public long cfRCount;

    @Dimension
    public String closeReason;

    @Measure(max = 15000.0d, name = "connTime")
    public long connectionTime;

    @Dimension(name = "protocolType")
    public String conntype;

    @Dimension
    public long errorCode;

    @Dimension
    public String host;

    @Measure
    public long inceptCount;

    /* renamed from: ip */
    @Dimension
    public String f11065ip;

    @Dimension
    public int ipRefer;

    @Dimension
    public int ipType;

    @Dimension
    public boolean isBackground;

    @Dimension
    public long isKL;

    @Dimension
    public String isTunnel;

    @Measure
    public int lastPingInterval;

    @Dimension
    public String netType;

    @Measure
    public long pRate;

    @Dimension
    public int port;

    @Measure
    public long ppkgCount;

    @Measure
    public long recvSizeCount;

    @Dimension
    public int ret;

    @Dimension
    public long retryTimes;

    @Dimension
    public int sdkv;

    @Measure
    public long sendSizeCount;

    @Measure(max = 15000.0d)
    public long sslCalTime;

    @Measure(max = 15000.0d)
    public long sslTime;

    @Dimension
    public int isProxy = 0;

    @Dimension
    public JSONObject extra = null;

    @Measure(max = 86400.0d)
    public long liveTime = 0;

    @Measure(constantValue = 1.0d)
    public long requestCount = 1;

    @Measure(constantValue = 0.0d)
    public long stdRCount = 1;
    public boolean isCommitted = false;

    public SessionStatistic(C14151a c14151a) {
        this.ipRefer = 0;
        this.ipType = 1;
        if (c14151a == null) {
            return;
        }
        this.f11065ip = c14151a.m50082e();
        this.port = c14151a.m50083f();
        InterfaceC3046b interfaceC3046b = c14151a.f41835a;
        if (interfaceC3046b != null) {
            this.ipRefer = interfaceC3046b.getIpSource();
            this.ipType = c14151a.f41835a.getIpType();
        }
        this.pRate = c14151a.m50080c();
        this.conntype = c14151a.m50078a().toString();
        this.retryTimes = c14151a.f41838d;
        maxRetryTime = c14151a.f41839e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        if (r3 != (-2601)) goto L14;
     */
    @Override // anet.channel.statist.StatObject
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean beforeCommit() {
        /*
            r7 = this;
            int r0 = r7.ret
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L52
            long r3 = r7.retryTimes
            int r0 = anet.channel.statist.SessionStatistic.maxRetryTime
            long r5 = (long) r0
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 != 0) goto L1d
            long r3 = r7.errorCode
            r5 = -2613(0xfffffffffffff5cb, double:NaN)
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 == 0) goto L1d
            r5 = -2601(0xfffffffffffff5d7, double:NaN)
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 != 0) goto L52
        L1d:
            boolean r0 = anet.channel.util.ALog.m14361g(r2)
            if (r0 == 0) goto L51
            long r3 = r7.retryTimes
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            int r3 = anet.channel.statist.SessionStatistic.maxRetryTime
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            long r4 = r7.errorCode
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            r5 = 5
            java.lang.Object[] r5 = new java.lang.Object[r5]
            r5[r1] = r0
            java.lang.String r0 = "maxRetryTime"
            r5[r2] = r0
            r0 = 2
            r5[r0] = r3
            java.lang.String r0 = "errorCode"
            r2 = 3
            r5[r2] = r0
            r0 = 4
            r5[r0] = r4
            java.lang.String r0 = "SessionStat no need commit"
            r2 = 0
            java.lang.String r3 = "retry:"
            anet.channel.util.ALog.m14357c(r0, r2, r3, r5)
        L51:
            return r1
        L52:
            boolean r0 = r7.isCommitted
            if (r0 == 0) goto L57
            return r1
        L57:
            r7.isCommitted = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: anet.channel.statist.SessionStatistic.beforeCommit():boolean");
    }

    public C19388a getAlarmObject() {
        C19388a c19388a = new C19388a();
        c19388a.f56880e = "networkPrefer";
        c19388a.f56881f = "connect_succ_rate";
        boolean z11 = this.ret != 0;
        c19388a.f56876a = z11;
        if (z11) {
            c19388a.f56877b = this.closeReason;
            return c19388a;
        }
        c19388a.f56878c = String.valueOf(this.errorCode);
        return c19388a;
    }
}
