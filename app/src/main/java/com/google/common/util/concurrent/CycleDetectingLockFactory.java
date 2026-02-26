package com.google.common.util.concurrent;

import android.support.v4.media.AbstractC0272a;
import com.google.common.annotations.Beta;
import com.google.common.base.AbstractC11267o;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import com.google.common.collect.MapMaker;
import com.google.j2objc.annotations.Weak;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.logging.Level;
import java.util.logging.Logger;
import p315j$.util.Objects;

/* loaded from: classes5.dex */
public abstract class CycleDetectingLockFactory {

    /* renamed from: a */
    public static final ConcurrentMap f35733a = new MapMaker().m41128l().m41125i();

    /* renamed from: b */
    public static final Logger f35734b = Logger.getLogger(CycleDetectingLockFactory.class.getName());

    /* renamed from: c */
    public static final ThreadLocal f35735c = new C11749a();

    public final class CycleDetectingReentrantLock extends ReentrantLock implements InterfaceC11750b {
        private final C11751c lockGraphNode;
        final /* synthetic */ CycleDetectingLockFactory this$0;

        public /* synthetic */ CycleDetectingReentrantLock(CycleDetectingLockFactory cycleDetectingLockFactory, C11751c c11751c, boolean z11, C11749a c11749a) {
            this(cycleDetectingLockFactory, c11751c, z11);
        }

        @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.InterfaceC11750b
        public C11751c getLockGraphNode() {
            return null;
        }

