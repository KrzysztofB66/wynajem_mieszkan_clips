(deftemplate mieszkanie
   (slot id)
   (slot miasto)
   (slot cena)
   (slot pokoje)
   (slot metraz)
   (slot dopasowane (default FALSE))
)

(deftemplate preferencje
   (slot miasto)
   (slot max_cena)
   (slot min_pokoje)
)

(deffacts dane
   (mieszkanie (id 1) (miasto Warszawa) (cena 2500) (pokoje 2) (metraz 40))
   (mieszkanie (id 2) (miasto Warszawa) (cena 4000) (pokoje 3) (metraz 70))
   (mieszkanie (id 3) (miasto Krakow) (cena 2000) (pokoje 2) (metraz 45))

   (preferencje (miasto Warszawa) (max_cena 3000) (min_pokoje 2))
)

(defrule dopasuj-mieszkanie
   ?m <- (mieszkanie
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
   (printout t "Dopasowano mieszkanie ID: " ?m:id crlf)
)