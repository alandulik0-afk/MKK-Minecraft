# Enkel A1-inspirerad betalstation. Kör på platsen där vägen ska börja.
fill ~-5 ~ ~-2 ~5 ~ ~2 gray_concrete
fill ~-5 ~1 ~-2 ~-5 ~4 ~2 white_concrete
fill ~-4 ~1 ~-2 ~-2 ~3 ~-2 light_gray_concrete
fill ~-4 ~1 ~2 ~-2 ~3 ~2 light_gray_concrete
fill ~-1 ~1 ~-1 ~1 ~1 ~1 red_concrete
fill ~-1 ~2 ~-1 ~1 ~2 ~1 iron_bars
setblock ~-3 ~1 ~0 stone_brick_wall
setblock ~-3 ~2 ~0 sea_lantern
setblock ~3 ~1 ~0 yellow_concrete
tellraw @s {"rawtext":[{"text":"MKK-biltull byggd. Ställ dig vid betalningsmarkören och kör /function mkk/toll/pay. Avgift: 25 MKK."}]}
