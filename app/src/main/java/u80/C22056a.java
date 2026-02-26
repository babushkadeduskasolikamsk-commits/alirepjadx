package u80;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import r70.AbstractC20682c;
import r70.AbstractC20687h;

/* renamed from: u80.a */
/* loaded from: classes4.dex */
public final class C22056a {

    /* renamed from: a */
    public static final C22056a f65541a = new C22056a();

    /* renamed from: a */
    public final List m70311a(PackageManager packageManager, String packageName) {
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            List listM70312b = m70312b(packageManager, packageName);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listM70312b, 10));
            Iterator it = listM70312b.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC20682c.m66174a((byte[]) it.next()));
            }
            return arrayList;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public final List m70312b(PackageManager packageManager, String str) {
        int i11 = 0;
        if (Build.VERSION.SDK_INT < 28) {
            Signature[] signatureArr = AbstractC20687h.m66185d(packageManager, str, 64).signatures;
            Intrinsics.checkNotNull(signatureArr);
            ArrayList arrayList = new ArrayList(signatureArr.length);
            int length = signatureArr.length;
            while (i11 < length) {
                Signature signature = signatureArr[i11];
                C22056a c22056a = f65541a;
                Intrinsics.checkNotNull(signature);
                arrayList.add(c22056a.m70313c(signature));
                i11++;
            }
            return arrayList;
        }
        SigningInfo signingInfo = AbstractC20687h.m66185d(packageManager, str, 134217728).signingInfo;
        if (signingInfo.hasMultipleSigners()) {
            Signature[] apkContentsSigners = signingInfo.getApkContentsSigners();
            Intrinsics.checkNotNullExpressionValue(apkContentsSigners, "getApkContentsSigners(...)");
            ArrayList arrayList2 = new ArrayList(apkContentsSigners.length);
            int length2 = apkContentsSigners.length;
            while (i11 < length2) {
                Signature signature2 = apkContentsSigners[i11];
                C22056a c22056a2 = f65541a;
                Intrinsics.checkNotNull(signature2);
                arrayList2.add(c22056a2.m70313c(signature2));
                i11++;
            }
            return arrayList2;
        }
        Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
        Intrinsics.checkNotNullExpressionValue(signingCertificateHistory, "getSigningCertificateHistory(...)");
        ArrayList arrayList3 = new ArrayList(signingCertificateHistory.length);
        int length3 = signingCertificateHistory.length;
        while (i11 < length3) {
            Signature signature3 = signingCertificateHistory[i11];
            C22056a c22056a3 = f65541a;
            Intrinsics.checkNotNull(signature3);
            arrayList3.add(c22056a3.m70313c(signature3));
            i11++;
        }
        return arrayList3;
    }

    /* renamed from: c */
    public final byte[] m70313c(Signature signature) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA");
        messageDigest.update(signature.toByteArray());
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return bArrDigest;
    }
}
