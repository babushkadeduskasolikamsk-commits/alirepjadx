package fc0;

import mtopsdk.xstate.NetworkClassEnum;

/* renamed from: fc0.a */
/* loaded from: classes6.dex */
public abstract class AbstractC14467a {
    /* renamed from: a */
    public static NetworkClassEnum m50931a(int i11) {
        if (i11 == 20) {
            return NetworkClassEnum.NET_5G;
        }
        switch (i11) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return NetworkClassEnum.NET_2G;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return NetworkClassEnum.NET_3G;
            case 13:
                return NetworkClassEnum.NET_4G;
            default:
                return NetworkClassEnum.NET_UNKONWN;
        }
    }

    /* renamed from: b */
    public static String m50932b(int i11) {
        switch (i11) {
            case 1:
                return "GPRS";
            case 2:
                return "EDGE";
            case 3:
                return "UMTS";
            case 4:
                return "CDMA";
            case 5:
                return "CDMA - EvDo rev. 0";
            case 6:
                return "CDMA - EvDo rev. A";
            case 7:
                return "CDMA - 1xRTT";
            case 8:
                return "HSDPA";
            case 9:
                return "HSUPA";
            case 10:
                return "HSPA";
            case 11:
                return "iDEN";
            case 12:
                return "CDMA - EvDo rev. B";
            case 13:
                return "LTE";
            case 14:
                return "CDMA - eHRPD";
            case 15:
                return "HSPA+";
            default:
                return "UNKNOWN";
        }
    }
}
