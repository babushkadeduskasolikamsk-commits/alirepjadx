package androidx.profileinstaller;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Arrays;

/* renamed from: androidx.profileinstaller.l */
/* loaded from: classes3.dex */
public abstract class AbstractC2544l {

    /* renamed from: a */
    public static final byte[] f9003a = {48, 49, 53, 0};

    /* renamed from: b */
    public static final byte[] f9004b = {48, 49, 48, 0};

    /* renamed from: c */
    public static final byte[] f9005c = {48, 48, 57, 0};

    /* renamed from: d */
    public static final byte[] f9006d = {48, 48, 53, 0};

    /* renamed from: e */
    public static final byte[] f9007e = {48, 48, 49, 0};

    /* renamed from: f */
    public static final byte[] f9008f = {48, 48, 49, 0};

    /* renamed from: g */
    public static final byte[] f9009g = {48, 48, 50, 0};

    /* renamed from: a */
    public static String m11666a(byte[] bArr) {
        return (Arrays.equals(bArr, f9007e) || Arrays.equals(bArr, f9006d)) ? StringUtils.PROCESS_POSTFIX_DELIMITER : "!";
    }
}
