package pe;

import com.aliexpress.aer.core.json.utils.JsonExclude;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* renamed from: pe.a */
/* loaded from: classes.dex */
public abstract class AbstractC20164a {

    @JsonExclude
    @Nullable
    private String eventType;

    /* renamed from: id */
    @JsonExclude
    private long f59127id;

    public /* synthetic */ AbstractC20164a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final long getId$core_analytics_release() {
        return this.f59127id;
    }

    public final void setEventType$core_analytics_release(@Nullable String str) {
        this.eventType = str;
    }

    public final void setId$core_analytics_release(long j11) {
        this.f59127id = j11;
    }

    private AbstractC20164a() {
    }
}
