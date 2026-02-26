package androidx.datastore.core;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18514w;

/* renamed from: androidx.datastore.core.q */
/* loaded from: classes.dex */
public abstract class AbstractC1775q {

    /* renamed from: androidx.datastore.core.q$a */
    public static final class a extends AbstractC1775q {

        /* renamed from: a */
        public final Function2 f6596a;

        /* renamed from: b */
        public final InterfaceC18514w f6597b;

        /* renamed from: c */
        public final AbstractC1780v f6598c;

        /* renamed from: d */
        public final CoroutineContext f6599d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function2 transform, InterfaceC18514w ack, AbstractC1780v abstractC1780v, CoroutineContext callerContext) {
            super(null);
            Intrinsics.checkNotNullParameter(transform, "transform");
            Intrinsics.checkNotNullParameter(ack, "ack");
            Intrinsics.checkNotNullParameter(callerContext, "callerContext");
            this.f6596a = transform;
            this.f6597b = ack;
            this.f6598c = abstractC1780v;
            this.f6599d = callerContext;
        }

        /* renamed from: a */
        public final InterfaceC18514w m8032a() {
            return this.f6597b;
        }

        /* renamed from: b */
        public final CoroutineContext m8033b() {
            return this.f6599d;
        }

        /* renamed from: c */
        public AbstractC1780v m8034c() {
            return this.f6598c;
        }

        /* renamed from: d */
        public final Function2 m8035d() {
            return this.f6596a;
        }
    }

    public /* synthetic */ AbstractC1775q(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC1775q() {
    }
}
