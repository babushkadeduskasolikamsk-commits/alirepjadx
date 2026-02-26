package com.alibaba.sky.util;

import java.util.Random;

/* loaded from: classes4.dex */
public abstract class SkyRateUtil {

    /* renamed from: a */
    public static final Random f16227a = new Random();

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
    public static boolean m18836a(Rate rate) {
        return rate.getRate() > 0 && f16227a.nextInt(10000) / rate.getRate() == 0;
    }
}
