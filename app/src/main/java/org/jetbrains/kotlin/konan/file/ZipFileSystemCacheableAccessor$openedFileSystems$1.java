package org.jetbrains.kotlin.konan.file;

import java.io.IOException;
import java.nio.file.FileSystem;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import kotlin.Metadata;
import p315j$.util.Map;

@Metadata(m57990d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010&\n\u0000*\u0001\u0000\b\n\u0018\u00002\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003`\u0004J\u001e\u0010\u0005\u001a\u00020\u00062\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bH\u0014¨\u0006\t"}, m57991d2 = {"org/jetbrains/kotlin/konan/file/ZipFileSystemCacheableAccessor$openedFileSystems$1", "Ljava/util/LinkedHashMap;", "Lorg/jetbrains/kotlin/konan/file/File;", "Ljava/nio/file/FileSystem;", "Lkotlin/collections/LinkedHashMap;", "removeEldestEntry", "", "eldest", "", "kotlin-util-io"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes3.dex */
public final class ZipFileSystemCacheableAccessor$openedFileSystems$1 extends LinkedHashMap<File, FileSystem> implements Map {
    final /* synthetic */ ZipFileSystemCacheableAccessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZipFileSystemCacheableAccessor$openedFileSystems$1(ZipFileSystemCacheableAccessor zipFileSystemCacheableAccessor, int i11, float f11) {
        super(i11, f11, true);
        this.this$0 = zipFileSystemCacheableAccessor;
    }

    @Override // java.util.HashMap, java.util.Map, p315j$.util.Map
    public /* synthetic */ Object compute(Object obj, BiFunction biFunction) {
        return Map.CC.$default$compute(this, obj, biFunction);
    }

    @Override // java.util.HashMap, java.util.Map, p315j$.util.Map
    public /* synthetic */ Object computeIfAbsent(Object obj, Function function) {
        return Map.CC.$default$computeIfAbsent(this, obj, function);
    }

    @Override // java.util.HashMap, java.util.Map, p315j$.util.Map
    public /* synthetic */ Object computeIfPresent(Object obj, BiFunction biFunction) {
        return Map.CC.$default$computeIfPresent(this, obj, biFunction);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof File) {
            return containsKey((File) obj);
        }
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (C19924c.m64127a(obj)) {
            return containsValue(C19923b.m64126a(obj));
        }
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<File, FileSystem>> entrySet() {
        return getEntries();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map, p315j$.util.Map
    public /* synthetic */ void forEach(BiConsumer biConsumer) {
        Map.CC.$default$forEach(this, biConsumer);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (obj instanceof File) {
            return get((File) obj);
        }
        return null;
    }

    public /* bridge */ Set<Map.Entry<File, FileSystem>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<File> getKeys() {
        return super.keySet();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map, p315j$.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof File) ? obj2 : getOrDefault((File) obj, C19923b.m64126a(obj2));
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<FileSystem> getValues() {
        return super.values();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<File> keySet() {
        return getKeys();
    }

    @Override // java.util.HashMap, java.util.Map, p315j$.util.Map
    public /* synthetic */ Object merge(Object obj, Object obj2, BiFunction biFunction) {
        return Map.CC.$default$merge(this, obj, obj2, biFunction);
    }

    @Override // java.util.HashMap, java.util.Map, p315j$.util.Map
    public /* synthetic */ Object putIfAbsent(Object obj, Object obj2) {
        return Map.CC.$default$putIfAbsent(this, obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (obj instanceof File) {
            return remove((File) obj);
        }
        return null;
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<File, FileSystem> eldest) throws IOException {
        FileSystem fileSystemM64126a;
        if (size() <= this.this$0.cacheLimit) {
            return false;
        }
        if (eldest == null || (fileSystemM64126a = C19923b.m64126a(eldest.getValue())) == null) {
            return true;
        }
        fileSystemM64126a.close();
        return true;
    }

    @Override // java.util.HashMap, java.util.Map, p315j$.util.Map
    public /* synthetic */ Object replace(Object obj, Object obj2) {
        return Map.CC.$default$replace(this, obj, obj2);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map, p315j$.util.Map
    public /* synthetic */ void replaceAll(BiFunction biFunction) {
        Map.CC.$default$replaceAll(this, biFunction);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<FileSystem> values() {
        return getValues();
    }

    public /* bridge */ boolean containsKey(File file) {
        return super.containsKey((Object) file);
    }

    public /* bridge */ boolean containsValue(FileSystem fileSystem) {
        return super.containsValue((Object) fileSystem);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ FileSystem get(Object obj) {
        if (obj instanceof File) {
            return get((File) obj);
        }
        return null;
    }

    public final /* bridge */ FileSystem getOrDefault(Object obj, FileSystem fileSystem) {
        return !(obj instanceof File) ? fileSystem : getOrDefault((File) obj, fileSystem);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ FileSystem remove(Object obj) {
        if (obj instanceof File) {
            return remove((File) obj);
        }
        return null;
    }

    @Override // java.util.HashMap, java.util.Map, p315j$.util.Map
    public /* synthetic */ boolean replace(Object obj, Object obj2, Object obj3) {
        return Map.CC.$default$replace(this, obj, obj2, obj3);
    }

    public /* bridge */ FileSystem get(File file) {
        return C19923b.m64126a(super.get((Object) file));
    }

    public /* bridge */ FileSystem getOrDefault(File file, FileSystem fileSystem) {
        return C19923b.m64126a(Map.CC.$default$getOrDefault(this, file, fileSystem));
    }

    public /* bridge */ FileSystem remove(File file) {
        return C19923b.m64126a(super.remove((Object) file));
    }

    @Override // java.util.HashMap, java.util.Map, p315j$.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if ((obj instanceof File) && C19924c.m64127a(obj2)) {
            return remove((File) obj, C19923b.m64126a(obj2));
        }
        return false;
    }

    public /* bridge */ boolean remove(File file, FileSystem fileSystem) {
        return Map.CC.$default$remove(this, file, fileSystem);
    }
}
