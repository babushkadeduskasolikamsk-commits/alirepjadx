package cc;

import android.text.TextUtils;
import kotlin.text.Typography;
import okhttp3.C19728r;
import okhttp3.C19770y;

/* renamed from: cc.a */
/* loaded from: classes4.dex */
public abstract class AbstractC3648a {
    /* renamed from: a */
    public static C19770y m15838a(String str, String[] strArr, String[] strArr2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder(str);
        if (strArr != null && strArr2 != null && strArr.length > 0 && strArr.length == strArr2.length) {
            sb2.append('?');
            String str2 = strArr[0];
            if (str2 != null && strArr2[0] != null) {
                sb2.append(str2);
                sb2.append('=');
                sb2.append(strArr2[0]);
            }
            for (int i11 = 1; i11 < strArr.length; i11++) {
                if (strArr[i11] != null && strArr2[i11] != null) {
                    sb2.append(Typography.amp);
                    sb2.append(strArr[i11]);
                    sb2.append('=');
                    sb2.append(strArr2[i11]);
                }
            }
        }
        return new C19770y.a().m63678l(sb2.toString()).m63670d().m63668b();
    }

    /* renamed from: b */
    public static C19770y m15839b(String str, String[] strArr, String[] strArr2) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C19770y.a aVarM63678l = new C19770y.a().m63678l(str);
        C19728r.a aVar = new C19728r.a();
        if (strArr != null && strArr.length > 0 && strArr2 != null && strArr.length == strArr2.length) {
            for (int i11 = 0; i11 < strArr.length; i11++) {
                String str3 = strArr[i11];
                if (str3 != null && (str2 = strArr2[i11]) != null) {
                    aVar.m63258a(str3, str2);
                }
            }
        }
        return aVarM63678l.m63674h(aVar.m63260c()).m63668b();
    }
}
