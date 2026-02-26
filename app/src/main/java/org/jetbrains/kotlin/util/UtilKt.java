package org.jetbrains.kotlin.util;

import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.konan.file.File;

@Metadata(m57990d1 = {"\u00006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0001\u001a\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u000bH\u0002\u001a\u001c\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u000b\u001a&\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u00012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u000bH\u0002\u001a\u001d\u0010\u0010\u001a\u0004\u0018\u0001H\u0011\"\u0004\b\u0000\u0010\u0011*\b\u0012\u0004\u0012\u0002H\u00110\u0012¢\u0006\u0002\u0010\u0013\u001a\u0012\u0010\u0014\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0001\u001a\u0012\u0010\u0016\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0001\u001a\u0012\u0010\u0017\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0001\u001a\u0012\u0010\u0019\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0001¨\u0006\u001a"}, m57991d2 = {"nTabs", "", "amount", "", "parseSpaceSeparatedArgs", "", "argsString", "printMilliseconds", "", "message", AgooConstants.MESSAGE_BODY, "Lkotlin/Function0;", "profile", "profileIf", "condition", "", "getValueOrNull", "T", "Lkotlin/Lazy;", "(Lkotlin/Lazy;)Ljava/lang/Object;", "prefixBaseNameIfNot", "prefix", "prefixIfNot", "removeSuffixIfPresent", "suffix", "suffixIfNot", "kotlin-util-io"}, m57992k = 2, m57993mv = {1, 5, 1}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Util.kt\norg/jetbrains/kotlin/util/UtilKt\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,76:1\n29#2,3:77\n1179#3,2:80\n*S KotlinDebug\n*F\n+ 1 Util.kt\norg/jetbrains/kotlin/util/UtilKt\n*L\n12#1:77,3\n56#1:80,2\n*E\n"})
/* loaded from: classes6.dex */
public final class UtilKt {
    @Nullable
    public static final <T> T getValueOrNull(@NotNull Lazy<? extends T> lazy) {
        Intrinsics.checkNotNullParameter(lazy, "<this>");
        if (lazy.isInitialized()) {
            return lazy.getValue();
        }
        return null;
    }

    @NotNull
    public static final String nTabs(int i11) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%1$-" + ((i11 + 1) * 4) + 's', Arrays.copyOf(new Object[]{""}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.StringBuilder] */
    @NotNull
    public static final List<String> parseSpaceSeparatedArgs(@NotNull String argsString) {
        Intrinsics.checkNotNullParameter(argsString, "argsString");
        ArrayList arrayList = new ArrayList();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new StringBuilder();
        boolean z11 = false;
        for (int i11 = 0; i11 < argsString.length(); i11++) {
            char cCharAt = argsString.charAt(i11);
            if (cCharAt == '\"') {
                boolean z12 = !z11;
                if (z11) {
                    parseSpaceSeparatedArgs$saveArg(objectRef, arrayList, true);
                }
                z11 = z12;
            } else if (!CharsKt.isWhitespace(cCharAt) || z11) {
                ((StringBuilder) objectRef.element).append(cCharAt);
            } else {
                parseSpaceSeparatedArgs$saveArg(objectRef, arrayList, false);
            }
        }
        if (!z11) {
            parseSpaceSeparatedArgs$saveArg(objectRef, arrayList, false);
            return arrayList;
        }
        throw new IllegalStateException(("No close-quote was found in " + objectRef.element + '.').toString());
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.StringBuilder] */
    private static final void parseSpaceSeparatedArgs$saveArg(Ref.ObjectRef<StringBuilder> objectRef, List<String> list, boolean z11) {
        if (z11 || !StringsKt.isBlank(objectRef.element)) {
            String string = objectRef.element.toString();
            Intrinsics.checkNotNullExpressionValue(string, "currentCharSequence.toString()");
            list.add(string);
            objectRef.element = new StringBuilder();
        }
    }

    @NotNull
    public static final String prefixBaseNameIfNot(@NotNull String str, @NotNull String prefix) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        File absoluteFile = new File(str).getAbsoluteFile();
        String name = absoluteFile.getName();
        return absoluteFile.getParent() + '/' + prefixIfNot(name, prefix);
    }

    @NotNull
    public static final String prefixIfNot(@NotNull String str, @NotNull String prefix) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        if (StringsKt.startsWith$default(str, prefix, false, 2, (Object) null)) {
            return str;
        }
        return prefix + str;
    }

    private static final void printMilliseconds(String str, Function0<Unit> function0) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        function0.invoke();
        System.out.println((Object) (str + ": " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms"));
    }

    public static final void profile(@NotNull String message, @NotNull Function0<Unit> body) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(body, "body");
        String property = System.getProperty("konan.profile");
        profileIf(property != null ? property.equals(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES) : false, message, body);
    }

    private static final void profileIf(boolean z11, String str, Function0<Unit> function0) {
        if (z11) {
            printMilliseconds(str, function0);
        } else {
            function0.invoke();
        }
    }

    @NotNull
    public static final String removeSuffixIfPresent(@NotNull String str, @NotNull String suffix) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        return StringsKt.endsWith$default(str, suffix, false, 2, (Object) null) ? StringsKt.dropLast(str, suffix.length()) : str;
    }

    @NotNull
    public static final String suffixIfNot(@NotNull String str, @NotNull String suffix) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        if (StringsKt.endsWith$default(str, suffix, false, 2, (Object) null)) {
            return str;
        }
        return str + suffix;
    }
}
