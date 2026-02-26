package p324j7;

import android.content.Context;
import com.alibaba.aliexpress.gundam.netengine.NameValuePair;
import com.taobao.wireless.security.sdk.securesignature.ISecureSignatureComponent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* renamed from: j7.b */
/* loaded from: classes3.dex */
public abstract class AbstractC17445b {

    /* renamed from: a */
    public static ISecureSignatureComponent f50461a;

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0012, code lost:
    
        if (r3 == null) goto L10;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m56985a(android.content.Context r3, java.lang.String r4, java.lang.String[] r5) {
        /*
            com.taobao.wireless.security.sdk.securesignature.ISecureSignatureComponent r0 = p324j7.AbstractC17445b.f50461a
            if (r0 != 0) goto L15
            r0 = 0
            com.taobao.wireless.security.sdk.SecurityGuardManager r3 = com.taobao.wireless.security.sdk.SecurityGuardManager.getInstance(r3)     // Catch: java.lang.Exception -> L14
            if (r3 != 0) goto Lc
            return r0
        Lc:
            com.taobao.wireless.security.sdk.securesignature.ISecureSignatureComponent r3 = r3.getSecureSignatureComp()     // Catch: java.lang.Exception -> L14
            p324j7.AbstractC17445b.f50461a = r3     // Catch: java.lang.Exception -> L14
            if (r3 != 0) goto L15
        L14:
            return r0
        L15:
            java.lang.StringBuffer r3 = new java.lang.StringBuffer
            r3.<init>()
            int r0 = r5.length
            r1 = 0
        L1c:
            if (r1 >= r0) goto L26
            r2 = r5[r1]
            r3.append(r2)
            int r1 = r1 + 1
            goto L1c
        L26:
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            java.lang.String r0 = "INPUT"
            java.lang.String r3 = r3.toString()
            r5.put(r0, r3)
            com.taobao.wireless.security.sdk.SecurityGuardParamContext r3 = new com.taobao.wireless.security.sdk.SecurityGuardParamContext
            r3.<init>()
            r3.appKey = r4
            r3.paramMap = r5
            r4 = 1
            r3.requestType = r4
            com.taobao.wireless.security.sdk.securesignature.ISecureSignatureComponent r4 = p324j7.AbstractC17445b.f50461a
            java.lang.String r3 = r4.signRequest(r3)
            if (r3 == 0) goto L4c
            java.lang.String r3 = r3.toUpperCase()
        L4c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p324j7.AbstractC17445b.m56985a(android.content.Context, java.lang.String, java.lang.String[]):java.lang.String");
    }

    /* renamed from: b */
    public static String m56986b(Context context, String str, String str2, ArrayList arrayList) {
        int iIndexOf = str2.indexOf("param2");
        if (iIndexOf != -1) {
            str2 = str2.substring(iIndexOf);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            NameValuePair nameValuePair = (NameValuePair) it.next();
            arrayList2.add(nameValuePair.getName() + nameValuePair.getValue());
        }
        String[] strArr = new String[arrayList2.size() + 1];
        int i11 = 0;
        strArr[0] = str2;
        Collections.sort(arrayList2);
        while (i11 < arrayList2.size()) {
            int i12 = i11 + 1;
            strArr[i12] = (String) arrayList2.get(i11);
            i11 = i12;
        }
        return m56985a(context, str, strArr);
    }
}
