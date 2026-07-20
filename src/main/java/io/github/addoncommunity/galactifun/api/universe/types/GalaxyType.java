package io.github.addoncommunity.galactifun.api.universe.types;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import javax.annotation.Nonnull;

import lombok.NonNull;

import com.google.common.collect.ImmutableSet;

/**
 * Types of galaxies
 *
 * @author Mooy1
 */
public final class GalaxyType extends UniversalType {

    public static final Map<String, GalaxyType> allTypes = new HashMap<>();

    public static final GalaxyType ELLIPTICAL = new GalaxyType("椭圆星系", "ELLIPTICAL");
    public static final GalaxyType SPIRAL = new GalaxyType("旋涡星系", "SPIRAL");
    public static final GalaxyType IRREGULAR = new GalaxyType("不规则星系", "IRREGULAR");

    public GalaxyType(String name, String id) {
        super(name, id);
        allTypes.put(id, this);
    }

    public static GalaxyType getById(@NonNull String id) {
        return allTypes.get(id);
    }

    @Nonnull
    public static Set<GalaxyType> allTypes() {
        return ImmutableSet.copyOf(allTypes.values());
    }

}
