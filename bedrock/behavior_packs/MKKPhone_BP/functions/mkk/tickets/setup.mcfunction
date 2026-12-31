# Kör en gång efter ekonomins setup. Biljetter sparas per spelare i scoreboard.
scoreboard objectives add mkk_t_guba dummy "Gubalowka enkel"
scoreboard objectives add mkk_t_guba_rt dummy "Gubalowka retur"
scoreboard objectives add mkk_t_kasp dummy "Kasprowy enkel"
scoreboard objectives add mkk_t_kasp_rt dummy "Kasprowy retur"
scoreboard objectives add mkk_t_train dummy "Tag enkel"
scoreboard objectives add mkk_t_train_rt dummy "Tag retur"
scoreboard players add @a mkk_t_guba 0
scoreboard players add @a mkk_t_guba_rt 0
scoreboard players add @a mkk_t_kasp 0
scoreboard players add @a mkk_t_kasp_rt 0
scoreboard players add @a mkk_t_train 0
scoreboard players add @a mkk_t_train_rt 0
tellraw @s {"rawtext":[{"text":"MKK-biljettsystemet är startat. Biljetter sparas på spelarens konto."}]}
