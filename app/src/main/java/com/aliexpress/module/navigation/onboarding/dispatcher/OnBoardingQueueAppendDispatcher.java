package com.aliexpress.module.navigation.onboarding.dispatcher;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.aliexpress.module.navigation.AEDispatcher;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import p317j0.InterfaceC17370c;
import p465ol.AbstractC19824d;
import p465ol.C19823c;
import rs.AbstractC20868a;
import s30.C21415i;
import va0.AbstractC22443a;
import va0.AbstractC22454i;

@Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\r\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, m57991d2 = {"Lcom/aliexpress/module/navigation/onboarding/dispatcher/OnBoardingQueueAppendDispatcher;", "Lcom/aliexpress/module/navigation/AEDispatcher;", "<init>", "()V", "Lj0/c;", "webView", "Landroid/app/Activity;", "activity", "Landroid/content/Context;", "context", "", "url", "", "k", "(Lj0/c;Landroid/app/Activity;Landroid/content/Context;Ljava/lang/String;)V", "e", "a", "module-navigation_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nOnBoardingQueueAppendDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnBoardingQueueAppendDispatcher.kt\ncom/aliexpress/module/navigation/onboarding/dispatcher/OnBoardingQueueAppendDispatcher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,52:1\n1617#2,9:53\n1869#2:62\n1870#2:64\n1626#2:65\n1252#2,4:68\n1617#2,9:72\n1869#2:81\n1870#2:83\n1626#2:84\n1#3:63\n1#3:82\n1#3:85\n465#4:66\n415#4:67\n*S KotlinDebug\n*F\n+ 1 OnBoardingQueueAppendDispatcher.kt\ncom/aliexpress/module/navigation/onboarding/dispatcher/OnBoardingQueueAppendDispatcher\n*L\n25#1:53,9\n25#1:62\n25#1:64\n25#1:65\n31#1:68,4\n40#1:72,9\n40#1:81\n40#1:83\n40#1:84\n25#1:63\n40#1:82\n31#1:66\n31#1:67\n*E\n"})
/* loaded from: classes.dex */
public final class OnBoardingQueueAppendDispatcher extends AEDispatcher {
    @Override // com.aliexpress.module.navigation.AEDispatcher
    /* renamed from: k */
    public void mo30107k(InterfaceC17370c webView, Activity activity, Context context, String url) {
        Uri uri;
        String queryParameter;
        Map mapEmptyMap;
        if ((activity instanceof FragmentActivity) && (queryParameter = (uri = Uri.parse(url)).getQueryParameter("steps")) != null) {
            JsonArray jsonArrayM71708k = AbstractC22454i.m71708k(AbstractC22443a.f66721d.m71661h(queryParameter));
            ArrayList<String> arrayList = new ArrayList();
            Iterator<JsonElement> it = jsonArrayM71708k.iterator();
            while (it.hasNext()) {
                String strMo59971b = AbstractC22454i.m71710m(it.next()).mo59971b();
                if (strMo59971b != null) {
                    arrayList.add(strMo59971b);
                }
            }
            String queryParameter2 = uri.getQueryParameter("stepsParams");
            if (queryParameter2 == null || StringsKt.isBlank(queryParameter2)) {
                mapEmptyMap = MapsKt.emptyMap();
            } else {
                try {
                    JsonObject jsonObjectM71709l = AbstractC22454i.m71709l(AbstractC22443a.f66721d.m71661h(queryParameter2));
                    mapEmptyMap = new LinkedHashMap(MapsKt.mapCapacity(jsonObjectM71709l.size()));
                    for (Object obj : jsonObjectM71709l.entrySet()) {
                        mapEmptyMap.put(((Map.Entry) obj).getKey(), (JsonElement) ((Map.Entry) obj).getValue());
                    }
                } catch (Exception e11) {
                    C21415i.m68740b().m68743e(e11);
                    mapEmptyMap = MapsKt.emptyMap();
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (String str : arrayList) {
                AbstractC19824d abstractC19824dM66759a = AbstractC20868a.m66759a(str, (FragmentActivity) activity, mapEmptyMap.get(str));
                if (abstractC19824dM66759a != null) {
                    arrayList2.add(abstractC19824dM66759a);
                }
            }
            if (arrayList2.isEmpty()) {
                arrayList2 = null;
            }
            if (arrayList2 == null) {
                return;
            }
            C19823c.f58553a.m64037d(arrayList2);
        }
    }
}
