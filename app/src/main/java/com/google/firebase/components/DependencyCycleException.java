package com.google.firebase.components;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes5.dex */
public class DependencyCycleException extends DependencyException {
    private final List<C11932c> componentsInCycle;

    public DependencyCycleException(List<C11932c> list) {
        super("Dependency cycle detected: " + Arrays.toString(list.toArray()));
        this.componentsInCycle = list;
    }

    public List<C11932c> getComponentsInCycle() {
        return this.componentsInCycle;
    }
}
