package com.alibaba.aliexpress.painter.util;

import java.util.Random;

/* loaded from: classes.dex */
public abstract class ImageRateUtil {

    /* renamed from: a */
    public static final Random f13964a = new Random();

    /* renamed from: b */
    public static volatile boolean f13965b = false;

    public enum Rate {
        IMAGE_RECODE(100),
        IMAGE_RECODE_ERR_B(10000),
        IMAGE_RECODE_ERR_A(10000),
        RATE_1(1),
        RATE_10(10),
        RATE_100(100),
        RATE_1000(1000);

        int rate;

        Rate(int i11) {
            this.rate = i11;
        }

        public int getRate() {
            return this.rate;
        }
    }

    /* renamed from: a */
    public static boolean m17274a(Rate rate) {
        if (f13965b) {
            return true;
        }
        return rate.getRate() > 0 && f13964a.nextInt(10000) / rate.getRate() == 0;
    }
}
