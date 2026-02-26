package com.google.common.util.concurrent;

import com.google.common.base.AbstractC11267o;
import java.io.Closeable;
import java.io.IOException;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;

/* loaded from: classes5.dex */
public abstract class ClosingFuture {

    /* renamed from: a */
    public static final Logger f35730a = Logger.getLogger(ClosingFuture.class.getName());

    public enum State {
        OPEN,
        SUBSUMED,
        WILL_CLOSE,
        CLOSING,
        CLOSED,
        WILL_CREATE_VALUE_AND_CLOSER
    }

    /* renamed from: com.google.common.util.concurrent.ClosingFuture$a */
    public class RunnableC11742a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Closeable f35731a;

        public RunnableC11742a(Closeable closeable) {
            this.f35731a = closeable;
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            try {
                this.f35731a.close();
            } catch (IOException | RuntimeException e11) {
                ClosingFuture.f35730a.log(Level.WARNING, "thrown by close()", e11);
            }
        }
    }

    /* renamed from: com.google.common.util.concurrent.ClosingFuture$b */
    public interface InterfaceC11743b {
        /* renamed from: a */
        ClosingFuture m41896a(C11745d c11745d, Object obj);
    }

    /* renamed from: com.google.common.util.concurrent.ClosingFuture$c */
    public interface InterfaceC11744c {
        /* renamed from: a */
        Object m41897a(C11745d c11745d, Object obj);
    }

    /* renamed from: com.google.common.util.concurrent.ClosingFuture$d */
    public static final class C11745d {

        /* renamed from: a */
        public final CloseableList f35732a;

        public C11745d(CloseableList closeableList) {
            this.f35732a = closeableList;
        }
    }

    /* renamed from: a */
    public static /* synthetic */ AbstractC11762h m41891a(ClosingFuture closingFuture) {
        throw null;
    }

    /* renamed from: b */
    public static /* synthetic */ void m41892b(ClosingFuture closingFuture, CloseableList closeableList) {
        throw null;
    }

    /* renamed from: e */
    public static void m41895e(Closeable closeable, Executor executor) {
        if (closeable == null) {
            return;
        }
        try {
            executor.execute(new RunnableC11742a(closeable));
        } catch (RejectedExecutionException e11) {
            Logger logger = f35730a;
            Level level = Level.WARNING;
            if (logger.isLoggable(level)) {
                logger.log(level, String.format("while submitting close to %s; will close inline", executor), (Throwable) e11);
            }
            m41895e(closeable, AbstractC11771q.m41925a());
        }
    }

    public static final class CloseableList extends IdentityHashMap<Closeable, Executor> implements Closeable {
        private volatile boolean closed;
        private final C11745d closer;

        @CheckForNull
        private volatile CountDownLatch whenClosed;

        private CloseableList() {
            this.closer = new C11745d(this);
        }

        public void add(@CheckForNull Closeable closeable, Executor executor) {
            AbstractC11267o.m40615p(executor);
            if (closeable == null) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.closed) {
                        ClosingFuture.m41895e(closeable, executor);
                    } else {
                        put(closeable, executor);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public <V, U> AbstractC11762h applyAsyncClosingFunction(InterfaceC11743b interfaceC11743b, @ParametricNullness V v11) throws Exception {
            CloseableList closeableList = new CloseableList();
            try {
                interfaceC11743b.m41896a(closeableList.closer, v11);
                ClosingFuture.m41892b(null, closeableList);
                return ClosingFuture.m41891a(null);
            } finally {
                add(closeableList, AbstractC11771q.m41925a());
            }
        }

        public <V, U> InterfaceFutureC11769o applyClosingFunction(InterfaceC11744c interfaceC11744c, @ParametricNullness V v11) throws Exception {
            CloseableList closeableList = new CloseableList();
            try {
                return AbstractC11764j.m41915d(interfaceC11744c.m41897a(closeableList.closer, v11));
            } finally {
                add(closeableList, AbstractC11771q.m41925a());
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.closed) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.closed) {
                        return;
                    }
                    this.closed = true;
                    for (Map.Entry<Closeable, Executor> entry : entrySet()) {
                        ClosingFuture.m41895e(entry.getKey(), entry.getValue());
                    }
                    clear();
                    if (this.whenClosed != null) {
                        this.whenClosed.countDown();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public CountDownLatch whenClosedCountDown() {
            if (this.closed) {
                return new CountDownLatch(0);
            }
            synchronized (this) {
                try {
                    if (this.closed) {
                        return new CountDownLatch(0);
                    }
                    AbstractC11267o.m40620u(this.whenClosed == null);
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    this.whenClosed = countDownLatch;
                    return countDownLatch;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public /* synthetic */ CloseableList(AbstractC11759e abstractC11759e) {
            this();
        }
    }
}
