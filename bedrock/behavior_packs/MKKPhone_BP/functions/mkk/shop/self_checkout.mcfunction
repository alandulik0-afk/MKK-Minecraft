# Självcheckout med medlemspris. Kunden betalar med sitt MKK-kort/saldo.
scoreboard players set @s mkk_paid 0
execute if score @s mkk_member matches 1 if score @s mkk_coins matches 8.. run scoreboard players set @s mkk_paid 1
execute if score @s mkk_member matches 1 if score @s mkk_paid matches 1 run scoreboard players remove @s mkk_coins 8
execute unless score @s mkk_member matches 1 if score @s mkk_coins matches 10.. run scoreboard players set @s mkk_paid 1
execute unless score @s mkk_member matches 1 if score @s mkk_paid matches 1 run scoreboard players remove @s mkk_coins 10
execute if score @s mkk_paid matches 1 run give @s bread 1
execute if score @s mkk_paid matches 1 run tellraw @s {"rawtext":[{"text":"Självcheckout klar! Kortbetalningen är godkänd och varan finns i ditt inventory."}]}
execute if score @s mkk_paid matches 0 run tellraw @s {"rawtext":[{"text":"Betalningen nekades: saldot räcker inte. Medlemspris 8 MKK, ordinarie pris 10 MKK."}]}
