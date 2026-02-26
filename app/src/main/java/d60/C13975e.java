package d60;

import android.os.Bundle;
import com.p130vk.api.sdk.auth.VKScope;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: d60.e */
/* loaded from: classes5.dex */
public final class C13975e {

    /* renamed from: d */
    public static final a f41465d = new a(null);

    /* renamed from: a */
    public final int f41466a;

    /* renamed from: b */
    public final String f41467b;

    /* renamed from: c */
    public final Set f41468c;

    /* renamed from: d60.e$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C13975e m49502a(Bundle bundle) {
            Collection collectionEmptySet = null;
            if (bundle == null) {
                return null;
            }
            int i11 = bundle.getInt("vk_app_id");
            ArrayList<String> stringArrayList = bundle.getStringArrayList("vk_app_scope");
            if (stringArrayList != null) {
                collectionEmptySet = new ArrayList(CollectionsKt.collectionSizeOrDefault(stringArrayList, 10));
                for (String it : stringArrayList) {
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    collectionEmptySet.add(VKScope.valueOf(it));
                }
            }
            if (collectionEmptySet == null) {
                collectionEmptySet = SetsKt.emptySet();
            }
            String redirectUrl = bundle.getString("vk_app_redirect_url", "https://oauth.vk.com/blank.html");
            Intrinsics.checkNotNullExpressionValue(redirectUrl, "redirectUrl");
            return new C13975e(i11, redirectUrl, collectionEmptySet);
        }

        public a() {
        }
    }

    public C13975e(int i11, String redirectUrl, Collection scope) {
        Intrinsics.checkNotNullParameter(redirectUrl, "redirectUrl");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f41466a = i11;
        this.f41467b = redirectUrl;
        if (i11 == 0) {
            throw new IllegalStateException("AppId is empty! Find out how to get your appId at https://vk.com/dev/access_token");
        }
        this.f41468c = new HashSet(scope);
    }

    /* renamed from: a */
    public final int m49497a() {
        return this.f41466a;
    }

    /* renamed from: b */
    public final String m49498b() {
        return this.f41467b;
    }

    /* renamed from: c */
    public final String m49499c() {
        return CollectionsKt.joinToString$default(this.f41468c, ",", null, null, 0, null, null, 62, null);
    }

    /* renamed from: d */
    public final Bundle m49500d() {
        Bundle bundle = new Bundle();
        bundle.putInt("vk_app_id", this.f41466a);
        Set set = this.f41468c;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((VKScope) it.next()).name());
        }
        bundle.putStringArrayList("vk_app_scope", new ArrayList<>(arrayList));
        bundle.putString("vk_app_redirect_url", this.f41467b);
        return bundle;
    }

    /* renamed from: e */
    public final Bundle m49501e() {
        Bundle bundle = new Bundle();
        bundle.putInt("client_id", this.f41466a);
        bundle.putBoolean("revoke", true);
        bundle.putString("scope", CollectionsKt.joinToString$default(this.f41468c, ",", null, null, 0, null, null, 62, null));
        bundle.putString("redirect_url", this.f41467b);
        return bundle;
    }

    public /* synthetic */ C13975e(int i11, String str, Collection collection, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, (i12 & 2) != 0 ? "https://oauth.vk.com/blank.html" : str, (i12 & 4) != 0 ? SetsKt.emptySet() : collection);
    }
}
