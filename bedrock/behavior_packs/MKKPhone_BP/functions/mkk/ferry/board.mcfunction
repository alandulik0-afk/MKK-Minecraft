# Köp biljett först med /function mkk/ferry/ticket. Kör sedan på färjans bildäck.
execute if score @s mkk_paid matches 1 run tag @s add mkk_on_ferry
execute if score @s mkk_paid matches 1 run tellraw @s {"rawtext":[{"text":"Du är ombord på MKK-färjan. Vänta på avgång."}]}
execute unless score @s mkk_paid matches 1 run tellraw @s {"rawtext":[{"text":"Du behöver köpa en färjebiljett innan du går ombord."}]}
