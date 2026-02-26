package d60;

import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.p130vk.api.sdk.InterfaceC13332n;
import com.p130vk.dto.common.p132id.UserId;
import com.p130vk.dto.common.p132id.UserIdKt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: d60.a */
/* loaded from: classes3.dex */
public final class C13971a {

    /* renamed from: j */
    public static final a f41452j = new a(null);

    /* renamed from: k */
    public static final List f41453k = CollectionsKt.listOf((Object[]) new String[]{InsAccessToken.ACCESS_TOKEN, InsAccessToken.EXPIRES_IN, InsAccessToken.USER_ID, "secret", "https_required", InsAccessToken.CREATED, "vk_access_token", "email", "phone", "phone_access_key"});

    /* renamed from: a */
    public final UserId f41454a;

    /* renamed from: b */
    public final String f41455b;

    /* renamed from: c */
    public final String f41456c;

    /* renamed from: d */
    public final long f41457d;

    /* renamed from: e */
    public final String f41458e;

    /* renamed from: f */
    public final String f41459f;

    /* renamed from: g */
    public final String f41460g;

    /* renamed from: h */
    public final boolean f41461h;

    /* renamed from: i */
    public final long f41462i;

    /* renamed from: d60.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final List m49482a() {
            return C13971a.f41453k;
        }

        /* renamed from: b */
        public final void m49483b(InterfaceC13332n keyValueStorage) {
            Intrinsics.checkNotNullParameter(keyValueStorage, "keyValueStorage");
            Iterator it = m49482a().iterator();
            while (it.hasNext()) {
                keyValueStorage.remove((String) it.next());
            }
        }

        /* renamed from: c */
        public final C13971a m49484c(InterfaceC13332n keyValueStorage) {
            Intrinsics.checkNotNullParameter(keyValueStorage, "keyValueStorage");
            HashMap map = new HashMap(m49482a().size());
            for (String str : m49482a()) {
                String str2 = keyValueStorage.get(str);
                if (str2 != null) {
                    map.put(str, str2);
                }
            }
            if (map.containsKey(InsAccessToken.ACCESS_TOKEN) && map.containsKey(InsAccessToken.USER_ID)) {
                return new C13971a(map);
            }
            return null;
        }

        public a() {
        }
    }

    public C13971a(Map params) throws NumberFormatException {
        long jCurrentTimeMillis;
        long j11;
        Intrinsics.checkNotNullParameter(params, "params");
        String str = (String) params.get(InsAccessToken.USER_ID);
        UserId userId = str == null ? null : UserIdKt.toUserId(Long.parseLong(str));
        Intrinsics.checkNotNull(userId);
        this.f41454a = userId;
        Object obj = params.get(InsAccessToken.ACCESS_TOKEN);
        Intrinsics.checkNotNull(obj);
        this.f41455b = (String) obj;
        this.f41456c = (String) params.get("secret");
        this.f41461h = Intrinsics.areEqual("1", params.get("https_required"));
        if (params.containsKey(InsAccessToken.CREATED)) {
            Object obj2 = params.get(InsAccessToken.CREATED);
            Intrinsics.checkNotNull(obj2);
            jCurrentTimeMillis = Long.parseLong((String) obj2);
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        this.f41457d = jCurrentTimeMillis;
        if (params.containsKey(InsAccessToken.EXPIRES_IN)) {
            Object obj3 = params.get(InsAccessToken.EXPIRES_IN);
            Intrinsics.checkNotNull(obj3);
            j11 = Long.parseLong((String) obj3);
        } else {
            j11 = -1;
        }
        this.f41462i = j11;
        this.f41458e = params.containsKey("email") ? (String) params.get("email") : null;
        this.f41459f = params.containsKey("phone") ? (String) params.get("phone") : null;
        this.f41460g = params.containsKey("phone_access_key") ? (String) params.get("phone_access_key") : null;
    }

    /* renamed from: b */
    public final String m49475b() {
        return this.f41455b;
    }

    /* renamed from: c */
    public final String m49476c() {
        return this.f41458e;
    }

    /* renamed from: d */
    public final String m49477d() {
        return this.f41456c;
    }

    /* renamed from: e */
    public final UserId m49478e() {
        return this.f41454a;
    }

    /* renamed from: f */
    public final boolean m49479f() {
        long j11 = this.f41462i;
        return j11 <= 0 || this.f41457d + (j11 * ((long) 1000)) > System.currentTimeMillis();
    }

    /* renamed from: g */
    public final void m49480g(InterfaceC13332n storage) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        for (Map.Entry entry : m49481h().entrySet()) {
            storage.mo47574b((String) entry.getKey(), (String) entry.getValue());
        }
    }

    /* renamed from: h */
    public final Map m49481h() {
        HashMap map = new HashMap();
        map.put(InsAccessToken.ACCESS_TOKEN, this.f41455b);
        map.put("secret", this.f41456c);
        map.put("https_required", this.f41461h ? "1" : "0");
        map.put(InsAccessToken.CREATED, String.valueOf(this.f41457d));
        map.put(InsAccessToken.EXPIRES_IN, String.valueOf(this.f41462i));
        map.put(InsAccessToken.USER_ID, this.f41454a.toString());
        map.put("email", this.f41458e);
        map.put("phone", this.f41459f);
        map.put("phone_access_key", this.f41460g);
        return map;
    }
}
