package p001a;

/* renamed from: a.b */
/* loaded from: classes3.dex */
public abstract class AbstractC0004b {

    /* renamed from: a */
    public static final String f2a = "_COROUTINE";

    /* renamed from: b */
    public static final StackTraceElement m3b(Throwable th2, String str) {
        StackTraceElement stackTraceElement = th2.getStackTrace()[0];
        return new StackTraceElement(f2a + '.' + str, "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
    }
}
