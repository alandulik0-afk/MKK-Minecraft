# Tanka vid MKK-macken: 20 MKK ger 50 bränsle, max 100.
scoreboard players add @s mkk_fuel 0
scoreboard players set @s mkk_paid 0
execute if score @s mkk_fuel matches 0..49 if score @s mkk_coins matches 20.. run scoreboard players set @s mkk_paid 1
execute if score @s mkk_paid matches 1 run scoreboard players remove @s mkk_coins 20
execute if score @s mkk_paid matches 1 run scoreboard players add @s mkk_fuel 50
execute if score @s mkk_paid matches 1 run tellraw @s {"rawtext":[{"text":"Tankning klar: +50 bränsle. Kontrollera nivån med /function mkk/vehicle/status."}]}
execute if score @s mkk_fuel matches 50.. if score @s mkk_paid matches 0 run tellraw @s {"rawtext":[{"text":"Tanken är redan full eller nästan full. Maxnivå är 100."}]}
execute if score @s mkk_fuel matches 0..49 if score @s mkk_coins matches ..19 run tellraw @s {"rawtext":[{"text":"Tankning nekad: det behövs 20 MKK."}]}
