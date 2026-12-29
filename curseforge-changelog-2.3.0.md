**Reroll a villager's bounty from its scroll, and open the scroll with a key.**

## Bounty rerolls

The bounty scroll has a **Reroll** button. It costs one emerald block and gives the villager a new request for the same slot. Each villager can be rerolled 3 times in total, and the count survives curing.

*   Items already delivered to the old request are lost. The button's tooltip says so.
*   Enchanted and renamed emerald blocks are never taken, the same as deliveries.
*   Free in creative mode. The op `/villagertomes reroll` command stays free and doesn't use up a reroll.

## Bounty key

**Show villager bounty** under Controls opens the scroll for the villager you're looking at. It's unbound by default, and sneak-clicking with an empty hand still works. Pressing the key again closes the scroll.

## Settings

New settings in the `slots` category:

| Setting             | Default                   | What it does                         |
| ------------------- | ------------------------- | ------------------------------------ |
| `MAX_REROLLS`       | 3                         | Rerolls per villager. 0 removes the button |
| `REROLL_COST_ITEM`  | `minecraft:emerald_block` | What a reroll costs                  |
| `REROLL_COST_COUNT` | 1                         | How many. 0 makes rerolls free       |

New settings are added to an existing config automatically.
