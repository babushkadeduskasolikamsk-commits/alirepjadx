package com.alibaba.aliexpress.gundam.ocean;

import com.aliexpress.service.utils.AbstractC8184c;
import java.util.Random;

/* renamed from: com.alibaba.aliexpress.gundam.ocean.b */
/* loaded from: classes.dex */
public abstract class AbstractC4060b {

    /* renamed from: a */
    public static final Random f13847a = new Random();

    /* renamed from: a */
    public static String m17052a() {
        long jLongValue = Long.valueOf(String.valueOf(System.currentTimeMillis()).substring(3)).longValue();
        int iNextInt = f13847a.nextInt(999) + 1;
        return AbstractC8184c.m30850a(Long.valueOf(new StringBuilder(jLongValue + "" + iNextInt + (((int) ((jLongValue % iNextInt) % 9)) + 1)).reverse().toString()).longValue());
    }
}
