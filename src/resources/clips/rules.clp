(defrule dopasuj-mieszkanie
   ?m <- (mieszkanie
            (id ?id)
            (miasto ?miasto)
            (cena ?cena)
            (pokoje ?pokoje)
            (dopasowane FALSE))

   (preferencje
        (miasto ?miasto)
        (max_cena ?max)
        (min_pokoje ?minp))

   (test (<= ?cena ?max))
   (test (>= ?pokoje ?minp))
=>
   (modify ?m (dopasowane TRUE))
   (printout t "MATCH: " ?id crlf)
)

(defrule tworzenie-combo-parking
   ?m <- (mieszkanie (id ?id) (cena ?cena))
   (test (> ?cena 2000))
=>
   (assert (oferta
      (mieszkanie_id ?id)
      (parking TRUE)
      (cena_koncowa (- ?cena 200))
   ))
   (printout t "COMBO: parking dla " ?id crlf)
)