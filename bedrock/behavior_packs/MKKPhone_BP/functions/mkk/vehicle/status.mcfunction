# Visar spelarens registrerade fordonsvärden.
scoreboard players add @s mkk_fuel 0
scoreboard players add @s mkk_battery 0
scoreboard players add @s mkk_condition 0
tellraw @s {"rawtext":[{"text":"MKK Fordonsstatus | Bränsle: "},{"score": {"name":"@s","objective":"mkk_fuel"}},{"text":"/100 | Batteri: "},{"score":{"name":"@s","objective":"mkk_battery"}},{"text":"/100 | Skick: "},{"score":{"name":"@s","objective":"mkk_condition"}},{"text":"/100"}]}
