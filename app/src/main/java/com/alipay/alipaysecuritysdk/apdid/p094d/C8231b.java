package com.alipay.alipaysecuritysdk.apdid.p094d;

import android.annotation.SuppressLint;
import android.content.Context;
import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* renamed from: com.alipay.alipaysecuritysdk.apdid.d.b */
/* loaded from: classes.dex */
public final class C8231b {

    /* renamed from: a */
    Context f25344a;

    public C8231b(Context context) {
        this.f25344a = context;
    }

    @SuppressLint({"SimpleDateFormat"})
    /* renamed from: a */
    public static boolean m30955a() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String[] strArr = {"2017-01-27 2017-01-28", "2017-11-10 2017-11-11", "2017-12-11 2017-12-12"};
        int iRandom = (int) (Math.random() * 24.0d * 60.0d * 60.0d);
        for (int i11 = 0; i11 < 3; i11++) {
            try {
                String[] strArrSplit = strArr[i11].split(" ");
                if (strArrSplit != null && strArrSplit.length == 2) {
                    Date date = new Date();
                    Date date2 = simpleDateFormat.parse(strArrSplit[0] + " 00:00:00");
                    Date date3 = simpleDateFormat.parse(strArrSplit[1] + " 23:59:59");
                    simpleDateFormat.format(date2);
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(date3);
                    calendar.add(13, iRandom);
                    Date time = calendar.getTime();
                    simpleDateFormat.format(time);
                    if (date.after(date2) && date.before(time)) {
                        simpleDateFormat.format(date);
                        return true;
                    }
                    simpleDateFormat.format(date);
                }
            } catch (Throwable th2) {
                C8256b.m31038a("SEC_SDK-apdid", "Unexpected error happened while judge whether now is in rush hour.", th2);
            }
        }
        return false;
    }
}
