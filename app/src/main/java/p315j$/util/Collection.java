package p315j$.util;

import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.stream.C17221Y1;
import p315j$.util.stream.EnumC17207V2;
import p315j$.util.stream.Stream;

/* loaded from: classes2.dex */
public interface Collection<E> {
    void forEach(Consumer<? super E> consumer);

    Stream<E> parallelStream();

    boolean removeIf(Predicate<? super E> predicate);

    Spliterator<E> spliterator();

    Stream<E> stream();

    <T> T[] toArray(IntFunction<T[]> intFunction);

    /* renamed from: j$.util.Collection$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static boolean $default$removeIf(java.util.Collection collection, Predicate predicate) {
            boolean zRemoveIf;
            if (!DesugarCollections.f49712a.isInstance(collection)) {
                Objects.requireNonNull(predicate);
                Iterator<E> it = collection.iterator();
                boolean z11 = false;
                while (it.hasNext()) {
                    if (predicate.test(it.next())) {
                        it.remove();
                        z11 = true;
                    }
                }
                return z11;
            }
            Field field = DesugarCollections.f49713b;
            if (field == null) {
                try {
                    java.util.Collection collection2 = (java.util.Collection) DesugarCollections.f49714c.get(collection);
                    return collection2 instanceof Collection ? ((Collection) collection2).removeIf(predicate) : $default$removeIf(collection2, predicate);
                } catch (IllegalAccessException e11) {
                    throw new Error("Runtime illegal access in synchronized collection removeIf fall-back.", e11);
                }
            }
            try {
                synchronized (field.get(collection)) {
                    java.util.Collection collection3 = (java.util.Collection) DesugarCollections.f49714c.get(collection);
                    zRemoveIf = collection3 instanceof Collection ? ((Collection) collection3).removeIf(predicate) : $default$removeIf(collection3, predicate);
                }
                return zRemoveIf;
            } catch (IllegalAccessException e12) {
                throw new Error("Runtime illegal access in synchronized collection removeIf.", e12);
            }
        }

        public static Stream $default$stream(java.util.Collection collection) {
            Spliterator spliteratorM55943Z = AbstractC16906a.m55943Z(collection);
            Objects.requireNonNull(spliteratorM55943Z);
            return new C17221Y1(spliteratorM55943Z, EnumC17207V2.m56426j(spliteratorM55943Z), false);
        }

        public static Stream $default$parallelStream(java.util.Collection collection) {
            Spliterator spliteratorM55943Z = AbstractC16906a.m55943Z(collection);
            Objects.requireNonNull(spliteratorM55943Z);
            return new C17221Y1(spliteratorM55943Z, EnumC17207V2.m56426j(spliteratorM55943Z), true);
        }
    }
}
