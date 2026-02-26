package d60;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.p130vk.api.sdk.AbstractC13306c;
import com.p130vk.api.sdk.C13292VK;
import com.p130vk.api.sdk.InterfaceC13332n;
import com.p130vk.api.sdk.auth.VKScope;
import com.p130vk.api.sdk.exceptions.VKAuthException;
import com.p130vk.api.sdk.p131ui.VKWebViewAuthActivity;
import com.p130vk.api.sdk.utils.VKUtils;
import d60.AbstractC13976f;
import e60.AbstractC14172a;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: d60.d */
/* loaded from: classes3.dex */
public final class C13974d {

    /* renamed from: b */
    public static final a f41463b = new a(null);

    /* renamed from: a */
    public final InterfaceC13332n f41464a;

    /* renamed from: d60.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C13974d(InterfaceC13332n keyValueStorage) {
        Intrinsics.checkNotNullParameter(keyValueStorage, "keyValueStorage");
        this.f41464a = keyValueStorage;
    }

    /* renamed from: a */
    public final void m49485a() {
        C13971a.f41452j.m49483b(this.f41464a);
    }

    /* renamed from: b */
    public final Intent m49486b(C13975e params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intent intent = new Intent("com.vkontakte.android.action.SDK_AUTH", (Uri) null);
        intent.setPackage("com.vkontakte.android");
        intent.putExtras(params.m49501e());
        return intent;
    }

    /* renamed from: c */
    public final C13971a m49487c() {
        return C13971a.f41452j.m49484c(this.f41464a);
    }

    /* renamed from: d */
    public final boolean m49488d() {
        C13971a c13971aM49487c = m49487c();
        return c13971aM49487c != null && c13971aM49487c.m49479f();
    }

    /* renamed from: e */
    public final void m49489e(Activity activity, Collection scopes) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        C13975e c13975e = new C13975e(C13292VK.m47453n(activity), null, m49492h(scopes), 2, null);
        if (VKUtils.m47761i(activity, "com.vkontakte.android.action.SDK_AUTH", null, "com.vkontakte.android")) {
            m49494j(activity, c13975e);
        } else {
            m49495k(activity, c13975e);
        }
    }

    /* renamed from: f */
    public final VKAuthException m49490f(Intent intent) {
        Bundle extras = intent.getExtras();
        int i11 = extras == null ? 0 : extras.getInt("vw_login_error");
        Bundle extras2 = intent.getExtras();
        return new VKAuthException(i11, extras2 == null ? null : extras2.getString("error"));
    }

    /* renamed from: g */
    public final boolean m49491g(Context context, int i11, int i12, Intent intent, InterfaceC13973c callback, boolean z11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (i11 != 282) {
            return false;
        }
        if (intent == null) {
            callback.mo18918a(new VKAuthException(0, null, 3, null));
            return true;
        }
        AbstractC13976f abstractC13976fM49493i = m49493i(intent);
        if (i12 != -1 || (abstractC13976fM49493i instanceof AbstractC13976f.a)) {
            AbstractC13976f.a aVar = abstractC13976fM49493i instanceof AbstractC13976f.a ? (AbstractC13976f.a) abstractC13976fM49493i : null;
            VKAuthException vKAuthExceptionM49503a = aVar != null ? aVar.m49503a() : null;
            if (vKAuthExceptionM49503a == null) {
                vKAuthExceptionM49503a = m49490f(intent);
            }
            callback.mo18918a(vKAuthExceptionM49503a);
            if (z11 && !vKAuthExceptionM49503a.isCanceled()) {
                AbstractC14172a.m50125a(context, AbstractC13306c.f39640c);
            }
        } else {
            AbstractC13976f.b bVar = abstractC13976fM49493i instanceof AbstractC13976f.b ? (AbstractC13976f.b) abstractC13976fM49493i : null;
            if (bVar != null) {
                m49496l(bVar);
                callback.mo18919b(bVar.m49504a());
            }
        }
        return true;
    }

    /* renamed from: h */
    public final Collection m49492h(Collection collection) {
        VKScope vKScope = VKScope.OFFLINE;
        return !collection.contains(vKScope) ? CollectionsKt.plus((Collection<? extends VKScope>) collection, vKScope) : collection;
    }

    /* renamed from: i */
    public final AbstractC13976f m49493i(Intent intent) {
        Map map;
        if (intent == null) {
            return new AbstractC13976f.a(new VKAuthException(0, "No result from caller provided", 1, null));
        }
        if (intent.hasExtra("extra-token-data")) {
            map = VKUtils.m47760d(intent.getStringExtra("extra-token-data"));
        } else if (intent.getExtras() != null) {
            map = new HashMap();
            Bundle extras = intent.getExtras();
            Intrinsics.checkNotNull(extras);
            for (String key : extras.keySet()) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                Bundle extras2 = intent.getExtras();
                Intrinsics.checkNotNull(extras2);
                map.put(key, String.valueOf(extras2.get(key)));
            }
        } else {
            map = null;
        }
        if (map == null || map.get("error") != null) {
            return new AbstractC13976f.a(m49490f(intent));
        }
        try {
            return new AbstractC13976f.b(new C13971a(map));
        } catch (Exception e11) {
            Log.e(C13974d.class.getSimpleName(), "Failed to get VK token", e11);
            return new AbstractC13976f.a(new VKAuthException(0, Intrinsics.stringPlus("Auth failed due to exception: ", e11.getMessage()), 1, null));
        }
    }

    /* renamed from: j */
    public final void m49494j(Activity activity, C13975e c13975e) {
        activity.startActivityForResult(m49486b(c13975e), 282);
    }

    /* renamed from: k */
    public final void m49495k(Activity activity, C13975e c13975e) {
        VKWebViewAuthActivity.INSTANCE.m47740d(activity, c13975e, 282);
    }

    /* renamed from: l */
    public final void m49496l(AbstractC13976f.b result) {
        Intrinsics.checkNotNullParameter(result, "result");
        result.m49504a().m49480g(this.f41464a);
        C13292VK.f39590a.m47463l().m47505k(result.m49504a().m49475b(), result.m49504a().m49477d());
    }
}
