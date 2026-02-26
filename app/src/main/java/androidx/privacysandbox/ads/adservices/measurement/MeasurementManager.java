package androidx.privacysandbox.ads.adservices.measurement;

import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p696w3.C22629a;
import p696w3.C22630b;

/* loaded from: classes3.dex */
public abstract class MeasurementManager {

    /* renamed from: a */
    public static final Companion f8943a = new Companion(null);

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final MeasurementManager m11536a(final Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            C22629a c22629a = C22629a.f67263a;
            c22629a.m72051a();
            if (c22629a.m72051a() >= 5) {
                return new C2507e(context);
            }
            if (c22629a.m72052b() >= 9) {
                return (MeasurementManager) C22630b.f67266a.m72055a(context, "MeasurementManager", new Function1<Context, C2504b>() { // from class: androidx.privacysandbox.ads.adservices.measurement.MeasurementManager$Companion$obtain$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final C2504b invoke(Context it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        return new C2504b(context);
                    }
                });
            }
            return null;
        }

        public Companion() {
        }
    }

    /* renamed from: a */
    public abstract Object mo11529a(AbstractC2503a abstractC2503a, Continuation continuation);

    /* renamed from: b */
    public abstract Object mo11530b(Continuation continuation);

    /* renamed from: c */
    public abstract Object mo11531c(Uri uri, InputEvent inputEvent, Continuation continuation);

    /* renamed from: d */
    public abstract Object mo11532d(AbstractC2508f abstractC2508f, Continuation continuation);

    /* renamed from: e */
    public abstract Object mo11533e(Uri uri, Continuation continuation);

    /* renamed from: f */
    public abstract Object mo11534f(AbstractC2509g abstractC2509g, Continuation continuation);

    /* renamed from: g */
    public abstract Object mo11535g(AbstractC2510h abstractC2510h, Continuation continuation);
}
