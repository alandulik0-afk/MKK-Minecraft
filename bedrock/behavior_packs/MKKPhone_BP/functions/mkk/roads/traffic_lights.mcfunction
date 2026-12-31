# A basic four-way traffic light set
fill ~5 ~ ~-2 ~5 ~4 ~-2 iron_block
setblock ~5 ~3 ~-2 redstone_block
setblock ~5 ~2 ~-2 gold_block
setblock ~5 ~1 ~-2 emerald_block
fill ~-2 ~ ~5 ~-2 ~4 ~5 iron_block
setblock ~-2 ~3 ~5 redstone_block
setblock ~-2 ~2 ~5 gold_block
setblock ~-2 ~1 ~5 emerald_block
tellraw @s {"rawtext":[{"text":"MKK-trafikljus byggda. Ljussignalerna är dekorativa och växlar inte automatiskt ännu."}]}
