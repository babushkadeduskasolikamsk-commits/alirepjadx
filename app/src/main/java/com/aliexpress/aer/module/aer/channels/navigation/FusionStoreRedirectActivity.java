package com.aliexpress.aer.module.aer.channels.navigation;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.alibaba.fastjson.JSON;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.aer.webview.presentation.activity.AerInAppBrowserActivity;
import com.aliexpress.common.util.AbstractC7863e;
import com.aliexpress.service.nav.Nav;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchGroup;
import kotlin.text.MatchGroupCollection;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;
import p271hi.AbstractC15139c;
import p364kf.C17759a;
import ru.aliexpress.buyer.core.activity.CoreActivity;
import s30.C21415i;

@Metadata(m57990d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010$\n\u0002\b\u0006\u0018\u0000  2\u00020\u0001:\u0001!B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0015J-\u0010\u0019\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000b2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006\""}, m57991d2 = {"Lcom/aliexpress/aer/module/aer/channels/navigation/FusionStoreRedirectActivity;", "Lru/aliexpress/buyer/core/activity/CoreActivity;", "", "contentLayoutId", "<init>", "(I)V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "url", "", "m2", "(Ljava/lang/String;)Z", "storeId", "blackListJson", "j2", "(Ljava/lang/String;Ljava/lang/String;)Z", "h2", "(Ljava/lang/String;)Ljava/lang/String;", "i2", "storeType", "id", "l2", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "templatePath", "", "queryParams", "k2", "(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;", "D", "a", "module-aer-channels_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nFusionStoreRedirectActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FusionStoreRedirectActivity.kt\ncom/aliexpress/aer/module/aer/channels/navigation/FusionStoreRedirectActivity\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,128:1\n29#2:129\n*S KotlinDebug\n*F\n+ 1 FusionStoreRedirectActivity.kt\ncom/aliexpress/aer/module/aer/channels/navigation/FusionStoreRedirectActivity\n*L\n44#1:129\n*E\n"})
/* loaded from: classes4.dex */
public final class FusionStoreRedirectActivity extends CoreActivity {

    /* renamed from: E */
    public static final Regex f22178E = new Regex("/(store|shop)/(\\d+)");

    public FusionStoreRedirectActivity() {
        this(0, 1, null);
    }

    /* renamed from: h2 */
    public final String m26860h2(String url) {
        MatchResult matchResultFind$default;
        MatchGroupCollection groups;
        MatchGroup matchGroup;
        if (url == null || (matchResultFind$default = Regex.find$default(new Regex("/(store|shop)/(\\d+)"), url, 0, 2, null)) == null || (groups = matchResultFind$default.getGroups()) == null || (matchGroup = groups.get(2)) == null) {
            return null;
        }
        return matchGroup.getValue();
    }

    /* renamed from: i2 */
    public final String m26861i2(String url) {
        MatchResult matchResultFind$default;
        MatchGroupCollection groups;
        MatchGroup matchGroup;
        if (url == null || (matchResultFind$default = Regex.find$default(new Regex("/(store|shop)/"), url, 0, 2, null)) == null || (groups = matchResultFind$default.getGroups()) == null || (matchGroup = groups.get(1)) == null) {
            return null;
        }
        return matchGroup.getValue();
    }

    /* renamed from: j2 */
    public final boolean m26862j2(String storeId, String blackListJson) {
        if (blackListJson != null && !StringsKt.isBlank(blackListJson)) {
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(blackListJson).optJSONArray("stores");
                if (jSONArrayOptJSONArray == null) {
                    return false;
                }
                int length = jSONArrayOptJSONArray.length();
                for (int i11 = 0; i11 < length; i11++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null && (Intrinsics.areEqual(storeId, jSONObjectOptJSONObject.optString("localId")) || Intrinsics.areEqual(storeId, jSONObjectOptJSONObject.optString("globalId")))) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* renamed from: k2 */
    public final String m26863k2(String templatePath, Map queryParams) {
        MixerArgs.Builder builder = new MixerArgs.Builder(templatePath);
        builder.m20734o(JSON.toJSONString(queryParams));
        builder.m20730k(CollectionsKt.listOf((Object[]) new MixerArgs.Builder.MixerInterceptor[]{MixerArgs.Builder.MixerInterceptor.MTOP, MixerArgs.Builder.MixerInterceptor.MIXER}));
        builder.m20727h(new MixerArgs.Builder.C4989a("FusionStore", true));
        return builder.m20723c(MixerArgs.Builder.ScreenType.SCREEN_ADD);
    }

    /* renamed from: l2 */
    public final void m26864l2(String url, String storeType, String id2) {
        if (storeType == null || id2 == null) {
            return;
        }
        String str = "mobile-layout/" + storeType + "/" + id2;
        try {
            HashMap mapM29441c = AbstractC7863e.m29441c(url);
            Intrinsics.checkNotNullExpressionValue(mapM29441c, "getParams(...)");
            Nav.m30740h(this).m30750D(m26863k2(str, mapM29441c));
        } catch (Exception e11) {
            C21415i.m68740b().m68743e(new FusionStoreException(str, e11));
        }
    }

    /* renamed from: m2 */
    public final boolean m26865m2(String url) {
        MatchResult matchResultFind$default;
        MatchGroup matchGroup;
        String value;
        String path = Uri.parse(url).getPath();
        if (path == null || (matchResultFind$default = Regex.find$default(f22178E, path, 0, 2, null)) == null || (matchGroup = matchResultFind$default.getGroups().get(2)) == null || (value = matchGroup.getValue()) == null || !C17759a.m57803D()) {
            return false;
        }
        return !m26862j2(value, C17759a.m57801C());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Uri data;
        String string;
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        if (intent == null || (data = intent.getData()) == null || (string = data.toString()) == null) {
            return;
        }
        if (m26865m2(string)) {
            m26864l2(string, m26861i2(string), m26860h2(string));
        } else {
            Intent intent2 = new Intent(getIntent());
            intent2.setClass(AbstractC15139c.m52871b(this), AerInAppBrowserActivity.class);
            startActivity(intent2);
        }
        finish();
    }

    public /* synthetic */ FusionStoreRedirectActivity(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i11);
    }

    public FusionStoreRedirectActivity(int i11) {
        super(i11);
    }
}
