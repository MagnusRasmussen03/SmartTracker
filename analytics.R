# 1. Opsætning af A/B-testen
set.seed(42) # Sikrer at vi får de samme "tilfældige" tal
dage <- 30

# 2. Simulerer data for to forskellige UI-designs
# Gruppe A (Gammelt design) har en teoretisk succesrate på 60%
gruppe_A <- rbinom(dage, 1, 0.60)

# Gruppe B (Nyt design) er bedre og har en teoretisk succesrate på 85%
gruppe_B <- rbinom(dage, 1, 0.85)

# 3. Klargør data til statistisk test
# Vi tæller hvor mange 1-taller (fuldførte dage) der er i hver gruppe
succeser <- c(sum(gruppe_A), sum(gruppe_B))
forsøg <- c(dage, dage)

# 4. Udfører en Proportion Test (Hypotesetest)
# R regner ud, om forskellen mellem gruppe A og B er statistisk signifikant
ab_test_resultat <- prop.test(succeser, forsøg)

# 5. Vis resultatet i konsollen
print(ab_test_resultat)