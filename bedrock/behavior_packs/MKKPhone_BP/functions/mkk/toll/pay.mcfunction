# Kör vid tullens betalningsmarkör. Avgiften är 25 MKK.
scoreboard players set @s mkk_paid 0
execute if score @s mkk_coins matches 25.. run scoreboard players set @s mkk_paid 1
execute if score @s mkk_paid matches 1 run scoreboard players remove @s mkk_coins 25
execute if score @s mkk_paid matches 1 run fill ~-1 ~1 ~-1 ~1 ~2 ~1 air
execute if score @s mkk_paid matches 1 run tellraw @s {"rawtext":[{"text":"Tull betald: 25 MKK. Bommen öppnas!"}]}
execute if score @s mkk_paid matches 0 run tellraw @s {"rawtext":[{"text":"Du har inte 25 MKK. Fyll på din spelplånbok innan du passerar."}]}
