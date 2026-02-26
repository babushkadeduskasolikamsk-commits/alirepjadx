package android.taobao.windvane.extra.p020uc;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import com.p125uc.webview.export.extension.UCCore;
import com.taobao.orange.OConstant;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.net.URI;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import p502q.InterfaceC20329p;

/* renamed from: android.taobao.windvane.extra.uc.d */
/* loaded from: classes3.dex */
public abstract class AbstractC0343d {

    /* renamed from: a */
    public static final String[] f896a = {"00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "0A", "0B", "0C", "0D", "0E", "0F", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "1A", "1B", "1C", "1D", "1E", "1F", InterfaceC20329p.NOT_INSTALL_FAILED, "21", "22", "23", "24", InterfaceC20329p.ZIP_REMOVED_BY_CONFIG, InterfaceC20329p.ZIP_CONFIG_EMPTY_FAILED, "27", "28", "29", "2A", "2B", "2C", "2D", "2E", "2F", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "3A", "3B", "3C", "3D", "3E", "3F", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "4A", "4B", "4C", "4D", "4E", "4F", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59", "5A", "5B", "5C", "5D", "5E", "5F", "60", "61", "62", "63", "64", "65", "66", "67", "68", "69", "6A", "6B", "6C", "6D", "6E", "6F", "70", "71", "72", "73", "74", "75", "76", "77", "78", "79", "7A", "7B", "7C", "7D", "7E", "7F", "80", "81", "82", "83", "84", "85", "86", "87", "88", "89", "8A", "8B", "8C", "8D", "8E", "8F", "90", "91", "92", "93", "94", "95", "96", "97", "98", "99", "9A", "9B", "9C", "9D", "9E", "9F", "A0", "A1", "A2", "A3", "A4", "A5", "A6", "A7", "A8", "A9", "AA", "AB", UCCore.OPTION_HARDWARE_ACCELERATED, "AD", "AE", "AF", "B0", "B1", "B2", "B3", "B4", "B5", "B6", "B7", "B8", "B9", "BA", "BB", "BC", "BD", "BE", "BF", "C0", "C1", "C2", "C3", "C4", "C5", "C6", "C7", "C8", "C9", "CA", "CB", "CC", "CD", "CE", "CF", "D0", "D1", "D2", "D3", "D4", "D5", "D6", "D7", "D8", "D9", "DA", "DB", "DC", "DD", "DE", "DF", "E0", "E1", "E2", "E3", "E4", "E5", "E6", "E7", "E8", "E9", "EA", "EB", "EC", "ED", "EE", "EF", "F0", "F1", "F2", "F3", "F4", "F5", "F6", "F7", "F8", "F9", "FA", "FB", "FC", "FD", "FE", "FF"};

    /* renamed from: b */
    public static final byte[] f897b = {63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 63, 63, 63, 63, 63, 63, 63, 10, 11, 12, 13, 14, 15, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 10, 11, 12, 13, 14, 15, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63};

    /* renamed from: a */
    public static String m1034a(String str) {
        try {
            URL url = new URL(str);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(url.getProtocol());
            stringBuffer.append("://");
            stringBuffer.append(url.getHost());
            int port = url.getPort();
            if (port != 80 && port != -1) {
                stringBuffer.append(StringUtils.PROCESS_POSTFIX_DELIMITER + port);
            }
            String path = url.getPath();
            String query = url.getQuery();
            if (!TextUtils.isEmpty(path)) {
                boolean z11 = true;
                if (path.length() <= 1 || path.lastIndexOf("/") != path.length() - 1) {
                    z11 = false;
                }
                String[] strArrSplit = path.split("/");
                if (strArrSplit != null) {
                    stringBuffer.append("/");
                    int length = strArrSplit.length;
                    for (int i11 = 0; i11 < length; i11++) {
                        if (!TextUtils.isEmpty(strArrSplit[i11])) {
                            stringBuffer.append(URLEncoder.encode(m1035b(strArrSplit[i11]), OConstant.UTF_8));
                            if (i11 < length - 1) {
                                stringBuffer.append("/");
                            }
                        }
                    }
                }
                if (z11) {
                    stringBuffer.append("/");
                }
            }
            if (!TextUtils.isEmpty(query)) {
                stringBuffer.append(WVUtils.URL_DATA_CHAR);
                String[] strArrSplit2 = query.split("&");
                if (strArrSplit2 != null) {
                    int length2 = strArrSplit2.length;
                    for (int i12 = 0; i12 < length2; i12++) {
                        int iIndexOf = strArrSplit2[i12].indexOf(61);
                        if (-1 != iIndexOf) {
                            stringBuffer.append(strArrSplit2[i12].substring(0, iIndexOf) + "=" + URLEncoder.encode(m1035b(strArrSplit2[i12].substring(iIndexOf + 1)), OConstant.UTF_8));
                            if (i12 < length2 - 1) {
                                stringBuffer.append("&");
                            }
                        }
                    }
                }
            }
            return stringBuffer.toString();
        } catch (Throwable unused) {
            return str;
        }
    }

    /* renamed from: b */
    public static String m1035b(String str) {
        String strDecode = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            strDecode = URLDecoder.decode(str, OConstant.UTF_8);
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(strDecode)) {
            try {
                strDecode = URLDecoder.decode(str, "gbk");
            } catch (Throwable unused2) {
            }
        }
        if (TextUtils.isEmpty(strDecode)) {
            try {
                strDecode = m1037d(str);
            } catch (Throwable unused3) {
            }
        }
        return TextUtils.isEmpty(strDecode) ? str : strDecode;
    }

    /* renamed from: c */
    public static String m1036c(String str) {
        try {
            URI.create(str);
            return str;
        } catch (Throwable unused) {
            return m1034a(str);
        }
    }

    /* renamed from: d */
    public static String m1037d(String str) {
        int i11;
        StringBuffer stringBuffer = new StringBuffer();
        int length = str.length();
        int i12 = 0;
        while (i12 < length) {
            char cCharAt = str.charAt(i12);
            if (cCharAt == '+') {
                stringBuffer.append(' ');
            } else if ('A' <= cCharAt && cCharAt <= 'Z') {
                stringBuffer.append(cCharAt);
            } else if ('a' <= cCharAt && cCharAt <= 'z') {
                stringBuffer.append(cCharAt);
            } else if ('0' <= cCharAt && cCharAt <= '9') {
                stringBuffer.append(cCharAt);
            } else if (cCharAt == '-' || cCharAt == '_' || cCharAt == '.' || cCharAt == '!' || cCharAt == '~' || cCharAt == '*' || cCharAt == '/' || cCharAt == '(' || cCharAt == ')') {
                stringBuffer.append(cCharAt);
            } else if (cCharAt == '%') {
                int i13 = i12 + 1;
                if ('u' != str.charAt(i13)) {
                    byte[] bArr = f897b;
                    i12 += 2;
                    i11 = (bArr[str.charAt(i13)] << 4) | bArr[str.charAt(i12)];
                } else {
                    byte[] bArr2 = f897b;
                    int i14 = ((((bArr2[str.charAt(i12 + 2)] << 4) | bArr2[str.charAt(i12 + 3)]) << 4) | bArr2[str.charAt(i12 + 4)]) << 4;
                    i12 += 5;
                    i11 = bArr2[str.charAt(i12)] | i14;
                }
                stringBuffer.append((char) i11);
            }
            i12++;
        }
        return stringBuffer.toString();
    }
}
