package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import android.util.Size;
import androidx.camera.core.impl.InterfaceC1018c2;
import com.alibaba.wireless.security.SecExceptionCode;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes3.dex */
public class SmallDisplaySizeQuirk implements InterfaceC1018c2 {

    /* renamed from: a */
    public static final Map f2798a;

    static {
        HashMap map = new HashMap();
        f2798a = map;
        map.put("REDMI NOTE 8", new Size(1080, 2340));
        map.put("REDMI NOTE 7", new Size(1080, 2340));
        map.put("SM-A207M", new Size(720, 1560));
        map.put("REDMI NOTE 7S", new Size(1080, 2340));
        map.put("SM-A127F", new Size(720, SecExceptionCode.SEC_ERROR_SAFETOKEN));
        map.put("SM-A536E", new Size(1080, SecExceptionCode.SEC_ERROR_UNIFIED_SECURITY));
        map.put("220233L2I", new Size(720, SecExceptionCode.SEC_ERROR_SAFETOKEN));
        map.put("V2149", new Size(720, SecExceptionCode.SEC_ERROR_SAFETOKEN));
        map.put("VIVO 1920", new Size(1080, 2340));
        map.put("CPH2223", new Size(1080, SecExceptionCode.SEC_ERROR_UNIFIED_SECURITY));
        map.put("V2029", new Size(720, SecExceptionCode.SEC_ERROR_SAFETOKEN));
        map.put("CPH1901", new Size(720, 1520));
        map.put("REDMI Y3", new Size(720, 1520));
        map.put("SM-A045M", new Size(720, SecExceptionCode.SEC_ERROR_SAFETOKEN));
        map.put("SM-A146U", new Size(1080, 2408));
        map.put("CPH1909", new Size(720, 1520));
        map.put("NOKIA 4.2", new Size(720, 1520));
        map.put("SM-G960U1", new Size(1440, 2960));
        map.put("SM-A137F", new Size(1080, 2408));
        map.put("VIVO 1816", new Size(720, 1520));
        map.put("INFINIX X6817", new Size(720, SecExceptionCode.SEC_ERROR_SAFETOKEN_CALL_VM_FAILED));
        map.put("SM-A037F", new Size(720, SecExceptionCode.SEC_ERROR_SAFETOKEN));
        map.put("NOKIA 2.4", new Size(720, SecExceptionCode.SEC_ERROR_SAFETOKEN));
        map.put("SM-A125M", new Size(720, SecExceptionCode.SEC_ERROR_SAFETOKEN));
        map.put("INFINIX X670", new Size(1080, SecExceptionCode.SEC_ERROR_UNIFIED_SECURITY));
    }

    /* renamed from: e */
    public static boolean m2967e() {
        return f2798a.containsKey(Build.MODEL.toUpperCase(Locale.US));
    }

    /* renamed from: d */
    public Size m2968d() {
        return (Size) f2798a.get(Build.MODEL.toUpperCase(Locale.US));
    }
}
