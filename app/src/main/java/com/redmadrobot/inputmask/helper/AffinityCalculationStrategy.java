package com.redmadrobot.inputmask.helper;

import com.redmadrobot.inputmask.model.CaretString;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0014\u0010\t\u001a\u00020\n*\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002j\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m57991d2 = {"Lcom/redmadrobot/inputmask/helper/AffinityCalculationStrategy;", "", "(Ljava/lang/String;I)V", "calculateAffinityOfMask", "", "mask", "Lcom/redmadrobot/inputmask/helper/Mask;", "text", "Lcom/redmadrobot/inputmask/model/CaretString;", "prefixIntersection", "", "another", "WHOLE_STRING", "PREFIX", "CAPACITY", "EXTRACTED_VALUE_CAPACITY", "input-mask-android_release"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes5.dex */
public enum AffinityCalculationStrategy {
    WHOLE_STRING,
    PREFIX,
    CAPACITY,
    EXTRACTED_VALUE_CAPACITY;

    /* renamed from: com.redmadrobot.inputmask.helper.AffinityCalculationStrategy$a */
    public /* synthetic */ class C12757a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f38480a;

        static {
            int[] iArr = new int[AffinityCalculationStrategy.values().length];
            iArr[AffinityCalculationStrategy.WHOLE_STRING.ordinal()] = 1;
            iArr[AffinityCalculationStrategy.PREFIX.ordinal()] = 2;
            iArr[AffinityCalculationStrategy.CAPACITY.ordinal()] = 3;
            iArr[AffinityCalculationStrategy.EXTRACTED_VALUE_CAPACITY.ordinal()] = 4;
            f38480a = iArr;
        }
    }

    private final String prefixIntersection(String str, String str2) {
        if (str.length() == 0 || str2.length() == 0) {
            return "";
        }
        int i11 = 0;
        while (i11 < str.length() && i11 < str2.length()) {
            if (str.charAt(i11) != str2.charAt(i11)) {
                String strSubstring = str.substring(0, i11);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                return strSubstring;
            }
            i11++;
        }
        String strSubstring2 = str.substring(0, i11);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring2;
    }

    public final int calculateAffinityOfMask(@NotNull Mask mask, @NotNull CaretString text) {
        int length;
        int iM46539e;
        Intrinsics.checkNotNullParameter(mask, "mask");
        Intrinsics.checkNotNullParameter(text, "text");
        int i11 = C12757a.f38480a[ordinal()];
        if (i11 == 1) {
            return mask.mo46536b(text).m46543a();
        }
        if (i11 == 2) {
            return prefixIntersection(mask.mo46536b(text).m46546d().getString(), text.getString()).length();
        }
        if (i11 != 3) {
            if (i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            length = mask.mo46536b(text).m46545c().length();
            if (length > mask.m46540f()) {
                return Integer.MIN_VALUE;
            }
            iM46539e = mask.m46540f();
        } else {
            if (text.getString().length() > mask.m46539e()) {
                return Integer.MIN_VALUE;
            }
            length = text.getString().length();
            iM46539e = mask.m46539e();
        }
        return length - iM46539e;
    }
}
