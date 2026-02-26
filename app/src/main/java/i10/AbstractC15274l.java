package i10;

import com.google.android.gms.tasks.Task;
import d00.AbstractC13910m;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: i10.l */
/* loaded from: classes.dex */
public abstract class AbstractC15274l {
    /* renamed from: a */
    public static Object m53182a(Task task) throws InterruptedException {
        AbstractC13910m.m49333j();
        AbstractC13910m.m49331h();
        AbstractC13910m.m49336m(task, "Task must not be null");
        if (task.mo37732p()) {
            return m53192k(task);
        }
        C15278n c15278n = new C15278n(null);
        m53193l(task, c15278n);
        c15278n.m53194b();
        return m53192k(task);
    }

    /* renamed from: b */
    public static Object m53183b(Task task, long j11, TimeUnit timeUnit) throws TimeoutException {
        AbstractC13910m.m49333j();
        AbstractC13910m.m49331h();
        AbstractC13910m.m49336m(task, "Task must not be null");
        AbstractC13910m.m49336m(timeUnit, "TimeUnit must not be null");
        if (task.mo37732p()) {
            return m53192k(task);
        }
        C15278n c15278n = new C15278n(null);
        m53193l(task, c15278n);
        if (c15278n.m53195c(j11, timeUnit)) {
            return m53192k(task);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    /* renamed from: c */
    public static Task m53184c(Executor executor, Callable callable) {
        AbstractC13910m.m49336m(executor, "Executor must not be null");
        AbstractC13910m.m49336m(callable, "Callback must not be null");
        C15273k0 c15273k0 = new C15273k0();
        executor.execute(new RunnableC15275l0(c15273k0, callable));
        return c15273k0;
    }

    /* renamed from: d */
    public static Task m53185d(Exception exc) {
        C15273k0 c15273k0 = new C15273k0();
        c15273k0.m53177v(exc);
        return c15273k0;
    }

    /* renamed from: e */
    public static Task m53186e(Object obj) {
        C15273k0 c15273k0 = new C15273k0();
        c15273k0.m53175t(obj);
        return c15273k0;
    }

    /* renamed from: f */
    public static Task m53187f(Collection collection) {
        if (collection == null || collection.isEmpty()) {
            return m53186e(null);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (((Task) it.next()) == null) {
                throw new NullPointerException("null tasks are not accepted");
            }
        }
        C15273k0 c15273k0 = new C15273k0();
        C15280p c15280p = new C15280p(collection.size(), c15273k0);
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            m53193l((Task) it2.next(), c15280p);
        }
        return c15273k0;
    }

    /* renamed from: g */
    public static Task m53188g(Task... taskArr) {
        return (taskArr == null || taskArr.length == 0) ? m53186e(null) : m53187f(Arrays.asList(taskArr));
    }

    /* renamed from: h */
    public static Task m53189h(Collection collection) {
        return m53190i(AbstractC15272k.f45188a, collection);
    }

    /* renamed from: i */
    public static Task m53190i(Executor executor, Collection collection) {
        return (collection == null || collection.isEmpty()) ? m53186e(Collections.EMPTY_LIST) : m53187f(collection).mo37727k(executor, new C15277m0(collection));
    }

    /* renamed from: j */
    public static Task m53191j(Task... taskArr) {
        return (taskArr == null || taskArr.length == 0) ? m53186e(Collections.EMPTY_LIST) : m53189h(Arrays.asList(taskArr));
    }

    /* renamed from: k */
    public static Object m53192k(Task task) throws ExecutionException {
        if (task.mo37733q()) {
            return task.mo37729m();
        }
        if (task.mo37731o()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(task.mo37728l());
    }

    /* renamed from: l */
    public static void m53193l(Task task, InterfaceC15279o interfaceC15279o) {
        Executor executor = AbstractC15272k.f45189b;
        task.mo37724h(executor, interfaceC15279o);
        task.mo37722f(executor, interfaceC15279o);
        task.mo37718b(executor, interfaceC15279o);
    }
}
