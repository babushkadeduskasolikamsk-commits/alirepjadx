package com.google.common.net;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.AbstractC11264l;
import com.google.common.base.AbstractC11267o;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import javax.annotation.CheckForNull;

@Immutable
@Beta
@GwtCompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
public final class HostAndPort implements Serializable {
    private static final int NO_PORT = -1;
    private static final long serialVersionUID = 0;
    private final boolean hasBracketlessColons;
    private final String host;
    private final int port;

    private HostAndPort(String str, int i11, boolean z11) {
        this.host = str;
        this.port = i11;
        this.hasBracketlessColons = z11;
    }

    public static HostAndPort fromHost(String str) throws NumberFormatException {
        HostAndPort hostAndPortFromString = fromString(str);
        AbstractC11267o.m40610k(!hostAndPortFromString.hasPort(), "Host has a port: %s", str);
        return hostAndPortFromString;
    }

    public static HostAndPort fromParts(String str, int i11) throws NumberFormatException {
        AbstractC11267o.m40605f(isValidPort(i11), "Port out of range: %s", i11);
        HostAndPort hostAndPortFromString = fromString(str);
        AbstractC11267o.m40610k(!hostAndPortFromString.hasPort(), "Host has a port: %s", str);
        return new HostAndPort(hostAndPortFromString.host, i11, hostAndPortFromString.hasBracketlessColons);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.common.net.HostAndPort fromString(java.lang.String r7) throws java.lang.NumberFormatException {
        /*
            com.google.common.base.AbstractC11267o.m40615p(r7)
            java.lang.String r0 = "["
            boolean r0 = r7.startsWith(r0)
            r1 = -1
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L19
            java.lang.String[] r0 = getHostAndPortFromBracketedHost(r7)
            r4 = r0[r3]
            r0 = r0[r2]
        L16:
            r5 = r4
            r4 = 0
            goto L3c
        L19:
            r0 = 58
            int r4 = r7.indexOf(r0)
            if (r4 < 0) goto L32
            int r5 = r4 + 1
            int r0 = r7.indexOf(r0, r5)
            if (r0 != r1) goto L32
            java.lang.String r4 = r7.substring(r3, r4)
            java.lang.String r0 = r7.substring(r5)
            goto L16
        L32:
            if (r4 < 0) goto L36
            r0 = 1
            goto L37
        L36:
            r0 = 0
        L37:
            r4 = 0
            r5 = r4
            r4 = r0
            r0 = r5
            r5 = r7
        L3c:
            boolean r6 = com.google.common.base.AbstractC11270r.m40634b(r0)
            if (r6 != 0) goto L81
            java.lang.String r1 = "+"
            boolean r1 = r0.startsWith(r1)
            if (r1 != 0) goto L55
            com.google.common.base.b r1 = com.google.common.base.AbstractC11254b.m40558c()
            boolean r1 = r1.m40565h(r0)
            if (r1 == 0) goto L55
            goto L56
        L55:
            r2 = 0
        L56:
            java.lang.String r1 = "Unparseable port number: %s"
            com.google.common.base.AbstractC11267o.m40610k(r2, r1, r7)
            int r1 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L69
            boolean r0 = isValidPort(r1)
            java.lang.String r2 = "Port number out of range: %s"
            com.google.common.base.AbstractC11267o.m40610k(r0, r2, r7)
            goto L81
        L69:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            int r1 = r7.length()
            java.lang.String r2 = "Unparseable port number: "
            if (r1 == 0) goto L78
            java.lang.String r7 = r2.concat(r7)
            goto L7d
        L78:
            java.lang.String r7 = new java.lang.String
            r7.<init>(r2)
        L7d:
            r0.<init>(r7)
            throw r0
        L81:
            com.google.common.net.HostAndPort r7 = new com.google.common.net.HostAndPort
            r7.<init>(r5, r1, r4)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.net.HostAndPort.fromString(java.lang.String):com.google.common.net.HostAndPort");
    }

    private static String[] getHostAndPortFromBracketedHost(String str) {
        AbstractC11267o.m40610k(str.charAt(0) == '[', "Bracketed host-port string must start with a bracket: %s", str);
        int iIndexOf = str.indexOf(58);
        int iLastIndexOf = str.lastIndexOf(93);
        AbstractC11267o.m40610k(iIndexOf > -1 && iLastIndexOf > iIndexOf, "Invalid bracketed host/port: %s", str);
        String strSubstring = str.substring(1, iLastIndexOf);
        int i11 = iLastIndexOf + 1;
        if (i11 == str.length()) {
            return new String[]{strSubstring, ""};
        }
        AbstractC11267o.m40610k(str.charAt(i11) == ':', "Only a colon may follow a close bracket: %s", str);
        int i12 = iLastIndexOf + 2;
        for (int i13 = i12; i13 < str.length(); i13++) {
            AbstractC11267o.m40610k(Character.isDigit(str.charAt(i13)), "Port must be numeric: %s", str);
        }
        return new String[]{strSubstring, str.substring(i12)};
    }

    private static boolean isValidPort(int i11) {
        return i11 >= 0 && i11 <= 65535;
    }

    public boolean equals(@CheckForNull Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HostAndPort) {
            HostAndPort hostAndPort = (HostAndPort) obj;
            if (AbstractC11264l.m40589a(this.host, hostAndPort.host) && this.port == hostAndPort.port) {
                return true;
            }
        }
        return false;
    }

    public String getHost() {
        return this.host;
    }

    public int getPort() {
        AbstractC11267o.m40620u(hasPort());
        return this.port;
    }

    public int getPortOrDefault(int i11) {
        return hasPort() ? this.port : i11;
    }

    public boolean hasPort() {
        return this.port >= 0;
    }

    public int hashCode() {
        return AbstractC11264l.m40590b(this.host, Integer.valueOf(this.port));
    }

    public HostAndPort requireBracketsForIPv6() {
        AbstractC11267o.m40610k(!this.hasBracketlessColons, "Possible bracketless IPv6 literal: %s", this.host);
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(this.host.length() + 8);
        if (this.host.indexOf(58) >= 0) {
            sb2.append('[');
            sb2.append(this.host);
            sb2.append(']');
        } else {
            sb2.append(this.host);
        }
        if (hasPort()) {
            sb2.append(':');
            sb2.append(this.port);
        }
        return sb2.toString();
    }

    public HostAndPort withDefaultPort(int i11) {
        AbstractC11267o.m40603d(isValidPort(i11));
        return hasPort() ? this : new HostAndPort(this.host, i11, this.hasBracketlessColons);
    }
}
