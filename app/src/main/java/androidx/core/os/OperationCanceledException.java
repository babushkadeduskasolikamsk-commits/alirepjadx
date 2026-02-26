package androidx.core.os;

import androidx.annotation.Nullable;
import androidx.core.util.AbstractC1609d;

/* loaded from: classes3.dex */
public class OperationCanceledException extends RuntimeException {
    public OperationCanceledException() {
        this(null);
    }

    public OperationCanceledException(@Nullable String str) {
        super(AbstractC1609d.m7155e(str, "The operation has been canceled."));
    }
}
