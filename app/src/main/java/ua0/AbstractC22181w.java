package ua0;

import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20417b;

/* renamed from: ua0.w */
/* loaded from: classes3.dex */
public abstract class AbstractC22181w extends AbstractC22177v {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC22181w(InterfaceC20417b element) {
        super(element, null);
        Intrinsics.checkNotNullParameter(element, "element");
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public Iterator mo70407d(Collection collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        return collection.iterator();
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public int mo70408e(Collection collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        return collection.size();
    }
}
