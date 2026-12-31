# Färjebiljett i MKK:s spelvaluta. Kör vid färjeterminalens biljettlucka.
scoreboard players set @s mkk_paid 0
execute if score @s mkk_coins matches 40.. run scoreboard players set @s mkk_paid 1
execute if score @s mkk_paid matches 1 run scoreboard players remove @s mkk_coins 40
execute if score @s mkk_paid matches 1 run tellraw @s {"rawtext":[{"text":"Färjebiljett köpt för 40 MKK. Visa biljetten vid ombordstigningen."}]}
execute if score @s mkk_paid matches 0 run tellraw @s {"rawtext":[{"text":"Du har inte 40 MKK och kan inte köpa färjebiljetten."}]}
