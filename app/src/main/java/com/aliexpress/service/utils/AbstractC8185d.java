package com.aliexpress.service.utils;

import android.text.TextUtils;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.aliexpress.service.utils.d */
/* loaded from: classes4.dex */
public abstract class AbstractC8185d {

    /* renamed from: a */
    public static List f25213a = new ArrayList();

    /* renamed from: b */
    public static List f25214b = new ArrayList();

    static {
        f25213a.add("1");
        f25213a.add("yes");
        f25213a.add("y");
        f25213a.add(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        f25214b.add("0");
        f25214b.add("no");
        f25214b.add("n");
        f25214b.add("false");
    }

    /* renamed from: a */
    public static boolean m30852a(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        return f25214b.contains(str.toLowerCase().trim());
    }

    /* renamed from: b */
    public static boolean m30853b(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (f25213a.contains(str.toLowerCase().trim())) {
                return true;
            }
        }
        return false;
    }
}
