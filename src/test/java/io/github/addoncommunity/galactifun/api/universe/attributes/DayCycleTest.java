package io.github.addoncommunity.galactifun.api.universe.attributes;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.UUID;

import org.bukkit.World;
import org.junit.jupiter.api.Test;

class DayCycleTest {

    @Test
    void describesDayCyclesInChinese() {
        assertEquals("1 天", DayCycle.hours(24).description());
        assertEquals("1 天 1 小时", DayCycle.of(1, 1).description());
        assertEquals("永夜", DayCycle.ETERNAL_NIGHT.description());
    }

    @Test
    void stopsUpdatingAWorldThatDoesNotHaveAClock() {
        World world = mock(World.class);
        when(world.getUID()).thenReturn(UUID.randomUUID());
        doThrow(new IllegalArgumentException("Cannot set time in world without world clock"))
                .when(world).setTime(anyLong());

        DayCycle cycle = DayCycle.hours(1);

        assertDoesNotThrow(() -> cycle.tick(world));
        assertDoesNotThrow(() -> cycle.tick(world));

        verify(world, times(1)).setTime(anyLong());
    }

    @Test
    void continuesUpdatingAWorldThatHasAClock() {
        World world = mock(World.class);
        when(world.getUID()).thenReturn(UUID.randomUUID());
        when(world.getTime()).thenReturn(100L);

        DayCycle cycle = DayCycle.hours(1);
        cycle.tick(world);

        verify(world).setTime(104L);
    }
}
