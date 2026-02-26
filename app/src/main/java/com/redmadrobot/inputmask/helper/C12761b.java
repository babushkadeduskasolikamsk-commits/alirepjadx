package com.redmadrobot.inputmask.helper;

import com.redmadrobot.inputmask.helper.Compiler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: com.redmadrobot.inputmask.helper.b */
/* loaded from: classes5.dex */
public final class C12761b {
    /* renamed from: a */
    public final void m46553a(String str) throws Compiler.FormatError {
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        char[] charArray = str.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "(this as java.lang.String).toCharArray()");
        int length = charArray.length;
        int i11 = 0;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        while (i11 < length) {
            char c11 = charArray[i11];
            i11++;
            if ('\\' == c11) {
                z11 = !z11;
            } else {
                if ('[' == c11) {
                    if (z12) {
                        throw new Compiler.FormatError();
                    }
                    z12 = !z11;
                }
                if (']' == c11 && !z11) {
                    z12 = false;
                }
                if ('{' == c11) {
                    if (z13) {
                        throw new Compiler.FormatError();
                    }
                    z13 = !z11;
                }
                if ('}' == c11 && !z11) {
                    z13 = false;
                }
                z11 = false;
            }
        }
    }

    /* renamed from: b */
    public final List m46554b(List list) {
        Iterator it;
        Object obj;
        int i11;
        int i12;
        boolean z11;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            boolean z12 = false;
            int i13 = 2;
            Object obj2 = null;
            if (StringsKt.startsWith$default(str, "[", false, 2, (Object) null)) {
                int length = str.length();
                String strStringPlus = "";
                int i14 = 0;
                while (true) {
                    if (i14 < length) {
                        char cCharAt = str.charAt(i14);
                        i14++;
                        if (cCharAt != '[') {
                            if (cCharAt == ']' && !StringsKt.endsWith$default(strStringPlus, "\\", z12, i13, obj2)) {
                                arrayList.add(Intrinsics.stringPlus(strStringPlus, Character.valueOf(cCharAt)));
                                break;
                            }
                            if ((cCharAt == '0' || cCharAt == '9') && (StringsKt.contains$default((CharSequence) strStringPlus, (CharSequence) "A", false, i13, obj2) || StringsKt.contains$default((CharSequence) strStringPlus, (CharSequence) "a", false, i13, obj2) || StringsKt.contains$default((CharSequence) strStringPlus, (CharSequence) "-", false, i13, obj2) || StringsKt.contains$default((CharSequence) strStringPlus, (CharSequence) "_", false, i13, obj2))) {
                                it = it2;
                                obj = obj2;
                                i11 = length;
                                arrayList.add(Intrinsics.stringPlus(strStringPlus, "]"));
                                strStringPlus = Intrinsics.stringPlus("[", Character.valueOf(cCharAt));
                            } else {
                                if (cCharAt == 'A' || cCharAt == 'a') {
                                    it = it2;
                                    i11 = length;
                                    i12 = 2;
                                    z11 = false;
                                    obj = null;
                                    if (StringsKt.contains$default((CharSequence) strStringPlus, (CharSequence) "0", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) strStringPlus, (CharSequence) "9", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) strStringPlus, (CharSequence) "-", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) strStringPlus, (CharSequence) "_", false, 2, (Object) null)) {
                                        arrayList.add(Intrinsics.stringPlus(strStringPlus, "]"));
                                        strStringPlus = Intrinsics.stringPlus("[", Character.valueOf(cCharAt));
                                    }
                                } else {
                                    it = it2;
                                    i11 = length;
                                    i12 = 2;
                                    z11 = false;
                                    obj = null;
                                }
                                if ((cCharAt == '-' || cCharAt == '_') && (StringsKt.contains$default(strStringPlus, "0", z11, i12, obj) || StringsKt.contains$default(strStringPlus, "9", z11, i12, obj) || StringsKt.contains$default(strStringPlus, "A", z11, i12, obj) || StringsKt.contains$default(strStringPlus, "a", z11, i12, obj))) {
                                    arrayList.add(Intrinsics.stringPlus(strStringPlus, "]"));
                                    strStringPlus = Intrinsics.stringPlus("[", Character.valueOf(cCharAt));
                                } else {
                                    strStringPlus = Intrinsics.stringPlus(strStringPlus, Character.valueOf(cCharAt));
                                }
                            }
                            it2 = it;
                            obj2 = obj;
                            length = i11;
                            z12 = false;
                            i13 = 2;
                        } else {
                            strStringPlus = Intrinsics.stringPlus(strStringPlus, Character.valueOf(cCharAt));
                        }
                    }
                }
            } else {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public final List m46555c(String str) {
        ArrayList arrayList = new ArrayList();
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        char[] charArray = str.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "(this as java.lang.String).toCharArray()");
        int length = charArray.length;
        String strStringPlus = "";
        int i11 = 0;
        loop0: while (true) {
            boolean z11 = false;
            while (i11 < length) {
                char c11 = charArray[i11];
                i11++;
                if ('\\' != c11 || z11) {
                    if (('[' == c11 || '{' == c11) && !z11) {
                        if (strStringPlus.length() > 0) {
                            arrayList.add(strStringPlus);
                        }
                        strStringPlus = "";
                    }
                    strStringPlus = Intrinsics.stringPlus(strStringPlus, Character.valueOf(c11));
                    if (']' == c11 || '}' == c11) {
                        if (!z11) {
                            arrayList.add(strStringPlus);
                            strStringPlus = "";
                        }
                    }
                } else {
                    strStringPlus = Intrinsics.stringPlus(strStringPlus, Character.valueOf(c11));
                    z11 = true;
                }
            }
            break loop0;
        }
        if (strStringPlus.length() == 0) {
            return arrayList;
        }
        arrayList.add(strStringPlus);
        return arrayList;
    }

    /* renamed from: d */
    public final String m46556d(String formatString) throws Compiler.FormatError {
        Intrinsics.checkNotNullParameter(formatString, "formatString");
        m46553a(formatString);
        return CollectionsKt.joinToString$default(m46557e(m46554b(m46555c(formatString))), "", null, null, 0, null, null, 62, null);
    }

    /* renamed from: e */
    public final List m46557e(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String string = (String) it.next();
            if (StringsKt.startsWith$default(string, "[", false, 2, (Object) null)) {
                if (StringsKt.contains$default((CharSequence) string, (CharSequence) "0", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) string, (CharSequence) "9", false, 2, (Object) null)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append('[');
                    String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(string, "[", "", false, 4, (Object) null), "]", "", false, 4, (Object) null);
                    if (strReplace$default == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    char[] charArray = strReplace$default.toCharArray();
                    Intrinsics.checkNotNullExpressionValue(charArray, "(this as java.lang.String).toCharArray()");
                    sb2.append(CollectionsKt.joinToString$default(ArraysKt.sorted(charArray), "", null, null, 0, null, null, 62, null));
                    sb2.append(']');
                    string = sb2.toString();
                } else if (StringsKt.contains$default((CharSequence) string, (CharSequence) "a", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) string, (CharSequence) "A", false, 2, (Object) null)) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append('[');
                    String strReplace$default2 = StringsKt.replace$default(StringsKt.replace$default(string, "[", "", false, 4, (Object) null), "]", "", false, 4, (Object) null);
                    if (strReplace$default2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    char[] charArray2 = strReplace$default2.toCharArray();
                    Intrinsics.checkNotNullExpressionValue(charArray2, "(this as java.lang.String).toCharArray()");
                    sb3.append(CollectionsKt.joinToString$default(ArraysKt.sorted(charArray2), "", null, null, 0, null, null, 62, null));
                    sb3.append(']');
                    string = sb3.toString();
                } else {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append('[');
                    String strReplace$default3 = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(string, "[", "", false, 4, (Object) null), "]", "", false, 4, (Object) null), "_", "A", false, 4, (Object) null), "-", "a", false, 4, (Object) null);
                    if (strReplace$default3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    char[] charArray3 = strReplace$default3.toCharArray();
                    Intrinsics.checkNotNullExpressionValue(charArray3, "(this as java.lang.String).toCharArray()");
                    sb4.append(CollectionsKt.joinToString$default(ArraysKt.sorted(charArray3), "", null, null, 0, null, null, 62, null));
                    sb4.append(']');
                    string = StringsKt.replace$default(StringsKt.replace$default(sb4.toString(), "A", "_", false, 4, (Object) null), "a", "-", false, 4, (Object) null);
                }
            }
            arrayList.add(string);
        }
        return arrayList;
    }
}
