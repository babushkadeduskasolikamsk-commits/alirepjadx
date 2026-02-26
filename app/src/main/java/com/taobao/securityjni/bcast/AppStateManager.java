package com.taobao.securityjni.bcast;

import android.content.Intent;
import java.lang.reflect.Array;
import java.util.ArrayList;
import kotlin.UByte;

@Deprecated
/* loaded from: classes5.dex */
public class AppStateManager {
    public static final String DNS_ACTION = "setaobao.bbox.DNS";
    public static final String EXTRA_DNS_IP = "IPAddress";
    public static final String EXTRA_DNS_LOCAL = "DNSinfolocal";
    public static final String EXTRA_DNS_NET = "DNSinfonet";
    public static final String EXTRA_RT = "RTinfo";
    public static final String EXTRA_SPITEP = "SPITEPinfo";
    private static final int IPV4_SIZE = 4;
    public static int Init = 0;
    public static final String RT_ACTION = "setaobao.bbox.RT";
    public static final int RT_VALUE_100_PERMISSION = 10;
    public static final int RT_VALUE_INVALID = -1;
    public static final int RT_VALUE_LIKELY_1 = 1;
    public static final int RT_VALUE_LIKELY_2 = 2;
    public static final int RT_VALUE_LIKELY_3 = 3;
    public static final int RT_VALUE_LIKELY_4 = 4;
    public static final int RT_VALUE_LIKELY_5 = 5;
    public static final int RT_VALUE_LIKELY_6 = 6;
    public static final int RT_VALUE_LIKELY_7 = 7;
    public static final int RT_VALUE_LIKELY_8 = 8;
    public static final int RT_VALUE_LIKELY_9 = 9;
    public static final int RT_VALUE_UNDETECTABLE = 0;
    public static final String SPITEP_ACTION = "setaobao.bbox.SPITEP";
    public static final int SPITEP_VALUE_NS_0 = 0;
    public static final int SPITEP_VALUE_NS_1 = 1;
    public static final int SPITEP_VALUE_NS_2 = 2;
    public static final int SPITEP_VALUE_NS_3 = 3;

    public static class DoaminIP {

        /* renamed from: ip */
        public byte[][] f38562ip;
        public String name;

        private String IpToString() {
            StringBuilder sb2 = new StringBuilder();
            if (this.f38562ip == null) {
                return "null";
            }
            int i11 = 0;
            while (true) {
                byte[][] bArr = this.f38562ip;
                if (i11 >= bArr.length) {
                    return sb2.toString();
                }
                byte[] bArr2 = bArr[i11];
                sb2.append("ip[");
                sb2.append(i11);
                sb2.append("]=");
                if (bArr2 != null) {
                    for (int i12 = 0; i12 < bArr2.length; i12++) {
                        sb2.append(bArr2[i12] & UByte.MAX_VALUE);
                        if (i12 != bArr2.length - 1) {
                            sb2.append(':');
                        }
                    }
                } else {
                    sb2.append("null");
                }
                sb2.append("  ");
                i11++;
            }
        }

        public String toString() {
            return "DoaminIP [name=" + this.name + ", ip=" + IpToString() + "]";
        }
    }

    public static final ArrayList<DoaminIP> parserDomainIP(Intent intent) {
        byte[] byteArrayExtra = intent.getByteArrayExtra(EXTRA_DNS_IP);
        byte[][] bArr = null;
        if (byteArrayExtra == null) {
            return null;
        }
        ArrayList<DoaminIP> arrayList = new ArrayList<>();
        int i11 = 0;
        while (i11 < byteArrayExtra.length) {
            int i12 = byteArrayExtra[i11] & UByte.MAX_VALUE;
            String str = new String(byteArrayExtra, i11 + 1, i12);
            int i13 = i11 + i12;
            int i14 = i13 + 1;
            int i15 = byteArrayExtra[i14] & UByte.MAX_VALUE;
            int i16 = i14 + i15;
            if (i16 > byteArrayExtra.length - 1) {
                break;
            }
            int i17 = i15 / 4;
            if (i17 > 0) {
                bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i17, 4);
                for (int i18 = 0; i18 < i17; i18++) {
                    System.arraycopy(byteArrayExtra, i13 + 2 + (i18 * 4), bArr[i18], 0, 4);
                }
            }
            i11 = i16 + 1;
            DoaminIP doaminIP = new DoaminIP();
            doaminIP.name = str;
            doaminIP.f38562ip = bArr;
            arrayList.add(doaminIP);
        }
        return arrayList;
    }
}
