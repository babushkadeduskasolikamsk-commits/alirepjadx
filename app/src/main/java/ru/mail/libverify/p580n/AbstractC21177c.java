package ru.mail.libverify.p580n;

import com.aliexpress.module.share.service.ShareConstants;

/* renamed from: ru.mail.libverify.n.c */
/* loaded from: classes6.dex */
public abstract class AbstractC21177c {
    /* renamed from: a */
    public static final String m68151a(long j11) {
        if (j11 < 0) {
            return ShareConstants.PARAMS_INVALID;
        }
        long j12 = j11 / 1000;
        String str = "S";
        if (j12 > 10) {
            if (j12 <= 60) {
                long j13 = 5;
                j12 = (j12 / j13) * j13;
            } else {
                if (j12 <= 600) {
                    j12 /= 60;
                } else if (j12 <= 3600) {
                    long j14 = 10;
                    j12 = ((j12 / 60) / j14) * j14;
                } else if (j12 <= 86400) {
                    j12 /= 3600;
                    str = "H";
                } else {
                    j12 /= 86400;
                    str = "D";
                }
                str = "M";
            }
        }
        return str + j12;
    }
}
