package com.taobao.android.job.core.graph;

/* loaded from: classes5.dex */
public interface TraverserAction<T, R> {
    void onNewLevel(int i11);

    void onNewPath(int i11);

    void onNode(Node<T, R> node);
}
