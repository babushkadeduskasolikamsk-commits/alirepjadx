package p221fl;

import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.utils.RuleStata;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: fl.c */
/* loaded from: classes4.dex */
public abstract class AbstractC14509c {
    /* renamed from: a */
    public static final boolean m51061a(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return !m51062b(list);
    }

    /* renamed from: b */
    public static final boolean m51062b(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((C14510d) it.next()).m51064b() != RuleStata.VALID) {
                return false;
            }
        }
        return true;
    }
}
