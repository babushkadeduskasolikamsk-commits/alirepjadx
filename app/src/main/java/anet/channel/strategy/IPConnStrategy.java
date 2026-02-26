package anet.channel.strategy;

import android.text.TextUtils;
import anet.channel.strategy.AbstractC3054j;
import java.io.Serializable;

/* loaded from: classes.dex */
class IPConnStrategy implements InterfaceC3046b, Serializable {
    public static final int SOURCE_AMDC = 0;
    public static final int SOURCE_CUSTOMIZED = 2;
    public static final int SOURCE_LOCAL_DNS = 1;
    public static final int TYPE_IP_TO_HOST = -1;
    public static final int TYPE_NORMAL = 1;
    public static final int TYPE_STATIC_BANDWITDH = 0;
    private static final long serialVersionUID = -2492035520806142510L;
    public volatile int cto;
    public volatile int heartbeat;

    /* renamed from: ip */
    public final String f11093ip;
    transient boolean isToRemove;
    public final int port;
    public final ConnProtocol protocol;
    public volatile int retry;
    public volatile int rto;
    volatile int ipType = 1;
    volatile int ipSource = 1;

    private IPConnStrategy(String str, int i11, ConnProtocol connProtocol, int i12, int i13, int i14, int i15) {
        this.f11093ip = str;
        this.port = i11;
        this.protocol = connProtocol;
        this.cto = i12;
        this.rto = i13;
        this.retry = i14;
        this.heartbeat = i15;
    }

    public static IPConnStrategy create(String str, AbstractC3054j.a aVar) {
        ConnProtocol connProtocolValueOf = ConnProtocol.valueOf(aVar);
        if (connProtocolValueOf == null) {
            return null;
        }
        return create(str, aVar.f11130a, connProtocolValueOf, aVar.f11132c, aVar.f11133d, aVar.f11134e, aVar.f11135f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof IPConnStrategy)) {
            IPConnStrategy iPConnStrategy = (IPConnStrategy) obj;
            if (this.port == iPConnStrategy.port && this.f11093ip.equals(iPConnStrategy.f11093ip) && this.protocol.equals(iPConnStrategy.protocol)) {
                return true;
            }
        }
        return false;
    }

    @Override // anet.channel.strategy.InterfaceC3046b
    public int getConnectionTimeout() {
        return this.cto;
    }

    @Override // anet.channel.strategy.InterfaceC3046b
    public int getHeartbeat() {
        return this.heartbeat;
    }

    @Override // anet.channel.strategy.InterfaceC3046b
    public String getIp() {
        return this.f11093ip;
    }

    @Override // anet.channel.strategy.InterfaceC3046b
    public int getIpSource() {
        return this.ipSource;
    }

    @Override // anet.channel.strategy.InterfaceC3046b
    public int getIpType() {
        return this.ipType;
    }

    @Override // anet.channel.strategy.InterfaceC3046b
    public int getPort() {
        return this.port;
    }

    @Override // anet.channel.strategy.InterfaceC3046b
    public ConnProtocol getProtocol() {
        return this.protocol;
    }

    @Override // anet.channel.strategy.InterfaceC3046b
    public int getReadTimeout() {
        return this.rto;
    }

    @Override // anet.channel.strategy.InterfaceC3046b
    public int getRetryTimes() {
        return this.retry;
    }

    public int getUniqueId() {
        return hashCode();
    }

    public int hashCode() {
        return ((((527 + this.f11093ip.hashCode()) * 31) + this.port) * 31) + this.protocol.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append('{');
        sb2.append(this.f11093ip);
        if (this.ipType == 0) {
            sb2.append("(*)");
        }
        sb2.append(' ');
        sb2.append(this.port);
        sb2.append(' ');
        sb2.append(this.protocol);
        sb2.append('}');
        return sb2.toString();
    }

    public static IPConnStrategy create(String str, int i11, ConnProtocol connProtocol, int i12, int i13, int i14, int i15) {
        if (TextUtils.isEmpty(str) || connProtocol == null || i11 <= 0) {
            return null;
        }
        return new IPConnStrategy(str, i11, connProtocol, i12, i13, i14, i15);
    }
}
