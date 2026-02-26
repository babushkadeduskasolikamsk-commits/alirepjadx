package ea0;

import android.util.Log;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import ea0.C14208h;
import kotlin.ExceptionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ea0.a */
/* loaded from: classes3.dex */
public final class C14201a extends C14208h.b {

    /* renamed from: a */
    public static final C14201a f41976a = new C14201a();

    @Override // ea0.C14208h.b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void mo50231a(int i11, String str, String message, Throwable th2, C14207g accumulator) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(accumulator, "accumulator");
        StringBuilder sb2 = new StringBuilder();
        Object objValueOf = message;
        if (th2 != null) {
            String message2 = th2.getMessage();
            objValueOf = message;
            if (message2 != null) {
                objValueOf = Boolean.valueOf(message2.length() > 0);
            }
        }
        sb2.append(objValueOf);
        boolean zIsEmpty = accumulator.m50240a().isEmpty();
        if (th2 != null) {
            sb2.append(AVFSCacheConstants.COMMA_SEP);
            sb2.append("stacktrace= ");
            sb2.append(ExceptionsKt.stackTraceToString(th2));
        }
        if (!zIsEmpty) {
            sb2.append(AVFSCacheConstants.COMMA_SEP);
        }
        C14206f.f41980a.m50239a(accumulator, sb2);
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (i11 == 1 || i11 != 2) {
            return;
        }
        if (str == null) {
            str = "AndroidPrinter";
        }
        Log.e(str, string);
    }
}
