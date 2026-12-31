# Produktköp: milk_bucket. Ordinarie pris 10 MKK, medlemspris 8 MKK.
scoreboard players set @s mkk_paid 0
execute if score @s mkk_member matches 1 if score @s mkk_coins matches 8.. run scoreboard players set @s mkk_paid 1
execute if score @s mkk_member matches 1 if score @s mkk_paid matches 1 run scoreboard players remove @s mkk_coins 8
execute unless score @s mkk_member matches 1 if score @s mkk_coins matches 10.. run scoreboard players set @s mkk_paid 1
execute unless score @s mkk_member matches 1 if score @s mkk_paid matches 1 run scoreboard players remove @s mkk_coins 10
execute if score @s mkk_paid matches 1 run give @s milk_bucket 1
execute if score @s mkk_paid matches 1 run tellraw @s {"rawtext":[{"text":"Köp klart: milk_bucket. Betalning drogs från MKK-saldot."}]}
execute if score @s mkk_paid matches 0 run tellraw @s {"rawtext":[{"text":"Köpet nekades: 10 MKK behövs, eller 8 MKK med medlemskap."}]}
