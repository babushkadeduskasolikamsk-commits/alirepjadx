package com.aliexpress.app;

import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.AbstractC18384i;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.AbstractC18450n2;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.AbstractC18522y;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.coroutines.InterfaceC18514w;
import p315j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class TaskExecutor {

    /* renamed from: a */
    public final boolean f23725a;

    /* renamed from: b */
    public final ConcurrentHashMap f23726b = new ConcurrentHashMap();

    /* renamed from: c */
    public final InterfaceC18448n0 f23727c = AbstractC18452o0.m59180a(AbstractC18450n2.m59144b(null, 1, null).plus(C18527z0.m59436a()));

    /* renamed from: com.aliexpress.app.TaskExecutor$a */
    public static abstract class AbstractC7672a {

        /* renamed from: a */
        public final InterfaceC18514w f23728a;

        /* renamed from: b */
        public final List f23729b;

        public AbstractC7672a(KClass... dependencies) {
            Intrinsics.checkNotNullParameter(dependencies, "dependencies");
            this.f23728a = AbstractC18522y.m59429b(null, 1, null);
            this.f23729b = ArraysKt.toList(dependencies);
        }

        /* renamed from: a */
        public abstract Object mo29122a(Continuation continuation);

        /* renamed from: b */
        public final InterfaceC18514w m29123b() {
            return this.f23728a;
        }

        /* renamed from: c */
        public final List m29124c() {
            return this.f23729b;
        }
    }

    public TaskExecutor(boolean z11) {
        this.f23725a = z11;
    }

    /* renamed from: c */
    public final void m29118c() {
        AbstractC18384i.m58950b(null, new TaskExecutor$executeAll$1(this, null), 1, null);
    }

    /* renamed from: d */
    public final InterfaceC18512v1 m29119d(AbstractC7672a abstractC7672a) {
        return AbstractC18431j.m59116d(this.f23727c, null, null, new TaskExecutor$launchAsyncTask$1(abstractC7672a, this, null), 3, null);
    }

    /* renamed from: e */
    public final void m29120e(AbstractC7672a abstractC7672a) {
        AbstractC18384i.m58950b(null, new TaskExecutor$launchTask$1(this, abstractC7672a, null), 1, null);
    }

    /* renamed from: f */
    public final void m29121f(AbstractC7672a task) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.f23726b.put(Reflection.getOrCreateKotlinClass(task.getClass()), task);
        if (this.f23725a) {
            m29119d(task);
        } else {
            m29120e(task);
        }
    }
}
