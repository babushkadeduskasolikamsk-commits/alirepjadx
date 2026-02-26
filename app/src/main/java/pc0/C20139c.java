package pc0;

import android.util.Log;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Level;
import java.util.logging.Logger;
import jc0.C17489e;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import mc0.C19092c;
import okhttp3.C19769x;

/* renamed from: pc0.c */
/* loaded from: classes3.dex */
public final class C20139c {

    /* renamed from: b */
    public static final Map f59079b;

    /* renamed from: c */
    public static final C20139c f59080c = new C20139c();

    /* renamed from: a */
    public static final CopyOnWriteArraySet f59078a = new CopyOnWriteArraySet();

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Package r22 = C19769x.class.getPackage();
        String name = r22 != null ? r22.getName() : null;
        if (name != null) {
            linkedHashMap.put(name, "OkHttp");
        }
        String name2 = C19769x.class.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "OkHttpClient::class.java.name");
        linkedHashMap.put(name2, "okhttp.OkHttpClient");
        String name3 = C19092c.class.getName();
        Intrinsics.checkNotNullExpressionValue(name3, "Http2::class.java.name");
        linkedHashMap.put(name3, "okhttp.Http2");
        String name4 = C17489e.class.getName();
        Intrinsics.checkNotNullExpressionValue(name4, "TaskRunner::class.java.name");
        linkedHashMap.put(name4, "okhttp.TaskRunner");
        linkedHashMap.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        f59079b = MapsKt.toMap(linkedHashMap);
    }

    /* renamed from: a */
    public final void m64559a(String loggerName, int i11, String message, Throwable th2) {
        int iMin;
        Intrinsics.checkNotNullParameter(loggerName, "loggerName");
        Intrinsics.checkNotNullParameter(message, "message");
        String strM64562d = m64562d(loggerName);
        if (Log.isLoggable(strM64562d, i11)) {
            if (th2 != null) {
                message = message + "\n" + Log.getStackTraceString(th2);
            }
            String str = message;
            int length = str.length();
            int i12 = 0;
            while (i12 < length) {
                int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, '\n', i12, false, 4, (Object) null);
                if (iIndexOf$default == -1) {
                    iIndexOf$default = length;
                }
                while (true) {
                    iMin = Math.min(iIndexOf$default, i12 + 4000);
                    String strSubstring = str.substring(i12, iMin);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    Log.println(i11, strM64562d, strSubstring);
                    if (iMin >= iIndexOf$default) {
                        break;
                    } else {
                        i12 = iMin;
                    }
                }
                i12 = iMin + 1;
            }
        }
    }

    /* renamed from: b */
    public final void m64560b() {
        for (Map.Entry entry : f59079b.entrySet()) {
            m64561c((String) entry.getKey(), (String) entry.getValue());
        }
    }

    /* renamed from: c */
    public final void m64561c(String str, String str2) throws SecurityException {
        Logger logger = Logger.getLogger(str);
        if (f59078a.add(logger)) {
            Intrinsics.checkNotNullExpressionValue(logger, "logger");
            logger.setUseParentHandlers(false);
            logger.setLevel(Log.isLoggable(str2, 3) ? Level.FINE : Log.isLoggable(str2, 4) ? Level.INFO : Level.WARNING);
            logger.addHandler(C20140d.f59081a);
        }
    }

    /* renamed from: d */
    public final String m64562d(String str) {
        String str2 = (String) f59079b.get(str);
        return str2 != null ? str2 : StringsKt.take(str, 23);
    }
}
