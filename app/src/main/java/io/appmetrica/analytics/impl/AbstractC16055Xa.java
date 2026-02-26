package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.coreapi.internal.model.ScreenInfo;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.Xa */
/* loaded from: classes6.dex */
public abstract class AbstractC16055Xa {
    /* renamed from: a */
    public static Object m54428a(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            if (obj.getClass().isArray()) {
                int length = Array.getLength(obj);
                ArrayList arrayList = new ArrayList(length);
                for (int i11 = 0; i11 < length; i11++) {
                    arrayList.add(m54428a(Array.get(obj, i11)));
                }
                return new JSONArray((Collection) arrayList);
            }
            if (obj instanceof Collection) {
                return m54434a((Collection) obj);
            }
            if (!(obj instanceof Map)) {
                if ((obj instanceof Number) && (Double.isInfinite(((Number) obj).doubleValue()) || Double.isNaN(((Number) obj).doubleValue()))) {
                    return null;
                }
                return obj;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                String string = entry.getKey().toString();
                if (string != null) {
                    linkedHashMap.put(string, m54428a(entry.getValue()));
                }
            }
            return new JSONObject(linkedHashMap);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static String m54437b(Map map) {
        if (AbstractC16391kn.m55075a(map)) {
            return null;
        }
        return AndroidUtils.isApiAchieved(19) ? new JSONObject(map).toString() : m54428a((Object) map).toString();
    }

    /* renamed from: c */
    public static HashMap m54439c(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (!JSONObject.NULL.equals(jSONObject)) {
                    HashMap map = new HashMap();
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String strOptString = jSONObject.optString(next);
                        if (strOptString != null) {
                            map.put(next, strOptString);
                        }
                    }
                    return map;
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* renamed from: d */
    public static HashMap m54440d(String str) {
        JSONObject jSONObject = new JSONObject(str);
        if (JSONObject.NULL.equals(jSONObject)) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jSONObject.optString(next);
            if (strOptString != null) {
                map.put(next, strOptString);
            }
        }
        return map;
    }

    /* renamed from: e */
    public static ScreenInfo m54441e(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            return new ScreenInfo(jSONObject.optInt("width"), jSONObject.optInt("height"), jSONObject.optInt("dpi"), (float) jSONObject.optDouble("scaleFactor", 0.0d));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static String m54436b(List list) {
        if (AbstractC16391kn.m55074a((Collection) list)) {
            return null;
        }
        if (AndroidUtils.isApiAchieved(19)) {
            return new JSONArray((Collection) list).toString();
        }
        return m54428a((Object) list).toString();
    }

    /* renamed from: b */
    public static ArrayList m54438b(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                ArrayList arrayList = new ArrayList(jSONArray.length());
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    try {
                        arrayList.add(jSONArray.getString(i11));
                    } catch (Throwable unused) {
                        return arrayList;
                    }
                }
                return arrayList;
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    /* renamed from: a */
    public static JSONArray m54434a(Collection collection) {
        if (collection == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList(collection.size());
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                arrayList.add(m54428a(it.next()));
            }
            return new JSONArray((Collection) arrayList);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static String m54430a(HashMap map) {
        if (map == null) {
            return null;
        }
        if (map.isEmpty()) {
            return "";
        }
        return m54437b(map);
    }

    /* renamed from: a */
    public static HashMap m54433a(String str) {
        if (str == null) {
            return null;
        }
        if (str.isEmpty()) {
            return new HashMap();
        }
        return m54439c(str);
    }

    /* renamed from: a */
    public static JSONArray m54435a(List list) {
        if (AbstractC16391kn.m55074a((Collection) list)) {
            return null;
        }
        if (AndroidUtils.isApiAchieved(19)) {
            return new JSONArray((Collection) list);
        }
        return m54434a((Collection) list);
    }

    /* renamed from: a */
    public static Integer m54427a(JSONObject jSONObject, String str, Integer num) {
        if (jSONObject != null && jSONObject.has(str)) {
            try {
                return Integer.valueOf(jSONObject.getInt(str));
            } catch (Throwable unused) {
            }
        }
        return num;
    }

    /* renamed from: a */
    public static ArrayList m54432a(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            arrayList.add(jSONArray.getString(i11));
        }
        return arrayList;
    }

    /* renamed from: a */
    public static String m54429a(ScreenInfo screenInfo) {
        JSONObject jSONObject;
        if (screenInfo == null) {
            jSONObject = null;
        } else {
            jSONObject = new JSONObject();
            try {
                jSONObject.put("width", screenInfo.getWidth()).put("height", screenInfo.getHeight()).put("dpi", screenInfo.getDpi()).put("scaleFactor", screenInfo.getScaleFactor());
            } catch (Throwable unused) {
            }
        }
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.toString();
    }

    /* renamed from: a */
    public static String m54431a(Map map) {
        if (map == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry entry : map.entrySet()) {
                JSONArray jSONArrayM54435a = m54435a((List) entry.getValue());
                if (jSONArrayM54435a != null) {
                    jSONObject.put((String) entry.getKey(), jSONArrayM54435a.toString());
                }
            }
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }
}
