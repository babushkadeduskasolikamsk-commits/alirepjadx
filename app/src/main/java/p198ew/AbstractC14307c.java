package p198ew;

import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.open.aweme.authorize.model.Authorization;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

/* renamed from: ew.c */
/* loaded from: classes4.dex */
public abstract class AbstractC14307c {
    /* renamed from: a */
    public static String[] m50456a(String[] strArr) {
        if (strArr != null) {
            try {
                if (strArr.length > 0) {
                    return (String[]) new HashSet(new ArrayList(Arrays.asList(strArr))).toArray(new String[0]);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return strArr;
    }

    /* renamed from: b */
    public static void m50457b(Authorization.Request request) {
        String[] strArrM50456a;
        String[] strArrSplit;
        if (request == null) {
            return;
        }
        String str = request.scope;
        if (str != null) {
            request.scope = str.replace(" ", "");
        }
        String str2 = request.optionalScope1;
        if (str2 != null) {
            request.optionalScope1 = str2.replace(" ", "");
        }
        String str3 = request.optionalScope0;
        if (str3 != null) {
            request.optionalScope0 = str3.replace(" ", "");
        }
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(request.scope) && (strArrSplit = request.scope.split(",")) != null) {
            for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                if (!TextUtils.isEmpty(strArrSplit[i11])) {
                    if (sb2.length() > 0) {
                        sb2.append(",");
                    }
                    sb2.append(strArrSplit[i11]);
                }
            }
        }
        if (!TextUtils.isEmpty(request.optionalScope1)) {
            String[] strArrSplit2 = request.optionalScope1.split(",");
            for (int i12 = 0; i12 < strArrSplit2.length; i12++) {
                if (!TextUtils.isEmpty(strArrSplit2[i12]) && sb2.length() > 0) {
                    sb2.append(",");
                    sb2.append(strArrSplit2[i12]);
                }
            }
        }
        if (!TextUtils.isEmpty(request.optionalScope0)) {
            String[] strArrSplit3 = request.optionalScope0.split(",");
            for (int i13 = 0; i13 < strArrSplit3.length; i13++) {
                if (!TextUtils.isEmpty(strArrSplit3[i13])) {
                    if (sb2.length() > 0) {
                        sb2.append(",");
                    }
                    sb2.append(strArrSplit3[i13]);
                }
            }
        }
        String string = sb2.toString();
        if (TextUtils.isEmpty(string) || (strArrM50456a = m50456a(string.split(","))) == null || strArrM50456a.length <= 0) {
            return;
        }
        StringBuilder sb3 = new StringBuilder();
        for (String str4 : strArrM50456a) {
            if (!TextUtils.isEmpty(str4)) {
                if (sb3.length() > 0) {
                    sb3.append(",");
                }
                sb3.append(str4);
            }
        }
        request.scope = sb3.toString();
    }

    /* renamed from: c */
    public static void m50458c(View view, int i11) {
        if (view == null || view.getVisibility() == i11 || !m50459d(i11)) {
            return;
        }
        view.setVisibility(i11);
    }

    /* renamed from: d */
    public static boolean m50459d(int i11) {
        return i11 == 0 || i11 == 8 || i11 == 4;
    }
}
