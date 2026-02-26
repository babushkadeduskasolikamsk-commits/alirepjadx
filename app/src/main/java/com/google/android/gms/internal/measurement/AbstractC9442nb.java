package com.google.android.gms.internal.measurement;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.text.Typography;

/* renamed from: com.google.android.gms.internal.measurement.nb */
/* loaded from: classes5.dex */
public abstract class AbstractC9442nb {

    /* renamed from: a */
    public static final char[] f29199a;

    static {
        char[] cArr = new char[80];
        f29199a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* renamed from: a */
    public static String m35228a(InterfaceC9408lb interfaceC9408lb, String str) throws SecurityException {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(str);
        m35230c(interfaceC9408lb, sb2, 0);
        return sb2.toString();
    }

    /* renamed from: b */
    public static void m35229b(StringBuilder sb2, int i11, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m35229b(sb2, i11, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m35229b(sb2, i11, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb2.append('\n');
        m35231d(i11, sb2);
        if (!str.isEmpty()) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(Character.toLowerCase(str.charAt(0)));
            for (int i12 = 1; i12 < str.length(); i12++) {
                char cCharAt = str.charAt(i12);
                if (Character.isUpperCase(cCharAt)) {
                    sb3.append("_");
                }
                sb3.append(Character.toLowerCase(cCharAt));
            }
            str = sb3.toString();
        }
        sb2.append(str);
        if (obj instanceof String) {
            sb2.append(": \"");
            zzlg zzlgVar = zzlg.zzb;
            sb2.append(AbstractC9308fc.m34942a(new zzlf(((String) obj).getBytes(AbstractC9576va.f29355a))));
            sb2.append(Typography.quote);
            return;
        }
        if (obj instanceof zzlg) {
            sb2.append(": \"");
            sb2.append(AbstractC9308fc.m34942a((zzlg) obj));
            sb2.append(Typography.quote);
            return;
        }
        if (obj instanceof AbstractC9458oa) {
            sb2.append(" {");
            m35230c((AbstractC9458oa) obj, sb2, i11 + 2);
            sb2.append("\n");
            m35231d(i11, sb2);
            sb2.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb2.append(": ");
            sb2.append(obj);
            return;
        }
        int i13 = i11 + 2;
        sb2.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        m35229b(sb2, i13, ExperimentGroupDO.COLUMN_KEY, entry.getKey());
        m35229b(sb2, i13, "value", entry.getValue());
        sb2.append("\n");
        m35231d(i11, sb2);
        sb2.append("}");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01fa  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m35230c(com.google.android.gms.internal.measurement.InterfaceC9408lb r18, java.lang.StringBuilder r19, int r20) throws java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 521
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.AbstractC9442nb.m35230c(com.google.android.gms.internal.measurement.lb, java.lang.StringBuilder, int):void");
    }

    /* renamed from: d */
    public static void m35231d(int i11, StringBuilder sb2) {
        while (i11 > 0) {
            int i12 = 80;
            if (i11 <= 80) {
                i12 = i11;
            }
            sb2.append(f29199a, 0, i12);
            i11 -= i12;
        }
    }
}
