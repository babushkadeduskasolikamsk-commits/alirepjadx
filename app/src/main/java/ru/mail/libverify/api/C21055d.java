package ru.mail.libverify.api;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Log;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.UByte;
import ru.mail.libverify.InternalApi;

@InternalApi
/* renamed from: ru.mail.libverify.api.d */
/* loaded from: classes6.dex */
public class C21055d {
    /* renamed from: a */
    public static String m67461a(Context context, String str) throws NoSuchAlgorithmException {
        try {
            Signature[] signatureArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
            if (signatureArr.length <= 0) {
                return null;
            }
            Signature signature = signatureArr[0];
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            messageDigest.update(signature.toByteArray());
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder();
            for (int i11 = 0; i11 < bArrDigest.length; i11++) {
                if (i11 != 0) {
                    sb2.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
                }
                String hexString = Integer.toHexString(bArrDigest[i11] & UByte.MAX_VALUE);
                if (hexString.length() == 1) {
                    sb2.append("0");
                }
                sb2.append(hexString);
            }
            return sb2.toString();
        } catch (PackageManager.NameNotFoundException e11) {
            Log.e("d", "name not found " + e11.toString());
            return null;
        } catch (NoSuchAlgorithmException e12) {
            Log.e("d", "no such an algorithm " + e12.toString());
            return null;
        } catch (Exception e13) {
            Log.e("d", "exception " + e13.toString());
            return null;
        }
    }
}
