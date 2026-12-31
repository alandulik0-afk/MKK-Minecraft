# Kör en gång efter uppdatering för att lägga till fordonsvärden i en befintlig värld.
scoreboard objectives add mkk_fuel dummy "Bränsle"
scoreboard objectives add mkk_battery dummy "Batteri"
scoreboard objectives add mkk_condition dummy "Fordonsskick"
scoreboard players add @a mkk_fuel 0
scoreboard players add @a mkk_battery 0
execute as @a unless score @s mkk_condition matches 0..100 run scoreboard players set @s mkk_condition 100
tellraw @s {"rawtext":[{"text":"MKK fordonsvärden är aktiverade. Kör detta bara en gång per värld."}]}
