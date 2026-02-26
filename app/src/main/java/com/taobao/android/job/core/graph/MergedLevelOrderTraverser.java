package com.taobao.android.job.core.graph;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
class MergedLevelOrderTraverser<T, R> extends Traverser<T, R> {
    public MergedLevelOrderTraverser(DependencyGraph<T, R> dependencyGraph) {
        super(dependencyGraph);
    }

    private List<List<Node<T, R>>> merge(List<List<List<Node<T, R>>>> list) {
        ArrayList arrayList = new ArrayList();
        for (List<List<Node<T, R>>> list2 : list) {
            for (int i11 = 0; i11 < list2.size(); i11++) {
                if (arrayList.size() <= i11) {
                    arrayList.add(new ArrayList());
                }
                ((List) arrayList.get(i11)).addAll(list2.get(i11));
            }
        }
        return arrayList;
    }

    @Override // com.taobao.android.job.core.graph.Traverser
    public void traverse(TraverserAction<T, R> traverserAction) {
        List<List<Node<T, R>>> listMerge = merge(traverseLevelOrder(this.graph));
        traverserAction.onNewPath(0);
        traversePath(listMerge, traverserAction);
    }
}
