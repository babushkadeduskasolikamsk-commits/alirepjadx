package wa0;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.modules.AbstractC18721b;
import kotlinx.serialization.modules.AbstractC18722c;
import kotlinx.serialization.protobuf.internal.C18726a;
import kotlinx.serialization.protobuf.internal.C18733h;
import kotlinx.serialization.protobuf.internal.ProtobufDecoder;
import qa0.InterfaceC20416a;
import qa0.InterfaceC20426k;

/* renamed from: wa0.a */
/* loaded from: classes3.dex */
public abstract class AbstractC22720a implements InterfaceC20426k {

    /* renamed from: c */
    public static final a f67519c = new a(null);

    /* renamed from: a */
    public final boolean f67520a;

    /* renamed from: b */
    public final AbstractC18721b f67521b;

    /* renamed from: wa0.a$a */
    public static final class a extends AbstractC22720a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
            super(false, AbstractC18722c.m60270a(), null);
        }
    }

    public /* synthetic */ AbstractC22720a(boolean z11, AbstractC18721b abstractC18721b, DefaultConstructorMarker defaultConstructorMarker) {
        this(z11, abstractC18721b);
    }

    @Override // qa0.InterfaceC20426k
    /* renamed from: a */
    public AbstractC18721b mo65355a() {
        return this.f67521b;
    }

    /* renamed from: d */
    public Object m72334d(InterfaceC20416a deserializer, byte[] bytes) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return new ProtobufDecoder(this, new C18733h(new C18726a(bytes, 0, 2, null)), deserializer.getDescriptor()).mo60089x(deserializer);
    }

    public AbstractC22720a(boolean z11, AbstractC18721b abstractC18721b) {
        this.f67520a = z11;
        this.f67521b = abstractC18721b;
    }
}
