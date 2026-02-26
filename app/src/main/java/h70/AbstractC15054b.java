package h70;

import com.yandex.pay.core.network.common.RestMethod;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.json.JsonObject;

/* renamed from: h70.b */
/* loaded from: classes4.dex */
public abstract class AbstractC15054b {

    /* renamed from: a */
    public a f44575a;

    /* renamed from: h70.b$a */
    public final class a {

        /* renamed from: a */
        public boolean f44576a = true;

        public a() {
        }

        /* renamed from: a */
        public final void m52602a(boolean z11) {
            this.f44576a = z11;
        }
    }

    public AbstractC15054b(Function1 function1) {
        a aVar = new a();
        this.f44575a = aVar;
        if (function1 != null) {
            function1.invoke(aVar);
        }
    }

    /* renamed from: a */
    public Map mo15057a() {
        return MapsKt.emptyMap();
    }

    /* renamed from: b */
    public abstract RestMethod mo15058b();

    /* renamed from: c */
    public abstract InterfaceC15055c mo15059c();

    /* renamed from: d */
    public abstract String mo15060d();

    /* renamed from: e */
    public abstract String mo15061e();

    /* renamed from: f */
    public JsonObject mo49522f() {
        return new JsonObject(MapsKt.emptyMap());
    }

    public /* synthetic */ AbstractC15054b(Function1 function1, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : function1);
    }
}
