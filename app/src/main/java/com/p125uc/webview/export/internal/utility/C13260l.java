package com.p125uc.webview.export.internal.utility;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.webkit.ValueCallback;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.internal.setup.UCSetupException;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.nio.ByteBuffer;
import java.security.PublicKey;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.HashSet;

/* renamed from: com.uc.webview.export.internal.utility.l */
/* loaded from: classes5.dex */
public final class C13260l {

    /* renamed from: com.uc.webview.export.internal.utility.l$b */
    public static class b implements ValueCallback<Object[]> {

        /* renamed from: a */
        private String f39521a;

        public b(String str) {
            this.f39521a = str;
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(Object[] objArr) {
            Object[] objArr2 = objArr;
            Log.m47241d("VerifyStat", "orign: " + this.f39521a + " objects: " + Arrays.toString(objArr2));
            if (objArr2 == null || objArr2.length != 2) {
                return;
            }
            Object obj = objArr2[0];
            if (obj instanceof Integer) {
                Object obj2 = objArr2[1];
                if (obj2 instanceof Integer) {
                    String string = ((Integer) obj2).toString();
                    int iIntValue = ((Integer) obj).intValue();
                    if (iIntValue == 8) {
                        IWaStat.WaStat.stat(String.format("%s_err_%s", this.f39521a, string));
                    } else {
                        if (iIntValue != 10) {
                            return;
                        }
                        IWaStat.WaStat.stat(String.format("%s_ver_%s", this.f39521a, string));
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static boolean m47331a(String str, Context context, Context context2, ValueCallback<Object[]> valueCallback) {
        try {
            C13271w.m47430a(str, context);
            boolean zM47332a = m47332a(str, context, context2, valueCallback, null);
            if (!zM47332a) {
                C13271w.m47429a(str, context, zM47332a);
            }
            return zM47332a;
        } catch (UCSetupException unused) {
            return false;
        }
    }

    /* renamed from: com.uc.webview.export.internal.utility.l$a */
    public static class a {
        /* renamed from: a */
        public static Signature[] m47335a(Context context, String str) throws PackageManager.NameNotFoundException {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 64);
                if (packageInfo == null) {
                    return null;
                }
                return packageInfo.signatures;
            } catch (Exception e11) {
                e11.printStackTrace();
                Log.m47243e("SignatureVerifier", e11.getMessage());
                return null;
            }
        }

        /* renamed from: b */
        private static Signature[] m47339b(Context context, String str) throws Exception {
            Class<?> cls = Class.forName("android.content.pm.PackageParser");
            Object objNewInstance = cls.getConstructor(null).newInstance(null);
            Class<?> cls2 = Integer.TYPE;
            Object objInvoke = cls.getMethod("parsePackage", File.class, cls2).invoke(objNewInstance, new File(str), 0);
            try {
                cls.getMethod("collectCertificates", Class.forName("android.content.pm.PackageParser$Package"), cls2).invoke(objNewInstance, objInvoke, 64);
                return (Signature[]) objInvoke.getClass().getField("mSignatures").get(objInvoke);
            } catch (Throwable unused) {
                cls.getMethod("collectCertificates", Class.forName("android.content.pm.PackageParser$Package"), Boolean.TYPE).invoke(objNewInstance, objInvoke, Boolean.TRUE);
                Object obj = objInvoke.getClass().getField("mSigningDetails").get(objInvoke);
                return (Signature[]) obj.getClass().getField("signatures").get(obj);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x005f A[Catch: all -> 0x005b, TRY_LEAVE, TryCatch #2 {all -> 0x005b, blocks: (B:3:0x0012, B:5:0x0023, B:13:0x0039, B:14:0x0046, B:16:0x0049, B:28:0x008e, B:35:0x00a0, B:34:0x009b, B:8:0x002b, B:11:0x0033, B:20:0x005f), top: B:43:0x0012 }] */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x009b A[Catch: all -> 0x005b, TRY_ENTER, TryCatch #2 {all -> 0x005b, blocks: (B:3:0x0012, B:5:0x0023, B:13:0x0039, B:14:0x0046, B:16:0x0049, B:28:0x008e, B:35:0x00a0, B:34:0x009b, B:8:0x002b, B:11:0x0033, B:20:0x005f), top: B:43:0x0012 }] */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static android.content.pm.Signature[] m47336a(android.content.Context r10, java.lang.String r11, android.webkit.ValueCallback<java.lang.Object[]> r12) {
            /*
                r0 = 1
                java.lang.Object[] r1 = new java.lang.Object[r0]
                r2 = 0
                r1[r2] = r11
                java.lang.String r3 = "getUninstalledAPKSignature(): archiveApkFilePath = %1s"
                java.lang.String r1 = java.lang.String.format(r3, r1)
                java.lang.String r3 = "SignatureVerifier"
                com.p125uc.webview.export.internal.utility.Log.m47241d(r3, r1)
                r1 = 0
                long r4 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L5b
                java.lang.String r6 = "sc_vrfv1"
                java.lang.String r6 = com.p125uc.webview.export.extension.UCCore.getParam(r6)     // Catch: java.lang.Throwable -> L5b
                boolean r6 = java.lang.Boolean.parseBoolean(r6)     // Catch: java.lang.Throwable -> L5b
                r7 = 2
                if (r6 != 0) goto L5f
                boolean r8 = com.p125uc.webview.export.cyclone.UCCyclone.detectZipByFileType(r11)     // Catch: java.lang.Throwable -> L5b
                if (r8 != 0) goto L2b
                r8 = 0
                goto L37
            L2b:
                boolean r8 = com.p125uc.webview.export.internal.utility.C13249a.m47256a(r11)     // Catch: java.lang.Throwable -> L5b
                if (r8 == 0) goto L33
                r8 = 1
                goto L37
            L33:
                boolean r8 = com.p125uc.webview.export.internal.utility.AbstractC13272x.m47433a(r11)     // Catch: java.lang.Throwable -> L5b
            L37:
                if (r8 == 0) goto L5f
                java.lang.String r10 = "摘要校验V2!"
                com.p125uc.webview.export.internal.utility.Log.m47241d(r3, r10)     // Catch: java.lang.Throwable -> L5b
                java.security.cert.X509Certificate[][] r10 = com.p125uc.webview.export.internal.utility.C13249a.m47264b(r11)     // Catch: java.lang.Throwable -> L5b
                int r11 = r10.length     // Catch: java.lang.Throwable -> L5b
                android.content.pm.Signature[] r11 = new android.content.pm.Signature[r11]     // Catch: java.lang.Throwable -> L5b
                r6 = 0
            L46:
                int r8 = r10.length     // Catch: java.lang.Throwable -> L5b
                if (r6 >= r8) goto L5d
                android.content.pm.Signature r8 = new android.content.pm.Signature     // Catch: java.lang.Throwable -> L5b
                r9 = r10[r6]     // Catch: java.lang.Throwable -> L5b
                r9 = r9[r2]     // Catch: java.lang.Throwable -> L5b
                byte[] r9 = r9.getEncoded()     // Catch: java.lang.Throwable -> L5b
                r8.<init>(r9)     // Catch: java.lang.Throwable -> L5b
                r11[r6] = r8     // Catch: java.lang.Throwable -> L5b
                int r6 = r6 + 1
                goto L46
            L5b:
                r10 = move-exception
                goto Lbc
            L5d:
                r10 = 2
                goto L75
            L5f:
                java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5b
                java.lang.String r9 = "摘要校验V1! 强制V1:"
                r8.<init>(r9)     // Catch: java.lang.Throwable -> L5b
                r8.append(r6)     // Catch: java.lang.Throwable -> L5b
                java.lang.String r6 = r8.toString()     // Catch: java.lang.Throwable -> L5b
                com.p125uc.webview.export.internal.utility.Log.m47241d(r3, r6)     // Catch: java.lang.Throwable -> L5b
                android.content.pm.Signature[] r11 = m47339b(r10, r11)     // Catch: java.lang.Throwable -> L5b
                r10 = 1
            L75:
                if (r12 == 0) goto L8c
                r6 = 10
                java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> L8b
                java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Throwable -> L8b
                java.lang.Object[] r7 = new java.lang.Object[r7]     // Catch: java.lang.Throwable -> L8b
                r7[r2] = r6     // Catch: java.lang.Throwable -> L8b
                r7[r0] = r10     // Catch: java.lang.Throwable -> L8b
                r12.onReceiveValue(r7)     // Catch: java.lang.Throwable -> L8b
                goto L8c
            L8b:
            L8c:
                if (r11 == 0) goto L9b
                int r10 = r11.length     // Catch: java.lang.Throwable -> L5b
                if (r10 <= 0) goto L9b
                java.lang.String r10 = "摘要校验成功!"
                com.p125uc.webview.export.internal.utility.Log.m47241d(r3, r10)     // Catch: java.lang.Throwable -> L98
                r1 = r11
                goto La0
            L98:
                r10 = move-exception
                r1 = r11
                goto Lbc
            L9b:
                java.lang.String r10 = "摘要校验失败"
                com.p125uc.webview.export.internal.utility.Log.m47243e(r3, r10)     // Catch: java.lang.Throwable -> L5b
            La0:
                java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5b
                java.lang.String r11 = "耗时："
                r10.<init>(r11)     // Catch: java.lang.Throwable -> L5b
                long r11 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L5b
                long r11 = r11 - r4
                r10.append(r11)     // Catch: java.lang.Throwable -> L5b
                java.lang.String r11 = "ms"
                r10.append(r11)     // Catch: java.lang.Throwable -> L5b
                java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> L5b
                com.p125uc.webview.export.internal.utility.Log.m47245i(r3, r10)     // Catch: java.lang.Throwable -> L5b
                goto Lc6
            Lbc:
                r10.printStackTrace()
                java.lang.String r10 = r10.getMessage()
                com.p125uc.webview.export.internal.utility.Log.m47243e(r3, r10)
            Lc6:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.p125uc.webview.export.internal.utility.C13260l.a.m47336a(android.content.Context, java.lang.String, android.webkit.ValueCallback):android.content.pm.Signature[]");
        }

        /* renamed from: a */
        public static Signature[] m47337a(byte[] bArr) throws Exception {
            X509Certificate[][] x509CertificateArrM47259a = C13249a.m47259a(ByteBuffer.wrap(bArr));
            Signature[] signatureArr = new Signature[x509CertificateArrM47259a.length];
            for (int i11 = 0; i11 < x509CertificateArrM47259a.length; i11++) {
                signatureArr[i11] = new Signature(x509CertificateArrM47259a[i11][0].getEncoded());
            }
            return signatureArr;
        }

        /* renamed from: a */
        public static PublicKey[] m47338a(Signature[] signatureArr) {
            if (signatureArr != null) {
                try {
                    if (signatureArr.length != 0) {
                        int length = signatureArr.length;
                        PublicKey[] publicKeyArr = new PublicKey[length];
                        for (int i11 = 0; i11 < length; i11++) {
                            publicKeyArr[i11] = ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[i11].toByteArray()))).getPublicKey();
                        }
                        return publicKeyArr;
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                    Log.m47243e("SignatureVerifier", "获取公钥异常：\n" + e11.getMessage());
                }
            }
            return null;
        }

        /* renamed from: a */
        public static final boolean m47334a(PublicKey[] publicKeyArr) {
            return publicKeyArr == null || publicKeyArr.length <= 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x021a A[Catch: all -> 0x0216, TryCatch #3 {all -> 0x0216, blocks: (B:79:0x021a, B:81:0x0221, B:83:0x0228, B:84:0x0235, B:75:0x0212, B:72:0x01f6), top: B:93:0x01f6, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0221 A[Catch: all -> 0x0216, TryCatch #3 {all -> 0x0216, blocks: (B:79:0x021a, B:81:0x0221, B:83:0x0228, B:84:0x0235, B:75:0x0212, B:72:0x01f6), top: B:93:0x01f6, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0228 A[Catch: all -> 0x0216, TryCatch #3 {all -> 0x0216, blocks: (B:79:0x021a, B:81:0x0221, B:83:0x0228, B:84:0x0235, B:75:0x0212, B:72:0x01f6), top: B:93:0x01f6, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m47332a(java.lang.String r20, android.content.Context r21, android.content.Context r22, android.webkit.ValueCallback<java.lang.Object[]> r23, com.p125uc.webview.export.internal.utility.C13258j.a r24) {
        /*
            Method dump skipped, instructions count: 607
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p125uc.webview.export.internal.utility.C13260l.m47332a(java.lang.String, android.content.Context, android.content.Context, android.webkit.ValueCallback, com.uc.webview.export.internal.utility.j$a):boolean");
    }

    /* renamed from: a */
    private static final boolean m47333a(PublicKey[] publicKeyArr, Signature[] signatureArr) {
        try {
            PublicKey[] publicKeyArrM47338a = a.m47338a(signatureArr);
            if (a.m47334a(publicKeyArrM47338a)) {
                Log.m47241d("SignatureVerifier", "公钥校验错误：Implement.isEmpty(appPublicKeys) == true");
                return false;
            }
            if (publicKeyArrM47338a != null && publicKeyArr != null) {
                HashSet hashSet = new HashSet();
                for (PublicKey publicKey : publicKeyArrM47338a) {
                    hashSet.add(publicKey);
                }
                HashSet hashSet2 = new HashSet();
                for (PublicKey publicKey2 : publicKeyArr) {
                    hashSet2.add(publicKey2);
                }
                if (hashSet.equals(hashSet2)) {
                    Log.m47241d("SignatureVerifier", "公钥校验正确!");
                    return true;
                }
            } else {
                Log.m47243e("SignatureVerifier", "Sign.equals: s1 == null || s2 == null");
            }
            Log.m47241d("SignatureVerifier", "公钥校验错误：Implement.equals(appPublicKeys, archiveKeys) == false");
            return false;
        } catch (Throwable th2) {
            th2.printStackTrace();
            Log.m47241d("SignatureVerifier", "公钥校验错误：Implement.isEmpty(appPublicKeys) == true");
            return false;
        }
    }
}
