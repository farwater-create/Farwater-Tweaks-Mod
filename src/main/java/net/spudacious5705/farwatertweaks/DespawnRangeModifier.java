package net.spudacious5705.farwatertweaks;

public interface DespawnRangeModifier {
    default boolean farwatertweaks$ignoreReducedDespawn() {
        return false;
    }
}
