package p326j9;

import android.text.TextUtils;
import com.adjust.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.StringTokenizer;

/* renamed from: j9.v */
/* loaded from: classes.dex */
public abstract class AbstractC17472v {
    /* renamed from: a */
    public static String m57093a(Map map) {
        if (map == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        boolean z11 = true;
        for (Object obj : map.keySet()) {
            String strM57095c = m57095c(map.get(obj));
            String strM57095c2 = m57095c(obj);
            if (strM57095c != null && strM57095c2 != null) {
                if (z11) {
                    stringBuffer.append(strM57095c2 + "=" + strM57095c);
                    z11 = false;
                } else {
                    stringBuffer.append(",");
                    stringBuffer.append(strM57095c2 + "=" + strM57095c);
                }
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: b */
    public static String m57094b(Map map) {
        if (map == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        boolean z11 = true;
        for (Object obj : map.keySet()) {
            String strM57095c = m57095c(map.get(obj));
            String strM57095c2 = m57095c(obj);
            if (strM57095c != null && strM57095c2 != null) {
                if (z11) {
                    try {
                        stringBuffer.append(URLEncoder.encode(strM57095c2, Constants.ENCODING) + "=" + URLEncoder.encode(strM57095c, Constants.ENCODING));
                        z11 = false;
                    } catch (UnsupportedEncodingException e11) {
                        e11.printStackTrace();
                    }
                } else {
                    try {
                        stringBuffer.append(",");
                        stringBuffer.append(URLEncoder.encode(strM57095c2, Constants.ENCODING) + "=" + URLEncoder.encode(strM57095c, Constants.ENCODING));
                    } catch (UnsupportedEncodingException e12) {
                        e12.printStackTrace();
                    }
                }
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: c */
    public static String m57095c(Object obj) {
        if (obj == null) {
            return "";
        }
        if (obj instanceof String) {
            return ((String) obj).toString();
        }
        if (obj instanceof Integer) {
            return "" + ((Integer) obj).intValue();
        }
        if (obj instanceof Long) {
            return "" + ((Long) obj).longValue();
        }
        if (obj instanceof Double) {
            return "" + ((Double) obj).doubleValue();
        }
        if (obj instanceof Float) {
            return "" + ((Float) obj).floatValue();
        }
        if (obj instanceof Short) {
            return "" + ((int) ((Short) obj).shortValue());
        }
        if (!(obj instanceof Byte)) {
            return obj instanceof Boolean ? ((Boolean) obj).toString() : obj instanceof Character ? ((Character) obj).toString() : obj.toString();
        }
        return "" + ((int) ((Byte) obj).byteValue());
    }

    /* renamed from: d */
    public static int m57096d(String str) {
        if (str.length() <= 0) {
            return 0;
        }
        int i11 = 0;
        for (char c11 : str.toCharArray()) {
            i11 = (i11 * 31) + c11;
        }
        return i11;
    }

    /* renamed from: e */
    public static boolean m57097e(String str) {
        int length;
        if (str != null && (length = str.length()) != 0) {
            for (int i11 = 0; i11 < length; i11++) {
                if (!Character.isWhitespace(str.charAt(i11))) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: f */
    public static boolean m57098f(String str) {
        return TextUtils.isEmpty(str);
    }

    /* renamed from: g */
    public static boolean m57099g(String str) {
        return !m57097e(str);
    }

    /* renamed from: h */
    public static String m57100h(Map map) {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            stringBuffer.append(entry.getKey().toString());
            stringBuffer.append("'");
            String str = "";
            stringBuffer.append(entry.getValue() == null ? "" : entry.getValue().toString());
            if (it.hasNext()) {
                str = "^";
            }
            stringBuffer.append(str);
        }
        return stringBuffer.toString();
    }

    /* renamed from: i */
    public static Map m57101i(String str) {
        HashMap map = new HashMap();
        StringTokenizer stringTokenizer = new StringTokenizer(str, "^");
        while (stringTokenizer.hasMoreTokens()) {
            StringTokenizer stringTokenizer2 = new StringTokenizer(stringTokenizer.nextToken(), "'");
            map.put(stringTokenizer2.nextToken(), stringTokenizer2.hasMoreTokens() ? stringTokenizer2.nextToken() : null);
        }
        return map;
    }
}
