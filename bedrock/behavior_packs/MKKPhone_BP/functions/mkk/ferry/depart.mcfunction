# Kör vid avgångsplatsen. Passagerare flyttas längs den förinställda rutten 80 block österut.
execute as @a[tag=mkk_on_ferry] at @s run tp @s ~80 ~ ~
execute as @a[tag=mkk_on_ferry] run tag @s remove mkk_on_ferry
execute as @a[tag=mkk_on_ferry] run scoreboard players set @s mkk_paid 0
tellraw @s {"rawtext":[{"text":"Färjan har avgått. Passagerarna transporteras till nästa hamn längs testlinjen."}]}
