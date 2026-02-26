package com.google.common.cache;

import com.google.common.collect.AbstractC11635z;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import javax.annotation.CheckForNull;

/* renamed from: com.google.common.cache.e */
/* loaded from: classes5.dex */
public abstract class AbstractC11334e extends AbstractC11635z implements InterfaceC11332c {
    @Override // com.google.common.cache.InterfaceC11332c
    public ConcurrentMap<Object, Object> asMap() {
        return delegate().asMap();
    }

    @Override // com.google.common.cache.InterfaceC11332c
    public void cleanUp() {
        delegate().cleanUp();
    }

    @Override // com.google.common.collect.AbstractC11635z
    public abstract InterfaceC11332c delegate();

    @Override // com.google.common.cache.InterfaceC11332c
    public Object get(Object obj, Callable<Object> callable) throws ExecutionException {
        return delegate().get(obj, callable);
    }

    @Override // com.google.common.cache.InterfaceC11332c
    public ImmutableMap<Object, Object> getAllPresent(Iterable<? extends Object> iterable) {
        return delegate().getAllPresent(iterable);
    }

    @Override // com.google.common.cache.InterfaceC11332c
    @CheckForNull
    public Object getIfPresent(Object obj) {
        return delegate().getIfPresent(obj);
    }

    @Override // com.google.common.cache.InterfaceC11332c
    public void invalidate(Object obj) {
        delegate().invalidate(obj);
    }

    @Override // com.google.common.cache.InterfaceC11332c
    public void invalidateAll(Iterable<? extends Object> iterable) {
        delegate().invalidateAll(iterable);
    }

    @Override // com.google.common.cache.InterfaceC11332c
    public void put(Object obj, Object obj2) {
        delegate().put(obj, obj2);
    }

    @Override // com.google.common.cache.InterfaceC11332c
    public void putAll(Map<Object, Object> map) {
        delegate().putAll(map);
    }

    @Override // com.google.common.cache.InterfaceC11332c
    public long size() {
        return delegate().size();
    }

    @Override // com.google.common.cache.InterfaceC11332c
    public C11333d stats() {
        return delegate().stats();
    }

    @Override // com.google.common.cache.InterfaceC11332c
    public void invalidateAll() {
        delegate().invalidateAll();
    }
}
