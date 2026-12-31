# Kör en gång i en ny värld för MKK:s spelvaluta och fordonsvärden.
scoreboard objectives add mkk_coins dummy "MKK kronor"
scoreboard objectives add mkk_member dummy "MKK medlemskap"
scoreboard objectives add mkk_paid dummy "MKK betalningsstatus"
scoreboard objectives add mkk_fuel dummy "Bränsle"
scoreboard objectives add mkk_battery dummy "Batteri"
scoreboard objectives add mkk_condition dummy "Fordonsskick"
scoreboard players add @a mkk_coins 100
scoreboard players add @a mkk_fuel 0
scoreboard players add @a mkk_battery 0
scoreboard players set @a mkk_condition 100
tellraw @s {"rawtext":[{"text":"MKK-ekonomin är startad. Spelare får 100 MKK-kronor vid första uppstarten. Fordonsstatus är aktiverad."}]}
