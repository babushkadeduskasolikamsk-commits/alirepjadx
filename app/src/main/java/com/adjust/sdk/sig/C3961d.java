package com.adjust.sdk.sig;

import android.content.Context;
import android.util.Log;
import com.adjust.sdk.AdjustConfig;
import com.adjust.sdk.Constants;
import java.security.InvalidKeyException;
import java.security.UnrecoverableKeyException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.UByte;

/* renamed from: com.adjust.sdk.sig.d */
/* loaded from: classes.dex */
public final class C3961d {

    /* renamed from: a */
    public static boolean f13340a = false;

    /* renamed from: a */
    public static void m16585a(Set set, Map map, Map map2) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (map.containsKey(str)) {
                map2.put(str, (String) map.get(str));
            }
        }
    }

    /* renamed from: a */
    public static void m16584a(Context context, C3960c c3960c, InterfaceC3958a interfaceC3958a, Map map, String str, String str2) throws Exception {
        byte[] bArrM16582a;
        if (f13340a) {
            Log.e("SignerInstance", "sign: library received error. It has locked down");
            return;
        }
        if (map == null || map.size() == 0 || str == null || str2 == null) {
            Log.e("SignerInstance", "sign: One or more parameters are null");
            return;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        boolean zEquals = AdjustConfig.ENVIRONMENT_SANDBOX.equals(map.get("environment"));
        if (zEquals) {
            simpleDateFormat.format(new Date(System.currentTimeMillis()));
        }
        map.put("activity_kind", str);
        map.put("client_sdk", str2);
        int i11 = 2;
        while (true) {
            if (i11 <= 0) {
                bArrM16582a = null;
                break;
            }
            try {
                c3960c.m16583b(context);
                bArrM16582a = c3960c.m16582a(context, map.toString().getBytes(Constants.ENCODING));
                break;
            } catch (C3959b e11) {
                Log.e("SignerInstance", "sign: Api is less than JellyBean-4-18");
                f13340a = true;
                map.remove("activity_kind");
                map.remove("client_sdk");
                throw e11;
            } catch (InvalidKeyException e12) {
                e = e12;
            } catch (UnrecoverableKeyException e13) {
                e = e13;
            } catch (Exception e14) {
                Log.e("SignerInstance", "sign: Received an Exception: " + e14.getMessage(), e14);
                map.remove("activity_kind");
                map.remove("client_sdk");
                throw e14;
            }
            Log.e("SignerInstance", "sign: Received a retriable exception: " + e.getMessage(), e);
            Log.e("SignerInstance", "sign: Attempting retry #" + i11);
            i11 += -1;
            c3960c.m16581a(context);
        }
        if (i11 == 0) {
            f13340a = true;
            map.remove("activity_kind");
            map.remove("client_sdk");
            return;
        }
        if (zEquals) {
            simpleDateFormat.format(new Date(System.currentTimeMillis()));
        }
        byte[] bArrM16579a = ((NativeLibHelper) interfaceC3958a).m16579a(context, map, bArrM16582a, c3960c.f13339a);
        if (zEquals) {
            simpleDateFormat.format(new Date(System.currentTimeMillis()));
        }
        if (bArrM16579a == null) {
            Log.e("SignerInstance", "sign: Returned an null signature. Exiting...");
            map.remove("activity_kind");
            map.remove("client_sdk");
            return;
        }
        int length = bArrM16579a.length;
        char[] cArr = AbstractC3962e.f13341a;
        char[] cArr2 = new char[length * 2];
        for (int i12 = 0; i12 < length; i12++) {
            byte b11 = bArrM16579a[i12];
            int i13 = b11 & UByte.MAX_VALUE;
            int i14 = i12 * 2;
            char[] cArr3 = AbstractC3962e.f13341a;
            cArr2[i14] = cArr3[i13 >>> 4];
            cArr2[i14 + 1] = cArr3[b11 & 15];
        }
        map.put("signature", new String(cArr2));
        map.remove("activity_kind");
        map.remove("client_sdk");
        if (zEquals) {
            simpleDateFormat.format(new Date(System.currentTimeMillis()));
        }
    }
}
