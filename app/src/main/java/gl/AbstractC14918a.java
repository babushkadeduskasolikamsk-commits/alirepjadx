package gl;

import com.aliexpress.aer.login.tools.AbstractC5775f;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: gl.a */
/* loaded from: classes4.dex */
public abstract class AbstractC14918a {
    /* renamed from: a */
    public static final List m52280a(String email, List suggestions) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(suggestions, "suggestions");
        if (!StringsKt.contains$default((CharSequence) email, (CharSequence) "@", false, 2, (Object) null)) {
            return CollectionsKt.emptyList();
        }
        String strM23274a = AbstractC5775f.m23274a(email);
        if (StringsKt.isBlank(strM23274a)) {
            return suggestions;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : suggestions) {
            String str = (String) obj;
            if (StringsKt.startsWith$default(str, strM23274a, false, 2, (Object) null) && !Intrinsics.areEqual(str, strM23274a)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
