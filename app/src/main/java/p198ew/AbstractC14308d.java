package p198ew;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: ew.d */
/* loaded from: classes4.dex */
public abstract class AbstractC14308d {
    /* renamed from: a */
    public static List m50460a(Context context, String str) throws PackageManager.NameNotFoundException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 64);
            ArrayList arrayList = new ArrayList();
            Signature[] signatureArr = packageInfo.signatures;
            if (signatureArr != null) {
                for (Signature signature : signatureArr) {
                    arrayList.add(AbstractC14306b.m50455b(signature.toByteArray()));
                }
                return arrayList;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return null;
    }

    /* renamed from: b */
    public static String m50461b(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (i11 != 0) {
                sb2.append(",");
            }
            sb2.append((String) list.get(i11));
        }
        return sb2.toString();
    }

    /* renamed from: c */
    public static boolean m50462c(Context context, String str, String str2) {
        List listM50460a;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && context != null && (listM50460a = m50460a(context, str)) != null && listM50460a.size() > 0) {
            Iterator it = listM50460a.iterator();
            while (it.hasNext()) {
                if (str2.equalsIgnoreCase((String) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }
}
