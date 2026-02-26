package re;

import com.aliexpress.aer.core.analytics.aer.p069db.EventEntity;
import kotlin.jvm.internal.Intrinsics;
import pe.AbstractC20164a;

/* renamed from: re.c */
/* loaded from: classes.dex */
public final class C20770c implements InterfaceC20768a {
    @Override // re.InterfaceC20768a
    /* renamed from: a */
    public EventEntity mo66503a(AbstractC20164a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return new EventEntity(event.getId$core_analytics_release(), event, null, 4, null);
    }

    @Override // re.InterfaceC20768a
    /* renamed from: b */
    public AbstractC20164a mo66504b(EventEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        AbstractC20164a abstractC20164aM19754a = entity.m19754a();
        Intrinsics.checkNotNull(abstractC20164aM19754a, "null cannot be cast to non-null type E of com.aliexpress.aer.core.analytics.aer.mapper.GenericEventMapper");
        abstractC20164aM19754a.setId$core_analytics_release(entity.m19755b());
        return abstractC20164aM19754a;
    }
}
