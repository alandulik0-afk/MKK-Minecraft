# Ladda vid MKK:s laddstation: 15 MKK ger 50 batteri, max 100.
scoreboard players add @s mkk_battery 0
scoreboard players set @s mkk_paid 0
execute if score @s mkk_battery matches 0..49 if score @s mkk_coins matches 15.. run scoreboard players set @s mkk_paid 1
execute if score @s mkk_paid matches 1 run scoreboard players remove @s mkk_coins 15
execute if score @s mkk_paid matches 1 run scoreboard players add @s mkk_battery 50
execute if score @s mkk_paid matches 1 run tellraw @s {"rawtext":[{"text":"Laddning klar: +50 batteri. Kontrollera nivån med /function mkk/vehicle/status."}]}
execute if score @s mkk_battery matches 50.. if score @s mkk_paid matches 0 run tellraw @s {"rawtext":[{"text":"Batteriet är redan fullt eller nästan fullt. Maxnivå är 100."}]}
execute if score @s mkk_battery matches 0..49 if score @s mkk_coins matches ..14 run tellraw @s {"rawtext":[{"text":"Laddning nekad: det behövs 15 MKK."}]}
