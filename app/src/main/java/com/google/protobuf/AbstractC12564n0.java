package com.google.protobuf;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.text.Typography;

/* renamed from: com.google.protobuf.n0 */
/* loaded from: classes5.dex */
public abstract class AbstractC12564n0 {

    /* renamed from: a */
    public static final char[] f37674a;

    static {
        char[] cArr = new char[80];
        f37674a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* renamed from: a */
    public static void m45578a(int i11, StringBuilder sb2) {
        while (i11 > 0) {
            char[] cArr = f37674a;
            int length = i11 > cArr.length ? cArr.length : i11;
            sb2.append(cArr, 0, length);
            i11 -= length;
        }
    }

    /* renamed from: b */
    public static boolean m45579b(Object obj) {
        return obj instanceof Boolean ? !((Boolean) obj).booleanValue() : obj instanceof Integer ? ((Integer) obj).intValue() == 0 : obj instanceof Float ? Float.floatToRawIntBits(((Float) obj).floatValue()) == 0 : obj instanceof Double ? Double.doubleToRawLongBits(((Double) obj).doubleValue()) == 0 : obj instanceof String ? obj.equals("") : obj instanceof ByteString ? obj.equals(ByteString.EMPTY) : obj instanceof InterfaceC12560l0 ? obj == ((InterfaceC12560l0) obj).getDefaultInstanceForType() : (obj instanceof Enum) && ((Enum) obj).ordinal() == 0;
    }

    /* renamed from: c */
    public static String m45580c(String str) {
        if (str.isEmpty()) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Character.toLowerCase(str.charAt(0)));
        for (int i11 = 1; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (Character.isUpperCase(cCharAt)) {
                sb2.append("_");
            }
            sb2.append(Character.toLowerCase(cCharAt));
        }
        return sb2.toString();
    }

    /* renamed from: d */
    public static void m45581d(StringBuilder sb2, int i11, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m45581d(sb2, i11, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m45581d(sb2, i11, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb2.append('\n');
        m45578a(i11, sb2);
        sb2.append(m45580c(str));
        if (obj instanceof String) {
            sb2.append(": \"");
            sb2.append(AbstractC12539d1.m45312c((String) obj));
            sb2.append(Typography.quote);
            return;
        }
        if (obj instanceof ByteString) {
            sb2.append(": \"");
            sb2.append(AbstractC12539d1.m45310a((ByteString) obj));
            sb2.append(Typography.quote);
            return;
        }
        if (obj instanceof GeneratedMessageLite) {
            sb2.append(" {");
            m45582e((GeneratedMessageLite) obj, sb2, i11 + 2);
            sb2.append("\n");
            m45578a(i11, sb2);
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
        int i12 = i11 + 2;
        m45581d(sb2, i12, ExperimentGroupDO.COLUMN_KEY, entry.getKey());
        m45581d(sb2, i12, "value", entry.getValue());
        sb2.append("\n");
        m45578a(i11, sb2);
        sb2.append("}");
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0173  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m45582e(com.google.protobuf.InterfaceC12560l0 r17, java.lang.StringBuilder r18, int r19) throws java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 447
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.AbstractC12564n0.m45582e(com.google.protobuf.l0, java.lang.StringBuilder, int):void");
    }

    /* renamed from: f */
    public static String m45583f(InterfaceC12560l0 interfaceC12560l0, String str) throws SecurityException {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(str);
        m45582e(interfaceC12560l0, sb2, 0);
        return sb2.toString();
    }
}
