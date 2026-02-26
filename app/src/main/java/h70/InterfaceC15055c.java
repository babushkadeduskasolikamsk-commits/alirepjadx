package h70;

import com.yandex.pay.core.network.common.MimeType;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import l70.InterfaceC18884a;
import okhttp3.AbstractC19771z;
import va0.AbstractC22454i;

/* renamed from: h70.c */
/* loaded from: classes4.dex */
public interface InterfaceC15055c {

    /* renamed from: h70.c$a */
    public static final class a implements InterfaceC15055c {

        /* renamed from: a */
        public static final a f44578a = new a();

        @Override // h70.InterfaceC15055c
        /* renamed from: a */
        public C15053a mo52603a(JsonObject params, InterfaceC18884a serializer) {
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(serializer, "serializer");
            return new C15053a(null, AbstractC19771z.Companion.m63686d(MimeType.APPLICATION_JSON.asMediaType(), params.toString()), 1, 0 == true ? 1 : 0);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof a);
        }

        public int hashCode() {
            return 1492358982;
        }

        public String toString() {
            return "Body";
        }
    }

    /* renamed from: h70.c$b */
    public static final class b implements InterfaceC15055c {

        /* renamed from: a */
        public static final b f44579a = new b();

        @Override // h70.InterfaceC15055c
        /* renamed from: a */
        public C15053a mo52603a(JsonObject params, InterfaceC18884a serializer) {
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(serializer, "serializer");
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(params.size()));
            Iterator<T> it = params.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(entry.getKey(), AbstractC22454i.m71710m((JsonElement) entry.getValue()).mo59971b());
            }
            return new C15053a(linkedHashMap, null, 2, 0 == true ? 1 : 0);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return -967479388;
        }

        public String toString() {
            return "Query";
        }
    }

    /* renamed from: a */
    C15053a mo52603a(JsonObject jsonObject, InterfaceC18884a interfaceC18884a);
}
