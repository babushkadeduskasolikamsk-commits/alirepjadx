package d60;

import com.p130vk.api.sdk.exceptions.VKAuthException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: d60.f */
/* loaded from: classes5.dex */
public abstract class AbstractC13976f {

    /* renamed from: d60.f$a */
    public static final class a extends AbstractC13976f {

        /* renamed from: a */
        public final VKAuthException f41469a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(VKAuthException exception) {
            super(null);
            Intrinsics.checkNotNullParameter(exception, "exception");
            this.f41469a = exception;
        }

        /* renamed from: a */
        public final VKAuthException m49503a() {
            return this.f41469a;
        }
    }

    /* renamed from: d60.f$b */
    public static final class b extends AbstractC13976f {

        /* renamed from: a */
        public final C13971a f41470a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C13971a token) {
            super(null);
            Intrinsics.checkNotNullParameter(token, "token");
            this.f41470a = token;
        }

        /* renamed from: a */
        public final C13971a m49504a() {
            return this.f41470a;
        }
    }

    public /* synthetic */ AbstractC13976f(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC13976f() {
    }
}
