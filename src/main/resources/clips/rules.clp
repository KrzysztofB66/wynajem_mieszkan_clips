(defrule score-metraz

   ?m <- (mieszkanie
            (metraz ?metraz)
            (score ?score)
            (metraz_done FALSE))

   (preferencje
      (min_metraz ?min)
      (max_metraz ?max))

   (waga
      (cecha metraz)
      (wartosc ?waga))

   (test (>= ?metraz ?min))
   (test (<= ?metraz ?max))

=>

   (modify ?m
      (score (+ ?score ?waga))
      (metraz_done TRUE))
)



(defrule score-pokoje

   ?m <- (mieszkanie
            (pokoje ?p)
            (score ?score)
            (pokoje_done FALSE))

   (preferencje
      (pokoje ?pref))

   (waga
      (cecha pokoje)
      (wartosc ?waga))

   (test (= ?p ?pref))

=>

   (modify ?m
      (score (+ ?score ?waga))
      (pokoje_done TRUE))
)



(defrule score-garaz

   ?m <- (mieszkanie
            (garaz ?g)
            (score ?score)
            (garaz_done FALSE))

   (preferencje
      (garaz ?pref))

   (waga
      (cecha garaz)
      (wartosc ?waga))

   (test (eq ?g ?pref))

=>

   (modify ?m
      (score (+ ?score ?waga))
      (garaz_done TRUE))
)



(defrule score-cena

   ?m <- (mieszkanie
            (cena ?c)
            (score ?score)
            (cena_done FALSE))

   (preferencje
      (min_cena ?min)
      (max_cena ?max))

   (waga
      (cecha cena)
      (wartosc ?waga))

   (test (>= ?c ?min))
   (test (<= ?c ?max))

=>

   (modify ?m
      (score (+ ?score ?waga))
      (cena_done TRUE))
)