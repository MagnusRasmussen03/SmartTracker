# Gruppe A er design A (ift HCI), Gruppe B er design B
# Så vi kan se om designet ændrer noget i antallet af gennemførte vaner

# Hent argumenter (Java sender dem som to tekststrenge)
args <- commandArgs(trailingOnly = TRUE)

# Hvis der IKKE sendes argumenter med, bruger vi noget standard-testdata
if (length(args) < 2) {
  stop("ERROR: Wrong arguments!")
}
# Java sender data som f.eks. "1,0,1,1,0" 1=gennemført 2=ikke gennemført
# Vi splitter teksten ved hvert komma (strsplit) og laver det om til tal (as.numeric)
gruppe_A <- as.numeric(unlist(strsplit(args[1], ",")))
gruppe_B <- as.numeric(unlist(strsplit(args[2], ",")))


# Tæl succeser (antal 1-taller) og forsøg (antal dage i alt)
succeser <- c(sum(gruppe_A), sum(gruppe_B))
forsøg <- c(length(gruppe_A), length(gruppe_B))

# Kør A/B-testen (proportionstesten)
ab_test_resultat <- prop.test(succeser, forsøg)

print(ab_test_resultat)