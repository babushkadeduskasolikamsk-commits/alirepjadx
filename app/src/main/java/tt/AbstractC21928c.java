package tt;

import android.text.TextUtils;
import com.aliexpress.module.share.service.ShareLog;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import p670v7.C22424e;

/* renamed from: tt.c */
/* loaded from: classes4.dex */
public abstract class AbstractC21928c {
    /* renamed from: a */
    public static void m70016a(Random random, List list, String str) {
        String str2;
        String str3 = new SimpleDateFormat("yyyyMMDDhhmmss", Locale.getDefault()).format(Calendar.getInstance().getTime()) + "_" + random.nextInt(1000) + "_" + random.nextInt(1000);
        if (str == null) {
            str2 = null;
        } else if (str.endsWith(".mp4")) {
            str2 = str3 + ".mp4";
        } else {
            str2 = str3 + ".jpg";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(AbstractC8160a.m30717b().getExternalCacheDir());
        String str4 = File.separator;
        sb2.append(str4);
        File file = new File(sb2.toString(), "AliExpress");
        if (!file.exists()) {
            file.mkdirs();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file2 = new File(file + str4 + str2);
        try {
            C22424e.m71564s().m71583m(str, file2);
        } catch (Exception e11) {
            e11.printStackTrace();
            AbstractC8190i.m30863a(ShareLog.TAG, "download fail, error = " + e11.getMessage(), new Object[0]);
        }
        list.add(file2.getAbsolutePath());
    }

    /* renamed from: b */
    public static List m70017b(String str) {
        String string = AbstractC8160a.m30717b().getSharedPreferences("db_video_ar", 32768).getString(str, null);
        Random random = new Random(System.currentTimeMillis());
        ArrayList arrayList = new ArrayList();
        if (string != null || TextUtils.isEmpty(str)) {
            arrayList.add(string);
            return arrayList;
        }
        for (String str2 : str.split(",")) {
            AbstractC8190i.m30863a(ShareLog.TAG, "start download pic", new Object[0]);
            m70016a(random, arrayList, str2);
        }
        return arrayList;
    }
}
