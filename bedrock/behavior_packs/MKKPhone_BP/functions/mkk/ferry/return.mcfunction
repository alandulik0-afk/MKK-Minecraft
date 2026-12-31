# Kör i ankomsthamnen för returresan. Passagerare måste ha gått ombord på nytt.
execute as @a[tag=mkk_on_ferry] at @s run tp @s ~-80 ~ ~
execute as @a[tag=mkk_on_ferry] run tag @s remove mkk_on_ferry
tellraw @s {"rawtext":[{"text":"Returresan är genomförd."}]}
