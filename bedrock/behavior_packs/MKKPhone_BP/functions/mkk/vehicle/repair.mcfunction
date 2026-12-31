# Reparera vid MKK-verkstaden: 30 MKK återställer fordonets skick till 100.
scoreboard players add @s mkk_condition 0
scoreboard players set @s mkk_paid 0
execute if score @s mkk_condition matches ..99 if score @s mkk_coins matches 30.. run scoreboard players set @s mkk_paid 1
execute if score @s mkk_paid matches 1 run scoreboard players remove @s mkk_coins 30
execute if score @s mkk_paid matches 1 run scoreboard players set @s mkk_condition 100
execute if score @s mkk_paid matches 1 run tellraw @s {"rawtext":[{"text":"Verkstaden är klar: fordonets skick är nu 100."}]}
execute if score @s mkk_condition matches 100.. if score @s mkk_paid matches 0 run tellraw @s {"rawtext":[{"text":"Fordonet är redan i fullgott skick."}]}
execute if score @s mkk_condition matches ..99 if score @s mkk_coins matches ..29 run tellraw @s {"rawtext":[{"text":"Reparation nekad: det behövs 30 MKK."}]}
