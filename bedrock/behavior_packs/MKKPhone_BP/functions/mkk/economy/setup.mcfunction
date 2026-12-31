# Kör en gång i en ny värld för MKK:s spelvaluta.
scoreboard objectives add mkk_coins dummy "MKK kronor"
scoreboard objectives add mkk_member dummy "MKK medlemskap"
scoreboard objectives add mkk_paid dummy "MKK betalningsstatus"
scoreboard players add @a mkk_coins 100
tellraw @s {"rawtext":[{"text":"MKK-ekonomin är startad. Spelare får 100 MKK-kronor vid första uppstarten."}]}
