package androidx.room;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes3.dex */
public final class ObservedTableStates {

    /* renamed from: a */
    public final ReentrantLock f9605a = new ReentrantLock();

    /* renamed from: b */
    public final long[] f9606b;

    /* renamed from: c */
    public final boolean[] f9607c;

    /* renamed from: d */
    public boolean f9608d;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Landroidx/room/ObservedTableStates$ObserveOp;", "", "<init>", "(Ljava/lang/String;I)V", "NO_OP", "ADD", "REMOVE", "room-runtime_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class ObserveOp {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ObserveOp[] $VALUES;
        public static final ObserveOp NO_OP = new ObserveOp("NO_OP", 0);
        public static final ObserveOp ADD = new ObserveOp("ADD", 1);
        public static final ObserveOp REMOVE = new ObserveOp("REMOVE", 2);

        private static final /* synthetic */ ObserveOp[] $values() {
            return new ObserveOp[]{NO_OP, ADD, REMOVE};
        }

        static {
            ObserveOp[] observeOpArr$values = $values();
            $VALUES = observeOpArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(observeOpArr$values);
        }

        private ObserveOp(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<ObserveOp> getEntries() {
            return $ENTRIES;
        }

        public static ObserveOp valueOf(String str) {
            return (ObserveOp) Enum.valueOf(ObserveOp.class, str);
        }

        public static ObserveOp[] values() {
            return (ObserveOp[]) $VALUES.clone();
        }
    }

    public ObservedTableStates(int i11) {
        this.f9606b = new long[i11];
        this.f9607c = new boolean[i11];
    }

    /* renamed from: a */
    public final void m12587a() {
        ReentrantLock reentrantLock = this.f9605a;
        reentrantLock.lock();
        try {
            this.f9608d = true;
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* renamed from: b */
    public final ObserveOp[] m12588b() {
        ObserveOp observeOp;
        ReentrantLock reentrantLock = this.f9605a;
        reentrantLock.lock();
        try {
            if (!this.f9608d) {
                reentrantLock.unlock();
                return null;
            }
            this.f9608d = false;
            int length = this.f9606b.length;
            ObserveOp[] observeOpArr = new ObserveOp[length];
            int i11 = 0;
            boolean z11 = false;
            while (i11 < length) {
                boolean z12 = true;
                boolean z13 = this.f9606b[i11] > 0;
                boolean[] zArr = this.f9607c;
                if (z13 != zArr[i11]) {
                    zArr[i11] = z13;
                    observeOp = z13 ? ObserveOp.ADD : ObserveOp.REMOVE;
                } else {
                    z12 = z11;
                    observeOp = ObserveOp.NO_OP;
                }
                observeOpArr[i11] = observeOp;
                i11++;
                z11 = z12;
            }
            ObserveOp[] observeOpArr2 = z11 ? observeOpArr : null;
            reentrantLock.unlock();
            return observeOpArr2;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* renamed from: c */
    public final boolean m12589c(int[] tableIds) {
        Intrinsics.checkNotNullParameter(tableIds, "tableIds");
        ReentrantLock reentrantLock = this.f9605a;
        reentrantLock.lock();
        try {
            boolean z11 = false;
            for (int i11 : tableIds) {
                long[] jArr = this.f9606b;
                long j11 = jArr[i11];
                jArr[i11] = 1 + j11;
                if (j11 == 0) {
                    z11 = true;
                    this.f9608d = true;
                }
            }
            return z11;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* renamed from: d */
    public final boolean m12590d(int[] tableIds) {
        Intrinsics.checkNotNullParameter(tableIds, "tableIds");
        ReentrantLock reentrantLock = this.f9605a;
        reentrantLock.lock();
        try {
            boolean z11 = false;
            for (int i11 : tableIds) {
                long[] jArr = this.f9606b;
                long j11 = jArr[i11];
                jArr[i11] = j11 - 1;
                if (j11 == 1) {
                    z11 = true;
                    this.f9608d = true;
                }
            }
            return z11;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* renamed from: e */
    public final void m12591e() {
        ReentrantLock reentrantLock = this.f9605a;
        reentrantLock.lock();
        try {
            ArraysKt.fill$default(this.f9607c, false, 0, 0, 6, (Object) null);
            this.f9608d = true;
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }
}
