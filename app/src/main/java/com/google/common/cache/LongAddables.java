package com.google.common.cache;

import com.google.common.base.InterfaceC11271s;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes5.dex */
public abstract class LongAddables {

    /* renamed from: a */
    public static final InterfaceC11271s f35087a;

    public static final class PureJavaLongAddable extends AtomicLong implements InterfaceC11336g {
        private PureJavaLongAddable() {
        }

        @Override // com.google.common.cache.InterfaceC11336g
        public void add(long j11) {
            getAndAdd(j11);
        }

        @Override // com.google.common.cache.InterfaceC11336g
        public void increment() {
            getAndIncrement();
        }

        @Override // com.google.common.cache.InterfaceC11336g
        public long sum() {
            return get();
        }

        public /* synthetic */ PureJavaLongAddable(C11321a c11321a) {
            this();
        }
    }

    /* renamed from: com.google.common.cache.LongAddables$a */
    public class C11321a implements InterfaceC11271s {
        @Override // com.google.common.base.InterfaceC11271s
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC11336g get() {
            return new LongAdder();
        }
    }

    /* renamed from: com.google.common.cache.LongAddables$b */
    public class C11322b implements InterfaceC11271s {
        @Override // com.google.common.base.InterfaceC11271s
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC11336g get() {
            return new PureJavaLongAddable(null);
        }
    }

    static {
        InterfaceC11271s c11322b;
        try {
            new LongAdder();
            c11322b = new C11321a();
        } catch (Throwable unused) {
            c11322b = new C11322b();
        }
        f35087a = c11322b;
    }

    /* renamed from: a */
    public static InterfaceC11336g m40752a() {
        return (InterfaceC11336g) f35087a.get();
    }
}
