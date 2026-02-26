package androidx.room.coroutines;

import com.p125uc.webview.export.internal.interfaces.IWaStat;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes3.dex */
public interface ConnectionPool extends AutoCloseable {

    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Landroidx/room/coroutines/ConnectionPool$RollbackException;", "", IWaStat.KEY_VERIFY_RESULT, "", "<init>", "(Ljava/lang/Object;)V", "getResult", "()Ljava/lang/Object;", "room-runtime_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class RollbackException extends Throwable {

        @Nullable
        private final Object result;

        public RollbackException(@Nullable Object obj) {
            this.result = obj;
        }

        @Nullable
        public final Object getResult() {
            return this.result;
        }
    }

    /* renamed from: L */
    Object mo12772L(boolean z11, Function2 function2, Continuation continuation);

    @Override // java.lang.AutoCloseable
    void close();
}
