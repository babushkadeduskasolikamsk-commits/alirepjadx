package p197ev;

import android.content.Context;
import com.bumptech.glide.load.engine.InterfaceC8365s;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: ev.c */
/* loaded from: classes4.dex */
public class C14299c implements InterfaceC14304h {

    /* renamed from: b */
    public final Collection f42225b;

    public C14299c(InterfaceC14304h... interfaceC14304hArr) {
        if (interfaceC14304hArr.length == 0) {
            throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
        }
        this.f42225b = Arrays.asList(interfaceC14304hArr);
    }

    @Override // p197ev.InterfaceC14304h
    /* renamed from: a */
    public InterfaceC8365s mo31700a(Context context, InterfaceC8365s interfaceC8365s, int i11, int i12) {
        Iterator it = this.f42225b.iterator();
        InterfaceC8365s interfaceC8365s2 = interfaceC8365s;
        while (it.hasNext()) {
            InterfaceC8365s interfaceC8365sMo31700a = ((InterfaceC14304h) it.next()).mo31700a(context, interfaceC8365s2, i11, i12);
            if (interfaceC8365s2 != null && !interfaceC8365s2.equals(interfaceC8365s) && !interfaceC8365s2.equals(interfaceC8365sMo31700a)) {
                interfaceC8365s2.mo31592l();
            }
            interfaceC8365s2 = interfaceC8365sMo31700a;
        }
        return interfaceC8365s2;
    }

    @Override // p197ev.InterfaceC14298b
    public boolean equals(Object obj) {
        if (obj instanceof C14299c) {
            return this.f42225b.equals(((C14299c) obj).f42225b);
        }
        return false;
    }

    @Override // p197ev.InterfaceC14298b
    public int hashCode() {
        return this.f42225b.hashCode();
    }

    @Override // p197ev.InterfaceC14298b
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        Iterator it = this.f42225b.iterator();
        while (it.hasNext()) {
            ((InterfaceC14304h) it.next()).updateDiskCacheKey(messageDigest);
        }
    }

    public C14299c(Collection collection) {
        if (!collection.isEmpty()) {
            this.f42225b = collection;
            return;
        }
        throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
    }
}
