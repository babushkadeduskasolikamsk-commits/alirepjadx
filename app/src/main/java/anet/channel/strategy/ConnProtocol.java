package anet.channel.strategy;

import android.text.TextUtils;
import anet.channel.strategy.AbstractC3054j;
import com.taobao.orange.OConstant;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class ConnProtocol implements Serializable {
    private static final long serialVersionUID = -3523201990674557001L;
    final int isHttp;
    public final String name;
    public final String protocol;
    public final String publicKey;
    public final String rtt;
    private static Map<String, ConnProtocol> protocolMap = new HashMap();
    public static final ConnProtocol HTTP = valueOf(OConstant.HTTP, null, null);
    public static final ConnProtocol HTTPS = valueOf("https", null, null);

    private ConnProtocol(String str, String str2, String str3, String str4) {
        this.name = str;
        this.protocol = str2;
        this.rtt = str3;
        this.publicKey = str4;
        this.isHttp = (OConstant.HTTP.equalsIgnoreCase(str2) || "https".equalsIgnoreCase(str2)) ? 1 : 0;
    }

    private static String buildName(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str3)) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(18);
        sb2.append(str);
        if (TextUtils.isEmpty(str2)) {
            sb2.append("_0rtt");
        } else {
            sb2.append("_");
            sb2.append(str2);
        }
        sb2.append("_");
        sb2.append(str3);
        return sb2.toString();
    }

    public static ConnProtocol valueOf(AbstractC3054j.a aVar) {
        if (aVar == null) {
            return null;
        }
        return valueOf(aVar.f11131b, aVar.f11136g, aVar.f11137h);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ConnProtocol)) {
            return false;
        }
        return this.name.equals(((ConnProtocol) obj).name);
    }

    public int hashCode() {
        int iHashCode = 527 + this.protocol.hashCode();
        String str = this.rtt;
        if (str != null) {
            iHashCode = (iHashCode * 31) + str.hashCode();
        }
        String str2 = this.publicKey;
        return str2 != null ? (iHashCode * 31) + str2.hashCode() : iHashCode;
    }

    public String toString() {
        return this.name;
    }

    @Deprecated
    public static ConnProtocol valueOf(String str, String str2, String str3, @Deprecated boolean z11) {
        return valueOf(str, str2, str3);
    }

    public static ConnProtocol valueOf(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strBuildName = buildName(str, str2, str3);
        synchronized (protocolMap) {
            try {
                if (protocolMap.containsKey(strBuildName)) {
                    return protocolMap.get(strBuildName);
                }
                ConnProtocol connProtocol = new ConnProtocol(strBuildName, str, str2, str3);
                protocolMap.put(strBuildName, connProtocol);
                return connProtocol;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
