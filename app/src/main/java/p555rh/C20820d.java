package p555rh;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: rh.d */
/* loaded from: classes.dex */
public final class C20820d {

    /* renamed from: a */
    public final List f61584a = new ArrayList();

    /* renamed from: a */
    public final void m66670a(Function0 segmentProvider) {
        Intrinsics.checkNotNullParameter(segmentProvider, "segmentProvider");
        this.f61584a.add(segmentProvider.invoke());
    }

    /* renamed from: b */
    public final String m66671b() {
        return CollectionsKt.joinToString$default(this.f61584a, "/", null, null, 0, null, null, 62, null);
    }

    /* renamed from: c */
    public final void m66672c(Function0 pathProvider) {
        Intrinsics.checkNotNullParameter(pathProvider, "pathProvider");
        this.f61584a.clear();
        String str = (String) pathProvider.invoke();
        List list = this.f61584a;
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"/"}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        CollectionsKt.addAll(list, arrayList);
        if (StringsKt.endsWith$default(str, "/", false, 2, (Object) null)) {
            this.f61584a.add("");
        }
    }
}
