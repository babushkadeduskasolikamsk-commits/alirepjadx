package com.p125uc.webview.export.internal.p127uc.p128wa;

import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.utility.Log;
import com.taobao.orange.OConstant;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.zip.GZIPOutputStream;
import kotlin.KotlinVersion;

/* renamed from: com.uc.webview.export.internal.uc.wa.f */
/* loaded from: classes5.dex */
final class C13239f {

    /* renamed from: b */
    private static final char[] f39428b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a */
    static boolean f39427a = true;

    /* renamed from: a */
    public static boolean m47214a() {
        return f39427a;
    }

    /* renamed from: b */
    public static byte[] m47216b(byte[] bArr) throws IOException {
        byte[] byteArray = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.finish();
            gZIPOutputStream.close();
            byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Exception e11) {
            e11.printStackTrace();
            return byteArray;
        }
    }

    /* renamed from: a */
    public static String m47213a(String str) {
        try {
            byte[] bytes = str.getBytes(OConstant.UTF_8);
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder(bArrDigest.length * 2);
            for (byte b11 : bArrDigest) {
                char[] cArr = f39428b;
                char c11 = cArr[(b11 & 240) >> 4];
                char c12 = cArr[b11 & 15];
                sb2.append(c11);
                sb2.append(c12);
            }
            return sb2.toString();
        } catch (UnsupportedEncodingException e11) {
            Log.m47244e("SDKWaStat", "", e11);
            return null;
        } catch (NoSuchAlgorithmException e12) {
            Log.m47244e("SDKWaStat", "", e12);
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m47215a(byte[] bArr) throws Exception {
        Method method;
        Class<?> cls = Class.forName("org.chromium.android_webview.AwContentsStatics", false, SDKFactory.f38979c);
        try {
            method = cls.getDeclaredMethod("encryptData", byte[].class);
        } catch (Throwable unused) {
            method = cls.getMethod("encryptData", byte[].class);
        }
        byte[] bArr2 = new byte[bArr.length + 16];
        int length = bArr.length;
        bArr2[0] = (byte) (length & KotlinVersion.MAX_COMPONENT_VALUE);
        bArr2[1] = (byte) ((length >> 8) & KotlinVersion.MAX_COMPONENT_VALUE);
        bArr2[2] = (byte) ((length >> 16) & KotlinVersion.MAX_COMPONENT_VALUE);
        bArr2[3] = (byte) ((length >> 24) & KotlinVersion.MAX_COMPONENT_VALUE);
        for (int i11 = 4; i11 < 16; i11++) {
            bArr2[i11] = 0;
        }
        System.arraycopy(bArr, 0, bArr2, 16, bArr.length);
        return (byte[]) method.invoke(null, bArr2);
    }
}
