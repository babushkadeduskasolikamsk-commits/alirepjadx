package p553rf;

import com.redmadrobot.inputmask.helper.Mask;
import com.redmadrobot.inputmask.model.CaretString;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: rf.a */
/* loaded from: classes4.dex */
public abstract class AbstractC20804a {
    /* renamed from: a */
    public static final String m66643a(String str, String mask) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(mask, "mask");
        if (StringsKt.isBlank(str)) {
            return "";
        }
        Mask.C12758a c12758a = Mask.f38482c;
        return !c12758a.m46542b(mask, CollectionsKt.emptyList()) ? str : c12758a.m46541a(mask, CollectionsKt.emptyList()).mo46536b(new CaretString(str, StringsKt.getLastIndex(str), new CaretString.CaretGravity.FORWARD(true))).m46546d().getString();
    }
}
