package anet.channel.entity;

import android.text.TextUtils;
import anet.channel.AbstractC3018e;
import anet.channel.strategy.ConnProtocol;
import com.taobao.orange.OConstant;
import java.util.HashMap;
import java.util.Map;
import p178e5.AbstractC14154d;

/* loaded from: classes.dex */
public class ConnType {

    /* renamed from: d */
    public static ConnType f10980d = new ConnType(OConstant.HTTP);

    /* renamed from: e */
    public static ConnType f10981e = new ConnType("https");

    /* renamed from: f */
    public static Map f10982f = new HashMap();

    /* renamed from: a */
    public int f10983a;

    /* renamed from: b */
    public String f10984b;

    /* renamed from: c */
    public String f10985c;

    @Deprecated
    public enum TypeLevel {
        SPDY,
        HTTP
    }

    public ConnType(String str) {
        this.f10985c = str;
    }

    /* renamed from: a */
    public static int m14196a(ConnType connType, ConnType connType2) {
        return connType.m14198b() - connType2.m14198b();
    }

    /* renamed from: l */
    public static ConnType m14197l(ConnProtocol connProtocol) {
        if (connProtocol == null) {
            return null;
        }
        if (OConstant.HTTP.equalsIgnoreCase(connProtocol.protocol)) {
            return f10980d;
        }
        if ("https".equalsIgnoreCase(connProtocol.protocol)) {
            return f10981e;
        }
        synchronized (f10982f) {
            try {
                if (f10982f.containsKey(connProtocol)) {
                    return (ConnType) f10982f.get(connProtocol);
                }
                ConnType connType = new ConnType(connProtocol.toString());
                connType.f10984b = connProtocol.publicKey;
                if ("http2".equalsIgnoreCase(connProtocol.protocol)) {
                    connType.f10983a |= 8;
                } else if ("spdy".equalsIgnoreCase(connProtocol.protocol)) {
                    connType.f10983a |= 2;
                } else if ("h2s".equals(connProtocol.protocol)) {
                    connType.f10983a = 40;
                } else if ("quic".equalsIgnoreCase(connProtocol.protocol)) {
                    connType.f10983a = 12;
                } else if ("quicplain".equalsIgnoreCase(connProtocol.protocol)) {
                    connType.f10983a = 32780;
                }
                if (connType.f10983a == 0) {
                    return null;
                }
                if (!TextUtils.isEmpty(connProtocol.publicKey)) {
                    connType.f10983a |= 128;
                    if ("1rtt".equalsIgnoreCase(connProtocol.rtt)) {
                        connType.f10983a |= 8192;
                    } else {
                        if (!"0rtt".equalsIgnoreCase(connProtocol.rtt)) {
                            return null;
                        }
                        connType.f10983a |= 4096;
                    }
                }
                f10982f.put(connProtocol, connType);
                return connType;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public final int m14198b() {
        int i11 = this.f10983a;
        if ((i11 & 8) != 0) {
            return 0;
        }
        return (i11 & 2) != 0 ? 1 : 2;
    }

    /* renamed from: c */
    public int m14199c() {
        return this.f10983a;
    }

    /* renamed from: d */
    public int m14200d(boolean z11) {
        if ("cdn".equals(this.f10984b)) {
            return 1;
        }
        if (AbstractC3018e.m14181e() == ENV.TEST) {
            return 0;
        }
        if ("open".equals(this.f10984b)) {
            return z11 ? 11 : 10;
        }
        if ("acs".equals(this.f10984b)) {
            return z11 ? 4 : 3;
        }
        return -1;
    }

    /* renamed from: e */
    public int m14201e() {
        return (equals(f10980d) || equals(f10981e)) ? AbstractC14154d.f41844b : AbstractC14154d.f41843a;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ConnType)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return this.f10985c.equals(((ConnType) obj).f10985c);
    }

    /* renamed from: f */
    public TypeLevel m14202f() {
        return m14204h() ? TypeLevel.HTTP : TypeLevel.SPDY;
    }

    /* renamed from: g */
    public boolean m14203g() {
        return this.f10983a == 40;
    }

    /* renamed from: h */
    public boolean m14204h() {
        return equals(f10980d) || equals(f10981e);
    }

    /* renamed from: i */
    public boolean m14205i() {
        return "auto".equals(this.f10984b);
    }

    /* renamed from: j */
    public boolean m14206j() {
        return (this.f10983a & 4) != 0;
    }

    /* renamed from: k */
    public boolean m14207k() {
        int i11 = this.f10983a;
        return (i11 & 128) != 0 || (i11 & 32) != 0 || i11 == 12 || equals(f10981e);
    }

    public String toString() {
        return this.f10985c;
    }
}
