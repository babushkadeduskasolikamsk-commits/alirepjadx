package p739xb;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* renamed from: xb.b */
/* loaded from: classes4.dex */
public abstract class AbstractC22956b {
    /* renamed from: a */
    public static Map m72776a(String str) {
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("&");
        HashMap map = new HashMap(strArrSplit.length);
        for (String str2 : strArrSplit) {
            String[] strArrSplit2 = str2.split("=");
            map.put(strArrSplit2[0], strArrSplit2[1]);
        }
        return map;
    }

    /* renamed from: b */
    public static String m72777b(Collection collection, String str) {
        return TextUtils.join(str, collection);
    }

    /* renamed from: c */
    public static String m72778c(Map map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(String.format("%s=%s", entry.getKey(), String.valueOf(entry.getValue())));
        }
        return m72777b(arrayList, "&");
    }
}
