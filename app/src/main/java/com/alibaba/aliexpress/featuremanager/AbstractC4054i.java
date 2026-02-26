package com.alibaba.aliexpress.featuremanager;

/* renamed from: com.alibaba.aliexpress.featuremanager.i */
/* loaded from: classes3.dex */
public abstract class AbstractC4054i {
    /* renamed from: a */
    public static final String m16962a(int i11) {
        if (i11 == 0) {
            return "NOT_NEEDED";
        }
        if (i11 == 1) {
            return "NOT_HANDLED";
        }
        if (i11 == 2) {
            return "ACCEPTED";
        }
        if (i11 == 3) {
            return "REJECTED";
        }
        return "UNKNOWN(" + i11 + ')';
    }

    /* renamed from: b */
    public static final String m16963b(int i11) {
        switch (i11) {
            case -1:
                return "UNKNOWN(" + i11 + ')';
            case 0:
                return "0_to_200K";
            case 1:
                return "200K_to_500K";
            case 2:
                return "500K_to_1M";
            case 3:
                return "1M_to_3M";
            case 4:
                return "3M_to_5M";
            case 5:
                return "5M_to_7M";
            case 6:
                return "7M_to_10M";
            case 7:
                return "10M_to_50M";
            case 8:
                return "50M_to_MAX";
            default:
                return "UNKNOWN(" + i11 + ')';
        }
    }

    /* renamed from: c */
    public static final String m16964c(int i11) {
        if (i11 == 0) {
            return "ALREADY_INSTALLED";
        }
        if (i11 == 1) {
            return "INSTALLED";
        }
        if (i11 == 2) {
            return "FAILED";
        }
        if (i11 == 3) {
            return "CANCELED";
        }
        return "UNKNOWN(" + i11 + ')';
    }
}
