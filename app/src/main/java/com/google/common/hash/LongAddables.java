package com.google.common.hash;

import com.google.common.base.InterfaceC11271s;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes5.dex */
public abstract class LongAddables {

    /* renamed from: a */
    public static final InterfaceC11271s f35585a;

    public static final class PureJavaLongAddable extends AtomicLong implements InterfaceC11671j {
        private PureJavaLongAddable() {
        }

        @Override // com.google.common.hash.InterfaceC11671j
        public void add(long j11) {
            getAndAdd(j11);
        }

        @Override // com.google.common.hash.InterfaceC11671j
        public void increment() {
            getAndIncrement();
        }

        @Override // com.google.common.hash.InterfaceC11671j
        public long sum() {
            return get();
        }

        public /* synthetic */ PureJavaLongAddable(C11653a c11653a) {
            this();
        }
    }

    /* renamed from: com.google.common.hash.LongAddables$a */
    public class C11653a implements InterfaceC11271s {
        @Override // com.google.common.base.InterfaceC11271s
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC11671j get() {
            return new LongAdder();
        }
    }

    /* renamed from: com.google.common.hash.LongAddables$b */
    public class C11654b implements InterfaceC11271s {
        @Override // com.google.common.base.InterfaceC11271s
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC11671j get() {
            return new PureJavaLongAddable(null);
        }
    }

    static {
        InterfaceC11271s c11654b;
        try {
            new LongAdder();
            c11654b = new C11653a();
        } catch (Throwable unused) {
            c11654b = new C11654b();
        }
        f35585a = c11654b;
    }

    /* renamed from: a */
    public static InterfaceC11671j m41573a() {
        return (InterfaceC11671j) f35585a.get();
    }
}
