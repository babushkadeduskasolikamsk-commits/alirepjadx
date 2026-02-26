package m70;

import com.yandex.pay.core.network.response.error.BadRequestError;
import com.yandex.pay.core.network.response.error.ContactValidationError;
import com.yandex.pay.core.network.response.error.OrderExpiredError;
import com.yandex.pay.core.network.response.error.YPayApiErrorDetails;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonPrimitive;
import qa0.InterfaceC20416a;
import va0.AbstractC22451f;
import va0.AbstractC22454i;

/* renamed from: m70.a */
/* loaded from: classes4.dex */
public final class C19049a extends AbstractC22451f {

    /* renamed from: c */
    public static final a f55504c = new a(null);

    /* renamed from: m70.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C19049a() {
        super(Reflection.getOrCreateKotlinClass(YPayApiErrorDetails.class));
    }

    @Override // va0.AbstractC22451f
    /* renamed from: a */
    public InterfaceC20416a mo61074a(JsonElement element) {
        JsonPrimitive jsonPrimitiveM71710m;
        Intrinsics.checkNotNullParameter(element, "element");
        JsonElement jsonElement = (JsonElement) AbstractC22454i.m71709l(element).get("message");
        String strMo59971b = (jsonElement == null || (jsonPrimitiveM71710m = AbstractC22454i.m71710m(jsonElement)) == null) ? null : jsonPrimitiveM71710m.mo59971b();
        if (strMo59971b != null) {
            int iHashCode = strMo59971b.hashCode();
            if (iHashCode != -1863151395) {
                if (iHashCode != -999067627) {
                    if (iHashCode == -810015487 && strMo59971b.equals("CONTACT_VALIDATION_ERROR")) {
                        return ContactValidationError.INSTANCE.serializer();
                    }
                } else if (strMo59971b.equals("BAD_REQUEST")) {
                    return BadRequestError.INSTANCE.serializer();
                }
            } else if (strMo59971b.equals("ORDER_EXPIRED_ERROR")) {
                return OrderExpiredError.INSTANCE.serializer();
            }
        }
        throw new SerializationException("Unknown type. You have to specify correct Serializer for this type.");
    }
}
