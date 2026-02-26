package androidx.privacysandbox.ads.adservices.java.measurement;

import android.content.Context;
import android.net.Uri;
import androidx.privacysandbox.ads.adservices.java.internal.CoroutineAdapterKt;
import androidx.privacysandbox.ads.adservices.measurement.MeasurementManager;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.C18527z0;

/* loaded from: classes3.dex */
public abstract class MeasurementManagerFutures {

    /* renamed from: a */
    public static final C2500a f8939a = new C2500a(null);

    public static final class Api33Ext5JavaImpl extends MeasurementManagerFutures {

        /* renamed from: b */
        public final MeasurementManager f8940b;

        public Api33Ext5JavaImpl(MeasurementManager mMeasurementManager) {
            Intrinsics.checkNotNullParameter(mMeasurementManager, "mMeasurementManager");
            this.f8940b = mMeasurementManager;
        }

        @Override // androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures
        /* renamed from: b */
        public InterfaceFutureC11769o mo11523b() {
            return CoroutineAdapterKt.m11520c(AbstractC18431j.m59114b(AbstractC18452o0.m59180a(C18527z0.m59436a()), null, null, new C2494x3feaa97c(this, null), 3, null), null, 1, null);
        }

        @Override // androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures
        /* renamed from: c */
        public InterfaceFutureC11769o mo11524c(Uri trigger) {
            Intrinsics.checkNotNullParameter(trigger, "trigger");
            return CoroutineAdapterKt.m11520c(AbstractC18431j.m59114b(AbstractC18452o0.m59180a(C18527z0.m59436a()), null, null, new C2497x9b0c78cd(this, trigger, null), 3, null), null, 1, null);
        }
    }

    /* renamed from: androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$a */
    public static final class C2500a {
        public /* synthetic */ C2500a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final MeasurementManagerFutures m11526a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            MeasurementManager measurementManagerM11536a = MeasurementManager.f8943a.m11536a(context);
            if (measurementManagerM11536a != null) {
                return new Api33Ext5JavaImpl(measurementManagerM11536a);
            }
            return null;
        }

        public C2500a() {
        }
    }

    /* renamed from: a */
    public static final MeasurementManagerFutures m11522a(Context context) {
        return f8939a.m11526a(context);
    }

    /* renamed from: b */
    public abstract InterfaceFutureC11769o mo11523b();

    /* renamed from: c */
    public abstract InterfaceFutureC11769o mo11524c(Uri uri);
}
