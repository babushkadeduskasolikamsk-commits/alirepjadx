package yh0;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.util.IdentityHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: yh0.a */
/* loaded from: classes6.dex */
public abstract class AbstractC23223a {
    /* renamed from: a */
    public static final Appendable m73567a(Appendable appendable, int i11) throws IOException {
        for (int i12 = 0; i12 < i11; i12++) {
            appendable.append("\t");
        }
        return appendable;
    }

    /* renamed from: b */
    public static final void m73568b(Throwable th2, Appendable out) throws IOException {
        Intrinsics.checkNotNullParameter(th2, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        StackTraceElement[] stackTrace = th2.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "stackTrace");
        m73570d(th2, out, 0, null, stackTrace, 0, new IdentityHashMap(), 22, null);
    }

    /* renamed from: c */
    public static final void m73569c(Throwable th2, Appendable appendable, int i11, String str, StackTraceElement[] stackTraceElementArr, int i12, Map map) throws IOException {
        Map map2 = map;
        if (map2.containsKey(th2)) {
            Appendable appendableAppend = m73567a(appendable, 1).append("[CIRCULAR REFERENCE: ").append(th2.toString()).append("]");
            Intrinsics.checkNotNullExpressionValue(appendableAppend, "out.appendIndent(1)\n    …s.toString()).append(\"]\")");
            Intrinsics.checkNotNullExpressionValue(appendableAppend.append('\n'), "append('\\n')");
            return;
        }
        m73575i(map2, th2);
        Appendable appendableAppend2 = m73567a(appendable, i11).append(str).append(th2.toString());
        Intrinsics.checkNotNullExpressionValue(appendableAppend2, "out.appendIndent(indent)…).append(this.toString())");
        Intrinsics.checkNotNullExpressionValue(appendableAppend2.append('\n'), "append('\\n')");
        int iM73574h = m73574h(th2, stackTraceElementArr);
        int length = iM73574h > 0 ? iM73574h : stackTraceElementArr.length - i12;
        int i13 = 0;
        for (int i14 = 0; i14 < length; i14++) {
            m73572f(stackTraceElementArr[i14], appendable, i11 + 1, null, 4, null);
        }
        if (iM73574h > 0) {
            Appendable appendableAppend3 = m73567a(appendable, i11 + 1).append("... ").append(String.valueOf(iM73574h)).append(" calls repeat");
            Intrinsics.checkNotNullExpressionValue(appendableAppend3, "out.appendIndent(indent …).append(\" calls repeat\")");
            Intrinsics.checkNotNullExpressionValue(appendableAppend3.append('\n'), "append('\\n')");
        } else if (i12 != 0) {
            Appendable appendableAppend4 = m73567a(appendable, i11 + 1).append("... ").append(String.valueOf(i12)).append(" more");
            Intrinsics.checkNotNullExpressionValue(appendableAppend4, "out.appendIndent(indent …String()).append(\" more\")");
            Intrinsics.checkNotNullExpressionValue(appendableAppend4.append('\n'), "append('\\n')");
        }
        Throwable[] suppressed = th2.getSuppressed();
        Intrinsics.checkNotNullExpressionValue(suppressed, "suppressed");
        int length2 = suppressed.length;
        while (i13 < length2) {
            Throwable supp = suppressed[i13];
            StackTraceElement[] suppTrace = supp.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(supp, "supp");
            Intrinsics.checkNotNullExpressionValue(suppTrace, "suppTrace");
            m73569c(supp, appendable, i11 + 1, "Suppressed: ", suppTrace, m73573g(stackTraceElementArr, suppTrace), map2);
            i13++;
            map2 = map;
        }
        Throwable cause = th2.getCause();
        if (cause != null) {
            StackTraceElement[] causeTrace = cause.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(causeTrace, "causeTrace");
            m73569c(cause, appendable, i11, "Caused by: ", causeTrace, m73573g(stackTraceElementArr, causeTrace), map);
        }
    }

    /* renamed from: d */
    public static /* synthetic */ void m73570d(Throwable th2, Appendable appendable, int i11, String str, StackTraceElement[] stackTraceElementArr, int i12, Map map, int i13, Object obj) throws IOException {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            str = "";
        }
        if ((i13 & 16) != 0) {
            i12 = 0;
        }
        m73569c(th2, appendable, i11, str, stackTraceElementArr, i12, map);
    }

    /* renamed from: e */
    public static final void m73571e(StackTraceElement stackTraceElement, Appendable out, int i11, String prefix) throws IOException {
        String fileName;
        Intrinsics.checkNotNullParameter(stackTraceElement, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        m73567a(out, i11).append(prefix);
        if (stackTraceElement.isNativeMethod()) {
            fileName = "Native Method";
        } else {
            fileName = stackTraceElement.getFileName();
            if (fileName == null) {
                fileName = "Unknown Source";
            }
        }
        out.append(stackTraceElement.getClassName()).append(".").append(stackTraceElement.getMethodName()).append("(").append(fileName);
        if (stackTraceElement.getLineNumber() >= 0) {
            out.append(StringUtils.PROCESS_POSTFIX_DELIMITER).append(String.valueOf(stackTraceElement.getLineNumber()));
        }
        Appendable appendableAppend = out.append(")");
        Intrinsics.checkNotNullExpressionValue(appendableAppend, "out.append(\")\")");
        Intrinsics.checkNotNullExpressionValue(appendableAppend.append('\n'), "append('\\n')");
    }

    /* renamed from: f */
    public static /* synthetic */ void m73572f(StackTraceElement stackTraceElement, Appendable appendable, int i11, String str, int i12, Object obj) throws IOException {
        if ((i12 & 2) != 0) {
            i11 = 1;
        }
        if ((i12 & 4) != 0) {
            str = "at ";
        }
        m73571e(stackTraceElement, appendable, i11, str);
    }

    /* renamed from: g */
    public static final int m73573g(StackTraceElement[] stackTraceElementArr, StackTraceElement[] stackTraceElementArr2) {
        int lastIndex = ArraysKt.getLastIndex(stackTraceElementArr);
        for (int lastIndex2 = ArraysKt.getLastIndex(stackTraceElementArr2); lastIndex >= 0 && lastIndex2 >= 0 && Intrinsics.areEqual(stackTraceElementArr[lastIndex], stackTraceElementArr2[lastIndex2]); lastIndex2--) {
            lastIndex--;
        }
        return ArraysKt.getLastIndex(stackTraceElementArr) - lastIndex;
    }

    /* renamed from: h */
    public static final int m73574h(Throwable th2, StackTraceElement[] stackTraceElementArr) {
        if (th2 instanceof StackOverflowError) {
            StackTraceElement stackTraceElement = stackTraceElementArr[0];
            int length = stackTraceElementArr.length;
            for (int i11 = 1; i11 < length; i11++) {
                if (Intrinsics.areEqual(stackTraceElement, stackTraceElementArr[i11])) {
                    return i11;
                }
            }
        }
        return 0;
    }

    /* renamed from: i */
    public static final void m73575i(Map map, Object obj) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.put(obj, Unit.INSTANCE);
    }
}
