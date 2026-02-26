package bt;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.p125uc.webview.export.extension.UCExtension;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.text.MessageFormat;
import java.util.Hashtable;
import r50.C20666b;
import st.AbstractC21598f;
import u50.C22005b;

/* renamed from: bt.b */
/* loaded from: classes4.dex */
public abstract class AbstractC3450b {
    /* renamed from: a */
    public static Bitmap m15338a(String str, int i11, int i12, String str2, String str3, String str4, int i13, int i14) throws NumberFormatException {
        if (!TextUtils.isEmpty(str) && i11 >= 0 && i12 >= 0) {
            try {
                Hashtable hashtable = new Hashtable();
                if (!TextUtils.isEmpty(str2)) {
                    hashtable.put(EncodeHintType.CHARACTER_SET, str2);
                }
                if (!TextUtils.isEmpty(str3)) {
                    hashtable.put(EncodeHintType.ERROR_CORRECTION, str3);
                }
                if (!TextUtils.isEmpty(str4)) {
                    hashtable.put(EncodeHintType.MARGIN, str4);
                }
                C20666b c20666bM70198a = new C22005b().m70198a(str, BarcodeFormat.QR_CODE, i11, i12, hashtable);
                int[] iArr = new int[i11 * i12];
                for (int i15 = 0; i15 < i12; i15++) {
                    for (int i16 = 0; i16 < i11; i16++) {
                        if (c20666bM70198a.m66128e(i16, i15)) {
                            iArr[(i15 * i11) + i16] = i13;
                        } else {
                            iArr[(i15 * i11) + i16] = i14;
                        }
                    }
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.setPixels(iArr, 0, i11, 0, 0, i11, i12);
                return bitmapCreateBitmap;
            } catch (WriterException e11) {
                e11.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: b */
    public static Bitmap m15339b(String str, int i11, int i12) {
        return m15340c(str, i11, i12, Constants.ENCODING, "H", "2", UCExtension.EXTEND_INPUT_TYPE_MASK, -1);
    }

    /* renamed from: c */
    public static Bitmap m15340c(String str, int i11, int i12, String str2, String str3, String str4, int i13, int i14) {
        return m15338a(str, i11, i12, str2, str3, str4, i13, i14);
    }

    /* renamed from: d */
    public static String m15341d(String str) throws UnsupportedEncodingException {
        String strEncode;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (AbstractC21598f.m69276a()) {
            try {
                strEncode = URLEncoder.encode(str, Constants.ENCODING);
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
            }
        } else {
            strEncode = null;
        }
        if (!TextUtils.isEmpty(strEncode)) {
            str = strEncode;
        }
        return MessageFormat.format("https://chart.googleapis.com/chart?cht=qr&chl={0}&choe=UTF-8&chs=300x300", str);
    }
}
