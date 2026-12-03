# Auteurs

Rabot Mathieu, Dos Santos Mauro

# Comparaison DSATUR / LF

Temps mesuré : **5 exécutions d'échauffement** puis **moyenne de 10 répétitions**.

Gain relatif = (couleurs LF − couleurs DSATUR) / couleurs LF. 

Augmentation = (temps DSATUR − temps LF) / temps LF.

## Résultats

| Données | n | m | ∆ | D | DSATUR (couleurs) | LF (couleurs) | Gain DSATUR/LF |
|---|---:|---:|---:|---:|---:|---:|---:|
| EX_SERIE1_4_a | 8 | 13 | 4 | 0.464 | 3 | 4 | +25.0 % |
| Flat1000_50 | 1000 | 245000 | 520 | 0.490 | 114 | 123 | +7.3 % |
| Flat1000_60 | 1000 | 245830 | 524 | 0.492 | 114 | 121 | +5.8 % |
| Flat1000_76 | 1000 | 246708 | 532 | 0.494 | 115 | 123 | +6.5 % |
| Queen08_08 | 64 | 728 | 27 | 0.361 | 12 | 13 | +7.7 % |
| Queen10_10 | 100 | 1470 | 35 | 0.297 | 14 | 17 | +17.6 % |
| Queen12_12 | 144 | 2596 | 43 | 0.252 | 16 | 19 | +15.8 % |
| Queen16_16 | 256 | 6320 | 59 | 0.194 | 23 | 27 | +14.8 % |
| R1000_1 | 1000 | 49980 | 138 | 0.100 | 52 | 58 | +10.3 % |
| R1000_5 | 1000 | 249863 | 807 | 0.500 | 255 | 278 | +8.3 % |
| R1000_9 | 1000 | 449626 | 999 | 0.900 | 610 | 609 | −0.2 % |
| R2000_1 | 2000 | 200053 | 268 | 0.100 | 91 | 112 | +18.8 % |
| R2000_5 | 2000 | 999515 | 1625 | 0.500 | 519 | 542 | +4.2 % |
| R2000_9 | 2000 | 1799047 | 1999 | 0.900 | 1232 | 1221 | −0.9 % |
| R4000_1 | 4000 | 800073 | 509 | 0.100 | 172 | 229 | +24.9 % |
| R4000_5 | 4000 | 3998358 | 3278 | 0.500 | 1012 | 1059 | +4.4 % |
| R4000_9 | 4000 | 7199158 | 3999 | 0.900 | 2456 | 2430 | −1.1 % |
| R500_1 | 500 | 12481 | 79 | 0.100 | 30 | 33 | +9.1 % |
| R500_5 | 500 | 62366 | 391 | 0.500 | 134 | 140 | +4.3 % |
| R500_9 | 500 | 112302 | 499 | 0.900 | 313 | 316 | +0.9 % |
| R8000_1 | 8000 | 3199456 | 1023 | 0.100 | 339 | 449 | +24.5 % |
| R8000_5 | 8000 | 15994563 | 6548 | 0.500 | 2050 | 2107 | +2.7 % |
| R8000_9 | 8000 | 28805651 | 7999 | 0.900 | 4877 | 4842 | −0.7 % |

| Données | Temps DSATUR | Temps LF | Augmentation DSATUR/LF |
|---|---:|---:|---:|
| EX_SERIE1_4_a | 16.82 µs | 24.49 µs | −31 % |
| Flat1000_50 | 6.05 ms | 3.84 ms | +58 % |
| Flat1000_60 | 4.88 ms | 1.93 ms | +153 % |
| Flat1000_76 | 4.90 ms | 1.85 ms | +165 % |
| Queen08_08 | 14.56 µs | 2.33 µs | +525 % |
| Queen10_10 | 22.29 µs | 3.78 µs | +490 % |
| Queen12_12 | 70.04 µs | 4.51 µs | +1453 % |
| Queen16_16 | 181.29 µs | 29.00 µs | +525 % |
| R1000_1 | 1.77 ms | 357.93 µs | +394 % |
| R1000_5 | 3.16 ms | 1.28 ms | +147 % |
| R1000_9 | 3.77 ms | 1.66 ms | +127 % |
| R2000_1 | 6.70 ms | 1.38 ms | +386 % |
| R2000_5 | 15.10 ms | 6.06 ms | +149 % |
| R2000_9 | 21.53 ms | 7.25 ms | +197 % |
| R4000_1 | 29.58 ms | 6.32 ms | +368 % |
| R4000_5 | 72.43 ms | 24.67 ms | +194 % |
| R4000_9 | 82.47 ms | 30.02 ms | +175 % |
| R500_1 | 466.21 µs | 75.27 µs | +519 % |
| R500_5 | 938.37 µs | 321.30 µs | +192 % |
| R500_9 | 1.10 ms | 388.89 µs | +182 % |
| R8000_1 | 130.68 ms | 25.13 ms | +420 % |
| R8000_5 | 285.25 ms | 88.03 ms | +224 % |
| R8000_9 | 525.01 ms | 136.01 ms | +286 % |

## 1. Qualité des solutions

DSATUR n'est pas systématiquement meilleur : il utilise moins de couleurs que LF sur 19 instances sur 23, mais LF est légèrement meilleur sur les graphes aléatoires de densité 0.9 avec n ≥ 1000.

Le facteur déterminant est la densité :

- **D ≈ 0.1** : gain de 9 à 25 %, croissant avec n (R500 : 9 %, R8000 : 24.5 %).
- **D ≈ 0.5** : gain de 3 à 8 %, décroissant avec n.
- **D ≈ 0.9** : les deux heuristiques sont équivalentes (environ 1 %) ; presque tous les sommets sont voisins, l'ordre de traitement est moin déterministe.
- Les Queen (D = 0.19 à 0.36) gagnent 8 à 18 %, les Flat (D ≈ 0.49) 6 à 7 %, comme les graphes aléatoires de même densité.

Le degré maximal ∆ évolue comme la densité, donc il n'apporte rien de plus.

## 2. Temps d'exécution

**Cohérence avec la théorie.** Oui.
- LF (O(n+m)) suit le nombre d'arêtes : à n = 8000, quand m est multiplié par 9, son temps est multiplié par 5.4.
- DSATUR (O(n²)) dépend moins de m : dans le même cas, son temps n'est multiplié que par 4.0.
- DSATUR est plus lent que LF sur 22 instances sur 23, typiquement de ×2 à ×6.

**Le gain en couleurs justifie-t-il le surcoût ?**
- **Graphes creux et grands** : oui (jusqu'à 25 % de couleurs en moins pour 131 ms de temps supplémentaire).
- **Graphes denses** : non (0 à 4 % de gain pour un temps ×2 à ×4) ; on recommande LF.
- **Coloration faite une seule fois** (horaires, allocation de ressources) : DSATUR.
- **Coloration répétée ou contrainte de temps forte** : LF.