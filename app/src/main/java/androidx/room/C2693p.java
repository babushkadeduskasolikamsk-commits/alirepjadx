package androidx.room;

import androidx.room.InvalidationTracker;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p252h.AbstractC14982b;

/* renamed from: androidx.room.p */
/* loaded from: classes3.dex */
public final class C2693p {

    /* renamed from: a */
    public final InvalidationTracker.AbstractC2621b f9824a;

    /* renamed from: b */
    public final int[] f9825b;

    /* renamed from: c */
    public final String[] f9826c;

    /* renamed from: d */
    public final Set f9827d;

    public C2693p(InvalidationTracker.AbstractC2621b observer, int[] tableIds, String[] tableNames) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.checkNotNullParameter(tableIds, "tableIds");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        this.f9824a = observer;
        this.f9825b = tableIds;
        this.f9826c = tableNames;
        if (tableIds.length != tableNames.length) {
            throw new IllegalStateException("Check failed.");
        }
        this.f9827d = !(tableNames.length == 0) ? SetsKt.setOf(tableNames[0]) : SetsKt.emptySet();
    }

    /* renamed from: a */
    public final InvalidationTracker.AbstractC2621b m12911a() {
        return this.f9824a;
    }

    /* renamed from: b */
    public final int[] m12912b() {
        return this.f9825b;
    }

    /* renamed from: c */
    public final void m12913c(Set invalidatedTablesIds) {
        Set setEmptySet;
        Intrinsics.checkNotNullParameter(invalidatedTablesIds, "invalidatedTablesIds");
        int[] iArr = this.f9825b;
        int length = iArr.length;
        if (length != 0) {
            int i11 = 0;
            if (length != 1) {
                Set setCreateSetBuilder = SetsKt.createSetBuilder();
                int[] iArr2 = this.f9825b;
                int length2 = iArr2.length;
                int i12 = 0;
                while (i11 < length2) {
                    int i13 = i12 + 1;
                    if (invalidatedTablesIds.contains(Integer.valueOf(iArr2[i11]))) {
                        setCreateSetBuilder.add(this.f9826c[i12]);
                    }
                    i11++;
                    i12 = i13;
                }
                setEmptySet = SetsKt.build(setCreateSetBuilder);
            } else {
                setEmptySet = invalidatedTablesIds.contains(Integer.valueOf(iArr[0])) ? this.f9827d : SetsKt.emptySet();
            }
        } else {
            setEmptySet = SetsKt.emptySet();
        }
        if (setEmptySet.isEmpty()) {
            return;
        }
        this.f9824a.mo12565c(setEmptySet);
    }

    /* renamed from: d */
    public final void m12914d(Set invalidatedTablesNames) {
        Set setEmptySet;
        Intrinsics.checkNotNullParameter(invalidatedTablesNames, "invalidatedTablesNames");
        int length = this.f9826c.length;
        if (length == 0) {
            setEmptySet = SetsKt.emptySet();
        } else if (length != 1) {
            Set setCreateSetBuilder = SetsKt.createSetBuilder();
            Iterator it = invalidatedTablesNames.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String[] strArr = this.f9826c;
                int length2 = strArr.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length2) {
                        String str2 = strArr[i11];
                        if (StringsKt.equals(str2, str, true)) {
                            setCreateSetBuilder.add(str2);
                            break;
                        }
                        i11++;
                    }
                }
            }
            setEmptySet = SetsKt.build(setCreateSetBuilder);
        } else if (AbstractC14982b.m52392a(invalidatedTablesNames) && invalidatedTablesNames.isEmpty()) {
            setEmptySet = SetsKt.emptySet();
        } else {
            Iterator it2 = invalidatedTablesNames.iterator();
            while (it2.hasNext()) {
                if (StringsKt.equals((String) it2.next(), this.f9826c[0], true)) {
                    setEmptySet = this.f9827d;
                    break;
                }
            }
            setEmptySet = SetsKt.emptySet();
        }
        if (setEmptySet.isEmpty()) {
            return;
        }
        this.f9824a.mo12565c(setEmptySet);
    }
}
