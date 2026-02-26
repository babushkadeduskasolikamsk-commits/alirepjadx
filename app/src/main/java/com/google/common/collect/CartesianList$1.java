package com.google.common.collect;

import com.google.common.base.AbstractC11267o;
import java.util.List;

/* loaded from: classes5.dex */
class CartesianList$1 extends ImmutableList<Object> {
    final /* synthetic */ AbstractC11607l this$0;
    final /* synthetic */ int val$index;

    public CartesianList$1(AbstractC11607l abstractC11607l, int i11) {
        this.val$index = i11;
    }

    @Override // java.util.List
    public Object get(int i11) {
        AbstractC11267o.m40613n(i11, size());
        return ((List) AbstractC11607l.m41449b(null).get(i11)).get(AbstractC11607l.m41450d(null, this.val$index, i11));
    }

    @Override // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return AbstractC11607l.m41449b(null).size();
    }
}
