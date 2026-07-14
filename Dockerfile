# 1. Hent et færdigt R's styresystem
FROM r-base:latest

# 2. Lav en arbejdsmappe inde i kassen
WORKDIR /usr/src/app

# 3. Kopier dit R-script fra din computer (IntelliJ) ind i arbejdsmappen i kassen
COPY analytics.R .

# 4. Fortæl kassen, hvad den skal gøre, når den bliver startet op
ENTRYPOINT ["Rscript", "analytics.R"]