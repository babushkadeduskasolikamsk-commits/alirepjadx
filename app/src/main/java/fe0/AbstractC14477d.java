package fe0;

import com.p125uc.webview.export.extension.UCCore;
import he0.C15111b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: fe0.d */
/* loaded from: classes6.dex */
public abstract class AbstractC14477d {
    /* renamed from: a */
    public static final List m50961a(C15111b c15111b) {
        Intrinsics.checkNotNullParameter(c15111b, "<this>");
        List listListOf = CollectionsKt.listOf(c15111b);
        List listM52812g = c15111b.m52812g();
        ArrayList arrayList = new ArrayList();
        Iterator it = listM52812g.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, m50961a((C15111b) it.next()));
        }
        return CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList);
    }

    /* renamed from: b */
    public static final C15111b m50962b(C15111b widget, C15111b replacement) {
        C15111b c15111bM50962b;
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(replacement, "replacement");
        if (Intrinsics.areEqual(widget.mo50957b(), replacement.mo50957b())) {
            return C15111b.m52809e(replacement, null, null, null, null, null, null, null, null, null, false, false, widget.m52812g(), UCCore.SPEEDUP_DEXOPT_POLICY_ALL, null);
        }
        Iterator it = widget.m52812g().iterator();
        while (true) {
            if (!it.hasNext()) {
                c15111bM50962b = null;
                break;
            }
            c15111bM50962b = m50962b((C15111b) it.next(), replacement);
            if (c15111bM50962b != null) {
                break;
            }
        }
        if (c15111bM50962b == null) {
            return null;
        }
        List mutableList = CollectionsKt.toMutableList((Collection) widget.m52812g());
        Iterator it2 = mutableList.iterator();
        int i11 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i11 = -1;
                break;
            }
            if (Intrinsics.areEqual(((C15111b) it2.next()).mo50957b(), c15111bM50962b.mo50957b())) {
                break;
            }
            i11++;
        }
        mutableList.set(i11, c15111bM50962b);
        return C15111b.m52809e(widget, null, null, null, null, null, null, null, null, null, false, false, mutableList, UCCore.SPEEDUP_DEXOPT_POLICY_ALL, null);
    }
}