        @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.InterfaceC11750b
        public boolean isAcquiredByCurrentThread() {
            return isHeldByCurrentThread();
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public void lock() {
            CycleDetectingLockFactory.m41900b(null, this);
            try {
                super.lock();
            } finally {
                CycleDetectingLockFactory.m41902d(this);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public void lockInterruptibly() throws InterruptedException {
            CycleDetectingLockFactory.m41900b(null, this);
            try {
                super.lockInterruptibly();
            } finally {
                CycleDetectingLockFactory.m41902d(this);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public boolean tryLock() {
            CycleDetectingLockFactory.m41900b(null, this);
            try {
                return super.tryLock();
            } finally {
                CycleDetectingLockFactory.m41902d(this);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public void unlock() {
            try {
                super.unlock();
            } finally {
                CycleDetectingLockFactory.m41902d(this);
            }
        }

        private CycleDetectingReentrantLock(CycleDetectingLockFactory cycleDetectingLockFactory, C11751c c11751c, boolean z11) {
            super(z11);
            AbstractC0272a.m854a(AbstractC11267o.m40615p(c11751c));
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public boolean tryLock(long j11, TimeUnit timeUnit) throws InterruptedException {
            CycleDetectingLockFactory.m41900b(null, this);
            try {
                return super.tryLock(j11, timeUnit);
            } finally {
                CycleDetectingLockFactory.m41902d(this);
            }
        }
    }

    public final class CycleDetectingReentrantReadWriteLock extends ReentrantReadWriteLock implements InterfaceC11750b {
        private final C11751c lockGraphNode;
        private final CycleDetectingReentrantReadLock readLock;
        private final CycleDetectingReentrantWriteLock writeLock;

        public /* synthetic */ CycleDetectingReentrantReadWriteLock(CycleDetectingLockFactory cycleDetectingLockFactory, C11751c c11751c, boolean z11, C11749a c11749a) {
            this(cycleDetectingLockFactory, c11751c, z11);
        }

        @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.InterfaceC11750b
        public C11751c getLockGraphNode() {
            return null;
        }

        @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.InterfaceC11750b
        public boolean isAcquiredByCurrentThread() {
            return isWriteLockedByCurrentThread() || getReadHoldCount() > 0;
        }

        private CycleDetectingReentrantReadWriteLock(CycleDetectingLockFactory cycleDetectingLockFactory, C11751c c11751c, boolean z11) {
            super(z11);
            this.readLock = new CycleDetectingReentrantReadLock(cycleDetectingLockFactory, this);
            this.writeLock = new CycleDetectingReentrantWriteLock(cycleDetectingLockFactory, this);
            AbstractC0272a.m854a(AbstractC11267o.m40615p(c11751c));
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock, java.util.concurrent.locks.ReadWriteLock
        public ReentrantReadWriteLock.ReadLock readLock() {
            return this.readLock;
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock, java.util.concurrent.locks.ReadWriteLock
        public ReentrantReadWriteLock.WriteLock writeLock() {
            return this.writeLock;
        }
    }

    public static class ExampleStackTrace extends IllegalStateException {
        static final StackTraceElement[] EMPTY_STACK_TRACE = new StackTraceElement[0];
        static final ImmutableSet<String> EXCLUDED_CLASS_NAMES = ImmutableSet.m40968of(CycleDetectingLockFactory.class.getName(), ExampleStackTrace.class.getName(), C11751c.class.getName());

        public ExampleStackTrace(C11751c c11751c, C11751c c11751c2) {
            throw null;
        }
    }

    @Beta
    public enum Policies {
        THROW { // from class: com.google.common.util.concurrent.CycleDetectingLockFactory.Policies.1
            @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.Policies
            public void handlePotentialDeadlock(PotentialDeadlockException potentialDeadlockException) {
                throw potentialDeadlockException;
            }
        },
        WARN { // from class: com.google.common.util.concurrent.CycleDetectingLockFactory.Policies.2
            @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.Policies
            public void handlePotentialDeadlock(PotentialDeadlockException potentialDeadlockException) {
                CycleDetectingLockFactory.f35734b.log(Level.SEVERE, "Detected potential deadlock", (Throwable) potentialDeadlockException);
            }
        },
        DISABLED { // from class: com.google.common.util.concurrent.CycleDetectingLockFactory.Policies.3
            @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.Policies
            public void handlePotentialDeadlock(PotentialDeadlockException potentialDeadlockException) {
            }
        };

        public abstract /* synthetic */ void handlePotentialDeadlock(PotentialDeadlockException potentialDeadlockException);

        /* synthetic */ Policies(C11749a c11749a) {
            this();
        }
    }

    @Beta
    public static final class PotentialDeadlockException extends ExampleStackTrace {
        private final ExampleStackTrace conflictingStackTrace;

        public /* synthetic */ PotentialDeadlockException(C11751c c11751c, C11751c c11751c2, ExampleStackTrace exampleStackTrace, C11749a c11749a) {
            this(c11751c, c11751c2, exampleStackTrace);
        }

        public ExampleStackTrace getConflictingStackTrace() {
            return this.conflictingStackTrace;
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            String message = super.getMessage();
            Objects.requireNonNull(message);
            StringBuilder sb2 = new StringBuilder(message);
            for (Throwable cause = this.conflictingStackTrace; cause != null; cause = cause.getCause()) {
                sb2.append(AVFSCacheConstants.COMMA_SEP);
                sb2.append(cause.getMessage());
            }
            return sb2.toString();
        }

        private PotentialDeadlockException(C11751c c11751c, C11751c c11751c2, ExampleStackTrace exampleStackTrace) {
            super(c11751c, c11751c2);
            this.conflictingStackTrace = exampleStackTrace;
            initCause(exampleStackTrace);
        }
    }

    /* renamed from: com.google.common.util.concurrent.CycleDetectingLockFactory$a */
    public class C11749a extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ArrayList initialValue() {
            return Lists.m41114l(3);
        }
    }

    /* renamed from: com.google.common.util.concurrent.CycleDetectingLockFactory$b */
    public interface InterfaceC11750b {
        C11751c getLockGraphNode();

        boolean isAcquiredByCurrentThread();
    }

    /* renamed from: com.google.common.util.concurrent.CycleDetectingLockFactory$c */
    public static class C11751c {
    }

    /* renamed from: b */
    public static /* synthetic */ void m41900b(CycleDetectingLockFactory cycleDetectingLockFactory, InterfaceC11750b interfaceC11750b) {
        throw null;
    }

    /* renamed from: d */
    public static void m41902d(InterfaceC11750b interfaceC11750b) {
        if (interfaceC11750b.isAcquiredByCurrentThread()) {
            return;
        }
        ArrayList arrayList = (ArrayList) f35735c.get();
        interfaceC11750b.getLockGraphNode();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
                return;
            }
        }
    }

    public class CycleDetectingReentrantReadLock extends ReentrantReadWriteLock.ReadLock {

        @Weak
        final CycleDetectingReentrantReadWriteLock readWriteLock;
        final /* synthetic */ CycleDetectingLockFactory this$0;

        public CycleDetectingReentrantReadLock(CycleDetectingLockFactory cycleDetectingLockFactory, CycleDetectingReentrantReadWriteLock cycleDetectingReentrantReadWriteLock) {
            super(cycleDetectingReentrantReadWriteLock);
            this.readWriteLock = cycleDetectingReentrantReadWriteLock;
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public void lock() {
            CycleDetectingLockFactory.m41900b(null, this.readWriteLock);
            try {
                super.lock();
            } finally {
                CycleDetectingLockFactory.m41902d(this.readWriteLock);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public void lockInterruptibly() throws InterruptedException {
            CycleDetectingLockFactory.m41900b(null, this.readWriteLock);
            try {
                super.lockInterruptibly();
            } finally {
                CycleDetectingLockFactory.m41902d(this.readWriteLock);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public boolean tryLock() {
            CycleDetectingLockFactory.m41900b(null, this.readWriteLock);
            try {
                return super.tryLock();
            } finally {
                CycleDetectingLockFactory.m41902d(this.readWriteLock);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public void unlock() {
            try {
                super.unlock();
            } finally {
                CycleDetectingLockFactory.m41902d(this.readWriteLock);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public boolean tryLock(long j11, TimeUnit timeUnit) throws InterruptedException {
            CycleDetectingLockFactory.m41900b(null, this.readWriteLock);
            try {
                return super.tryLock(j11, timeUnit);
            } finally {
                CycleDetectingLockFactory.m41902d(this.readWriteLock);
            }
        }
    }

    public class CycleDetectingReentrantWriteLock extends ReentrantReadWriteLock.WriteLock {

        @Weak
        final CycleDetectingReentrantReadWriteLock readWriteLock;
        final /* synthetic */ CycleDetectingLockFactory this$0;

        public CycleDetectingReentrantWriteLock(CycleDetectingLockFactory cycleDetectingLockFactory, CycleDetectingReentrantReadWriteLock cycleDetectingReentrantReadWriteLock) {
            super(cycleDetectingReentrantReadWriteLock);
            this.readWriteLock = cycleDetectingReentrantReadWriteLock;
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public void lock() {
            CycleDetectingLockFactory.m41900b(null, this.readWriteLock);
            try {
                super.lock();
            } finally {
                CycleDetectingLockFactory.m41902d(this.readWriteLock);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public void lockInterruptibly() throws InterruptedException {
            CycleDetectingLockFactory.m41900b(null, this.readWriteLock);
            try {
                super.lockInterruptibly();
            } finally {
                CycleDetectingLockFactory.m41902d(this.readWriteLock);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public boolean tryLock() {
            CycleDetectingLockFactory.m41900b(null, this.readWriteLock);
            try {
                return super.tryLock();
            } finally {
                CycleDetectingLockFactory.m41902d(this.readWriteLock);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public void unlock() {
            try {
                super.unlock();
            } finally {
                CycleDetectingLockFactory.m41902d(this.readWriteLock);
            }
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public boolean tryLock(long j11, TimeUnit timeUnit) throws InterruptedException {
            CycleDetectingLockFactory.m41900b(null, this.readWriteLock);
            try {
                return super.tryLock(j11, timeUnit);
            } finally {
                CycleDetectingLockFactory.m41902d(this.readWriteLock);
            }
        }
    }
}
