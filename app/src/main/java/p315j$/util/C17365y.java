package p315j$.util;

import java.util.Collection;
import java.util.Comparator;
import java.util.SortedSet;

/* renamed from: j$.util.y */
/* loaded from: classes2.dex */
public final class C17365y extends C17046Y {

    /* renamed from: f */
    public final /* synthetic */ SortedSet f50310f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17365y(SortedSet sortedSet, Collection collection) {
        super(collection, 21);
        this.f50310f = sortedSet;
    }

    @Override // p315j$.util.C17046Y, p315j$.util.Spliterator
    public final Comparator getComparator() {
        return this.f50310f.comparator();
    }
}
