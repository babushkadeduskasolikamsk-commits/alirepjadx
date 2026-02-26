package com.aliexpress.aer.webview.data.pojo;

import com.google.gson.annotations.SerializedName;
import com.taobao.orange.OConstant;
import java.io.Serializable;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0000H\u0086\u0002J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0017"}, m57991d2 = {"Lcom/aliexpress/aer/webview/data/pojo/Whitelist;", "Ljava/io/Serializable;", OConstant.SYSKEY_PROBE_HOSTS, "", "", "schemes", "<init>", "(Ljava/util/Set;Ljava/util/Set;)V", "getHosts", "()Ljava/util/Set;", "getSchemes", "plus", "whitelist", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "module-aer-webview_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Whitelist implements Serializable {

    @SerializedName(OConstant.SYSKEY_PROBE_HOSTS)
    @NotNull
    private final Set<String> hosts;

    @SerializedName("schemes")
    @NotNull
    private final Set<String> schemes;

    public Whitelist(@NotNull Set<String> hosts, @NotNull Set<String> schemes) {
        Intrinsics.checkNotNullParameter(hosts, "hosts");
        Intrinsics.checkNotNullParameter(schemes, "schemes");
        this.hosts = hosts;
        this.schemes = schemes;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Whitelist copy$default(Whitelist whitelist, Set set, Set set2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            set = whitelist.hosts;
        }
        if ((i11 & 2) != 0) {
            set2 = whitelist.schemes;
        }
        return whitelist.copy(set, set2);
    }

    @NotNull
    public final Set<String> component1() {
        return this.hosts;
    }

    @NotNull
    public final Set<String> component2() {
        return this.schemes;
    }

    @NotNull
    public final Whitelist copy(@NotNull Set<String> hosts, @NotNull Set<String> schemes) {
        Intrinsics.checkNotNullParameter(hosts, "hosts");
        Intrinsics.checkNotNullParameter(schemes, "schemes");
        return new Whitelist(hosts, schemes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Whitelist)) {
            return false;
        }
        Whitelist whitelist = (Whitelist) other;
        return Intrinsics.areEqual(this.hosts, whitelist.hosts) && Intrinsics.areEqual(this.schemes, whitelist.schemes);
    }

    @NotNull
    public final Set<String> getHosts() {
        return this.hosts;
    }

    @NotNull
    public final Set<String> getSchemes() {
        return this.schemes;
    }

    public int hashCode() {
        return (this.hosts.hashCode() * 31) + this.schemes.hashCode();
    }

    @NotNull
    public final Whitelist plus(@NotNull Whitelist whitelist) {
        Intrinsics.checkNotNullParameter(whitelist, "whitelist");
        return new Whitelist(SetsKt.plus((Set) this.hosts, (Iterable) whitelist.hosts), SetsKt.plus((Set) this.schemes, (Iterable) whitelist.schemes));
    }

    @NotNull
    public String toString() {
        return "Whitelist(hosts=" + this.hosts + ", schemes=" + this.schemes + ")";
    }
}
