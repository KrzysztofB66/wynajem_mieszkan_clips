(deffacts start
)

(deftemplate attribute
   (slot name)
   (slot value)
   (slot certainty (default 100))
)

(defrule metraz-rule
   (mieszkanie
      (id ?id)
      (metraz ?m))
   (preferencje
      (min_metraz ?minm)
      (max_metraz ?maxm))
=>
   (if (and (>= ?m ?minm) (<= ?m ?maxm))
      then (bind ?punkty 40)
      else (bind ?punkty (- 40 (/ (min (abs (- ?m ?minm)) (abs (- ?m ?maxm))) 2))))

   (if (< ?punkty 0) then (bind ?punkty 0))

   (assert
      (attribute
         (name mieszkanie)
         (value ?id)
         (certainty ?punkty)))
)

(defrule pokoje-rule
   (mieszkanie
      (id ?id)
      (pokoje ?p))
   (preferencje
      (pokoje ?prefp))
=>
   (bind ?punkty (- 25 (* (abs (- ?p ?prefp)) 10)))

   (if (< ?punkty 0) then (bind ?punkty 0))

   (assert
      (attribute
         (name mieszkanie)
         (value ?id)
         (certainty ?punkty)))
)

(defrule garaz-rule
   (mieszkanie
      (id ?id)
      (garaz ?g))
   (preferencje
      (garaz ?prefg))
=>
   (if (eq ?g ?prefg)
      then (bind ?punkty 15)
      else (bind ?punkty 0))

   (assert
      (attribute
         (name mieszkanie)
         (value ?id)
         (certainty ?punkty)))
)

(defrule cena-rule
   (mieszkanie
      (id ?id)
      (cena ?c))
   (preferencje
      (min_cena ?minc)
      (max_cena ?maxc))
=>
   (if (and (>= ?c ?minc) (<= ?c ?maxc))
      then (bind ?punkty 20)
      else
         (if (< ?c ?minc)
            then (bind ?punkty (+ 20 (/ (- ?minc ?c) 100)))
            else (bind ?punkty (- 20 (/ (- ?c ?maxc) 50)))))

   (if (< ?punkty 0) then (bind ?punkty 0))
   (if (> ?punkty 25) then (bind ?punkty 25))

   (assert
      (attribute
         (name mieszkanie)
         (value ?id)
         (certainty ?punkty)))
)

(defrule combine-certainties
   ?f1 <- (attribute
               (name mieszkanie)
               (value ?id)
               (certainty ?c1))
   ?f2 <- (attribute
               (name mieszkanie)
               (value ?id)
               (certainty ?c2))
   (test (neq ?f1 ?f2))
=>
   (retract ?f1)
   (modify ?f2
      (certainty (+ ?c1 ?c2)))
)