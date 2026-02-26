package com.google.android.gms.internal.auth;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import kotlin.text.Typography;

/* renamed from: com.google.android.gms.internal.auth.r2 */
/* loaded from: classes5.dex */
public abstract class AbstractC9072r2 {
    /* renamed from: a */
    public static String m34520a(InterfaceC9062p2 interfaceC9062p2, String str) throws SecurityException {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(str);
        m34523d(interfaceC9062p2, sb2, 0);
        return sb2.toString();
    }

    /* renamed from: b */
    public static final void m34521b(StringBuilder sb2, int i11, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m34521b(sb2, i11, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m34521b(sb2, i11, str, (Map.Entry) it2.next());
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
            sb2.append(AbstractC9001e3.m34413a(zzee.zzl((String) obj)));
            sb2.append(Typography.quote);
            return;
        }
        if (obj instanceof zzee) {
            sb2.append(": \"");
            sb2.append(AbstractC9001e3.m34413a((zzee) obj));
            sb2.append(Typography.quote);
            return;
        }
        if (obj instanceof AbstractC9086u1) {
            sb2.append(" {");
            m34523d((AbstractC9086u1) obj, sb2, i11 + 2);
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
            sb2.append(obj);
            return;
        }
        sb2.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i14 = i11 + 2;
        m34521b(sb2, i14, ExperimentGroupDO.COLUMN_KEY, entry.getKey());
        m34521b(sb2, i14, "value", entry.getValue());
        sb2.append("\n");
        while (i12 < i11) {
            sb2.append(' ');
            i12++;
        }
        sb2.append("}");
    }

    /* renamed from: c */
    public static final String m34522c(String str) {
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

    /* renamed from: d */
    public static void m34523d(InterfaceC9062p2 interfaceC9062p2, StringBuilder sb2, int i11) throws SecurityException {
        boolean zEquals;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        TreeSet<String> treeSet = new TreeSet();
        for (Method method : interfaceC9062p2.getClass().getDeclaredMethods()) {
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
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List")) {
                String strConcat = String.valueOf(strSubstring.substring(0, 1).toLowerCase()).concat(String.valueOf(strSubstring.substring(1, strSubstring.length() - 4)));
                Method method2 = (Method) map.get(str);
                if (method2 != null && method2.getReturnType().equals(List.class)) {
                    m34521b(sb2, i11, m34522c(strConcat), AbstractC9086u1.m34575f(method2, interfaceC9062p2, new Object[0]));
                }
            }
            if (strSubstring.endsWith("Map") && !strSubstring.equals("Map")) {
                String strConcat2 = String.valueOf(strSubstring.substring(0, 1).toLowerCase()).concat(String.valueOf(strSubstring.substring(1, strSubstring.length() - 3)));
                Method method3 = (Method) map.get(str);
                if (method3 != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                    m34521b(sb2, i11, m34522c(strConcat2), AbstractC9086u1.m34575f(method3, interfaceC9062p2, new Object[0]));
                }
            }
            if (((Method) map2.get("set".concat(strSubstring))) != null && (!strSubstring.endsWith("Bytes") || !map.containsKey("get".concat(String.valueOf(strSubstring.substring(0, strSubstring.length() - 5)))))) {
                String strConcat3 = String.valueOf(strSubstring.substring(0, 1).toLowerCase()).concat(String.valueOf(strSubstring.substring(1)));
                Method method4 = (Method) map.get("get".concat(strSubstring));
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objM34575f = AbstractC9086u1.m34575f(method4, interfaceC9062p2, new Object[0]);
                    if (method5 == null) {
                        if (objM34575f instanceof Boolean) {
                            if (((Boolean) objM34575f).booleanValue()) {
                                m34521b(sb2, i11, m34522c(strConcat3), objM34575f);
                            }
                        } else if (objM34575f instanceof Integer) {
                            if (((Integer) objM34575f).intValue() != 0) {
                                m34521b(sb2, i11, m34522c(strConcat3), objM34575f);
                            }
                        } else if (objM34575f instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objM34575f).floatValue()) != 0) {
                                m34521b(sb2, i11, m34522c(strConcat3), objM34575f);
                            }
                        } else if (!(objM34575f instanceof Double)) {
                            if (objM34575f instanceof String) {
                                zEquals = objM34575f.equals("");
                            } else if (objM34575f instanceof zzee) {
                                zEquals = objM34575f.equals(zzee.zzb);
                            } else if (objM34575f instanceof InterfaceC9062p2) {
                                if (objM34575f != ((InterfaceC9062p2) objM34575f).mo34493a()) {
                                    m34521b(sb2, i11, m34522c(strConcat3), objM34575f);
                                }
                            } else if (!(objM34575f instanceof Enum) || ((Enum) objM34575f).ordinal() != 0) {
                                m34521b(sb2, i11, m34522c(strConcat3), objM34575f);
                            }
                            if (!zEquals) {
                                m34521b(sb2, i11, m34522c(strConcat3), objM34575f);
                            }
                        } else if (Double.doubleToRawLongBits(((Double) objM34575f).doubleValue()) != 0) {
                            m34521b(sb2, i11, m34522c(strConcat3), objM34575f);
                        }
                    } else if (((Boolean) AbstractC9086u1.m34575f(method5, interfaceC9062p2, new Object[0])).booleanValue()) {
                        m34521b(sb2, i11, m34522c(strConcat3), objM34575f);
                    }
                }
            }
        }
        C9013g3 c9013g3 = ((AbstractC9086u1) interfaceC9062p2).zzc;
        if (c9013g3 != null) {
            c9013g3.m34430e(sb2, i11);
        }
    }
}
