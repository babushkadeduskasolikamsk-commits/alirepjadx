package mtopsdk.mtop.util;

import com.alibaba.fastjson.JSON;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Map;
import mb0.InterfaceC19086a;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.MtopRequest;

/* loaded from: classes3.dex */
public class ReflectUtil {
    /* renamed from: a */
    public static MtopRequest m61650a(Object obj) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        MtopRequest mtopRequest = new MtopRequest();
        if (obj != null) {
            m61652c(mtopRequest, obj);
        }
        return mtopRequest;
    }

    /* renamed from: b */
    public static MtopRequest m61651b(InterfaceC19086a interfaceC19086a) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        MtopRequest mtopRequest = new MtopRequest();
        if (interfaceC19086a != null) {
            m61652c(mtopRequest, interfaceC19086a);
        }
        return mtopRequest;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0028 A[SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m61652c(mtopsdk.mtop.domain.MtopRequest r5, java.lang.Object r6) throws java.lang.IllegalAccessException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            java.util.HashMap r0 = new java.util.HashMap     // Catch: java.lang.Exception -> Lce
            r0.<init>()     // Catch: java.lang.Exception -> Lce
            java.lang.Class r1 = r6.getClass()     // Catch: java.lang.Exception -> Lce
            java.util.HashSet r2 = new java.util.HashSet     // Catch: java.lang.Exception -> Lce
            r2.<init>()     // Catch: java.lang.Exception -> Lce
            java.lang.reflect.Field[] r3 = r1.getFields()     // Catch: java.lang.Exception -> Lce
            java.util.List r3 = java.util.Arrays.asList(r3)     // Catch: java.lang.Exception -> Lce
            r2.addAll(r3)     // Catch: java.lang.Exception -> Lce
            java.lang.reflect.Field[] r1 = r1.getDeclaredFields()     // Catch: java.lang.Exception -> Lce
            java.util.List r1 = java.util.Arrays.asList(r1)     // Catch: java.lang.Exception -> Lce
            r2.addAll(r1)     // Catch: java.lang.Exception -> Lce
            java.util.Iterator r1 = r2.iterator()     // Catch: java.lang.Exception -> Lce
        L28:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Exception -> Lce
            if (r2 == 0) goto Lc4
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Exception -> Lce
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2     // Catch: java.lang.Exception -> Lce
            java.lang.String r3 = r2.getName()     // Catch: java.lang.Exception -> Lce
            java.lang.String r4 = "$"
            boolean r4 = r3.contains(r4)     // Catch: java.lang.Exception -> Lce
            if (r4 != 0) goto L28
            java.lang.String r4 = "serialVersionUID"
            boolean r4 = r3.equals(r4)     // Catch: java.lang.Exception -> Lce
            if (r4 != 0) goto L28
            java.lang.String r4 = "ORIGINALJSON"
            boolean r4 = r3.equals(r4)     // Catch: java.lang.Exception -> Lce
            if (r4 != 0) goto L28
            r4 = 1
            r2.setAccessible(r4)     // Catch: java.lang.Exception -> Lce
            int r4 = r3.hashCode()     // Catch: java.lang.Exception -> Lce
            switch(r4) {
                case -513196083: goto L98;
                case 397645513: goto L88;
                case 1069590712: goto L72;
                case 1779423664: goto L5c;
                default: goto L5b;
            }     // Catch: java.lang.Exception -> Lce
        L5b:
            goto La8
        L5c:
            java.lang.String r4 = "API_NAME"
            boolean r4 = r3.equals(r4)     // Catch: java.lang.Exception -> Lce
            if (r4 == 0) goto La8
            java.lang.Object r2 = r2.get(r6)     // Catch: java.lang.Exception -> Lce
            if (r2 == 0) goto L28
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> Lce
            r5.setApiName(r2)     // Catch: java.lang.Exception -> Lce
            goto L28
        L72:
            java.lang.String r4 = "VERSION"
            boolean r4 = r3.equals(r4)     // Catch: java.lang.Exception -> Lce
            if (r4 == 0) goto La8
            java.lang.Object r2 = r2.get(r6)     // Catch: java.lang.Exception -> Lce
            if (r2 == 0) goto L28
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> Lce
            r5.setVersion(r2)     // Catch: java.lang.Exception -> Lce
            goto L28
        L88:
            java.lang.String r4 = "NEED_ECODE"
            boolean r4 = r3.equals(r4)     // Catch: java.lang.Exception -> Lce
            if (r4 == 0) goto La8
            boolean r2 = r2.getBoolean(r6)     // Catch: java.lang.Exception -> Lce
            r5.setNeedEcode(r2)     // Catch: java.lang.Exception -> Lce
            goto L28
        L98:
            java.lang.String r4 = "NEED_SESSION"
            boolean r4 = r3.equals(r4)     // Catch: java.lang.Exception -> Lce
            if (r4 == 0) goto La8
            boolean r2 = r2.getBoolean(r6)     // Catch: java.lang.Exception -> Lce
            r5.setNeedSession(r2)     // Catch: java.lang.Exception -> Lce
            goto L28
        La8:
            java.lang.Object r2 = r2.get(r6)     // Catch: java.lang.Exception -> Lce
            if (r2 == 0) goto L28
            boolean r4 = r2 instanceof java.lang.String     // Catch: java.lang.Exception -> Lce
            if (r4 == 0) goto Lbb
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> Lce
            r0.put(r3, r2)     // Catch: java.lang.Exception -> Lce
            goto L28
        Lbb:
            java.lang.String r2 = com.alibaba.fastjson.JSON.toJSONString(r2)     // Catch: java.lang.Exception -> Lce
            r0.put(r3, r2)     // Catch: java.lang.Exception -> Lce
            goto L28
        Lc4:
            r5.dataParams = r0     // Catch: java.lang.Exception -> Lce
            java.lang.String r6 = convertMapToDataStr(r0)     // Catch: java.lang.Exception -> Lce
            r5.setData(r6)     // Catch: java.lang.Exception -> Lce
            return
        Lce:
            r5 = move-exception
            java.lang.String r6 = "mtopsdk.ReflectUtil"
            java.lang.String r0 = "parseParams failed."
            mtopsdk.common.util.TBSdkLog.m61549g(r6, r0, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: mtopsdk.mtop.util.ReflectUtil.m61652c(mtopsdk.mtop.domain.MtopRequest, java.lang.Object):void");
    }

    public static String convertMapToDataStr(Map<String, String> map) {
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append("{");
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (key != null && value != null) {
                    try {
                        sb2.append(JSON.toJSONString(key));
                        sb2.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
                        sb2.append(JSON.toJSONString(value));
                        sb2.append(",");
                    } catch (Throwable th2) {
                        StringBuilder sb3 = new StringBuilder(64);
                        sb3.append("[convertMapToDataStr] convert key=");
                        sb3.append(key);
                        sb3.append(",value=");
                        sb3.append(value);
                        sb3.append(" to dataStr error.");
                        TBSdkLog.m61549g("mtopsdk.ReflectUtil", sb3.toString(), th2);
                    }
                }
            }
            int length = sb2.length();
            if (length > 1) {
                sb2.deleteCharAt(length - 1);
            }
        }
        sb2.append("}");
        return sb2.toString();
    }
}
