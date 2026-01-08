## config
- [ ] stuff that has to be configured

## general premise of the plugin
- [ ] grave block on death with players inventory
- [ ] persistent between server restarts
- [ ] players who died should get a compass with the grave location to find it again

## actual grave block
- [ ] should be a lodestone
- [ ] only player who died can access it
- [ ] opens a chest GUI with their items on right click
- [ ] shift right click to take all items out of the grave and place them in the players inventory, each item at the original position it was in before death
  - [ ] if a slot is already occupied, leave the item in the grave for the player to manually retrieve
- [ ] when grave is mined (only by the player who died), drop all items in the grave at the location of the grave block

## grave inventory
- [ ] large chest inventory
- [ ] slots:
  - slot 0 for players head item
  - slot 9 for players chest item
  - slot 1 for players legs item
  - slot 10 for players boots item
  - slot 11 for players offhand item
  - slots 18-44 for players main inventory
  - slots 45-53 for players hotbar
  - rest: black stained glass panes
- [ ] do not store items with the vanishing curse enchantment