package com.google.crypto.tink.shaded.protobuf;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import kotlin.text.Typography;

/* renamed from: com.google.crypto.tink.shaded.protobuf.l0 */
/* loaded from: classes5.dex */
public abstract class AbstractC11888l0 {
    /* renamed from: a */
    public static final String m42701a(String str) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (Character.isUpperCase(cCharAt)) {
                sb2.append("_");
            }
            sb2.append(Character.toLowerCase(cCharAt));
        }
        return sb2.toString();
    }

    /* renamed from: b */
    public static boolean m42702b(Object obj) {
        return obj instanceof Boolean ? !((Boolean) obj).booleanValue() : obj instanceof Integer ? ((Integer) obj).intValue() == 0 : obj instanceof Float ? Float.floatToRawIntBits(((Float) obj).floatValue()) == 0 : obj instanceof Double ? Double.doubleToRawLongBits(((Double) obj).doubleValue()) == 0 : obj instanceof String ? obj.equals("") : obj instanceof ByteString ? obj.equals(ByteString.EMPTY) : obj instanceof InterfaceC11884j0 ? obj == ((InterfaceC11884j0) obj).getDefaultInstanceForType() : (obj instanceof Enum) && ((Enum) obj).ordinal() == 0;
    }

    /* renamed from: c */
    public static final void m42703c(StringBuilder sb2, int i11, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m42703c(sb2, i11, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m42703c(sb2, i11, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb2.append('\n');
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            sb2.append(' ');
        }
        sb2.append(str);
        if (obj instanceof String) {
            sb2.append(": \"");
            sb2.append(AbstractC11863b1.m42333c((String) obj));
            sb2.append(Typography.quote);
            return;
        }
        if (obj instanceof ByteString) {
            sb2.append(": \"");
            sb2.append(AbstractC11863b1.m42331a((ByteString) obj));
            sb2.append(Typography.quote);
            return;
        }
        if (obj instanceof GeneratedMessageLite) {
            sb2.append(" {");
            m42704d((GeneratedMessageLite) obj, sb2, i11 + 2);
            sb2.append("\n");
            while (i12 < i11) {
                sb2.append(' ');
                i12++;
            }
            sb2.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb2.append(": ");
            sb2.append(obj.toString());
            return;
        }
        sb2.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i14 = i11 + 2;
        m42703c(sb2, i14, ExperimentGroupDO.COLUMN_KEY, entry.getKey());
        m42703c(sb2, i14, "value", entry.getValue());
        sb2.append("\n");
        while (i12 < i11) {
            sb2.append(' ');
            i12++;
        }
        sb2.append("}");
    }

    /* renamed from: d */
    public static void m42704d(InterfaceC11884j0 interfaceC11884j0, StringBuilder sb2, int i11) throws SecurityException {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        TreeSet<String> treeSet = new TreeSet();
        for (Method method : interfaceC11884j0.getClass().getDeclaredMethods()) {
            map2.put(method.getName(), method);
            if (method.getParameterTypes().length == 0) {
                map.put(method.getName(), method);
                if (method.getName().startsWith("get")) {
                    treeSet.add(method.getName());
                }
            }
        }
        for (String str : treeSet) {
            String strSubstring = str.startsWith("get") ? str.substring(3) : str;
            boolean zBooleanValue = true;
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List")) {
                String str2 = strSubstring.substring(0, 1).toLowerCase() + strSubstring.substring(1, strSubstring.length() - 4);
                Method method2 = (Method) map.get(str);
                if (method2 != null && method2.getReturnType().equals(List.class)) {
                    m42703c(sb2, i11, m42701a(str2), GeneratedMessageLite.m42162t(method2, interfaceC11884j0, new Object[0]));
                }
            }
            if (strSubstring.endsWith("Map") && !strSubstring.equals("Map")) {
                String str3 = strSubstring.substring(0, 1).toLowerCase() + strSubstring.substring(1, strSubstring.length() - 3);
                Method method3 = (Method) map.get(str);
                if (method3 != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                    m42703c(sb2, i11, m42701a(str3), GeneratedMessageLite.m42162t(method3, interfaceC11884j0, new Object[0]));
                }
            }
            if (((Method) map2.get("set" + strSubstring)) != null) {
                if (strSubstring.endsWith("Bytes")) {
                    if (map.containsKey("get" + strSubstring.substring(0, strSubstring.length() - 5))) {
                    }
                }
                String str4 = strSubstring.substring(0, 1).toLowerCase() + strSubstring.substring(1);
                Method method4 = (Method) map.get("get" + strSubstring);
                Method method5 = (Method) map.get("has" + strSubstring);
                if (method4 != null) {
                    Object objM42162t = GeneratedMessageLite.m42162t(method4, interfaceC11884j0, new Object[0]);
                    if (method5 != null) {
                        zBooleanValue = ((Boolean) GeneratedMessageLite.m42162t(method5, interfaceC11884j0, new Object[0])).booleanValue();
                    } else if (m42702b(objM42162t)) {
                        zBooleanValue = false;
                    }
                    if (zBooleanValue) {
                        m42703c(sb2, i11, m42701a(str4), objM42162t);
                    }
                }
            }
        }
        C11869d1 c11869d1 = ((GeneratedMessageLite) interfaceC11884j0).unknownFields;
        if (c11869d1 != null) {
            c11869d1.m42383l(sb2, i11);
        }
    }

    /* renamed from: e */
    public static String m42705e(InterfaceC11884j0 interfaceC11884j0, String str) throws SecurityException {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(str);
        m42704d(interfaceC11884j0, sb2, 0);
        return sb2.toString();
    }
}
