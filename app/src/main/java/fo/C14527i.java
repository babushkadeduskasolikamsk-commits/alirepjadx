package fo;

import android.content.Context;
import android.os.Build;
import android.webkit.WebResourceRequest;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import fo.AbstractC14523e;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import p745xh.C22991a;

/* renamed from: fo.i */
/* loaded from: classes4.dex */
public final class C14527i implements InterfaceC14529k {

    /* renamed from: a */
    public final String f42918a;

    public C14527i(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f42918a = Build.VERSION.SDK_INT >= 30 ? context.getPackageManager().getInstallSourceInfo(context.getPackageName()).getInstallingPackageName() : context.getPackageManager().getInstallerPackageName(context.getPackageName());
    }

    @Override // fo.InterfaceC14529k
    /* renamed from: a */
    public AbstractC14523e mo51089a(WebResourceRequest request) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(request, "request");
        String string3 = request.getUrl().toString();
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        JSONObject jSONObjectM72853l = C22991a.f68269m.m72853l("android_stores");
        if (jSONObjectM72853l == null) {
            return AbstractC14523e.d.f42911a;
        }
        JSONArray jSONArray = jSONObjectM72853l.getJSONArray("stores");
        if (jSONArray == null) {
            return AbstractC14523e.d.f42911a;
        }
        Iterable indices = CollectionsKt.getIndices(jSONArray);
        if (!(indices instanceof Collection) || !((Collection) indices).isEmpty()) {
            Iterator it = indices.iterator();
            while (it.hasNext()) {
                JSONObject jSONObject = jSONArray.getJSONObject(((IntIterator) it).nextInt());
                String str = null;
                if (Intrinsics.areEqual(jSONObject != null ? jSONObject.getString("link") : null, string3)) {
                    Iterator<Integer> it2 = CollectionsKt.getIndices(jSONArray).iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        JSONObject jSONObject2 = jSONArray.getJSONObject(((IntIterator) it2).nextInt());
                        if (jSONObject2 == null || (string = jSONObject2.getString("package")) == null || (string2 = jSONObject2.getString("link")) == null || !Intrinsics.areEqual(string, this.f42918a)) {
                            string2 = null;
                        }
                        if (string2 != null) {
                            str = string2;
                            break;
                        }
                    }
                    if (str != null) {
                        string3 = str;
                    }
                    return new AbstractC14523e.e("Open market app instead of loading in webview", string3);
                }
            }
        }
        return AbstractC14523e.d.f42911a;
    }
}
