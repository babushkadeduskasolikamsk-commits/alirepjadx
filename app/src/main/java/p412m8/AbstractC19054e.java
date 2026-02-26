package p412m8;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import p243g8.AbstractC14777d;
import p261h8.AbstractC15061f;
import p412m8.AbstractC19050a;

/* renamed from: m8.e */
/* loaded from: classes4.dex */
public abstract class AbstractC19054e {
    /* renamed from: a */
    public static boolean m61090a(JSONObject jSONObject) {
        if (jSONObject == null || !(jSONObject.get("height") instanceof String)) {
            return false;
        }
        String str = (String) jSONObject.get("height");
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return "match-parent".equalsIgnoreCase(str) || "100%".equalsIgnoreCase(str) || (str.length() > 0 && str.charAt(str.length() - 1) == '%');
    }

    /* renamed from: b */
    public static boolean m61091b(JSONObject jSONObject, String str) {
        if (jSONObject != null) {
            try {
                if (jSONObject.containsKey(str)) {
                    return jSONObject.getBooleanValue(str);
                }
            } catch (Exception e11) {
                AbstractC15061f.m52609b("OptUtil", e11, new Object[0]);
            }
        }
        return false;
    }

    /* renamed from: c */
    public static int m61092c(Context context, JSONObject jSONObject) throws Resources.NotFoundException {
        String strM61093d = m61093d(jSONObject, "column-count");
        int integer = context.getResources().getInteger(AbstractC14777d.f43692a);
        if (!TextUtils.isEmpty(strM61093d) && !TextUtils.isEmpty(strM61093d)) {
            String[] strArrSplit = strM61093d.split(" ");
            if (strArrSplit.length == 1) {
                return AbstractC19055f.m61100d(strArrSplit[0], integer);
            }
            if (strArrSplit.length == 2) {
                return AbstractC19050a.a.m61081e(context) ? AbstractC19055f.m61100d(strArrSplit[0], integer) : AbstractC19050a.a.m61080d(context) ? AbstractC19055f.m61100d(strArrSplit[1], integer) : AbstractC19055f.m61100d(strArrSplit[1], integer);
            }
            if (strArrSplit.length == 3) {
                return AbstractC19050a.a.m61081e(context) ? AbstractC19055f.m61100d(strArrSplit[0], integer) : AbstractC19050a.a.m61080d(context) ? AbstractC19055f.m61100d(strArrSplit[1], integer) : AbstractC19050a.a.m61079c(context) ? AbstractC19055f.m61100d(strArrSplit[2], integer) : AbstractC19055f.m61100d(strArrSplit[2], integer);
            }
            if (strArrSplit.length == 4) {
                if (AbstractC19050a.a.m61081e(context)) {
                    return AbstractC19055f.m61100d(strArrSplit[0], integer);
                }
                if (AbstractC19050a.a.m61080d(context)) {
                    return AbstractC19055f.m61100d(strArrSplit[1], integer);
                }
                if (AbstractC19050a.a.m61079c(context)) {
                    return AbstractC19055f.m61100d(strArrSplit[2], integer);
                }
                if (AbstractC19050a.a.m61078b(context)) {
                    return AbstractC19055f.m61100d(strArrSplit[3], integer);
                }
            }
        }
        return integer;
    }

    /* renamed from: d */
    public static String m61093d(JSONObject jSONObject, String str) {
        if (jSONObject != null) {
            try {
                if (jSONObject.containsKey(str)) {
                    return jSONObject.getString(str);
                }
            } catch (Exception e11) {
                AbstractC15061f.m52609b("OptUtil", e11, new Object[0]);
            }
        }
        return "";
    }

    /* renamed from: e */
    public static float m61094e(JSONObject jSONObject, String str, float f11) {
        if (jSONObject != null && (jSONObject.get(str) instanceof String)) {
            float fM61099c = AbstractC19055f.m61099c((String) jSONObject.get(str), f11);
            if (!Float.isNaN(fM61099c)) {
                return fM61099c;
            }
        }
        return f11;
    }

    /* renamed from: f */
    public static int m61095f(Context context, JSONObject jSONObject, String str, int i11) {
        if (jSONObject != null && (jSONObject.get(str) instanceof String)) {
            String str2 = (String) jSONObject.get(str);
            if (!TextUtils.isEmpty(str2)) {
                if ("wrap-content".equalsIgnoreCase(str2)) {
                    return -2;
                }
                if ("match-parent".equalsIgnoreCase(str2) || "100%".equalsIgnoreCase(str2)) {
                    return -1;
                }
                float fM61088b = AbstractC19052c.m61088b(context, str2, i11);
                if (fM61088b != i11) {
                    return (int) fM61088b;
                }
            }
        }
        return i11;
    }

    /* renamed from: g */
    public static int m61096g(Context context, JSONObject jSONObject, String str, int i11, int i12) {
        if (jSONObject != null && (jSONObject.get(str) instanceof String)) {
            String str2 = (String) jSONObject.get(str);
            if (!TextUtils.isEmpty(str2)) {
                if (str2.charAt(str2.length() - 1) != '%') {
                    return m61095f(context, jSONObject, str, i11);
                }
                if (i12 > 0) {
                    return (int) ((i12 * (AbstractC19055f.m61099c(str2.substring(0, str2.length() - 1), 100.0f) / 100.0f)) + 0.5f);
                }
            }
        }
        return i11;
    }
}
