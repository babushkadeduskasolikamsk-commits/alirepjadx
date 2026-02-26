package e30;

import com.google.crypto.tink.KeyTemplate;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.InterfaceC11884j0;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: e30.d */
/* loaded from: classes.dex */
public abstract class AbstractC14128d {

    /* renamed from: a */
    public final Class f41782a;

    /* renamed from: b */
    public final Map f41783b;

    /* renamed from: c */
    public final Class f41784c;

    /* renamed from: e30.d$a */
    public static abstract class a {

        /* renamed from: a */
        public final Class f41785a;

        /* renamed from: e30.d$a$a, reason: collision with other inner class name */
        public static final class C23707a {

            /* renamed from: a */
            public Object f41786a;

            /* renamed from: b */
            public KeyTemplate.OutputPrefixType f41787b;

            public C23707a(Object obj, KeyTemplate.OutputPrefixType outputPrefixType) {
                this.f41786a = obj;
                this.f41787b = outputPrefixType;
            }
        }

        public a(Class cls) {
            this.f41785a = cls;
        }

        /* renamed from: a */
        public abstract InterfaceC11884j0 mo15667a(InterfaceC11884j0 interfaceC11884j0);

        /* renamed from: b */
        public final Class m50013b() {
            return this.f41785a;
        }

        /* renamed from: c */
        public Map mo15668c() {
            return Collections.EMPTY_MAP;
        }

        /* renamed from: d */
        public abstract InterfaceC11884j0 mo15669d(ByteString byteString);

        /* renamed from: e */
        public abstract void mo15670e(InterfaceC11884j0 interfaceC11884j0);
    }

    public AbstractC14128d(Class cls, AbstractC14135k... abstractC14135kArr) {
        this.f41782a = cls;
        HashMap map = new HashMap();
        for (AbstractC14135k abstractC14135k : abstractC14135kArr) {
            if (map.containsKey(abstractC14135k.m50037b())) {
                throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + abstractC14135k.m50037b().getCanonicalName());
            }
            map.put(abstractC14135k.m50037b(), abstractC14135k);
        }
        if (abstractC14135kArr.length > 0) {
            this.f41784c = abstractC14135kArr[0].m50037b();
        } else {
            this.f41784c = Void.class;
        }
        this.f41783b = Collections.unmodifiableMap(map);
    }

    /* renamed from: a */
    public TinkFipsUtil.AlgorithmFipsCompatibility mo50008a() {
        return TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;
    }

    /* renamed from: b */
    public final Class m50009b() {
        return this.f41784c;
    }

    /* renamed from: c */
    public final Class m50010c() {
        return this.f41782a;
    }

    /* renamed from: d */
    public abstract String mo15657d();

    /* renamed from: e */
    public final Object m50011e(InterfaceC11884j0 interfaceC11884j0, Class cls) {
        AbstractC14135k abstractC14135k = (AbstractC14135k) this.f41783b.get(cls);
        if (abstractC14135k != null) {
            return abstractC14135k.mo15665a(interfaceC11884j0);
        }
        throw new IllegalArgumentException("Requested primitive class " + cls.getCanonicalName() + " not supported.");
    }

    /* renamed from: f */
    public abstract a mo15658f();

    /* renamed from: g */
    public abstract KeyData.KeyMaterialType mo15659g();

    /* renamed from: h */
    public abstract InterfaceC11884j0 mo15660h(ByteString byteString);

    /* renamed from: i */
    public final Set m50012i() {
        return this.f41783b.keySet();
    }

    /* renamed from: j */
    public abstract void mo15661j(InterfaceC11884j0 interfaceC11884j0);
}
