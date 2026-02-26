package org.android.spdy;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.security.cert.CertPathValidator;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertificateFactory;
import java.security.cert.PKIXParameters;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Set;

/* loaded from: classes6.dex */
public class QuicProofVerifier {
    private static final String TAG = "tnetsdk.QuicProofVerifier";

    public static int VerifyProof(String str, String[] strArr) {
        if (!C19871a.f58625f) {
            return 0;
        }
        try {
            CertificateFactory certificateFactoryM64107c = C19871a.m64104d().m64107c();
            if (certificateFactoryM64107c == null) {
                return 0;
            }
            ArrayList arrayList = new ArrayList();
            PKIXParameters pKIXParametersFromPresetCA = getPKIXParametersFromPresetCA();
            CertPathValidator certPathValidatorM64106b = C19871a.m64104d().m64106b();
            if (pKIXParametersFromPresetCA == null || certPathValidatorM64106b == null) {
                spduLog.Logd(TAG, "Initialize fail, params = " + pKIXParametersFromPresetCA + " validator = " + certPathValidatorM64106b);
                return 0;
            }
            for (String str2 : strArr) {
                arrayList.add((X509Certificate) certificateFactoryM64107c.generateCertificate(new ByteArrayInputStream(str2.getBytes(StandardCharsets.ISO_8859_1))));
            }
            try {
                certPathValidatorM64106b.validate(certificateFactoryM64107c.generateCertPath(arrayList), pKIXParametersFromPresetCA);
            } catch (CertPathValidatorException e11) {
                spduLog.Tloge(TAG, null, "validator excetion", "e", e11);
            }
            return 1;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return 0;
        }
    }

    private static PKIXParameters getPKIXParametersFromPresetCA() {
        PKIXParameters pKIXParametersM64108e = C19871a.m64104d().m64108e();
        if (pKIXParametersM64108e != null) {
            return pKIXParametersM64108e;
        }
        Set setM64109f = C19871a.m64104d().m64109f();
        if (setM64109f == null) {
            return null;
        }
        return C19871a.m64104d().m64110g(setM64109f);
    }
}
