package ag;

import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import zd0.InterfaceC23395a;

/* renamed from: ag.e */
/* loaded from: classes4.dex */
public abstract class AbstractC0213e {

    /* renamed from: ag.e$a */
    public static final class a implements InterfaceC23395a {

        /* renamed from: a */
        public final String f511a;

        /* renamed from: b */
        public final String f512b;

        /* renamed from: c */
        public final String f513c;

        /* renamed from: d */
        public final KClass f514d;

        /* renamed from: e */
        public final /* synthetic */ Function0 f515e;

        public a(String str, String str2, Function0 function0) {
            this.f515e = function0;
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            this.f511a = string;
            this.f512b = str;
            this.f513c = str2;
            this.f514d = Reflection.getOrCreateKotlinClass(Object.class);
        }

        @Override // zd0.InterfaceC23395a
        /* renamed from: a */
        public KClass mo698a() {
            return this.f514d;
        }

        @Override // zd0.InterfaceC23395a
        /* renamed from: b */
        public String mo699b() {
            return this.f513c;
        }

        @Override // zd0.InterfaceC23395a
        public String getId() {
            return this.f511a;
        }

        @Override // zd0.InterfaceC23395a
        public String getKey() {
            return this.f512b;
        }

        @Override // zd0.InterfaceC23395a
        public void onEvent(Object params) {
            Intrinsics.checkNotNullParameter(params, "params");
            this.f515e.invoke();
        }
    }

    /* renamed from: a */
    public static final InterfaceC23395a m696a(String key, String str, Function0 callback) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return new a(key, str, callback);
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC23395a m697b(String str, String str2, Function0 function0, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        return m696a(str, str2, function0);
    }
}
