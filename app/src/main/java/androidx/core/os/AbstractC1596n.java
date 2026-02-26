package androidx.core.os;

import android.os.OutcomeReceiver;
import kotlin.coroutines.Continuation;

/* renamed from: androidx.core.os.n */
/* loaded from: classes3.dex */
public abstract class AbstractC1596n {
    /* renamed from: a */
    public static final OutcomeReceiver m7097a(Continuation continuation) {
        return new ContinuationOutcomeReceiver(continuation);
    }
}
