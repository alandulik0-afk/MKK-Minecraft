# Mataffärens kassalinje – strukturprototyp
fill ~ ~ ~ ~8 ~ ~4 smooth_stone
fill ~1 ~1 ~1 ~1 ~1 ~3 black_concrete
fill ~3 ~1 ~1 ~3 ~1 ~3 black_concrete
fill ~5 ~1 ~1 ~5 ~1 ~3 black_concrete
fill ~7 ~1 ~1 ~7 ~1 ~3 black_concrete
setblock ~1 ~2 ~2 stone_button
setblock ~3 ~2 ~2 stone_button
setblock ~5 ~2 ~2 stone_button
setblock ~7 ~2 ~2 stone_button
tellraw @s {"rawtext":[{"text":"Kassalinje byggd med fyra kassaplatser. Betalning, medlemskap och självscanning är ännu inte programmerade."}]}
