package androidx.datastore.preferences.protobuf;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.text.Typography;

/* renamed from: androidx.datastore.preferences.protobuf.o0 */
/* loaded from: classes3.dex */
public abstract class AbstractC1918o0 {

    /* renamed from: a */
    public static final char[] f6846a;

    static {
        char[] cArr = new char[80];
        f6846a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* renamed from: a */
    public static void m8953a(int i11, StringBuilder sb2) {
        while (i11 > 0) {
            char[] cArr = f6846a;
            int length = i11 > cArr.length ? cArr.length : i11;
            sb2.append(cArr, 0, length);
            i11 -= length;
        }
    }

    /* renamed from: b */
    public static boolean m8954b(Object obj) {
        return obj instanceof Boolean ? !((Boolean) obj).booleanValue() : obj instanceof Integer ? ((Integer) obj).intValue() == 0 : obj instanceof Float ? Float.floatToRawIntBits(((Float) obj).floatValue()) == 0 : obj instanceof Double ? Double.doubleToRawLongBits(((Double) obj).doubleValue()) == 0 : obj instanceof String ? obj.equals("") : obj instanceof ByteString ? obj.equals(ByteString.EMPTY) : obj instanceof InterfaceC1914m0 ? obj == ((InterfaceC1914m0) obj).getDefaultInstanceForType() : (obj instanceof Enum) && ((Enum) obj).ordinal() == 0;
    }

    /* renamed from: c */
    public static String m8955c(String str) {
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
    public static void m8956d(StringBuilder sb2, int i11, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m8956d(sb2, i11, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m8956d(sb2, i11, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb2.append('\n');
        m8953a(i11, sb2);
        sb2.append(m8955c(str));
        if (obj instanceof String) {
            sb2.append(": \"");
            sb2.append(AbstractC1896f1.m8602c((String) obj));
            sb2.append(Typography.quote);
            return;
        }
        if (obj instanceof ByteString) {
            sb2.append(": \"");
            sb2.append(AbstractC1896f1.m8600a((ByteString) obj));
            sb2.append(Typography.quote);
            return;
        }
        if (obj instanceof GeneratedMessageLite) {
            sb2.append(" {");
            m8957e((GeneratedMessageLite) obj, sb2, i11 + 2);
            sb2.append("\n");
            m8953a(i11, sb2);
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
        m8956d(sb2, i12, ExperimentGroupDO.COLUMN_KEY, entry.getKey());
        m8956d(sb2, i12, "value", entry.getValue());
        sb2.append("\n");
        m8953a(i11, sb2);
        sb2.append("}");
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0173  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m8957e(androidx.datastore.preferences.protobuf.InterfaceC1914m0 r17, java.lang.StringBuilder r18, int r19) throws java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 447
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.AbstractC1918o0.m8957e(androidx.datastore.preferences.protobuf.m0, java.lang.StringBuilder, int):void");
    }

    /* renamed from: f */
    public static String m8958f(InterfaceC1914m0 interfaceC1914m0, String str) throws SecurityException {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(str);
        m8957e(interfaceC1914m0, sb2, 0);
        return sb2.toString();
    }
}
