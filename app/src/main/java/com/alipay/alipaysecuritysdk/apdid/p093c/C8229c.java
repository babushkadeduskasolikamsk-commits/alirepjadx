package com.alipay.alipaysecuritysdk.apdid.p093c;

import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/* renamed from: com.alipay.alipaysecuritysdk.apdid.c.c */
/* loaded from: classes.dex */
public final class C8229c {
    /* renamed from: a */
    public static boolean m30951a(List<String> list) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        simpleDateFormat.setLenient(false);
        int iRandom = (int) (Math.random() * 24.0d * 60.0d * 60.0d);
        try {
            for (String str : list) {
                if (str != null) {
                    String[] strArrSplit = str.split("&");
                    if (strArrSplit.length == 2) {
                        Date date = new Date();
                        Date date2 = simpleDateFormat.parse(strArrSplit[0] + " 00:00:00");
                        Date date3 = simpleDateFormat.parse(strArrSplit[1] + " 23:59:59");
                        simpleDateFormat.format(date2);
                        simpleDateFormat.format(date3);
                        Calendar calendar = Calendar.getInstance();
                        calendar.setTime(date3);
                        calendar.add(13, iRandom);
                        Date time = calendar.getTime();
                        simpleDateFormat.format(time);
                        if (date.after(date2) && date.before(time)) {
                            return true;
                        }
                    } else {
                        continue;
                    }
                }
            }
        } catch (Throwable th2) {
            C8256b.m31038a("SEC_SDK-tool", "unexpected error happened while judge whether now is in rush hour.", th2);
        }
        return false;
    }
}
