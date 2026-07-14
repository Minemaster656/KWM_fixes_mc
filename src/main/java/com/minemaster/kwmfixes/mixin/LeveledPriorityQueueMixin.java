package com.minemaster.kwmfixes.mixin;

import it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Pseudo;

@Pseudo
@Mixin(targets = "net.minecraft.world.level.lighting.LeveledPriorityQueue")
public class LeveledPriorityQueueMixin {

    @Shadow(remap = false)
    @Final
    private LongLinkedOpenHashSet[] queues;

    @Shadow(remap = false)
    private int firstQueuedLevel;

    @Overwrite(remap = false)
    public long removeFirstLong() {
        // Fix stale firstQueuedLevel pointing to an empty queue
        while (this.firstQueuedLevel < this.queues.length && this.queues[this.firstQueuedLevel].isEmpty()) {
            this.firstQueuedLevel++;
        }

        if (this.firstQueuedLevel >= this.queues.length) {
            throw new java.util.NoSuchElementException("Priority queue is empty");
        }

        long result = this.queues[this.firstQueuedLevel].removeFirstLong();

        // Vanilla checkFirstQueuedLevel: if current level became empty, scan upward
        if (this.queues[this.firstQueuedLevel].isEmpty()) {
            int startLevel = this.queues.length;
            int oldFirst = this.firstQueuedLevel;
            this.firstQueuedLevel = startLevel;
            for (int i = oldFirst + 1; i < startLevel; i++) {
                if (!this.queues[i].isEmpty()) {
                    this.firstQueuedLevel = i;
                    break;
                }
            }
        }

        // Downward scan: check if lower level (higher priority) has entries
        if (this.firstQueuedLevel < this.queues.length) {
            int i = this.firstQueuedLevel;
            while (i > 0 && !this.queues[i - 1].isEmpty()) {
                i--;
            }
            if (i < this.firstQueuedLevel) {
                this.firstQueuedLevel = i;
            }
        }

        return result;
    }
}
