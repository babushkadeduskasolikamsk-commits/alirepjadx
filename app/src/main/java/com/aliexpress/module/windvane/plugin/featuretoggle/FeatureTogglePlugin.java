package com.aliexpress.module.windvane.plugin.featuretoggle;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.aer.core.toggle.legacy.C5287a;
import com.aliexpress.aer.core.utils.C5291c;
import com.aliexpress.service.utils.AbstractC8190i;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014J\u001c\u0010\u000b\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002J\u0012\u0010\r\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¨\u0006\u000e"}, m57991d2 = {"Lcom/aliexpress/module/windvane/plugin/featuretoggle/FeatureTogglePlugin;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "<init>", "()V", "execute", "", "action", "", "params", "callback", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "checkFeatureToggleEnabled", "", "getFireBaseToggleNameByKey", "module-windvane_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nFeatureTogglePlugin.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeatureTogglePlugin.kt\ncom/aliexpress/module/windvane/plugin/featuretoggle/FeatureTogglePlugin\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,68:1\n11228#2:69\n11563#2,3:70\n295#3,2:73\n*S KotlinDebug\n*F\n+ 1 FeatureTogglePlugin.kt\ncom/aliexpress/module/windvane/plugin/featuretoggle/FeatureTogglePlugin\n*L\n26#1:69\n26#1:70,3\n30#1:73,2\n*E\n"})
/* loaded from: classes.dex */
public final class FeatureTogglePlugin extends WVApiPlugin {
    private final void checkFeatureToggleEnabled(String params, WVCallBackContext callback) throws NotFoundFeaturePlugin, IllegalAccessException, SecurityException, IllegalArgumentException {
        Object next;
        try {
            Field[] declaredFields = C5291c.class.getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            ArrayList arrayList = new ArrayList(declaredFields.length);
            int length = declaredFields.length;
            int i11 = 0;
            while (true) {
                C5287a c5287a = null;
                if (i11 >= length) {
                    break;
                }
                Field field = declaredFields[i11];
                field.setAccessible(true);
                Object obj = field.get(null);
                if (obj instanceof C5287a) {
                    c5287a = (C5287a) obj;
                }
                arrayList.add(c5287a);
                i11++;
            }
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                C5287a c5287a2 = (C5287a) next;
                if ((c5287a2 != null ? c5287a2.m21497b(getFireBaseToggleNameByKey(params)) : null) != null) {
                    break;
                }
            }
            C5287a c5287a3 = (C5287a) next;
            if (c5287a3 == null) {
                if (params == null) {
                    params = "";
                }
                throw new NotFoundFeaturePlugin(params, null, 2, null);
            }
            String str = c5287a3.m21498c() ? "enabled" : "disabled";
            if (callback != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("status", (Object) str);
                callback.success(jSONObject.toString());
            }
        } catch (Exception e11) {
            AbstractC8190i.m30865c("FeatureTogglePlugin", e11.getLocalizedMessage(), new Object[0]);
            if (callback != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("error", (Object) e11.getLocalizedMessage());
                callback.error(jSONObject2.toString());
            }
        }
    }

    private final String getFireBaseToggleNameByKey(String params) throws NotFoundFeaturePlugin, JSONException {
        try {
            Intrinsics.checkNotNull(params);
            String string = new org.json.JSONObject(params).getString("firebase_toggle_key");
            Intrinsics.checkNotNull(string);
            return string;
        } catch (com.alibaba.fastjson.JSONException unused) {
            throw new NotFoundFeaturePlugin("JSON is incorrect! You should pass firebase_toggle_key.", null, 2, null);
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) throws NotFoundFeaturePlugin, IllegalAccessException, SecurityException, IllegalArgumentException {
        if (!Intrinsics.areEqual(action, "isFeatureToggleEnabled")) {
            return false;
        }
        checkFeatureToggleEnabled(params, callback);
        return true;
    }
}
